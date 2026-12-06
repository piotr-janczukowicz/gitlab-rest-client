package io.github.piotr_janczukowicz.gitlab.api.saml;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabAccessLevel;

@Generated
public final class GitLabGroupSamlCreatePayloadBuilder {

    private String samlGroupName;
    private GitLabAccessLevel accessLevel;
    private Long memberRoleId;
    private String provider;

    private GitLabGroupSamlCreatePayloadBuilder() {}

    public static GitLabGroupSamlCreatePayloadBuilder builder() {
        return new GitLabGroupSamlCreatePayloadBuilder();
    }

    public static GitLabGroupSamlCreatePayloadBuilder builder(final GitLabGroupSamlCreatePayload from) {
        return new GitLabGroupSamlCreatePayloadBuilder()
                .samlGroupName(from.samlGroupName())
                .accessLevel(from.accessLevel())
                .memberRoleId(from.memberRoleId())
                .provider(from.provider());
    }

    public GitLabGroupSamlCreatePayloadBuilder samlGroupName(final String samlGroupName) {
        this.samlGroupName = samlGroupName;
        return this;
    }

    public GitLabGroupSamlCreatePayloadBuilder accessLevel(final GitLabAccessLevel accessLevel) {
        this.accessLevel = accessLevel;
        return this;
    }

    public GitLabGroupSamlCreatePayloadBuilder memberRoleId(final Long memberRoleId) {
        this.memberRoleId = memberRoleId;
        return this;
    }

    public GitLabGroupSamlCreatePayloadBuilder provider(final String provider) {
        this.provider = provider;
        return this;
    }

    public GitLabGroupSamlCreatePayload build() {
        return new GitLabGroupSamlCreatePayload(samlGroupName, accessLevel, memberRoleId, provider);
    }
}
