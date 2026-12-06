package io.github.piotr_janczukowicz.gitlab.api.jobsartifacts;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabCiJobArtifactEntryType {
    FILE("file"),
    DIRECTORY("directory"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabCiJobArtifactEntryType> VALUE_INDEX =
            EnumUtils.index(GitLabCiJobArtifactEntryType.class, GitLabCiJobArtifactEntryType::value);

    private final String value;

    GitLabCiJobArtifactEntryType(final String value) {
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
    public static GitLabCiJobArtifactEntryType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
