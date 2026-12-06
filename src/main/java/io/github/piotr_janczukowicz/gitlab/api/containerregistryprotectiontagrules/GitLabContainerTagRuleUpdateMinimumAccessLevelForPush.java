package io.github.piotr_janczukowicz.gitlab.api.containerregistryprotectiontagrules;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabContainerTagRuleUpdateMinimumAccessLevelForPush {
    EMPTY(""),
    MAINTAINER("maintainer"),
    OWNER("owner"),
    ADMIN("admin");

    private static final EnumUtils.ValueIndex<GitLabContainerTagRuleUpdateMinimumAccessLevelForPush> VALUE_INDEX =
            EnumUtils.index(
                    GitLabContainerTagRuleUpdateMinimumAccessLevelForPush.class,
                    GitLabContainerTagRuleUpdateMinimumAccessLevelForPush::value);

    private final String value;

    GitLabContainerTagRuleUpdateMinimumAccessLevelForPush(final String value) {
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
    public static GitLabContainerTagRuleUpdateMinimumAccessLevelForPush of(final String value) {
        return VALUE_INDEX.require(value, "container tag rule update minimum access level for push");
    }
}
