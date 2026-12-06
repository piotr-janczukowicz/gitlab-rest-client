package io.github.piotr_janczukowicz.gitlab.api.settings;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabElasticIndexSettingBuilder {

    private String aliasName;
    private Integer numberOfShards;
    private Integer numberOfReplicas;

    private GitLabElasticIndexSettingBuilder() {}

    public static GitLabElasticIndexSettingBuilder builder() {
        return new GitLabElasticIndexSettingBuilder();
    }

    public static GitLabElasticIndexSettingBuilder builder(final GitLabElasticIndexSetting from) {
        return new GitLabElasticIndexSettingBuilder()
                .aliasName(from.aliasName())
                .numberOfShards(from.numberOfShards())
                .numberOfReplicas(from.numberOfReplicas());
    }

    public GitLabElasticIndexSettingBuilder aliasName(final String aliasName) {
        this.aliasName = aliasName;
        return this;
    }

    public GitLabElasticIndexSettingBuilder numberOfShards(final Integer numberOfShards) {
        this.numberOfShards = numberOfShards;
        return this;
    }

    public GitLabElasticIndexSettingBuilder numberOfReplicas(final Integer numberOfReplicas) {
        this.numberOfReplicas = numberOfReplicas;
        return this;
    }

    public GitLabElasticIndexSetting build() {
        return new GitLabElasticIndexSetting(aliasName, numberOfShards, numberOfReplicas);
    }
}
