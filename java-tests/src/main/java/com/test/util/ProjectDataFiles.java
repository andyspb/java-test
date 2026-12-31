package com.test.util;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/** Resolves files stored in the project's data directory. */
public final class ProjectDataFiles {
  private static final String DATA_DIRECTORY_PROPERTY = "java.data.dir";

  private ProjectDataFiles() {}

  /**
   * Resolves a data file. Set {@code -Djava.data.dir=/path/to/data} to use another directory.
   * The default directory is {@code data} in the current project/module, with a repository-root
   * fallback for launches whose working directory is the repository root.
   */
  public static Path resolve(String fileName) {
    String configuredDirectory = System.getProperty(DATA_DIRECTORY_PROPERTY);
    if (configuredDirectory != null && !configuredDirectory.trim().isEmpty()) {
      return Paths.get(configuredDirectory).resolve(fileName);
    }

    Path moduleDataDirectory = Paths.get("data");
    if (Files.isDirectory(moduleDataDirectory)) {
      return moduleDataDirectory.resolve(fileName);
    }

    Path repositoryDataDirectory = Paths.get("java-tests", "data");
    if (Files.isDirectory(repositoryDataDirectory)) {
      return repositoryDataDirectory.resolve(fileName);
    }

    return moduleDataDirectory.resolve(fileName);
  }
}
