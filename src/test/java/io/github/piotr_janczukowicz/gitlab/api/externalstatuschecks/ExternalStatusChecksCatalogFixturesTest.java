package io.github.piotr_janczukowicz.gitlab.api.externalstatuschecks;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ExternalStatusChecksCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenExternalStatusCheckIsCopied() {
        final GitLabExternalStatusCheck fixture = ExternalStatusChecksCatalogFixtures.externalStatusCheck();

        assertThat(GitLabExternalStatusCheckBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMergeRequestsStatusCheckIsCopied() {
        final GitLabMergeRequestsStatusCheck fixture = ExternalStatusChecksCatalogFixtures.mergeRequestsStatusCheck();

        assertThat(GitLabMergeRequestsStatusCheckBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectExternalStatusChecksCreatePayloadIsCopied() {
        final GitLabProjectExternalStatusChecksCreatePayload fixture =
                ExternalStatusChecksCatalogFixtures.projectExternalStatusChecksCreatePayload();

        assertThat(GitLabProjectExternalStatusChecksCreatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectExternalStatusChecksUpdatePayloadIsCopied() {
        final GitLabProjectExternalStatusChecksUpdatePayload fixture =
                ExternalStatusChecksCatalogFixtures.projectExternalStatusChecksUpdatePayload();

        assertThat(GitLabProjectExternalStatusChecksUpdatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
