package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabStorageShardEntityBuilder {

    private String name;

    private GitLabStorageShardEntityBuilder() {}

    public static GitLabStorageShardEntityBuilder builder() {
        return new GitLabStorageShardEntityBuilder();
    }

    public static GitLabStorageShardEntityBuilder builder(final GitLabStorageShardEntity from) {
        return new GitLabStorageShardEntityBuilder()
                .name(from.name());
    }

    public GitLabStorageShardEntityBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabStorageShardEntity build() {
        return new GitLabStorageShardEntity(name);
    }
}
