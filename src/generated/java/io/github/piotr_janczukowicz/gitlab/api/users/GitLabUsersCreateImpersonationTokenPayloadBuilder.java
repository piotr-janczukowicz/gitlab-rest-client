package io.github.piotr_janczukowicz.gitlab.api.users;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;
import java.util.List;

@Generated
public final class GitLabUsersCreateImpersonationTokenPayloadBuilder {

    private String name;
    private String description;
    private LocalDate expiresAt;
    private List<String> scopes;
    private List<GitLabUsersCreateImpersonationTokenGranularScope> granularScopes;

    private GitLabUsersCreateImpersonationTokenPayloadBuilder() {}

    public static GitLabUsersCreateImpersonationTokenPayloadBuilder builder() {
        return new GitLabUsersCreateImpersonationTokenPayloadBuilder();
    }

    public static GitLabUsersCreateImpersonationTokenPayloadBuilder builder(final GitLabUsersCreateImpersonationTokenPayload from) {
        return new GitLabUsersCreateImpersonationTokenPayloadBuilder()
                .name(from.name())
                .description(from.description())
                .expiresAt(from.expiresAt())
                .scopes(from.scopes())
                .granularScopes(from.granularScopes());
    }

    public GitLabUsersCreateImpersonationTokenPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabUsersCreateImpersonationTokenPayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabUsersCreateImpersonationTokenPayloadBuilder expiresAt(final LocalDate expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitLabUsersCreateImpersonationTokenPayloadBuilder scopes(final List<String> scopes) {
        this.scopes = scopes;
        return this;
    }

    public GitLabUsersCreateImpersonationTokenPayloadBuilder granularScopes(final List<GitLabUsersCreateImpersonationTokenGranularScope> granularScopes) {
        this.granularScopes = granularScopes;
        return this;
    }

    public GitLabUsersCreateImpersonationTokenPayload build() {
        return new GitLabUsersCreateImpersonationTokenPayload(name, description, expiresAt, scopes, granularScopes);
    }
}
