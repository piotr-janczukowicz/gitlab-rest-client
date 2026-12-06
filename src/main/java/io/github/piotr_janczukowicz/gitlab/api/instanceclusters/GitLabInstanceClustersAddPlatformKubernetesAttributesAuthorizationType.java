package io.github.piotr_janczukowicz.gitlab.api.instanceclusters;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabInstanceClustersAddPlatformKubernetesAttributesAuthorizationType {
    UNKNOWN_AUTHORIZATION("unknown_authorization"),
    RBAC("rbac"),
    ABAC("abac");

    private static final EnumUtils.ValueIndex<GitLabInstanceClustersAddPlatformKubernetesAttributesAuthorizationType>
            VALUE_INDEX = EnumUtils.index(
                    GitLabInstanceClustersAddPlatformKubernetesAttributesAuthorizationType.class,
                    GitLabInstanceClustersAddPlatformKubernetesAttributesAuthorizationType::value);

    private final String value;

    GitLabInstanceClustersAddPlatformKubernetesAttributesAuthorizationType(final String value) {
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
    public static GitLabInstanceClustersAddPlatformKubernetesAttributesAuthorizationType of(final String value) {
        return VALUE_INDEX.require(value, "instance clusters add platform kubernetes attributes authorization type");
    }
}
