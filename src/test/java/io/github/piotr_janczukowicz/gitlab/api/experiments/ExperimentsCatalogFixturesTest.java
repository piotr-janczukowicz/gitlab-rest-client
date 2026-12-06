package io.github.piotr_janczukowicz.gitlab.api.experiments;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ExperimentsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenExperimentIsCopied() {
        final GitLabExperiment fixture = ExperimentsCatalogFixtures.experiment();

        assertThat(GitLabExperimentBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenExperimentAssignmentIsCopied() {
        final GitLabExperimentAssignment fixture = ExperimentsCatalogFixtures.experimentAssignment();

        assertThat(GitLabExperimentAssignmentBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenExperimentCurrentStatusIsCopied() {
        final GitLabExperimentCurrentStatus fixture = ExperimentsCatalogFixtures.experimentCurrentStatus();

        assertThat(GitLabExperimentCurrentStatusBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenExperimentsCreateAssignmentPayloadIsCopied() {
        final GitLabExperimentsCreateAssignmentPayload fixture =
                ExperimentsCatalogFixtures.experimentsCreateAssignmentPayload();

        assertThat(GitLabExperimentsCreateAssignmentPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenExperimentsDeleteAssignmentFilterIsCopied() {
        final GitLabExperimentsDeleteAssignmentFilter fixture =
                ExperimentsCatalogFixtures.experimentsDeleteAssignmentFilter();

        assertThat(GitLabExperimentsDeleteAssignmentFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenExperimentsGetAssignmentsFilterIsCopied() {
        final GitLabExperimentsGetAssignmentsFilter fixture =
                ExperimentsCatalogFixtures.experimentsGetAssignmentsFilter();

        assertThat(GitLabExperimentsGetAssignmentsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
