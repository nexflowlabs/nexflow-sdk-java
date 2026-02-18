package com.nexflow.sdk.version;

import java.util.Objects;
import java.util.regex.Pattern;

/**
 * Semantic version (major.minor.patch) for compatibility checks.
 * Version strings must follow semantic versioning (e.g. 1.0.0); no leading "v".
 */
public final class Version {

    private static final Pattern SEMVER = Pattern.compile("^(0|[1-9]\\d*)\\.(0|[1-9]\\d*)\\.(0|[1-9]\\d*)$");

    private final int major;
    private final int minor;
    private final int patch;

    public Version(int major, int minor, int patch) {
        if (major < 0 || minor < 0 || patch < 0) {
            throw new IllegalArgumentException("Version components must be non-negative");
        }
        this.major = major;
        this.minor = minor;
        this.patch = patch;
    }

    /**
     * Parse "major.minor.patch" (e.g. "1.0.0"). Throws if invalid.
     */
    public static Version parse(String version) {
        if (version == null || version.isBlank()) {
            throw new IllegalArgumentException("Version string cannot be null or blank");
        }
        String s = version.trim();
        var m = SEMVER.matcher(s);
        if (!m.matches()) {
            throw new IllegalArgumentException("Invalid semantic version: " + version + ". Expected major.minor.patch (e.g. 1.0.0)");
        }
        return new Version(
                Integer.parseInt(m.group(1)),
                Integer.parseInt(m.group(2)),
                Integer.parseInt(m.group(3))
        );
    }

    /**
     * Returns true if this version is &gt;= the other (inclusive).
     */
    public boolean isAtLeast(Version other) {
        if (major != other.major) return major > other.major;
        if (minor != other.minor) return minor > other.minor;
        return patch >= other.patch;
    }

    /**
     * Returns true if this version is &lt;= the other (inclusive).
     */
    public boolean isAtMost(Version other) {
        if (major != other.major) return major < other.major;
        if (minor != other.minor) return minor < other.minor;
        return patch <= other.patch;
    }

    public int getMajor() { return major; }
    public int getMinor() { return minor; }
    public int getPatch() { return patch; }

    @Override
    public String toString() {
        return major + "." + minor + "." + patch;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Version version = (Version) o;
        return major == version.major && minor == version.minor && patch == version.patch;
    }

    @Override
    public int hashCode() {
        return Objects.hash(major, minor, patch);
    }
}
