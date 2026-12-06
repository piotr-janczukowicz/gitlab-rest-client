package io.github.piotr_janczukowicz.gitlab.api.protectedcontainerregistry;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabContainerRegistryRuleCreateMinimumAccessLevelForDelete {
    MAINTAINER("maintainer"),
    OWNER("owner"),
    ADMIN("admin");

    private static final EnumUtils.ValueIndex<GitLabContainerRegistryRuleCreateMinimumAccessLevelForDelete>
            VALUE_INDEX = EnumUtils.index(
                    GitLabContainerRegistryRuleCreateMinimumAccessLevelForDelete.class,
                    GitLabContainerRegistryRuleCreateMinimumAccessLevelForDelete::value);

    private final String value;

    GitLabContainerRegistryRuleCreateMinimumAccessLevelForDelete(final String value) {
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
    public static GitLabContainerRegistryRuleCreateMinimumAccessLevelForDelete of(final String value) {
        return VALUE_INDEX.require(value, "container registry rule create minimum access level for delete");
    }
}
