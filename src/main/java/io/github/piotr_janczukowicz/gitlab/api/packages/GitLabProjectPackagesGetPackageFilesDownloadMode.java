package io.github.piotr_janczukowicz.gitlab.api.packages;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectPackagesGetPackageFilesDownloadMode {
    PROXY("proxy"),
    DIRECT("direct");

    private static final EnumUtils.ValueIndex<GitLabProjectPackagesGetPackageFilesDownloadMode> VALUE_INDEX =
            EnumUtils.index(
                    GitLabProjectPackagesGetPackageFilesDownloadMode.class,
                    GitLabProjectPackagesGetPackageFilesDownloadMode::value);

    private final String value;

    GitLabProjectPackagesGetPackageFilesDownloadMode(final String value) {
        this.value = value;
    }

    @JsonValue
    public String value() {
        return value;
    }

    /**
     * Resolves the constant that has {@code value}.
     *
     * @param value the value of a constant
     * @return the matching constant
     * @throws NullPointerException if {@code value} is {@code null}
     * @throws IllegalArgumentException if no constant has {@code value}
     */
    @JsonCreator
    public static GitLabProjectPackagesGetPackageFilesDownloadMode of(final String value) {
        return VALUE_INDEX.require(value, "project packages get package files download mode");
    }
}
