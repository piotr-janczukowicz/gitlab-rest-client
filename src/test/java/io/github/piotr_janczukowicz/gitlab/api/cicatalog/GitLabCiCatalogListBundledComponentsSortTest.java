package io.github.piotr_janczukowicz.gitlab.api.cicatalog;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabCiCatalogListBundledComponentsSortTest
        extends AbstractClosedStringEnumTest<GitLabCiCatalogListBundledComponentsSort> {

    GitLabCiCatalogListBundledComponentsSortTest() {
        super(
                GitLabCiCatalogListBundledComponentsSort.class,
                GitLabCiCatalogListBundledComponentsSort::of,
                GitLabCiCatalogListBundledComponentsSort::value,
                "unknown-value");
    }
}
