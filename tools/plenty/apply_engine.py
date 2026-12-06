#!/usr/bin/env python3
"""Plenty's small additions to the CoMaps engine, applied at build time (like apply_palette.py).

CoMaps can only add a saved place while a place page is open (nativeAddBookmarkToLastEditedCategory works on the
place page's selection). Plenty Maps needs to add places without one: places in lists shared with you, your own
places coming back after a reinstall, and the recycle bin. This adds one JNI call for that, used by
org.plentysoftware.maps.PlentyBookmarks. Sync with your other phone (0.20.0) sends tracks too: two more calls read a
track's points and make a track from points (CoMaps can only make one by recording it or from a file).

It only adds code (nothing of CoMaps' is changed), and does nothing if it's there already.

Usage: python3 tools/plenty/apply_engine.py engine   (run from the repo root on a clean CoMaps checkout)
"""
import sys
from pathlib import Path

MARK = "Plenty: PlentyBookmarks.nativeAddBookmark"
MARK_TRACKS = "Plenty: PlentyBookmarks.nativeTrackPoints"

CODE = r'''
// ---------------------------------------------------------------------------------------------------------------
// Plenty: PlentyBookmarks.nativeAddBookmark, added by tools/plenty/apply_engine.py (see there)
// A saved place in a list at a spot, without a place page open. Returns its id, or -1 if the list isn't there.
extern "C"
{
JNIEXPORT jlong JNICALL Java_org_plentysoftware_maps_PlentyBookmarks_nativeAddBookmark(JNIEnv * env, jclass,
                                                                                       jlong catId, jdouble lat,
                                                                                       jdouble lon, jstring name,
                                                                                       jint color, jstring descr)
{
  auto & bm = frm()->GetBookmarkManager();
  auto const group = static_cast<kml::MarkGroupId>(catId);
  if (!bm.HasBmCategory(group))
    return static_cast<jlong>(kml::kInvalidMarkId);
  kml::BookmarkData data;
  if (name)
    kml::SetDefaultStr(data.m_customName, jni::ToNativeString(env, name));
  if (descr)
    kml::SetDefaultStr(data.m_description, jni::ToNativeString(env, descr));
  auto const c = static_cast<size_t>(color);
  data.m_color.m_predefinedColor = c < kml::kOrderedPredefinedColors.size() ? kml::kOrderedPredefinedColors[c]
                                                                            : frm()->LastEditedBMColor();
  data.m_point = mercator::FromLatLon(lat, lon);
  auto const * made = bm.GetEditSession().CreateBookmark(std::move(data), group);
  return made != nullptr ? static_cast<jlong>(made->GetId()) : static_cast<jlong>(kml::kInvalidMarkId);
}
}  // extern "C"
'''


TRACKS = r'''
// ---------------------------------------------------------------------------------------------------------------
// Plenty: PlentyBookmarks.nativeTrackPoints and nativeAddTrack, added by tools/plenty/apply_engine.py (see there)
#include <algorithm>
#include <cmath>
#include <limits>
#include <vector>

extern "C"
{
// A track's points: latitude, longitude, altitude (m), time (s since 1970, or 0) for each, a row of NaNs between lines.
JNIEXPORT jdoubleArray JNICALL Java_org_plentysoftware_maps_PlentyBookmarks_nativeTrackPoints(JNIEnv * env, jclass,
                                                                                               jlong trackId)
{
  auto const * track = frm()->GetBookmarkManager().GetTrack(static_cast<kml::TrackId>(trackId));
  if (track == nullptr)
    return nullptr;
  auto const & geometry = track->GetData().m_geometry;
  double const gap = std::numeric_limits<double>::quiet_NaN();
  std::vector<double> out;
  for (size_t i = 0; i < geometry.m_lines.size(); ++i)
  {
    auto const & line = geometry.m_lines[i];
    bool const timed = i < geometry.m_timestamps.size() && geometry.m_timestamps[i].size() == line.size();
    if (i > 0)
      out.insert(out.end(), {gap, gap, gap, gap});
    for (size_t j = 0; j < line.size(); ++j)
    {
      auto const ll = line[j].ToLatLon();
      out.push_back(ll.m_lat);
      out.push_back(ll.m_lon);
      auto const altitude = line[j].GetAltitude();
      out.push_back(altitude == geometry::kInvalidAltitude ? 0.0 : static_cast<double>(altitude));
      out.push_back(timed ? geometry.m_timestamps[i][j] : 0.0);
    }
  }
  jdoubleArray result = env->NewDoubleArray(static_cast<jsize>(out.size()));
  if (result != nullptr && !out.empty())
    env->SetDoubleArrayRegion(result, 0, static_cast<jsize>(out.size()), out.data());
  return result;
}

// A track in a list from points as nativeTrackPoints gives them. Returns its id, or -1.
JNIEXPORT jlong JNICALL Java_org_plentysoftware_maps_PlentyBookmarks_nativeAddTrack(JNIEnv * env, jclass, jlong catId,
                                                                                    jstring name, jint color,
                                                                                    jstring descr, jdoubleArray points)
{
  auto & bm = frm()->GetBookmarkManager();
  auto const group = static_cast<kml::MarkGroupId>(catId);
  if (!bm.HasBmCategory(group) || points == nullptr)
    return static_cast<jlong>(kml::kInvalidTrackId);
  jsize const n = env->GetArrayLength(points);
  std::vector<double> p(static_cast<size_t>(n));
  if (n > 0)
    env->GetDoubleArrayRegion(points, 0, n, p.data());

  kml::TrackData data;
  bool timed = true;
  kml::MultiGeometry::LineT line;
  kml::MultiGeometry::TimeT times;
  auto const flush = [&]()
  {
    if (line.size() >= 2)
    {
      data.m_geometry.m_lines.push_back(std::move(line));
      data.m_geometry.m_timestamps.push_back(std::move(times));
    }
    line = {};
    times = {};
  };
  for (size_t i = 0; i + 3 < p.size(); i += 4)
  {
    if (std::isnan(p[i]) || std::isnan(p[i + 1]))
    {
      flush();
      continue;
    }
    if (p[i] < -90.0 || p[i] > 90.0 || p[i + 1] < -180.0 || p[i + 1] > 180.0)
      continue;
    double const altitude = std::isnan(p[i + 2]) ? 0.0 : std::max(-10000.0, std::min(10000.0, p[i + 2]));
    line.emplace_back(mercator::FromLatLon(p[i], p[i + 1]), static_cast<geometry::Altitude>(altitude));
    times.push_back(p[i + 3]);
    if (!(p[i + 3] > 0.0))
      timed = false;
  }
  flush();
  if (data.m_geometry.m_lines.empty())
    return static_cast<jlong>(kml::kInvalidTrackId);
  // times only when every point has one
  if (!timed)
    data.m_geometry.m_timestamps.clear();

  if (name)
    kml::SetDefaultStr(data.m_name, jni::ToNativeString(env, name));
  if (descr)
    kml::SetDefaultStr(data.m_description, jni::ToNativeString(env, descr));
  kml::TrackLayer layer;
  auto const argb = static_cast<uint32_t>(color);
  layer.m_color.m_rgba = (argb << 8) | ((argb >> 24) & 0xFF);
  data.m_layers.push_back(layer);

  auto session = bm.GetEditSession();
  auto const * made = session.CreateTrack(std::move(data));
  if (made == nullptr)
    return static_cast<jlong>(kml::kInvalidTrackId);
  auto const trackId = made->GetId();
  session.AttachTrack(trackId, group);
  return static_cast<jlong>(trackId);
}
}  // extern "C"
'''


def main():
    root = Path(sys.argv[1] if len(sys.argv) > 1 else "engine")
    f = root / "android/sdk/src/main/cpp/app/organicmaps/sdk/bookmarks/data/BookmarkManager.cpp"
    if not f.exists():
        sys.exit(f"apply_engine: {f} isn't there (is the engine checked out?)")
    text = f.read_text()
    added = []
    if MARK not in text:
        text = text.rstrip("\n") + "\n" + CODE
        added.append("nativeAddBookmark")
    if MARK_TRACKS not in text:
        text = text.rstrip("\n") + "\n" + TRACKS
        added.append("nativeTrackPoints, nativeAddTrack")
    if not added:
        print("apply_engine: already there")
        return
    f.write_text(text)
    print(f"apply_engine: added PlentyBookmarks {', '.join(added)} to {f}")


if __name__ == "__main__":
    main()
