package io.github.piotr_janczukowicz.gitlab.api.experiments;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import java.util.List;
import java.util.Map;

public final class ExperimentsCatalogFixtures {

    private ExperimentsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabExperiment experiment() {
        return GitLabExperimentBuilder.builder()
                .key("code_quality_walkthrough")
                .context(List.of("user"))
                .definition(CommonCatalogFixtures.featureDefinition())
                .currentStatus(experimentCurrentStatus())
                .build();
    }

    public static GitLabExperimentAssignment experimentAssignment() {
        return GitLabExperimentAssignmentBuilder.builder()
                .experiment("lightweight_trial_registration_redesign")
                .variant("candidate")
                .contextKey("abc123def456")
                .cached(true)
                .build();
    }

    public static GitLabExperimentCurrentStatus experimentCurrentStatus() {
        return GitLabExperimentCurrentStatusBuilder.builder()
                .state("on")
                .gates(List.of(CommonCatalogFixtures.featureGate()))
                .build();
    }

    public static GitLabExperimentsCreateAssignmentPayload experimentsCreateAssignmentPayload() {
        return GitLabExperimentsCreateAssignmentPayloadBuilder.builder()
                .variant("variant")
                .context(Map.of("key", "value"))
                .build();
    }

    public static GitLabExperimentsDeleteAssignmentFilter experimentsDeleteAssignmentFilter() {
        return GitLabExperimentsDeleteAssignmentFilterBuilder.builder()
                .context(Map.of("key", "value"))
                .build();
    }

    public static GitLabExperimentsGetAssignmentsFilter experimentsGetAssignmentsFilter() {
        return GitLabExperimentsGetAssignmentsFilterBuilder.builder()
                .context(Map.of("key", "value"))
                .build();
    }
}
