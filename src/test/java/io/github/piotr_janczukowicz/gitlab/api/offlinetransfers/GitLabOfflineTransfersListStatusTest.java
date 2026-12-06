package io.github.piotr_janczukowicz.gitlab.api.offlinetransfers;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabOfflineTransfersListStatusTest extends AbstractClosedStringEnumTest<GitLabOfflineTransfersListStatus> {

    GitLabOfflineTransfersListStatusTest() {
        super(
                GitLabOfflineTransfersListStatus.class,
                GitLabOfflineTransfersListStatus::of,
                GitLabOfflineTransfersListStatus::value,
                "unknown-value");
    }
}
