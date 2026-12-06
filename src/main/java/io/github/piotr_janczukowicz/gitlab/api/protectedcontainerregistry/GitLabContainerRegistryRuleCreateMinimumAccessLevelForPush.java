package io.github.piotr_janczukowicz.gitlab.api.protectedcontainerregistry;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabContainerRegistryRuleCreateMinimumAccessLevelForPush {
    MAINTAINER("maintainer"),
    OWNER("owner"),
    ADMIN("admin");

    private static final EnumUtils.ValueIndex<GitLabContainerRegistryRuleCreateMinimumAccessLevelForPush> VALUE_INDEX =
            EnumUtils.index(
                    GitLabContainerRegistryRuleCreateMinimumAccessLevelForPush.class,
                    GitLabContainerRegistryRuleCreateMinimumAccessLevelForPush::value);

    private final String value;

    GitLabContainerRegistryRuleCreateMinimumAccessLevelForPush(final String value) {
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
    public static GitLabContainerRegistryRuleCreateMinimumAccessLevelForPush of(final String value) {
        return VALUE_INDEX.require(value, "container registry rule create minimum access level for push");
    }
}
