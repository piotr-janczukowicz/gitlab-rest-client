package io.github.piotr_janczukowicz.gitlab.api.linkedepics;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabGroupLinkedEpicsCreateLinkType {
    RELATES_TO("relates_to"),
    BLOCKS("blocks"),
    IS_BLOCKED_BY("is_blocked_by");

    private static final EnumUtils.ValueIndex<GitLabGroupLinkedEpicsCreateLinkType> VALUE_INDEX =
            EnumUtils.index(GitLabGroupLinkedEpicsCreateLinkType.class, GitLabGroupLinkedEpicsCreateLinkType::value);

    private final String value;

    GitLabGroupLinkedEpicsCreateLinkType(final String value) {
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
    public static GitLabGroupLinkedEpicsCreateLinkType of(final String value) {
        return VALUE_INDEX.require(value, "group linked epics create link type");
    }
}
