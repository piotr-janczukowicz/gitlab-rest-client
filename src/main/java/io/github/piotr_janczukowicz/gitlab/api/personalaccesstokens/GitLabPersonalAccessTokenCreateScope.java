package io.github.piotr_janczukowicz.gitlab.api.personalaccesstokens;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabPersonalAccessTokenCreateScope {
    K8S_PROXY("k8s_proxy"),
    SELF_ROTATE("self_rotate");

    private static final EnumUtils.ValueIndex<GitLabPersonalAccessTokenCreateScope> VALUE_INDEX =
            EnumUtils.index(GitLabPersonalAccessTokenCreateScope.class, GitLabPersonalAccessTokenCreateScope::value);

    private final String value;

    GitLabPersonalAccessTokenCreateScope(final String value) {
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
    public static GitLabPersonalAccessTokenCreateScope of(final String value) {
        return VALUE_INDEX.require(value, "personal access token create scope");
    }
}
