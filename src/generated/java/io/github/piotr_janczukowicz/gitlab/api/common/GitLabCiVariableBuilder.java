package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCiVariableBuilder {

    private GitLabVariableType variableType;
    private String key;
    private String value;
    private Boolean hidden;
    private Boolean isProtected;
    private Boolean masked;
    private Boolean raw;
    private String environmentScope;
    private String description;

    private GitLabCiVariableBuilder() {}

    public static GitLabCiVariableBuilder builder() {
        return new GitLabCiVariableBuilder();
    }

    public static GitLabCiVariableBuilder builder(final GitLabCiVariable from) {
        return new GitLabCiVariableBuilder()
                .variableType(from.variableType())
                .key(from.key())
                .value(from.value())
                .hidden(from.hidden())
                .isProtected(from.isProtected())
                .masked(from.masked())
                .raw(from.raw())
                .environmentScope(from.environmentScope())
                .description(from.description());
    }

    public GitLabCiVariableBuilder variableType(final GitLabVariableType variableType) {
        this.variableType = variableType;
        return this;
    }

    public GitLabCiVariableBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitLabCiVariableBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitLabCiVariableBuilder hidden(final Boolean hidden) {
        this.hidden = hidden;
        return this;
    }

    public GitLabCiVariableBuilder isProtected(final Boolean isProtected) {
        this.isProtected = isProtected;
        return this;
    }

    public GitLabCiVariableBuilder masked(final Boolean masked) {
        this.masked = masked;
        return this;
    }

    public GitLabCiVariableBuilder raw(final Boolean raw) {
        this.raw = raw;
        return this;
    }

    public GitLabCiVariableBuilder environmentScope(final String environmentScope) {
        this.environmentScope = environmentScope;
        return this;
    }

    public GitLabCiVariableBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabCiVariable build() {
        return new GitLabCiVariable(variableType, key, value, hidden, isProtected, masked, raw, environmentScope, description);
    }
}
