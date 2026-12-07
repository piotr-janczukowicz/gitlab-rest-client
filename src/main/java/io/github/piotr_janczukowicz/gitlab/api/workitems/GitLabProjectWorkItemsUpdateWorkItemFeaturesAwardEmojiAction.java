package io.github.piotr_janczukowicz.gitlab.api.workitems;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectWorkItemsUpdateWorkItemFeaturesAwardEmojiAction {
    ADD("add"),
    REMOVE("remove"),
    TOGGLE("toggle");

    private static final EnumUtils.ValueIndex<GitLabProjectWorkItemsUpdateWorkItemFeaturesAwardEmojiAction>
            VALUE_INDEX = EnumUtils.index(
                    GitLabProjectWorkItemsUpdateWorkItemFeaturesAwardEmojiAction.class,
                    GitLabProjectWorkItemsUpdateWorkItemFeaturesAwardEmojiAction::value);

    private final String value;

    GitLabProjectWorkItemsUpdateWorkItemFeaturesAwardEmojiAction(final String value) {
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
    public static GitLabProjectWorkItemsUpdateWorkItemFeaturesAwardEmojiAction of(final String value) {
        return VALUE_INDEX.require(value, "project work items update work item features award emoji action");
    }
}
