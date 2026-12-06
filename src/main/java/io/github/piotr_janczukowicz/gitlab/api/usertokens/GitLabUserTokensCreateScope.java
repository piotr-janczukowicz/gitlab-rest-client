package io.github.piotr_janczukowicz.gitlab.api.usertokens;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabUserTokensCreateScope {
    API("api"),
    READ_API("read_api"),
    READ_USER("read_user"),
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
    AI_FEATURES("ai_features"),
    SUDO("sudo"),
    ADMIN_MODE("admin_mode"),
    READ_SERVICE_PING("read_service_ping");

    private static final EnumUtils.ValueIndex<GitLabUserTokensCreateScope> VALUE_INDEX =
            EnumUtils.index(GitLabUserTokensCreateScope.class, GitLabUserTokensCreateScope::value);

    private final String value;

    GitLabUserTokensCreateScope(final String value) {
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
    public static GitLabUserTokensCreateScope of(final String value) {
        return VALUE_INDEX.require(value, "user tokens create scope");
    }
}
