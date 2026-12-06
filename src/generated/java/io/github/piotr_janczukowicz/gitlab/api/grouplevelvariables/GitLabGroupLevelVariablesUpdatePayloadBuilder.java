package io.github.piotr_janczukowicz.gitlab.api.grouplevelvariables;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabVariableType;

@Generated
public final class GitLabGroupLevelVariablesUpdatePayloadBuilder {

    private String value;
    private Boolean isProtected;
    private Boolean masked;
    private Boolean raw;
    private GitLabVariableType variableType;
    private String environmentScope;
    private String description;

    private GitLabGroupLevelVariablesUpdatePayloadBuilder() {}

    public static GitLabGroupLevelVariablesUpdatePayloadBuilder builder() {
        return new GitLabGroupLevelVariablesUpdatePayloadBuilder();
    }

    public static GitLabGroupLevelVariablesUpdatePayloadBuilder builder(final GitLabGroupLevelVariablesUpdatePayload from) {
        return new GitLabGroupLevelVariablesUpdatePayloadBuilder()
                .value(from.value())
                .isProtected(from.isProtected())
                .masked(from.masked())
                .raw(from.raw())
                .variableType(from.variableType())
                .environmentScope(from.environmentScope())
                .description(from.description());
    }

    public GitLabGroupLevelVariablesUpdatePayloadBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitLabGroupLevelVariablesUpdatePayloadBuilder isProtected(final Boolean isProtected) {
        this.isProtected = isProtected;
        return this;
    }

    public GitLabGroupLevelVariablesUpdatePayloadBuilder masked(final Boolean masked) {
        this.masked = masked;
        return this;
    }

    public GitLabGroupLevelVariablesUpdatePayloadBuilder raw(final Boolean raw) {
        this.raw = raw;
        return this;
    }

    public GitLabGroupLevelVariablesUpdatePayloadBuilder variableType(final GitLabVariableType variableType) {
        this.variableType = variableType;
        return this;
    }

    public GitLabGroupLevelVariablesUpdatePayloadBuilder environmentScope(final String environmentScope) {
        this.environmentScope = environmentScope;
        return this;
    }

    public GitLabGroupLevelVariablesUpdatePayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabGroupLevelVariablesUpdatePayload build() {
        return new GitLabGroupLevelVariablesUpdatePayload(value, isProtected, masked, raw, variableType, environmentScope, description);
    }
}
