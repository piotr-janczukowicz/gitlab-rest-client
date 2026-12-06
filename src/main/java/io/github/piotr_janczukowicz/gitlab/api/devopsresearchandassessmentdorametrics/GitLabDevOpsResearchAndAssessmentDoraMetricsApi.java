package io.github.piotr_janczukowicz.gitlab.api.devopsresearchandassessmentdorametrics;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.util.LazyValue;

public final class GitLabDevOpsResearchAndAssessmentDoraMetricsApi {

    private final LazyValue<GitLabGroupDevOpsResearchAndAssessmentDoraMetricsApi> group;
    private final LazyValue<GitLabProjectDevOpsResearchAndAssessmentDoraMetricsApi> project;

    public GitLabDevOpsResearchAndAssessmentDoraMetricsApi(final GitLabCaller caller) {
        requireNonNull(caller, "caller");
        this.group = new LazyValue<>(() -> new GitLabGroupDevOpsResearchAndAssessmentDoraMetricsApi(caller));
        this.project = new LazyValue<>(() -> new GitLabProjectDevOpsResearchAndAssessmentDoraMetricsApi(caller));
    }

    public GitLabGroupDevOpsResearchAndAssessmentDoraMetricsApi group() {
        return group.get();
    }

    public GitLabProjectDevOpsResearchAndAssessmentDoraMetricsApi project() {
        return project.get();
    }
}
