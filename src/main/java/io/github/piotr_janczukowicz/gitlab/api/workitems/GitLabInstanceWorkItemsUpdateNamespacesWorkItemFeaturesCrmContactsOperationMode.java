package io.github.piotr_janczukowicz.gitlab.api.workitems;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCrmContactsOperationMode {
    REPLACE("REPLACE"),
    APPEND("APPEND"),
    REMOVE("REMOVE");

    private static final EnumUtils.ValueIndex<
                    GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCrmContactsOperationMode>
            VALUE_INDEX = EnumUtils.index(
                    GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCrmContactsOperationMode.class,
                    GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCrmContactsOperationMode::value);

    private final String value;

    GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCrmContactsOperationMode(final String value) {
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
    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCrmContactsOperationMode of(
            final String value) {
        return VALUE_INDEX.require(
                value, "instance work items update namespaces work item features crm contacts operation mode");
    }
}
