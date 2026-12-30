package io.github.piotr_janczukowicz.gitlab.api.projects;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectUpdateCiPipelineVariablesMinimumOverrideRole {
    NO_ONE_ALLOWED("no_one_allowed"),
    DEVELOPER("developer"),
    MAINTAINER("maintainer"),
    OWNER("owner");

    private static final EnumUtils.ValueIndex<GitLabProjectUpdateCiPipelineVariablesMinimumOverrideRole> VALUE_INDEX =
            EnumUtils.index(
                    GitLabProjectUpdateCiPipelineVariablesMinimumOverrideRole.class,
                    GitLabProjectUpdateCiPipelineVariablesMinimumOverrideRole::value);

    private final String value;

    GitLabProjectUpdateCiPipelineVariablesMinimumOverrideRole(final String value) {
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
    public static GitLabProjectUpdateCiPipelineVariablesMinimumOverrideRole of(final String value) {
        return VALUE_INDEX.require(value, "project update ci pipeline variables minimum override role");
    }
}
