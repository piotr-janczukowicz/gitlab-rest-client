package io.github.piotr_janczukowicz.gitlab.api.packages;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectPackagesListPackageFilesOrderBy {
    ID("id"),
    CREATED_AT("created_at"),
    FILE_NAME("file_name");

    private static final EnumUtils.ValueIndex<GitLabProjectPackagesListPackageFilesOrderBy> VALUE_INDEX =
            EnumUtils.index(
                    GitLabProjectPackagesListPackageFilesOrderBy.class,
                    GitLabProjectPackagesListPackageFilesOrderBy::value);

    private final String value;

    GitLabProjectPackagesListPackageFilesOrderBy(final String value) {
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
    public static GitLabProjectPackagesListPackageFilesOrderBy of(final String value) {
        return VALUE_INDEX.require(value, "project packages list package files order by");
    }
}
