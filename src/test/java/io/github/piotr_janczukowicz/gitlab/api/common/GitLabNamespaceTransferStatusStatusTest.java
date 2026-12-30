package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabNamespaceTransferStatusStatusTest extends AbstractOpenStringEnumTest<GitLabNamespaceTransferStatusStatus> {

    GitLabNamespaceTransferStatusStatusTest() {
        super(
                GitLabNamespaceTransferStatusStatus.class,
                GitLabNamespaceTransferStatusStatus::of,
                GitLabNamespaceTransferStatusStatus::value,
                "unknown-value",
                GitLabNamespaceTransferStatusStatus.UNRECOGNIZED);
    }
}
