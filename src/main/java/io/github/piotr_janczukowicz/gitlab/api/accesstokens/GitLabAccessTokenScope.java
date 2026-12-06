package io.github.piotr_janczukowicz.gitlab.api.accesstokens;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabAccessTokenScope {
    API("api"),
    READ_API("read_api"),
    CREATE_RUNNER("create_runner"),
    MANAGE_RUNNER("manage_runner"),
    K8S_PROXY("k8s_proxy"),
    SELF_ROTATE("self_rotate"),
    MCP("mcp"),
    MCP_ORBIT("mcp_orbit"),
    GRANULAR("granular"),
    READ_REPOSITORY("read_repository"),
    WRITE_REPOSITORY("write_repository"),
    READ_REGISTRY("read_registry"),
    WRITE_REGISTRY("write_registry"),
    READ_VIRTUAL_REGISTRY("read_virtual_registry"),
    WRITE_VIRTUAL_REGISTRY("write_virtual_registry"),
    READ_OBSERVABILITY("read_observability"),
    WRITE_OBSERVABILITY("write_observability"),
    AI_FEATURES("ai_features");

    private static final EnumUtils.ValueIndex<GitLabAccessTokenScope> VALUE_INDEX =
            EnumUtils.index(GitLabAccessTokenScope.class, GitLabAccessTokenScope::value);

    private final String value;

    GitLabAccessTokenScope(final String value) {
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
    public static GitLabAccessTokenScope of(final String value) {
        return VALUE_INDEX.require(value, "access token scope");
    }
}
