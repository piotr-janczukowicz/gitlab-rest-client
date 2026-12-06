package io.github.piotr_janczukowicz.gitlab.api.rubygems;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectRubyGemsGetFileName {
    SPECS_4_8_GZ("specs.4.8.gz"),
    LATEST_SPECS_4_8_GZ("latest_specs.4.8.gz"),
    PRERELEASE_SPECS_4_8_GZ("prerelease_specs.4.8.gz");

    private static final EnumUtils.ValueIndex<GitLabProjectRubyGemsGetFileName> VALUE_INDEX =
            EnumUtils.index(GitLabProjectRubyGemsGetFileName.class, GitLabProjectRubyGemsGetFileName::value);

    private final String value;

    GitLabProjectRubyGemsGetFileName(final String value) {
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
    public static GitLabProjectRubyGemsGetFileName of(final String value) {
        return VALUE_INDEX.require(value, "project ruby gems get file name");
    }
}
