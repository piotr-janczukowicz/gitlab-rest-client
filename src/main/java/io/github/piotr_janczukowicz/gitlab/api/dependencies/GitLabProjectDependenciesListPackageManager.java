package io.github.piotr_janczukowicz.gitlab.api.dependencies;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectDependenciesListPackageManager {
    BUNDLER("bundler"),
    YARN("yarn"),
    NPM("npm"),
    PNPM("pnpm"),
    BUN("bun"),
    MAVEN("maven"),
    COMPOSER("composer"),
    PIP("pip"),
    CONAN("conan"),
    GO("go"),
    NUGET("nuget"),
    SBT("sbt"),
    GRADLE("gradle"),
    PIPENV("pipenv"),
    POETRY("poetry"),
    SETUPTOOLS("setuptools"),
    APK("apk"),
    CONDA("conda"),
    PUB("pub"),
    CARGO("cargo");

    private static final EnumUtils.ValueIndex<GitLabProjectDependenciesListPackageManager> VALUE_INDEX =
            EnumUtils.index(
                    GitLabProjectDependenciesListPackageManager.class,
                    GitLabProjectDependenciesListPackageManager::value);

    private final String value;

    GitLabProjectDependenciesListPackageManager(final String value) {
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
    public static GitLabProjectDependenciesListPackageManager of(final String value) {
        return VALUE_INDEX.require(value, "project dependencies list package manager");
    }
}
