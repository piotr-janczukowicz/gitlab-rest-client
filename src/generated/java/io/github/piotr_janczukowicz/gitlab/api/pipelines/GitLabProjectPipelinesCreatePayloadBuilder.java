package io.github.piotr_janczukowicz.gitlab.api.pipelines;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;
import java.util.Map;

@Generated
public final class GitLabProjectPipelinesCreatePayloadBuilder {

    private String ref;
    private List<GitLabProjectPipelinesCreateVariable> variables;
    private Map<String, Object> inputs;

    private GitLabProjectPipelinesCreatePayloadBuilder() {}

    public static GitLabProjectPipelinesCreatePayloadBuilder builder() {
        return new GitLabProjectPipelinesCreatePayloadBuilder();
    }

    public static GitLabProjectPipelinesCreatePayloadBuilder builder(final GitLabProjectPipelinesCreatePayload from) {
        return new GitLabProjectPipelinesCreatePayloadBuilder()
                .ref(from.ref())
                .variables(from.variables())
                .inputs(from.inputs());
    }

    public GitLabProjectPipelinesCreatePayloadBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitLabProjectPipelinesCreatePayloadBuilder variables(final List<GitLabProjectPipelinesCreateVariable> variables) {
        this.variables = variables;
        return this;
    }

    public GitLabProjectPipelinesCreatePayloadBuilder inputs(final Map<String, Object> inputs) {
        this.inputs = inputs;
        return this;
    }

    public GitLabProjectPipelinesCreatePayload build() {
        return new GitLabProjectPipelinesCreatePayload(ref, variables, inputs);
    }
}
