package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.Map;

@Generated
public final class GitLabTodoBuilder {

    private Long id;
    private GitLabProjectIdentity project;
    private GitLabNamespaceBasic group;
    private GitLabUserBasic author;
    private String actionName;
    private String targetType;
    private Map<String, Object> target;
    private String targetUrl;
    private String body;
    private String state;
    private Instant createdAt;
    private Instant updatedAt;

    private GitLabTodoBuilder() {}

    public static GitLabTodoBuilder builder() {
        return new GitLabTodoBuilder();
    }

    public static GitLabTodoBuilder builder(final GitLabTodo from) {
        return new GitLabTodoBuilder()
                .id(from.id())
                .project(from.project())
                .group(from.group())
                .author(from.author())
                .actionName(from.actionName())
                .targetType(from.targetType())
                .target(from.target())
                .targetUrl(from.targetUrl())
                .body(from.body())
                .state(from.state())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt());
    }

    public GitLabTodoBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabTodoBuilder project(final GitLabProjectIdentity project) {
        this.project = project;
        return this;
    }

    public GitLabTodoBuilder group(final GitLabNamespaceBasic group) {
        this.group = group;
        return this;
    }

    public GitLabTodoBuilder author(final GitLabUserBasic author) {
        this.author = author;
        return this;
    }

    public GitLabTodoBuilder actionName(final String actionName) {
        this.actionName = actionName;
        return this;
    }

    public GitLabTodoBuilder targetType(final String targetType) {
        this.targetType = targetType;
        return this;
    }

    public GitLabTodoBuilder target(final Map<String, Object> target) {
        this.target = target;
        return this;
    }

    public GitLabTodoBuilder targetUrl(final String targetUrl) {
        this.targetUrl = targetUrl;
        return this;
    }

    public GitLabTodoBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitLabTodoBuilder state(final String state) {
        this.state = state;
        return this;
    }

    public GitLabTodoBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabTodoBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabTodo build() {
        return new GitLabTodo(id, project, group, author, actionName, targetType, target, targetUrl, body, state, createdAt, updatedAt);
    }
}
