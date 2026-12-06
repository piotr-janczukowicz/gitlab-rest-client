package io.github.piotr_janczukowicz.gitlab.api.jobs;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceJobsUpdateOutputBuilder {

    private String checksum;
    private Integer bytesize;

    private GitLabInstanceJobsUpdateOutputBuilder() {}

    public static GitLabInstanceJobsUpdateOutputBuilder builder() {
        return new GitLabInstanceJobsUpdateOutputBuilder();
    }

    public static GitLabInstanceJobsUpdateOutputBuilder builder(final GitLabInstanceJobsUpdateOutput from) {
        return new GitLabInstanceJobsUpdateOutputBuilder()
                .checksum(from.checksum())
                .bytesize(from.bytesize());
    }

    public GitLabInstanceJobsUpdateOutputBuilder checksum(final String checksum) {
        this.checksum = checksum;
        return this;
    }

    public GitLabInstanceJobsUpdateOutputBuilder bytesize(final Integer bytesize) {
        this.bytesize = bytesize;
        return this;
    }

    public GitLabInstanceJobsUpdateOutput build() {
        return new GitLabInstanceJobsUpdateOutput(checksum, bytesize);
    }
}
