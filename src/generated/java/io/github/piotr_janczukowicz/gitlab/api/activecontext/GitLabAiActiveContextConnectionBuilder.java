package io.github.piotr_janczukowicz.gitlab.api.activecontext;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabAiActiveContextConnectionBuilder {

    private Long id;
    private String name;
    private String adapterClass;
    private String prefix;
    private Boolean active;
    private Instant createdAt;
    private Instant updatedAt;

    private GitLabAiActiveContextConnectionBuilder() {}

    public static GitLabAiActiveContextConnectionBuilder builder() {
        return new GitLabAiActiveContextConnectionBuilder();
    }

    public static GitLabAiActiveContextConnectionBuilder builder(final GitLabAiActiveContextConnection from) {
        return new GitLabAiActiveContextConnectionBuilder()
                .id(from.id())
                .name(from.name())
                .adapterClass(from.adapterClass())
                .prefix(from.prefix())
                .active(from.active())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt());
    }

    public GitLabAiActiveContextConnectionBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabAiActiveContextConnectionBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabAiActiveContextConnectionBuilder adapterClass(final String adapterClass) {
        this.adapterClass = adapterClass;
        return this;
    }

    public GitLabAiActiveContextConnectionBuilder prefix(final String prefix) {
        this.prefix = prefix;
        return this;
    }

    public GitLabAiActiveContextConnectionBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabAiActiveContextConnectionBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabAiActiveContextConnectionBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabAiActiveContextConnection build() {
        return new GitLabAiActiveContextConnection(id, name, adapterClass, prefix, active, createdAt, updatedAt);
    }
}
