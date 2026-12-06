package io.github.piotr_janczukowicz.gitlab.api.jobsartifacts;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class JobsArtifactsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenCiJobArtifactEntryIsCopied() {
        final GitLabCiJobArtifactEntry fixture = JobsArtifactsCatalogFixtures.ciJobArtifactEntry();

        assertThat(GitLabCiJobArtifactEntryBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectJobsArtifactsCallFilterIsCopied() {
        final GitLabProjectJobsArtifactsCallFilter fixture =
                JobsArtifactsCatalogFixtures.projectJobsArtifactsCallFilter();

        assertThat(GitLabProjectJobsArtifactsCallFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectJobsArtifactsGetFilterIsCopied() {
        final GitLabProjectJobsArtifactsGetFilter fixture =
                JobsArtifactsCatalogFixtures.projectJobsArtifactsGetFilter();

        assertThat(GitLabProjectJobsArtifactsGetFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectJobsArtifactsListTreeFilterIsCopied() {
        final GitLabProjectJobsArtifactsListTreeFilter fixture =
                JobsArtifactsCatalogFixtures.projectJobsArtifactsListTreeFilter();

        assertThat(GitLabProjectJobsArtifactsListTreeFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
