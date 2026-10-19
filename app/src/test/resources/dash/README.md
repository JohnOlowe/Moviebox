# Synthetic download fixture

Two seconds of FFmpeg's generated `testsrc2` pattern and a generated 440 Hz tone,
encoded as H.264 at 1080p / 720p / 480p with AAC audio. No movie, user media, tokens,
or catalog responses are included. Approximately 480 KiB total; host tests only.

Generated with FFmpeg 7.0.2 (the temporary generator came from imageio-ffmpeg 0.6.0):

```bash
ffmpeg -f lavfi -i 'testsrc2=size=1920x1080:rate=2' \
  -f lavfi -i 'sine=frequency=440:sample_rate=16000' -t 2 \
  -map 0:v -map 0:v -map 0:v -map 1:a -c:v libx264 -preset ultrafast -threads:v 1 \
  -g 2 -keyint_min 2 -sc_threshold 0 -bf 0 -b:v:0 180k -b:v:1 120k -b:v:2 80k \
  -filter:v:0 scale=1920:1080 -filter:v:1 scale=1280:720 -filter:v:2 scale=854:480 \
  -c:a aac -b:a 32k -f dash -seg_duration 1 -use_template 1 -use_timeline 1 \
  -init_seg_name 'init-$RepresentationID$.mp4' \
  -media_seg_name 'segment-$RepresentationID$-$Number%05d$.m4s' index.mpd
```

The tests use the production MPD parser, segment probes, fragmented-MP4 assembly,
HTTP range handling, and downloader interceptor. A deterministic in-memory CDN
serves these files; no live catalog or CDN access is required. Socket-route tests
also read the complete locally served response. Test outputs go under `/tmp`.
