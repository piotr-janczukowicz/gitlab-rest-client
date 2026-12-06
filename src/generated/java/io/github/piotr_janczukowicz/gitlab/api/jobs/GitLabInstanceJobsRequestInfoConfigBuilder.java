package io.github.piotr_janczukowicz.gitlab.api.jobs;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceJobsRequestInfoConfigBuilder {

    private String gpus;

    private GitLabInstanceJobsRequestInfoConfigBuilder() {}

    public static GitLabInstanceJobsRequestInfoConfigBuilder builder() {
        return new GitLabInstanceJobsRequestInfoConfigBuilder();
    }

    public static GitLabInstanceJobsRequestInfoConfigBuilder builder(final GitLabInstanceJobsRequestInfoConfig from) {
        return new GitLabInstanceJobsRequestInfoConfigBuilder()
                .gpus(from.gpus());
    }

    public GitLabInstanceJobsRequestInfoConfigBuilder gpus(final String gpus) {
        this.gpus = gpus;
        return this;
    }

    public GitLabInstanceJobsRequestInfoConfig build() {
        return new GitLabInstanceJobsRequestInfoConfig(gpus);
    }
}
