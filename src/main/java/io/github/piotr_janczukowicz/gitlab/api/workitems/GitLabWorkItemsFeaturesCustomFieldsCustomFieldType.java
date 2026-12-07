package io.github.piotr_janczukowicz.gitlab.api.workitems;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabWorkItemsFeaturesCustomFieldsCustomFieldType {
    SINGLE_SELECT("single_select"),
    MULTI_SELECT("multi_select"),
    NUMBER("number"),
    TEXT("text"),
    DATE("date"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabWorkItemsFeaturesCustomFieldsCustomFieldType> VALUE_INDEX =
            EnumUtils.index(
                    GitLabWorkItemsFeaturesCustomFieldsCustomFieldType.class,
                    GitLabWorkItemsFeaturesCustomFieldsCustomFieldType::value);

    private final String value;

    GitLabWorkItemsFeaturesCustomFieldsCustomFieldType(final String value) {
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
     * @return the matching constant, or {@link #UNRECOGNIZED} if no constant has {@code value}
     * @throws NullPointerException if {@code value} is {@code null}
     */
    @JsonCreator
    public static GitLabWorkItemsFeaturesCustomFieldsCustomFieldType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
