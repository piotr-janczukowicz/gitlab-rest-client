package io.github.piotr_janczukowicz.gitlab.api.codesuggestions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCodeSuggestionsEnabledPayloadBuilder {

    private String projectPath;

    private GitLabCodeSuggestionsEnabledPayloadBuilder() {}

    public static GitLabCodeSuggestionsEnabledPayloadBuilder builder() {
        return new GitLabCodeSuggestionsEnabledPayloadBuilder();
    }

    public static GitLabCodeSuggestionsEnabledPayloadBuilder builder(final GitLabCodeSuggestionsEnabledPayload from) {
        return new GitLabCodeSuggestionsEnabledPayloadBuilder()
                .projectPath(from.projectPath());
    }

    public GitLabCodeSuggestionsEnabledPayloadBuilder projectPath(final String projectPath) {
        this.projectPath = projectPath;
        return this;
    }

    public GitLabCodeSuggestionsEnabledPayload build() {
        return new GitLabCodeSuggestionsEnabledPayload(projectPath);
    }
}
