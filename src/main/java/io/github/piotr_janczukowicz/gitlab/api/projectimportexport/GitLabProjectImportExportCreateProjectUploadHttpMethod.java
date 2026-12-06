package io.github.piotr_janczukowicz.gitlab.api.projectimportexport;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectImportExportCreateProjectUploadHttpMethod {
    PUT("PUT"),
    POST("POST");

    private static final EnumUtils.ValueIndex<GitLabProjectImportExportCreateProjectUploadHttpMethod> VALUE_INDEX =
            EnumUtils.index(
                    GitLabProjectImportExportCreateProjectUploadHttpMethod.class,
                    GitLabProjectImportExportCreateProjectUploadHttpMethod::value);

    private final String value;

    GitLabProjectImportExportCreateProjectUploadHttpMethod(final String value) {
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
    public static GitLabProjectImportExportCreateProjectUploadHttpMethod of(final String value) {
        return VALUE_INDEX.require(value, "project import export create project upload http method");
    }
}
