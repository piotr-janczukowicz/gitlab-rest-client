package io.github.piotr_janczukowicz.gitlab.api.instancelevelcicdvariables;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabVariableType;

@Generated
public final class GitLabInstanceLevelCiCdVariablesUpdatePayloadBuilder {

    private String description;
    private String value;
    private Boolean isProtected;
    private Boolean masked;
    private Boolean raw;
    private GitLabVariableType variableType;

    private GitLabInstanceLevelCiCdVariablesUpdatePayloadBuilder() {}

    public static GitLabInstanceLevelCiCdVariablesUpdatePayloadBuilder builder() {
        return new GitLabInstanceLevelCiCdVariablesUpdatePayloadBuilder();
    }

    public static GitLabInstanceLevelCiCdVariablesUpdatePayloadBuilder builder(final GitLabInstanceLevelCiCdVariablesUpdatePayload from) {
        return new GitLabInstanceLevelCiCdVariablesUpdatePayloadBuilder()
                .description(from.description())
                .value(from.value())
                .isProtected(from.isProtected())
                .masked(from.masked())
                .raw(from.raw())
                .variableType(from.variableType());
    }

    public GitLabInstanceLevelCiCdVariablesUpdatePayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabInstanceLevelCiCdVariablesUpdatePayloadBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitLabInstanceLevelCiCdVariablesUpdatePayloadBuilder isProtected(final Boolean isProtected) {
        this.isProtected = isProtected;
        return this;
    }

    public GitLabInstanceLevelCiCdVariablesUpdatePayloadBuilder masked(final Boolean masked) {
        this.masked = masked;
        return this;
    }

    public GitLabInstanceLevelCiCdVariablesUpdatePayloadBuilder raw(final Boolean raw) {
        this.raw = raw;
        return this;
    }

    public GitLabInstanceLevelCiCdVariablesUpdatePayloadBuilder variableType(final GitLabVariableType variableType) {
        this.variableType = variableType;
        return this;
    }

    public GitLabInstanceLevelCiCdVariablesUpdatePayload build() {
        return new GitLabInstanceLevelCiCdVariablesUpdatePayload(description, value, isProtected, masked, raw, variableType);
    }
}
