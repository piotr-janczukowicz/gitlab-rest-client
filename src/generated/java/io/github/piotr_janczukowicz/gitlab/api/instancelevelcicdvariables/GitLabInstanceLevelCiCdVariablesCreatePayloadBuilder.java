package io.github.piotr_janczukowicz.gitlab.api.instancelevelcicdvariables;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabVariableType;

@Generated
public final class GitLabInstanceLevelCiCdVariablesCreatePayloadBuilder {

    private String key;
    private String description;
    private String value;
    private Boolean isProtected;
    private Boolean masked;
    private Boolean raw;
    private GitLabVariableType variableType;

    private GitLabInstanceLevelCiCdVariablesCreatePayloadBuilder() {}

    public static GitLabInstanceLevelCiCdVariablesCreatePayloadBuilder builder() {
        return new GitLabInstanceLevelCiCdVariablesCreatePayloadBuilder();
    }

    public static GitLabInstanceLevelCiCdVariablesCreatePayloadBuilder builder(final GitLabInstanceLevelCiCdVariablesCreatePayload from) {
        return new GitLabInstanceLevelCiCdVariablesCreatePayloadBuilder()
                .key(from.key())
                .description(from.description())
                .value(from.value())
                .isProtected(from.isProtected())
                .masked(from.masked())
                .raw(from.raw())
                .variableType(from.variableType());
    }

    public GitLabInstanceLevelCiCdVariablesCreatePayloadBuilder key(final String key) {
        this.key = key;
        return this;
    }

    public GitLabInstanceLevelCiCdVariablesCreatePayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabInstanceLevelCiCdVariablesCreatePayloadBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitLabInstanceLevelCiCdVariablesCreatePayloadBuilder isProtected(final Boolean isProtected) {
        this.isProtected = isProtected;
        return this;
    }

    public GitLabInstanceLevelCiCdVariablesCreatePayloadBuilder masked(final Boolean masked) {
        this.masked = masked;
        return this;
    }

    public GitLabInstanceLevelCiCdVariablesCreatePayloadBuilder raw(final Boolean raw) {
        this.raw = raw;
        return this;
    }

    public GitLabInstanceLevelCiCdVariablesCreatePayloadBuilder variableType(final GitLabVariableType variableType) {
        this.variableType = variableType;
        return this;
    }

    public GitLabInstanceLevelCiCdVariablesCreatePayload build() {
        return new GitLabInstanceLevelCiCdVariablesCreatePayload(key, description, value, isProtected, masked, raw, variableType);
    }
}
