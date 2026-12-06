package io.github.piotr_janczukowicz.gitlab.api.codesuggestions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCodeSuggestionsDirectAccessPayloadBuilder {

    private String projectPath;

    private GitLabCodeSuggestionsDirectAccessPayloadBuilder() {}

    public static GitLabCodeSuggestionsDirectAccessPayloadBuilder builder() {
        return new GitLabCodeSuggestionsDirectAccessPayloadBuilder();
    }

    public static GitLabCodeSuggestionsDirectAccessPayloadBuilder builder(final GitLabCodeSuggestionsDirectAccessPayload from) {
        return new GitLabCodeSuggestionsDirectAccessPayloadBuilder()
                .projectPath(from.projectPath());
    }

    public GitLabCodeSuggestionsDirectAccessPayloadBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabCodeSuggestionsDirectAccessPayload build() {
        return new GitLabCodeSuggestionsDirectAccessPayload(projectPath);
    }
}
