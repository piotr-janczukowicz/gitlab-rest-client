package io.github.piotr_janczukowicz.gitlab.api.deploytokens;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabDeployTokenScope {
    READ_REPOSITORY("read_repository"),
    READ_REGISTRY("read_registry"),
    WRITE_REGISTRY("write_registry"),
    READ_PACKAGE_REGISTRY("read_package_registry"),
    WRITE_PACKAGE_REGISTRY("write_package_registry"),
    READ_VIRTUAL_REGISTRY("read_virtual_registry"),
    WRITE_VIRTUAL_REGISTRY("write_virtual_registry");

    private static final EnumUtils.ValueIndex<GitLabDeployTokenScope> VALUE_INDEX =
            EnumUtils.index(GitLabDeployTokenScope.class, GitLabDeployTokenScope::value);

    private final String value;

    GitLabDeployTokenScope(final String value) {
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
    public static GitLabDeployTokenScope of(final String value) {
        return VALUE_INDEX.require(value, "deploy token scope");
    }
}
