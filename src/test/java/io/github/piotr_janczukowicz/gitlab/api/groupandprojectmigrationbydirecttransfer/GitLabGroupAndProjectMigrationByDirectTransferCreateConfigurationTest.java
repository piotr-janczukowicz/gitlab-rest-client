package io.github.piotr_janczukowicz.gitlab.api.groupandprojectmigrationbydirecttransfer;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupAndProjectMigrationByDirectTransferCreateConfigurationTest {

    @Test
    void constructor_shouldRefuseNull_whenUrlIsNull() {
        final GitLabGroupAndProjectMigrationByDirectTransferCreateConfigurationBuilder builder =
                GitLabGroupAndProjectMigrationByDirectTransferCreateConfigurationBuilder.builder(
                                GroupAndProjectMigrationByDirectTransferCatalogFixtures
                                        .groupAndProjectMigrationByDirectTransferCreateConfiguration())
                        .url(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("url");
    }

    @Test
    void constructor_shouldRefuseNull_whenAccessTokenIsNull() {
        final GitLabGroupAndProjectMigrationByDirectTransferCreateConfigurationBuilder builder =
                GitLabGroupAndProjectMigrationByDirectTransferCreateConfigurationBuilder.builder(
                                GroupAndProjectMigrationByDirectTransferCatalogFixtures
                                        .groupAndProjectMigrationByDirectTransferCreateConfiguration())
                        .accessToken(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("accessToken");
    }

    @Test
    void toString_shouldMaskTheValue_whenAccessTokenIsACredential() {
        final GitLabGroupAndProjectMigrationByDirectTransferCreateConfiguration value =
                GitLabGroupAndProjectMigrationByDirectTransferCreateConfigurationBuilder.builder(
                                GroupAndProjectMigrationByDirectTransferCatalogFixtures
                                        .groupAndProjectMigrationByDirectTransferCreateConfiguration())
                        .accessToken("s3cr3t-pr0be")
                        .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("accessToken=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.accessToken()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
