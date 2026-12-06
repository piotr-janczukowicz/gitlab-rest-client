package io.github.piotr_janczukowicz.gitlab.api.offlinetransfers;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabOfflineTransfersCreateImportsEntitySourceTypeTest
        extends AbstractClosedStringEnumTest<GitLabOfflineTransfersCreateImportsEntitySourceType> {

    GitLabOfflineTransfersCreateImportsEntitySourceTypeTest() {
        super(
                GitLabOfflineTransfersCreateImportsEntitySourceType.class,
                GitLabOfflineTransfersCreateImportsEntitySourceType::of,
                GitLabOfflineTransfersCreateImportsEntitySourceType::value,
                "unknown-value");
    }
}
