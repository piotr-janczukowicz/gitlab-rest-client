package io.github.piotr_janczukowicz.gitlab.api.workitems;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabGroupWorkItemsUpdateWorkItemFeaturesCurrentUserTodosAction {
    MARK_AS_DONE("mark_as_done"),
    ADD("add");

    private static final EnumUtils.ValueIndex<GitLabGroupWorkItemsUpdateWorkItemFeaturesCurrentUserTodosAction>
            VALUE_INDEX = EnumUtils.index(
                    GitLabGroupWorkItemsUpdateWorkItemFeaturesCurrentUserTodosAction.class,
                    GitLabGroupWorkItemsUpdateWorkItemFeaturesCurrentUserTodosAction::value);

    private final String value;

    GitLabGroupWorkItemsUpdateWorkItemFeaturesCurrentUserTodosAction(final String value) {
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
    public static GitLabGroupWorkItemsUpdateWorkItemFeaturesCurrentUserTodosAction of(final String value) {
        return VALUE_INDEX.require(value, "group work items update work item features current user todos action");
    }
}
