package io.github.piotr_janczukowicz.gitlab.api.groups;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabGroupClusterUserCreatePlatformKubernetesAttributesAuthorizationType {
    UNKNOWN_AUTHORIZATION("unknown_authorization"),
    RBAC("rbac"),
    ABAC("abac");

    private static final EnumUtils.ValueIndex<GitLabGroupClusterUserCreatePlatformKubernetesAttributesAuthorizationType>
            VALUE_INDEX = EnumUtils.index(
                    GitLabGroupClusterUserCreatePlatformKubernetesAttributesAuthorizationType.class,
                    GitLabGroupClusterUserCreatePlatformKubernetesAttributesAuthorizationType::value);

    private final String value;

    GitLabGroupClusterUserCreatePlatformKubernetesAttributesAuthorizationType(final String value) {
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
    public static GitLabGroupClusterUserCreatePlatformKubernetesAttributesAuthorizationType of(final String value) {
        return VALUE_INDEX.require(
                value, "group cluster user create platform kubernetes attributes authorization type");
    }
}
