package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabUserBasic;
import java.time.Instant;
import java.util.Map;

@Generated
public final class GitLabAiSuggestedReviewerBuilder {

    private GitLabUserBasic user;
    private String reason;
    private Map<String, Object> approvalRule;
    private Instant createdAt;

    private GitLabAiSuggestedReviewerBuilder() {}

    public static GitLabAiSuggestedReviewerBuilder builder() {
        return new GitLabAiSuggestedReviewerBuilder();
    }

    public static GitLabAiSuggestedReviewerBuilder builder(final GitLabAiSuggestedReviewer from) {
        return new GitLabAiSuggestedReviewerBuilder()
                .user(from.user())
                .reason(from.reason())
                .approvalRule(from.approvalRule())
                .createdAt(from.createdAt());
    }

    public GitLabAiSuggestedReviewerBuilder user(final GitLabUserBasic user) {
        this.user = user;
        return this;
    }

    public GitLabAiSuggestedReviewerBuilder reason(final String reason) {
        this.reason = reason;
        return this;
    }

    public GitLabAiSuggestedReviewerBuilder approvalRule(final Map<String, Object> approvalRule) {
        this.approvalRule = approvalRule;
        return this;
    }

    public GitLabAiSuggestedReviewerBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabAiSuggestedReviewer build() {
        return new GitLabAiSuggestedReviewer(user, reason, approvalRule, createdAt);
    }
}
