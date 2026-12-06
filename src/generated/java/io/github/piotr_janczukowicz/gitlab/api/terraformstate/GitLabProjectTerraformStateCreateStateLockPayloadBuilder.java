package io.github.piotr_janczukowicz.gitlab.api.terraformstate;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectTerraformStateCreateStateLockPayloadBuilder {

    private String id;
    private String operation;
    private String info;
    private String who;
    private String version;
    private String created;
    private String path;

    private GitLabProjectTerraformStateCreateStateLockPayloadBuilder() {}

    public static GitLabProjectTerraformStateCreateStateLockPayloadBuilder builder() {
        return new GitLabProjectTerraformStateCreateStateLockPayloadBuilder();
    }

    public static GitLabProjectTerraformStateCreateStateLockPayloadBuilder builder(final GitLabProjectTerraformStateCreateStateLockPayload from) {
        return new GitLabProjectTerraformStateCreateStateLockPayloadBuilder()
                .id(from.id())
                .operation(from.operation())
                .info(from.info())
                .who(from.who())
                .version(from.version())
                .created(from.created())
                .path(from.path());
    }

    public GitLabProjectTerraformStateCreateStateLockPayloadBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabProjectTerraformStateCreateStateLockPayloadBuilder operation(final String operation) {
        this.operation = operation;
        return this;
    }

    public GitLabProjectTerraformStateCreateStateLockPayloadBuilder info(final String info) {
        this.info = info;
        return this;
    }

    public GitLabProjectTerraformStateCreateStateLockPayloadBuilder who(final String who) {
        this.who = who;
        return this;
    }

    public GitLabProjectTerraformStateCreateStateLockPayloadBuilder version(final String version) {
        this.version = version;
        return this;
    }

    public GitLabProjectTerraformStateCreateStateLockPayloadBuilder created(final String created) {
        this.created = created;
        return this;
    }

    public GitLabProjectTerraformStateCreateStateLockPayloadBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitLabProjectTerraformStateCreateStateLockPayload build() {
        return new GitLabProjectTerraformStateCreateStateLockPayload(id, operation, info, who, version, created, path);
    }
}
