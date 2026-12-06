package io.github.piotr_janczukowicz.gitlab.api.activecontext;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.Map;

@Generated
public final class GitLabAiActiveContextCollectionBuilder {

    private Long id;
    private String name;
    private Long connectionId;
    private Map<String, Object> options;
    private Instant createdAt;
    private Instant updatedAt;

    private GitLabAiActiveContextCollectionBuilder() {}

    public static GitLabAiActiveContextCollectionBuilder builder() {
        return new GitLabAiActiveContextCollectionBuilder();
    }

    public static GitLabAiActiveContextCollectionBuilder builder(final GitLabAiActiveContextCollection from) {
        return new GitLabAiActiveContextCollectionBuilder()
                .id(from.id())
                .name(from.name())
                .connectionId(from.connectionId())
                .options(from.options())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt());
    }

    public GitLabAiActiveContextCollectionBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabAiActiveContextCollectionBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabAiActiveContextCollectionBuilder connectionId(final Long connectionId) {
        this.connectionId = connectionId;
        return this;
    }

    public GitLabAiActiveContextCollectionBuilder options(final Map<String, Object> options) {
        this.options = options;
        return this;
    }

    public GitLabAiActiveContextCollectionBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabAiActiveContextCollectionBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabAiActiveContextCollection build() {
        return new GitLabAiActiveContextCollection(id, name, connectionId, options, createdAt, updatedAt);
    }
}
