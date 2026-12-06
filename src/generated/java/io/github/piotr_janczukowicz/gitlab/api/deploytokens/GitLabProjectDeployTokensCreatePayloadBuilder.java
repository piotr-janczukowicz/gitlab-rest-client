package io.github.piotr_janczukowicz.gitlab.api.deploytokens;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabProjectDeployTokensCreatePayloadBuilder {

    private String name;
    private List<GitLabDeployTokenScope> scopes;
    private Instant expiresAt;
    private String username;

    private GitLabProjectDeployTokensCreatePayloadBuilder() {}

    public static GitLabProjectDeployTokensCreatePayloadBuilder builder() {
        return new GitLabProjectDeployTokensCreatePayloadBuilder();
    }

    public static GitLabProjectDeployTokensCreatePayloadBuilder builder(final GitLabProjectDeployTokensCreatePayload from) {
        return new GitLabProjectDeployTokensCreatePayloadBuilder()
                .name(from.name())
                .scopes(from.scopes())
                .expiresAt(from.expiresAt())
                .username(from.username());
    }

    public GitLabProjectDeployTokensCreatePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectDeployTokensCreatePayloadBuilder scopes(final List<GitLabDeployTokenScope> scopes) {
        this.scopes = scopes;
        return this;
    }

    public GitLabProjectDeployTokensCreatePayloadBuilder expiresAt(final Instant expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitLabProjectDeployTokensCreatePayloadBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabProjectDeployTokensCreatePayload build() {
        return new GitLabProjectDeployTokensCreatePayload(name, scopes, expiresAt, username);
    }
}
