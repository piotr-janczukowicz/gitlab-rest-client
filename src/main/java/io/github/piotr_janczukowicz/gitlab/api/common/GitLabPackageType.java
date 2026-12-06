package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabPackageType {
    MAVEN("maven"),
    NPM("npm"),
    CONAN("conan"),
    NUGET("nuget"),
    PYPI("pypi"),
    COMPOSER("composer"),
    GENERIC("generic"),
    GOLANG("golang"),
    DEBIAN("debian"),
    RUBYGEMS("rubygems"),
    HELM("helm"),
    TERRAFORM_MODULE("terraform_module"),
    RPM("rpm"),
    ML_MODEL("ml_model"),
    CARGO("cargo"),
    SWIFT("swift"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitLabPackageType> VALUE_INDEX =
            EnumUtils.index(GitLabPackageType.class, GitLabPackageType::value);

    private final String value;

    GitLabPackageType(final String value) {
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
    public static GitLabPackageType of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
