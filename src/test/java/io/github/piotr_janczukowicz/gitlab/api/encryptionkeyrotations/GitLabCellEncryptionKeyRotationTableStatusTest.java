package io.github.piotr_janczukowicz.gitlab.api.encryptionkeyrotations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabCellEncryptionKeyRotationTableStatusTest
        extends AbstractOpenStringEnumTest<GitLabCellEncryptionKeyRotationTableStatus> {

    GitLabCellEncryptionKeyRotationTableStatusTest() {
        super(
                GitLabCellEncryptionKeyRotationTableStatus.class,
                GitLabCellEncryptionKeyRotationTableStatus::of,
                GitLabCellEncryptionKeyRotationTableStatus::value,
                "unknown-value",
                GitLabCellEncryptionKeyRotationTableStatus.UNRECOGNIZED);
    }
}
