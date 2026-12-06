package io.github.piotr_janczukowicz.gitlab.api.grouplevelvariables;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabVariableType;

@Generated
public final class GitLabGroupLevelVariablesCreatePayloadBuilder {

    private String key;
    private String value;
    private Boolean isProtected;
    private Boolean maskedAndHidden;
    private Boolean masked;
    private Boolean raw;
    private GitLabVariableType variableType;
    private String environmentScope;
    private String description;

    private GitLabGroupLevelVariablesCreatePayloadBuilder() {}

    public static GitLabGroupLevelVariablesCreatePayloadBuilder builder() {
        return new GitLabGroupLevelVariablesCreatePayloadBuilder();
    }

    public static GitLabGroupLevelVariablesCreatePayloadBuilder builder(final GitLabGroupLevelVariablesCreatePayload from) {
        return new GitLabGroupLevelVariablesCreatePayloadBuilder()
                .key(from.key())
                .value(from.value())
                .isProtected(from.isProtected())
                .maskedAndHidden(from.maskedAndHidden())
                .masked(from.masked())
                .raw(from.raw())
                .variableType(from.variableType())
                .environmentScope(from.environmentScope())
                .description(from.description());
    }

    public GitLabGroupLevelVariablesCreatePayloadBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitLabGroupLevelVariablesCreatePayloadBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitLabGroupLevelVariablesCreatePayloadBuilder isProtected(final Boolean isProtected) {
        this.isProtected = isProtected;
        return this;
    }

    public GitLabGroupLevelVariablesCreatePayloadBuilder maskedAndHidden(final Boolean maskedAndHidden) {
        this.maskedAndHidden = maskedAndHidden;
        return this;
    }

    public GitLabGroupLevelVariablesCreatePayloadBuilder masked(final Boolean masked) {
        this.masked = masked;
        return this;
    }

    public GitLabGroupLevelVariablesCreatePayloadBuilder raw(final Boolean raw) {
        this.raw = raw;
        return this;
    }

    public GitLabGroupLevelVariablesCreatePayloadBuilder variableType(final GitLabVariableType variableType) {
        this.variableType = variableType;
        return this;
    }

    public GitLabGroupLevelVariablesCreatePayloadBuilder environmentScope(final String environmentScope) {
        this.environmentScope = environmentScope;
        return this;
    }

    public GitLabGroupLevelVariablesCreatePayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabGroupLevelVariablesCreatePayload build() {
        return new GitLabGroupLevelVariablesCreatePayload(key, value, isProtected, maskedAndHidden, masked, raw, variableType, environmentScope, description);
    }
}
