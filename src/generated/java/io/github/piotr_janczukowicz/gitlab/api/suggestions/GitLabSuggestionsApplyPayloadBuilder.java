package io.github.piotr_janczukowicz.gitlab.api.suggestions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSuggestionsApplyPayloadBuilder {

    private String commitMessage;

    private GitLabSuggestionsApplyPayloadBuilder() {}

    public static GitLabSuggestionsApplyPayloadBuilder builder() {
        return new GitLabSuggestionsApplyPayloadBuilder();
    }

    public static GitLabSuggestionsApplyPayloadBuilder builder(final GitLabSuggestionsApplyPayload from) {
        return new GitLabSuggestionsApplyPayloadBuilder()
                .commitMessage(from.commitMessage());
    }

    public GitLabSuggestionsApplyPayloadBuilder commitMessage(final String commitMessage) {
        this.commitMessage = commitMessage;
        return this;
    }

    public GitLabSuggestionsApplyPayload build() {
        return new GitLabSuggestionsApplyPayload(commitMessage);
    }
}
