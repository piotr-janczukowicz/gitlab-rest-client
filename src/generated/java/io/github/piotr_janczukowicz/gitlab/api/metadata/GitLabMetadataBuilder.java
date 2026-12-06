package io.github.piotr_janczukowicz.gitlab.api.metadata;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMetadataBuilder {

    private String version;
    private String revision;
    private GitLabMetadataKas kas;
    private Boolean enterprise;
    private String plan;

    private GitLabMetadataBuilder() {}

    public static GitLabMetadataBuilder builder() {
        return new GitLabMetadataBuilder();
    }

    public static GitLabMetadataBuilder builder(final GitLabMetadata from) {
        return new GitLabMetadataBuilder()
                .version(from.version())
                .revision(from.revision())
                .kas(from.kas())
                .enterprise(from.enterprise())
                .plan(from.plan());
    }

    public GitLabMetadataBuilder version(final String version) {
        this.version = version;
        return this;
    }

    public GitLabMetadataBuilder revision(final String revision) {
        this.revision = revision;
        return this;
    }

    public GitLabMetadataBuilder kas(final GitLabMetadataKas kas) {
        this.kas = kas;
        return this;
    }

    public GitLabMetadataBuilder enterprise(final Boolean enterprise) {
        this.enterprise = enterprise;
        return this;
    }

    public GitLabMetadataBuilder plan(final String plan) {
        this.plan = plan;
        return this;
    }

    public GitLabMetadata build() {
        return new GitLabMetadata(version, revision, kas, enterprise, plan);
    }
}
