package io.github.piotr_janczukowicz.gitlab.api.gitlabduochatcompletions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class GitLabDuoChatCompletionsCreateAdditionalContextBuilder {

    private GitLabDuoChatCompletionsCreateAdditionalContextCategory category;
    private String id;
    private String content;
    private Map<String, Object> metadata;

    private GitLabDuoChatCompletionsCreateAdditionalContextBuilder() {}

    public static GitLabDuoChatCompletionsCreateAdditionalContextBuilder builder() {
        return new GitLabDuoChatCompletionsCreateAdditionalContextBuilder();
    }

    public static GitLabDuoChatCompletionsCreateAdditionalContextBuilder builder(final GitLabDuoChatCompletionsCreateAdditionalContext from) {
        return new GitLabDuoChatCompletionsCreateAdditionalContextBuilder()
                .category(from.category())
                .id(from.id())
                .content(from.content())
                .metadata(from.metadata());
    }

    public GitLabDuoChatCompletionsCreateAdditionalContextBuilder category(final GitLabDuoChatCompletionsCreateAdditionalContextCategory category) {
        this.category = category;
        return this;
    }

    public GitLabDuoChatCompletionsCreateAdditionalContextBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabDuoChatCompletionsCreateAdditionalContextBuilder content(final String content) {
        this.content = content;
        return this;
    }

    public GitLabDuoChatCompletionsCreateAdditionalContextBuilder metadata(final Map<String, Object> metadata) {
        this.metadata = metadata;
        return this;
    }

    public GitLabDuoChatCompletionsCreateAdditionalContext build() {
        return new GitLabDuoChatCompletionsCreateAdditionalContext(category, id, content, metadata);
    }
}
