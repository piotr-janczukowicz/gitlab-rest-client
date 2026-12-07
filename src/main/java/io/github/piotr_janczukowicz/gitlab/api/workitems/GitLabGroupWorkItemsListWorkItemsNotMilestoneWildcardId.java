package io.github.piotr_janczukowicz.gitlab.api.workitems;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabGroupWorkItemsListWorkItemsNotMilestoneWildcardId {
    STARTED("Started"),
    UPCOMING("Upcoming");

    private static final EnumUtils.ValueIndex<GitLabGroupWorkItemsListWorkItemsNotMilestoneWildcardId> VALUE_INDEX =
            EnumUtils.index(
                    GitLabGroupWorkItemsListWorkItemsNotMilestoneWildcardId.class,
                    GitLabGroupWorkItemsListWorkItemsNotMilestoneWildcardId::value);

    private final String value;

    GitLabGroupWorkItemsListWorkItemsNotMilestoneWildcardId(final String value) {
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
    public static GitLabGroupWorkItemsListWorkItemsNotMilestoneWildcardId of(final String value) {
        return VALUE_INDEX.require(value, "group work items list work items not milestone wildcard id");
    }
}
