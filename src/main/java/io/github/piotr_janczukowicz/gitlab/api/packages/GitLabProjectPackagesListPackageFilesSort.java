package io.github.piotr_janczukowicz.gitlab.api.packages;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectPackagesListPackageFilesSort {
    ASC("asc"),
    DESC("desc");

    private static final EnumUtils.ValueIndex<GitLabProjectPackagesListPackageFilesSort> VALUE_INDEX = EnumUtils.index(
            GitLabProjectPackagesListPackageFilesSort.class, GitLabProjectPackagesListPackageFilesSort::value);

    private final String value;

    GitLabProjectPackagesListPackageFilesSort(final String value) {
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
    public static GitLabProjectPackagesListPackageFilesSort of(final String value) {
        return VALUE_INDEX.require(value, "project packages list package files sort");
    }
}
