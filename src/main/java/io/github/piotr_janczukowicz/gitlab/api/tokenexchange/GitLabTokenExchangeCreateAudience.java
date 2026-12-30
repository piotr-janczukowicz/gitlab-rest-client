package io.github.piotr_janczukowicz.gitlab.api.tokenexchange;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabTokenExchangeCreateAudience {
    GITLAB_ARTIFACT_REGISTRY("gitlab-artifact-registry"),
    GITLAB_AUTOFLOW("gitlab-autoflow"),
    GITLAB_REPOSITORIES("gitlab-repositories"),
    GITLAB_GITREGISTER("gitlab-gitregister"),
    GITLAB_BENCH_DEV("gitlab-bench-dev");

    private static final EnumUtils.ValueIndex<GitLabTokenExchangeCreateAudience> VALUE_INDEX =
            EnumUtils.index(GitLabTokenExchangeCreateAudience.class, GitLabTokenExchangeCreateAudience::value);

    private final String value;

    GitLabTokenExchangeCreateAudience(final String value) {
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
    public static GitLabTokenExchangeCreateAudience of(final String value) {
        return VALUE_INDEX.require(value, "token exchange create audience");
    }
}
