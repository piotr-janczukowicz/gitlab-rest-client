package io.github.piotr_janczukowicz.gitlab.api.runners;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class GitLabInstanceRunnersResetAuthenticationTokenInfoBuilder {

    private String name;
    private String version;
    private String revision;
    private String platform;
    private String architecture;
    private String executor;
    private Map<String, Object> features;
    private GitLabInstanceRunnersResetAuthenticationTokenInfoConfig config;
    private Map<String, Object> labels;

    private GitLabInstanceRunnersResetAuthenticationTokenInfoBuilder() {}

    public static GitLabInstanceRunnersResetAuthenticationTokenInfoBuilder builder() {
        return new GitLabInstanceRunnersResetAuthenticationTokenInfoBuilder();
    }

    public static GitLabInstanceRunnersResetAuthenticationTokenInfoBuilder builder(final GitLabInstanceRunnersResetAuthenticationTokenInfo from) {
        return new GitLabInstanceRunnersResetAuthenticationTokenInfoBuilder()
                .name(from.name())
                .version(from.version())
                .revision(from.revision())
                .platform(from.platform())
                .architecture(from.architecture())
                .executor(from.executor())
                .features(from.features())
                .config(from.config())
                .labels(from.labels());
    }

    public GitLabInstanceRunnersResetAuthenticationTokenInfoBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabInstanceRunnersResetAuthenticationTokenInfoBuilder version(final String version) {
        this.version = version;
        return this;
    }

    public GitLabInstanceRunnersResetAuthenticationTokenInfoBuilder revision(final String revision) {
        this.revision = revision;
        return this;
    }

    public GitLabInstanceRunnersResetAuthenticationTokenInfoBuilder platform(final String platform) {
        this.platform = platform;
        return this;
    }

    public GitLabInstanceRunnersResetAuthenticationTokenInfoBuilder architecture(final String architecture) {
        this.architecture = architecture;
        return this;
    }

    public GitLabInstanceRunnersResetAuthenticationTokenInfoBuilder executor(final String executor) {
        this.executor = executor;
        return this;
    }

    public GitLabInstanceRunnersResetAuthenticationTokenInfoBuilder features(final Map<String, Object> features) {
        this.features = features;
        return this;
    }

    public GitLabInstanceRunnersResetAuthenticationTokenInfoBuilder config(final GitLabInstanceRunnersResetAuthenticationTokenInfoConfig config) {
        this.config = config;
        return this;
    }

    public GitLabInstanceRunnersResetAuthenticationTokenInfoBuilder labels(final Map<String, Object> labels) {
        this.labels = labels;
        return this;
    }

    public GitLabInstanceRunnersResetAuthenticationTokenInfo build() {
        return new GitLabInstanceRunnersResetAuthenticationTokenInfo(name, version, revision, platform, architecture, executor, features, config, labels);
    }
}
