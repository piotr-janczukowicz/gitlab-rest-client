package io.github.piotr_janczukowicz.gitlab.api.tokenexchange;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAuthnTokenExchangeBuilder {

    private String accessToken;
    private String issuedTokenType;
    private String tokenType;
    private Integer expiresIn;
    private String scope;
    private String token;

    private GitLabAuthnTokenExchangeBuilder() {}

    public static GitLabAuthnTokenExchangeBuilder builder() {
        return new GitLabAuthnTokenExchangeBuilder();
    }

    public static GitLabAuthnTokenExchangeBuilder builder(final GitLabAuthnTokenExchange from) {
        return new GitLabAuthnTokenExchangeBuilder()
                .accessToken(from.accessToken())
                .issuedTokenType(from.issuedTokenType())
                .tokenType(from.tokenType())
                .expiresIn(from.expiresIn())
                .scope(from.scope())
                .token(from.token());
    }

    public GitLabAuthnTokenExchangeBuilder accessToken(final String accessToken) {
        this.accessToken = accessToken;
        return this;
    }

    public GitLabAuthnTokenExchangeBuilder issuedTokenType(final String issuedTokenType) {
        this.issuedTokenType = issuedTokenType;
        return this;
    }

    public GitLabAuthnTokenExchangeBuilder tokenType(final String tokenType) {
        this.tokenType = tokenType;
        return this;
    }

    public GitLabAuthnTokenExchangeBuilder expiresIn(final Integer expiresIn) {
        this.expiresIn = expiresIn;
        return this;
    }

    public GitLabAuthnTokenExchangeBuilder scope(final String scope) {
        this.scope = scope;
        return this;
    }

    public GitLabAuthnTokenExchangeBuilder token(final String token) {
        this.token = token;
        return this;
    }

    public GitLabAuthnTokenExchange build() {
        return new GitLabAuthnTokenExchange(accessToken, issuedTokenType, tokenType, expiresIn, scope, token);
    }
}
