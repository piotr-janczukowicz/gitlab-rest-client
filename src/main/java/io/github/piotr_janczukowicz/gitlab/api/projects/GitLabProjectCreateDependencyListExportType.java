package io.github.piotr_janczukowicz.gitlab.api.projects;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectCreateDependencyListExportType {
    DEPENDENCY_LIST("dependency_list"),
    CSV("csv"),
    CYCLONEDX_1_6_JSON("cyclonedx_1_6_json");

    private static final EnumUtils.ValueIndex<GitLabProjectCreateDependencyListExportType> VALUE_INDEX =
            EnumUtils.index(
                    GitLabProjectCreateDependencyListExportType.class,
                    GitLabProjectCreateDependencyListExportType::value);

    private final String value;

    GitLabProjectCreateDependencyListExportType(final String value) {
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
    public static GitLabProjectCreateDependencyListExportType of(final String value) {
        return VALUE_INDEX.require(value, "project create dependency list export type");
    }
}
