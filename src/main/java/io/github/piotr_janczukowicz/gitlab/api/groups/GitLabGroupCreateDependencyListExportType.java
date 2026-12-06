package io.github.piotr_janczukowicz.gitlab.api.groups;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabGroupCreateDependencyListExportType {
    JSON_ARRAY("json_array"),
    CSV("csv");

    private static final EnumUtils.ValueIndex<GitLabGroupCreateDependencyListExportType> VALUE_INDEX = EnumUtils.index(
            GitLabGroupCreateDependencyListExportType.class, GitLabGroupCreateDependencyListExportType::value);

    private final String value;

    GitLabGroupCreateDependencyListExportType(final String value) {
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
    public static GitLabGroupCreateDependencyListExportType of(final String value) {
        return VALUE_INDEX.require(value, "group create dependency list export type");
    }
}
