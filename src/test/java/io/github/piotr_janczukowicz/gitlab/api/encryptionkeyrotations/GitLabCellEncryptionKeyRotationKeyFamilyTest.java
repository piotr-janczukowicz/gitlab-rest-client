package io.github.piotr_janczukowicz.gitlab.api.encryptionkeyrotations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabCellEncryptionKeyRotationKeyFamilyTest
        extends AbstractOpenStringEnumTest<GitLabCellEncryptionKeyRotationKeyFamily> {

    GitLabCellEncryptionKeyRotationKeyFamilyTest() {
        super(
                GitLabCellEncryptionKeyRotationKeyFamily.class,
                GitLabCellEncryptionKeyRotationKeyFamily::of,
                GitLabCellEncryptionKeyRotationKeyFamily::value,
                "unknown-value",
                GitLabCellEncryptionKeyRotationKeyFamily.UNRECOGNIZED);
    }
}
