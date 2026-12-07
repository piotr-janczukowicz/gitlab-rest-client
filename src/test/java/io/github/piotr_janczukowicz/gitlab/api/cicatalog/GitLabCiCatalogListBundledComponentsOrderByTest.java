package io.github.piotr_janczukowicz.gitlab.api.cicatalog;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabCiCatalogListBundledComponentsOrderByTest
        extends AbstractClosedStringEnumTest<GitLabCiCatalogListBundledComponentsOrderBy> {

    GitLabCiCatalogListBundledComponentsOrderByTest() {
        super(
                GitLabCiCatalogListBundledComponentsOrderBy.class,
                GitLabCiCatalogListBundledComponentsOrderBy::of,
                GitLabCiCatalogListBundledComponentsOrderBy::value,
                "unknown-value");
    }
}
