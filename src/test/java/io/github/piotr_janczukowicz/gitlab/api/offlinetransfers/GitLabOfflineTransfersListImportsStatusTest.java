package io.github.piotr_janczukowicz.gitlab.api.offlinetransfers;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabOfflineTransfersListImportsStatusTest
        extends AbstractClosedStringEnumTest<GitLabOfflineTransfersListImportsStatus> {

    GitLabOfflineTransfersListImportsStatusTest() {
        super(
                GitLabOfflineTransfersListImportsStatus.class,
                GitLabOfflineTransfersListImportsStatus::of,
                GitLabOfflineTransfersListImportsStatus::value,
                "unknown-value");
    }
}
