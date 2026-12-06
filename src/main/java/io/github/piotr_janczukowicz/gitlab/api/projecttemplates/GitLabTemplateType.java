package io.github.piotr_janczukowicz.gitlab.api.projecttemplates;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabTemplateType {
    DOCKERFILES("dockerfiles"),
    GITIGNORES("gitignores"),
    GITLAB_CI_YMLS("gitlab_ci_ymls"),
    LICENSES("licenses"),
    ISSUES("issues"),
    MERGE_REQUESTS("merge_requests");

    private static final EnumUtils.ValueIndex<GitLabTemplateType> VALUE_INDEX =
            EnumUtils.index(GitLabTemplateType.class, GitLabTemplateType::value);

    private final String value;

    GitLabTemplateType(final String value) {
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
    public static GitLabTemplateType of(final String value) {
        return VALUE_INDEX.require(value, "template type");
    }
}
