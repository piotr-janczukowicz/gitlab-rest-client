package io.github.piotr_janczukowicz.gitlab.api.containerregistryprotectiontagrules;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabContainerTagRuleCreateMinimumAccessLevelForDelete {
    MAINTAINER("maintainer"),
    OWNER("owner"),
    ADMIN("admin");

    private static final EnumUtils.ValueIndex<GitLabContainerTagRuleCreateMinimumAccessLevelForDelete> VALUE_INDEX =
            EnumUtils.index(
                    GitLabContainerTagRuleCreateMinimumAccessLevelForDelete.class,
                    GitLabContainerTagRuleCreateMinimumAccessLevelForDelete::value);

    private final String value;

    GitLabContainerTagRuleCreateMinimumAccessLevelForDelete(final String value) {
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
    public static GitLabContainerTagRuleCreateMinimumAccessLevelForDelete of(final String value) {
        return VALUE_INDEX.require(value, "container tag rule create minimum access level for delete");
    }
}
