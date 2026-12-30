package io.github.piotr_janczukowicz.gitlab.api.runners;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceRunnersVerifyInfoConfigBuilder {

    private String gpus;

    private GitLabInstanceRunnersVerifyInfoConfigBuilder() {}

    public static GitLabInstanceRunnersVerifyInfoConfigBuilder builder() {
        return new GitLabInstanceRunnersVerifyInfoConfigBuilder();
    }

    public static GitLabInstanceRunnersVerifyInfoConfigBuilder builder(final GitLabInstanceRunnersVerifyInfoConfig from) {
        return new GitLabInstanceRunnersVerifyInfoConfigBuilder()
                .gpus(from.gpus());
    }

    public GitLabInstanceRunnersVerifyInfoConfigBuilder gpus(final String gpus) {
        this.gpus = gpus;
        return this;
    }

    public GitLabInstanceRunnersVerifyInfoConfig build() {
        return new GitLabInstanceRunnersVerifyInfoConfig(gpus);
    }
}
