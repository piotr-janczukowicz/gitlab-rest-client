package io.github.piotr_janczukowicz.gitlab.api.packages;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectPackagesCallGenericByPathDownloadMode {
    PROXY("proxy"),
    DIRECT("direct");

    private static final EnumUtils.ValueIndex<GitLabProjectPackagesCallGenericByPathDownloadMode> VALUE_INDEX =
            EnumUtils.index(
                    GitLabProjectPackagesCallGenericByPathDownloadMode.class,
                    GitLabProjectPackagesCallGenericByPathDownloadMode::value);

    private final String value;

    GitLabProjectPackagesCallGenericByPathDownloadMode(final String value) {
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
    public static GitLabProjectPackagesCallGenericByPathDownloadMode of(final String value) {
        return VALUE_INDEX.require(value, "project packages call generic by path download mode");
    }
}
