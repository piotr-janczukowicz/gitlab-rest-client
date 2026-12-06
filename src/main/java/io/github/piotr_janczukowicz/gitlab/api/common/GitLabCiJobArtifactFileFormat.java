package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabCiJobArtifactFileFormat {
    RAW("raw"),
    ZIP("zip"),
    GZIP("gzip"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabCiJobArtifactFileFormat> VALUE_INDEX =
            EnumUtils.index(GitLabCiJobArtifactFileFormat.class, GitLabCiJobArtifactFileFormat::value);

    private final String value;

    GitLabCiJobArtifactFileFormat(final String value) {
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
     * @return the matching constant, or {@link #UNRECOGNIZED} if no constant has {@code value}
     * @throws NullPointerException if {@code value} is {@code null}
     */
    @JsonCreator
    public static GitLabCiJobArtifactFileFormat of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
