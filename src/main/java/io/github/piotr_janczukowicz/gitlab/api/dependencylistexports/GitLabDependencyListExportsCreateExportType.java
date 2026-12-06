package io.github.piotr_janczukowicz.gitlab.api.dependencylistexports;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabDependencyListExportsCreateExportType {
    SBOM("sbom");

    private static final EnumUtils.ValueIndex<GitLabDependencyListExportsCreateExportType> VALUE_INDEX =
            EnumUtils.index(
                    GitLabDependencyListExportsCreateExportType.class,
                    GitLabDependencyListExportsCreateExportType::value);

    private final String value;

    GitLabDependencyListExportsCreateExportType(final String value) {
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
    public static GitLabDependencyListExportsCreateExportType of(final String value) {
        return VALUE_INDEX.require(value, "dependency list exports create export type");
    }
}
