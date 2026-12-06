package io.github.piotr_janczukowicz.gitlab.api.offlinetransfers;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabOfflineTransfersListSortTest extends AbstractClosedStringEnumTest<GitLabOfflineTransfersListSort> {

    GitLabOfflineTransfersListSortTest() {
        super(
                GitLabOfflineTransfersListSort.class,
                GitLabOfflineTransfersListSort::of,
                GitLabOfflineTransfersListSort::value,
                "unknown-value");
    }
}
