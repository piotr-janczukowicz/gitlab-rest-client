package io.github.piotr_janczukowicz.gitlab.api.projectlevelvariables;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabVariableType;

@Generated
public final class GitLabProjectLevelVariablesUpdatePayloadBuilder {

    private String value;
    private Boolean isProtected;
    private Boolean masked;
    private String environmentScope;
    private Boolean raw;
    private GitLabVariableType variableType;
    private GitLabProjectLevelVariablesUpdateFilter filter;
    private String description;

    private GitLabProjectLevelVariablesUpdatePayloadBuilder() {}

    public static GitLabProjectLevelVariablesUpdatePayloadBuilder builder() {
        return new GitLabProjectLevelVariablesUpdatePayloadBuilder();
    }

    public static GitLabProjectLevelVariablesUpdatePayloadBuilder builder(final GitLabProjectLevelVariablesUpdatePayload from) {
        return new GitLabProjectLevelVariablesUpdatePayloadBuilder()
                .value(from.value())
                .isProtected(from.isProtected())
                .masked(from.masked())
                .environmentScope(from.environmentScope())
                .raw(from.raw())
                .variableType(from.variableType())
                .filter(from.filter())
                .description(from.description());
    }

    public GitLabProjectLevelVariablesUpdatePayloadBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitLabProjectLevelVariablesUpdatePayloadBuilder isProtected(final Boolean isProtected) {
        this.isProtected = isProtected;
        return this;
    }

    public GitLabProjectLevelVariablesUpdatePayloadBuilder masked(final Boolean masked) {
        this.masked = masked;
        return this;
    }

    public GitLabProjectLevelVariablesUpdatePayloadBuilder environmentScope(final String environmentScope) {
        this.environmentScope = environmentScope;
        return this;
    }

    public GitLabProjectLevelVariablesUpdatePayloadBuilder raw(final Boolean raw) {
        this.raw = raw;
        return this;
    }

    public GitLabProjectLevelVariablesUpdatePayloadBuilder variableType(final GitLabVariableType variableType) {
        this.variableType = variableType;
        return this;
    }

    public GitLabProjectLevelVariablesUpdatePayloadBuilder filter(final GitLabProjectLevelVariablesUpdateFilter filter) {
        this.filter = filter;
        return this;
    }

    public GitLabProjectLevelVariablesUpdatePayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabProjectLevelVariablesUpdatePayload build() {
        return new GitLabProjectLevelVariablesUpdatePayload(value, isProtected, masked, environmentScope, raw, variableType, filter, description);
    }
}
