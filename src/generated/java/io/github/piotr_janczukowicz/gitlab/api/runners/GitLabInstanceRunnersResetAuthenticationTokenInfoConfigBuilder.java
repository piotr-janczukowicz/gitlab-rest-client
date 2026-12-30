package io.github.piotr_janczukowicz.gitlab.api.runners;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceRunnersResetAuthenticationTokenInfoConfigBuilder {

    private String gpus;

    private GitLabInstanceRunnersResetAuthenticationTokenInfoConfigBuilder() {}

    public static GitLabInstanceRunnersResetAuthenticationTokenInfoConfigBuilder builder() {
        return new GitLabInstanceRunnersResetAuthenticationTokenInfoConfigBuilder();
    }

    public static GitLabInstanceRunnersResetAuthenticationTokenInfoConfigBuilder builder(final GitLabInstanceRunnersResetAuthenticationTokenInfoConfig from) {
        return new GitLabInstanceRunnersResetAuthenticationTokenInfoConfigBuilder()
                .gpus(from.gpus());
    }

    public GitLabInstanceRunnersResetAuthenticationTokenInfoConfigBuilder gpus(final String gpus) {
        this.gpus = gpus;
        return this;
    }

    public GitLabInstanceRunnersResetAuthenticationTokenInfoConfig build() {
        return new GitLabInstanceRunnersResetAuthenticationTokenInfoConfig(gpus);
    }
}
