package io.github.piotr_janczukowicz.gitlab.api.cicatalog;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabCiCatalogListBundledComponentsOrderBy {
    ID("id");

    private static final EnumUtils.ValueIndex<GitLabCiCatalogListBundledComponentsOrderBy> VALUE_INDEX =
            EnumUtils.index(
                    GitLabCiCatalogListBundledComponentsOrderBy.class,
                    GitLabCiCatalogListBundledComponentsOrderBy::value);

    private final String value;

    GitLabCiCatalogListBundledComponentsOrderBy(final String value) {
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
    public static GitLabCiCatalogListBundledComponentsOrderBy of(final String value) {
        return VALUE_INDEX.require(value, "ci catalog list bundled components order by");
    }
}
