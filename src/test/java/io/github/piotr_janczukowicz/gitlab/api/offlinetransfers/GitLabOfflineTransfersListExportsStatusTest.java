package io.github.piotr_janczukowicz.gitlab.api.offlinetransfers;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabOfflineTransfersListExportsStatusTest
        extends AbstractClosedStringEnumTest<GitLabOfflineTransfersListExportsStatus> {

    GitLabOfflineTransfersListExportsStatusTest() {
        super(
                GitLabOfflineTransfersListExportsStatus.class,
                GitLabOfflineTransfersListExportsStatus::of,
                GitLabOfflineTransfersListExportsStatus::value,
                "unknown-value");
    }
}
