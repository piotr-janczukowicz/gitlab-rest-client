package io.github.piotr_janczukowicz.gitlab.api.personalaccesstokens;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;
import java.util.List;

@Generated
public final class GitLabPersonalAccessTokenCreatePayloadBuilder {

    private String name;
    private String description;
    private LocalDate expiresAt;
    private List<GitLabPersonalAccessTokenCreateGranularScope> granularScopes;
    private List<GitLabPersonalAccessTokenCreateScope> scopes;

    private GitLabPersonalAccessTokenCreatePayloadBuilder() {}

    public static GitLabPersonalAccessTokenCreatePayloadBuilder builder() {
        return new GitLabPersonalAccessTokenCreatePayloadBuilder();
    }

    public static GitLabPersonalAccessTokenCreatePayloadBuilder builder(final GitLabPersonalAccessTokenCreatePayload from) {
        return new GitLabPersonalAccessTokenCreatePayloadBuilder()
                .name(from.name())
                .description(from.description())
                .expiresAt(from.expiresAt())
                .granularScopes(from.granularScopes())
                .scopes(from.scopes());
    }

    public GitLabPersonalAccessTokenCreatePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabPersonalAccessTokenCreatePayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabPersonalAccessTokenCreatePayloadBuilder expiresAt(final LocalDate expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitLabPersonalAccessTokenCreatePayloadBuilder granularScopes(final List<GitLabPersonalAccessTokenCreateGranularScope> granularScopes) {
        this.granularScopes = granularScopes;
        return this;
    }

    public GitLabPersonalAccessTokenCreatePayloadBuilder scopes(final List<GitLabPersonalAccessTokenCreateScope> scopes) {
        this.scopes = scopes;
        return this;
    }

    public GitLabPersonalAccessTokenCreatePayload build() {
        return new GitLabPersonalAccessTokenCreatePayload(name, description, expiresAt, granularScopes, scopes);
    }
}
