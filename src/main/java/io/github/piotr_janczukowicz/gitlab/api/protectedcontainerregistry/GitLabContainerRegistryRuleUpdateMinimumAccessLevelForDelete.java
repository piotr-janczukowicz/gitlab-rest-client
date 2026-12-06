package io.github.piotr_janczukowicz.gitlab.api.protectedcontainerregistry;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabContainerRegistryRuleUpdateMinimumAccessLevelForDelete {
    EMPTY(""),
    MAINTAINER("maintainer"),
    OWNER("owner"),
    ADMIN("admin");

    private static final EnumUtils.ValueIndex<GitLabContainerRegistryRuleUpdateMinimumAccessLevelForDelete>
            VALUE_INDEX = EnumUtils.index(
                    GitLabContainerRegistryRuleUpdateMinimumAccessLevelForDelete.class,
                    GitLabContainerRegistryRuleUpdateMinimumAccessLevelForDelete::value);

    private final String value;

    GitLabContainerRegistryRuleUpdateMinimumAccessLevelForDelete(final String value) {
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
    public static GitLabContainerRegistryRuleUpdateMinimumAccessLevelForDelete of(final String value) {
        return VALUE_INDEX.require(value, "container registry rule update minimum access level for delete");
    }
}
