package io.github.piotr_janczukowicz.gitlab.api.projectlevelvariables;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabVariableType;

@Generated
public final class GitLabProjectLevelVariablesCreatePayloadBuilder {

    private String key;
    private String value;
    private Boolean isProtected;
    private Boolean masked;
    private Boolean maskedAndHidden;
    private Boolean raw;
    private GitLabVariableType variableType;
    private String environmentScope;
    private String description;

    private GitLabProjectLevelVariablesCreatePayloadBuilder() {}

    public static GitLabProjectLevelVariablesCreatePayloadBuilder builder() {
        return new GitLabProjectLevelVariablesCreatePayloadBuilder();
    }

    public static GitLabProjectLevelVariablesCreatePayloadBuilder builder(final GitLabProjectLevelVariablesCreatePayload from) {
        return new GitLabProjectLevelVariablesCreatePayloadBuilder()
                .key(from.key())
                .value(from.value())
                .isProtected(from.isProtected())
                .masked(from.masked())
                .maskedAndHidden(from.maskedAndHidden())
                .raw(from.raw())
                .variableType(from.variableType())
                .environmentScope(from.environmentScope())
                .description(from.description());
    }

    public GitLabProjectLevelVariablesCreatePayloadBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitLabProjectLevelVariablesCreatePayloadBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitLabProjectLevelVariablesCreatePayloadBuilder isProtected(final Boolean isProtected) {
        this.isProtected = isProtected;
        return this;
    }

    public GitLabProjectLevelVariablesCreatePayloadBuilder masked(final Boolean masked) {
        this.masked = masked;
        return this;
    }

    public GitLabProjectLevelVariablesCreatePayloadBuilder maskedAndHidden(final Boolean maskedAndHidden) {
        this.maskedAndHidden = maskedAndHidden;
        return this;
    }

    public GitLabProjectLevelVariablesCreatePayloadBuilder raw(final Boolean raw) {
        this.raw = raw;
        return this;
    }

    public GitLabProjectLevelVariablesCreatePayloadBuilder variableType(final GitLabVariableType variableType) {
        this.variableType = variableType;
        return this;
    }

    public GitLabProjectLevelVariablesCreatePayloadBuilder environmentScope(final String environmentScope) {
        this.environmentScope = environmentScope;
        return this;
    }

    public GitLabProjectLevelVariablesCreatePayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabProjectLevelVariablesCreatePayload build() {
        return new GitLabProjectLevelVariablesCreatePayload(key, value, isProtected, masked, maskedAndHidden, raw, variableType, environmentScope, description);
    }
}
