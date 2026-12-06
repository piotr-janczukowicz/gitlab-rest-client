package io.github.piotr_janczukowicz.gitlab.api.experiments;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class GitLabExperimentsCreateAssignmentPayloadBuilder {

    private String variant;
    private Map<String, Object> context;

    private GitLabExperimentsCreateAssignmentPayloadBuilder() {}

    public static GitLabExperimentsCreateAssignmentPayloadBuilder builder() {
        return new GitLabExperimentsCreateAssignmentPayloadBuilder();
    }

    public static GitLabExperimentsCreateAssignmentPayloadBuilder builder(final GitLabExperimentsCreateAssignmentPayload from) {
        return new GitLabExperimentsCreateAssignmentPayloadBuilder()
                .variant(from.variant())
                .context(from.context());
    }

    public GitLabExperimentsCreateAssignmentPayloadBuilder variant(final String variant) {
        this.variant = variant;
        return this;
    }

    public GitLabExperimentsCreateAssignmentPayloadBuilder context(final Map<String, Object> context) {
        this.context = context;
        return this;
    }

    public GitLabExperimentsCreateAssignmentPayload build() {
        return new GitLabExperimentsCreateAssignmentPayload(variant, context);
    }
}
