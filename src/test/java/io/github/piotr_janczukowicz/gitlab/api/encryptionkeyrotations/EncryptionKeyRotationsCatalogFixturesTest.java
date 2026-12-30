package io.github.piotr_janczukowicz.gitlab.api.encryptionkeyrotations;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class EncryptionKeyRotationsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenCellEncryptionKeyRotationIsCopied() {
        final GitLabCellEncryptionKeyRotation fixture =
                EncryptionKeyRotationsCatalogFixtures.cellEncryptionKeyRotation();

        assertThat(GitLabCellEncryptionKeyRotationBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenCellEncryptionKeyRotationTableIsCopied() {
        final GitLabCellEncryptionKeyRotationTable fixture =
                EncryptionKeyRotationsCatalogFixtures.cellEncryptionKeyRotationTable();

        assertThat(GitLabCellEncryptionKeyRotationTableBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
