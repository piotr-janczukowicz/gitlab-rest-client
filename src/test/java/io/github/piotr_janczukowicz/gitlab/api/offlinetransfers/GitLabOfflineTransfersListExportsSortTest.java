package io.github.piotr_janczukowicz.gitlab.api.offlinetransfers;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabOfflineTransfersListExportsSortTest
        extends AbstractClosedStringEnumTest<GitLabOfflineTransfersListExportsSort> {

    GitLabOfflineTransfersListExportsSortTest() {
        super(
                GitLabOfflineTransfersListExportsSort.class,
                GitLabOfflineTransfersListExportsSort::of,
                GitLabOfflineTransfersListExportsSort::value,
                "unknown-value");
    }
}
