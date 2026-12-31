package com.test.pattern.structural;

import java.util.ArrayList;
import java.util.List;

/** Treats individual files and groups of files uniformly in a tree. */
public final class CompositePattern {
  private CompositePattern() {}
  public interface FileSystemEntry { long size(); }
  public static final class FileEntry implements FileSystemEntry {
    private final long bytes;
    public FileEntry(long bytes) {
      if (bytes < 0) throw new IllegalArgumentException("size cannot be negative");
      this.bytes = bytes;
    }
    @Override public long size() { return bytes; }
  }
  public static final class Directory implements FileSystemEntry {
    private final List<FileSystemEntry> children = new ArrayList<>();
    public Directory add(FileSystemEntry child) { children.add(java.util.Objects.requireNonNull(child)); return this; }
    public boolean remove(FileSystemEntry child) { return children.remove(child); }
    @Override public long size() { return children.stream().mapToLong(FileSystemEntry::size).sum(); }
  }
}
