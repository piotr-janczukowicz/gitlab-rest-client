package io.github.piotr_janczukowicz.gitlab.api.jobs;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;
import java.util.Map;

@Generated
public final class GitLabProjectJobsPlayPayloadBuilder {

    private List<GitLabProjectJobsPlayJobVariablesAttribute> jobVariablesAttributes;
    private Map<String, Object> jobInputs;

    private GitLabProjectJobsPlayPayloadBuilder() {}

    public static GitLabProjectJobsPlayPayloadBuilder builder() {
        return new GitLabProjectJobsPlayPayloadBuilder();
    }

    public static GitLabProjectJobsPlayPayloadBuilder builder(final GitLabProjectJobsPlayPayload from) {
        return new GitLabProjectJobsPlayPayloadBuilder()
                .jobVariablesAttributes(from.jobVariablesAttributes())
                .jobInputs(from.jobInputs());
    }

    public GitLabProjectJobsPlayPayloadBuilder jobVariablesAttributes(final List<GitLabProjectJobsPlayJobVariablesAttribute> jobVariablesAttributes) {
        this.jobVariablesAttributes = jobVariablesAttributes;
        return this;
    }

    public GitLabProjectJobsPlayPayloadBuilder jobInputs(final Map<String, Object> jobInputs) {
        this.jobInputs = jobInputs;
        return this;
    }

    public GitLabProjectJobsPlayPayload build() {
        return new GitLabProjectJobsPlayPayload(jobVariablesAttributes, jobInputs);
    }
}
