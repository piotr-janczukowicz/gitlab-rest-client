package io.github.piotr_janczukowicz.gitlab.api.workitems;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabInstanceWorkItemsListNamespacesWorkItemsNotesActivityFilter {
    ALL_NOTES("all_notes"),
    ONLY_COMMENTS("only_comments"),
    ONLY_ACTIVITY("only_activity");

    private static final EnumUtils.ValueIndex<GitLabInstanceWorkItemsListNamespacesWorkItemsNotesActivityFilter>
            VALUE_INDEX = EnumUtils.index(
                    GitLabInstanceWorkItemsListNamespacesWorkItemsNotesActivityFilter.class,
                    GitLabInstanceWorkItemsListNamespacesWorkItemsNotesActivityFilter::value);

    private final String value;

    GitLabInstanceWorkItemsListNamespacesWorkItemsNotesActivityFilter(final String value) {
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
    public static GitLabInstanceWorkItemsListNamespacesWorkItemsNotesActivityFilter of(final String value) {
        return VALUE_INDEX.require(value, "instance work items list namespaces work items notes activity filter");
    }
}
