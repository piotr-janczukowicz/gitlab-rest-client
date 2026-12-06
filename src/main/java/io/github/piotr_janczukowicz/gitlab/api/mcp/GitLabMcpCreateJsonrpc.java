package io.github.piotr_janczukowicz.gitlab.api.mcp;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabMcpCreateJsonrpc {
    N_2_0("2.0");

    private static final EnumUtils.ValueIndex<GitLabMcpCreateJsonrpc> VALUE_INDEX =
            EnumUtils.index(GitLabMcpCreateJsonrpc.class, GitLabMcpCreateJsonrpc::value);

    private final String value;

    GitLabMcpCreateJsonrpc(final String value) {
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
    public static GitLabMcpCreateJsonrpc of(final String value) {
        return VALUE_INDEX.require(value, "mcp create jsonrpc");
    }
}
