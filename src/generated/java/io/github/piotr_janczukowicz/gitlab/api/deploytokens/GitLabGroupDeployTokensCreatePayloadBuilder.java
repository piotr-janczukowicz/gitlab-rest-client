package io.github.piotr_janczukowicz.gitlab.api.deploytokens;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabGroupDeployTokensCreatePayloadBuilder {

    private String name;
    private List<GitLabDeployTokenScope> scopes;
    private Instant expiresAt;
    private String username;

    private GitLabGroupDeployTokensCreatePayloadBuilder() {}

    public static GitLabGroupDeployTokensCreatePayloadBuilder builder() {
        return new GitLabGroupDeployTokensCreatePayloadBuilder();
    }

    public static GitLabGroupDeployTokensCreatePayloadBuilder builder(final GitLabGroupDeployTokensCreatePayload from) {
        return new GitLabGroupDeployTokensCreatePayloadBuilder()
                .name(from.name())
                .scopes(from.scopes())
                .expiresAt(from.expiresAt())
                .username(from.username());
    }

    public GitLabGroupDeployTokensCreatePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabGroupDeployTokensCreatePayloadBuilder scopes(final List<GitLabDeployTokenScope> scopes) {
        this.scopes = scopes;
        return this;
    }

    public GitLabGroupDeployTokensCreatePayloadBuilder expiresAt(final Instant expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitLabGroupDeployTokensCreatePayloadBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabGroupDeployTokensCreatePayload build() {
        return new GitLabGroupDeployTokensCreatePayload(name, scopes, expiresAt, username);
    }
}
