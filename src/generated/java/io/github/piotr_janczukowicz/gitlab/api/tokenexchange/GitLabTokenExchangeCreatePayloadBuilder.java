package io.github.piotr_janczukowicz.gitlab.api.tokenexchange;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabTokenExchangeCreatePayloadBuilder {

    private GitLabTokenExchangeCreateAudience audience;
    private Integer expiresIn;
    private Long organizationId;
    private String resource;
    private String scope;

    private GitLabTokenExchangeCreatePayloadBuilder() {}

    public static GitLabTokenExchangeCreatePayloadBuilder builder() {
        return new GitLabTokenExchangeCreatePayloadBuilder();
    }

    public static GitLabTokenExchangeCreatePayloadBuilder builder(final GitLabTokenExchangeCreatePayload from) {
        return new GitLabTokenExchangeCreatePayloadBuilder()
                .audience(from.audience())
                .expiresIn(from.expiresIn())
                .organizationId(from.organizationId())
                .resource(from.resource())
                .scope(from.scope());
    }

    public GitLabTokenExchangeCreatePayloadBuilder audience(final GitLabTokenExchangeCreateAudience audience) {
        this.audience = audience;
        return this;
    }

    public GitLabTokenExchangeCreatePayloadBuilder expiresIn(final Integer expiresIn) {
        this.expiresIn = expiresIn;
        return this;
    }

    public GitLabTokenExchangeCreatePayloadBuilder organizationId(final Long organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitLabTokenExchangeCreatePayloadBuilder resource(final String resource) {
        this.resource = resource;
        return this;
    }

    public GitLabTokenExchangeCreatePayloadBuilder scope(final String scope) {
        this.scope = scope;
        return this;
    }

    public GitLabTokenExchangeCreatePayload build() {
        return new GitLabTokenExchangeCreatePayload(audience, expiresIn, organizationId, resource, scope);
    }
}
