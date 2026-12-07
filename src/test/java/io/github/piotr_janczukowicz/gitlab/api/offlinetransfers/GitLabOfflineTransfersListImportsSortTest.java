package io.github.piotr_janczukowicz.gitlab.api.offlinetransfers;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabOfflineTransfersListImportsSortTest
        extends AbstractClosedStringEnumTest<GitLabOfflineTransfersListImportsSort> {

    GitLabOfflineTransfersListImportsSortTest() {
        super(
                GitLabOfflineTransfersListImportsSort.class,
                GitLabOfflineTransfersListImportsSort::of,
                GitLabOfflineTransfersListImportsSort::value,
                "unknown-value");
    }
}
