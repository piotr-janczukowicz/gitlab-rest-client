package io.github.piotr_janczukowicz.gitlab.api.conanv1distributions;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectConanV1DistributionsAuthorizeProjectV1FilesPackageFileName {
    CONANFILE_PY("conanfile.py"),
    CONANMANIFEST_TXT("conanmanifest.txt"),
    CONAN_SOURCES_TGZ("conan_sources.tgz"),
    CONAN_EXPORT_TGZ("conan_export.tgz"),
    CONANINFO_TXT("conaninfo.txt"),
    CONAN_PACKAGE_TGZ("conan_package.tgz");

    private static final EnumUtils.ValueIndex<GitLabProjectConanV1DistributionsAuthorizeProjectV1FilesPackageFileName>
            VALUE_INDEX = EnumUtils.index(
                    GitLabProjectConanV1DistributionsAuthorizeProjectV1FilesPackageFileName.class,
                    GitLabProjectConanV1DistributionsAuthorizeProjectV1FilesPackageFileName::value);

    private final String value;

    GitLabProjectConanV1DistributionsAuthorizeProjectV1FilesPackageFileName(final String value) {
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
    public static GitLabProjectConanV1DistributionsAuthorizeProjectV1FilesPackageFileName of(final String value) {
        return VALUE_INDEX.require(
                value, "project conan v1 distributions authorize project v1 files package file name");
    }
}
