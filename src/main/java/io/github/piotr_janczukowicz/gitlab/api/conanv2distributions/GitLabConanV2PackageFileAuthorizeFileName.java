package io.github.piotr_janczukowicz.gitlab.api.conanv2distributions;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabConanV2PackageFileAuthorizeFileName {
    CONANFILE_PY("conanfile.py"),
    CONANMANIFEST_TXT("conanmanifest.txt"),
    CONAN_SOURCES_TGZ("conan_sources.tgz"),
    CONAN_EXPORT_TGZ("conan_export.tgz"),
    CONANINFO_TXT("conaninfo.txt"),
    CONAN_PACKAGE_TGZ("conan_package.tgz");

    private static final EnumUtils.ValueIndex<GitLabConanV2PackageFileAuthorizeFileName> VALUE_INDEX = EnumUtils.index(
            GitLabConanV2PackageFileAuthorizeFileName.class, GitLabConanV2PackageFileAuthorizeFileName::value);

    private final String value;

    GitLabConanV2PackageFileAuthorizeFileName(final String value) {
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
    public static GitLabConanV2PackageFileAuthorizeFileName of(final String value) {
        return VALUE_INDEX.require(value, "conan v2 package file authorize file name");
    }
}
