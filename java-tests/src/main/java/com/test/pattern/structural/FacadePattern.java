package com.test.pattern.structural;

/** Provides a small API for coordinating a multi-step video conversion subsystem. */
public final class FacadePattern {
  private final VideoFile videoFile;
  private final CodecFactory codecFactory;
  private final VideoEncoder encoder;

  public FacadePattern() { this(new VideoFile(), new CodecFactory(), new VideoEncoder()); }
  public FacadePattern(VideoFile videoFile, CodecFactory codecFactory, VideoEncoder encoder) {
    this.videoFile = java.util.Objects.requireNonNull(videoFile);
    this.codecFactory = java.util.Objects.requireNonNull(codecFactory);
    this.encoder = java.util.Objects.requireNonNull(encoder);
  }
  public String convert(String fileName, String targetFormat) {
    return encoder.encode(videoFile.read(fileName), codecFactory.codecFor(targetFormat));
  }
  public static final class VideoFile { public String read(String name) { return "video(" + name + ")"; } }
  public static final class CodecFactory {
    public String codecFor(String format) {
      if (format == null || format.isBlank()) throw new IllegalArgumentException("format is required");
      return format.toLowerCase(java.util.Locale.ROOT) + " codec";
    }
  }
  public static final class VideoEncoder {
    public String encode(String video, String codec) { return video + " encoded with " + codec; }
  }
}
