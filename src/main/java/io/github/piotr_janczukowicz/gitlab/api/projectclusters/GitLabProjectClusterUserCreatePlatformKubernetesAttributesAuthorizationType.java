package io.github.piotr_janczukowicz.gitlab.api.projectclusters;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectClusterUserCreatePlatformKubernetesAttributesAuthorizationType {
    UNKNOWN_AUTHORIZATION("unknown_authorization"),
    RBAC("rbac"),
    ABAC("abac");

    private static final EnumUtils.ValueIndex<
                    GitLabProjectClusterUserCreatePlatformKubernetesAttributesAuthorizationType>
            VALUE_INDEX = EnumUtils.index(
                    GitLabProjectClusterUserCreatePlatformKubernetesAttributesAuthorizationType.class,
                    GitLabProjectClusterUserCreatePlatformKubernetesAttributesAuthorizationType::value);

    private final String value;

    GitLabProjectClusterUserCreatePlatformKubernetesAttributesAuthorizationType(final String value) {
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
    public static GitLabProjectClusterUserCreatePlatformKubernetesAttributesAuthorizationType of(final String value) {
        return VALUE_INDEX.require(
                value, "project cluster user create platform kubernetes attributes authorization type");
    }
}
