package io.github.piotr_janczukowicz.gitlab.api.workitems;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectWorkItemsCreateWorkItemTypeName {
    ISSUE("issue"),
    INCIDENT("incident"),
    TEST_CASE("test_case"),
    REQUIREMENT("requirement"),
    TASK("task"),
    OBJECTIVE("objective"),
    KEY_RESULT("key_result"),
    EPIC("epic"),
    TICKET("ticket");

    private static final EnumUtils.ValueIndex<GitLabProjectWorkItemsCreateWorkItemTypeName> VALUE_INDEX =
            EnumUtils.index(
                    GitLabProjectWorkItemsCreateWorkItemTypeName.class,
                    GitLabProjectWorkItemsCreateWorkItemTypeName::value);

    private final String value;

    GitLabProjectWorkItemsCreateWorkItemTypeName(final String value) {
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
    public static GitLabProjectWorkItemsCreateWorkItemTypeName of(final String value) {
        return VALUE_INDEX.require(value, "project work items create work item type name");
    }
}
