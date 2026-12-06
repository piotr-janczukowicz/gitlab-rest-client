package io.github.piotr_janczukowicz.gitlab.api.protectedpackages;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectProtectedPackagesUpdatePackageType {
    CARGO("cargo"),
    CONAN("conan"),
    GENERIC("generic"),
    HELM("helm"),
    MAVEN("maven"),
    NPM("npm"),
    NUGET("nuget"),
    PYPI("pypi"),
    RUBYGEMS("rubygems"),
    TERRAFORM_MODULE("terraform_module");

    private static final EnumUtils.ValueIndex<GitLabProjectProtectedPackagesUpdatePackageType> VALUE_INDEX =
            EnumUtils.index(
                    GitLabProjectProtectedPackagesUpdatePackageType.class,
                    GitLabProjectProtectedPackagesUpdatePackageType::value);

    private final String value;

    GitLabProjectProtectedPackagesUpdatePackageType(final String value) {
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
    public static GitLabProjectProtectedPackagesUpdatePackageType of(final String value) {
        return VALUE_INDEX.require(value, "project protected packages update package type");
    }
}
