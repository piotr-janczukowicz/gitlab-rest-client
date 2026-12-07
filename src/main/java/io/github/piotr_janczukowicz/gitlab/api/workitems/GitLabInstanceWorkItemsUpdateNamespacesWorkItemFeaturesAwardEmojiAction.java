package io.github.piotr_janczukowicz.gitlab.api.workitems;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAwardEmojiAction {
    ADD("add"),
    REMOVE("remove"),
    TOGGLE("toggle");

    private static final EnumUtils.ValueIndex<GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAwardEmojiAction>
            VALUE_INDEX = EnumUtils.index(
                    GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAwardEmojiAction.class,
                    GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAwardEmojiAction::value);

    private final String value;

    GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAwardEmojiAction(final String value) {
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
    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAwardEmojiAction of(final String value) {
        return VALUE_INDEX.require(
                value, "instance work items update namespaces work item features award emoji action");
    }
}
