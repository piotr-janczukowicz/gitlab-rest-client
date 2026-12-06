package io.github.piotr_janczukowicz.gitlab.api.suggestions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabSuggestionsBatchApplyPayloadBuilder {

    private List<Long> ids;
    private String commitMessage;

    private GitLabSuggestionsBatchApplyPayloadBuilder() {}

    public static GitLabSuggestionsBatchApplyPayloadBuilder builder() {
        return new GitLabSuggestionsBatchApplyPayloadBuilder();
    }

    public static GitLabSuggestionsBatchApplyPayloadBuilder builder(final GitLabSuggestionsBatchApplyPayload from) {
        return new GitLabSuggestionsBatchApplyPayloadBuilder()
                .ids(from.ids())
                .commitMessage(from.commitMessage());
    }

    public GitLabSuggestionsBatchApplyPayloadBuilder ids(final List<Long> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabSuggestionsBatchApplyPayloadBuilder commitMessage(final String commitMessage) {
        this.commitMessage = commitMessage;
        return this;
    }

    public GitLabSuggestionsBatchApplyPayload build() {
        return new GitLabSuggestionsBatchApplyPayload(ids, commitMessage);
    }
}
