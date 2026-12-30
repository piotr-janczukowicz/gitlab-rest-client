package io.github.piotr_janczukowicz.gitlab.api.encryptionkeyrotations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabCellEncryptionKeyRotationStatusTest
        extends AbstractOpenStringEnumTest<GitLabCellEncryptionKeyRotationStatus> {

    GitLabCellEncryptionKeyRotationStatusTest() {
        super(
                GitLabCellEncryptionKeyRotationStatus.class,
                GitLabCellEncryptionKeyRotationStatus::of,
                GitLabCellEncryptionKeyRotationStatus::value,
                "unknown-value",
                GitLabCellEncryptionKeyRotationStatus.UNRECOGNIZED);
    }
}
