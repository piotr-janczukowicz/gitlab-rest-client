package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectSuggestedReviewerCreatePayloadBuilder {

    private List<GitLabProjectSuggestedReviewerCreateSuggestion> suggestions;

    private GitLabProjectSuggestedReviewerCreatePayloadBuilder() {}

    public static GitLabProjectSuggestedReviewerCreatePayloadBuilder builder() {
        return new GitLabProjectSuggestedReviewerCreatePayloadBuilder();
    }

    public static GitLabProjectSuggestedReviewerCreatePayloadBuilder builder(final GitLabProjectSuggestedReviewerCreatePayload from) {
        return new GitLabProjectSuggestedReviewerCreatePayloadBuilder()
                .suggestions(from.suggestions());
    }

    public GitLabProjectSuggestedReviewerCreatePayloadBuilder suggestions(final List<GitLabProjectSuggestedReviewerCreateSuggestion> suggestions) {
        this.suggestions = suggestions;
        return this;
    }

    public GitLabProjectSuggestedReviewerCreatePayload build() {
        return new GitLabProjectSuggestedReviewerCreatePayload(suggestions);
    }
}
