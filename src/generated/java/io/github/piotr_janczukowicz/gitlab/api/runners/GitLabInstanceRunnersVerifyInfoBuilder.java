package io.github.piotr_janczukowicz.gitlab.api.runners;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class GitLabInstanceRunnersVerifyInfoBuilder {

    private String name;
    private String version;
    private String revision;
    private String platform;
    private String architecture;
    private String executor;
    private Map<String, Object> features;
    private GitLabInstanceRunnersVerifyInfoConfig config;
    private Map<String, Object> labels;

    private GitLabInstanceRunnersVerifyInfoBuilder() {}

    public static GitLabInstanceRunnersVerifyInfoBuilder builder() {
        return new GitLabInstanceRunnersVerifyInfoBuilder();
    }

    public static GitLabInstanceRunnersVerifyInfoBuilder builder(final GitLabInstanceRunnersVerifyInfo from) {
        return new GitLabInstanceRunnersVerifyInfoBuilder()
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

    public GitLabInstanceRunnersVerifyInfoBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabInstanceRunnersVerifyInfoBuilder version(final String version) {
        this.version = version;
        return this;
    }

    public GitLabInstanceRunnersVerifyInfoBuilder revision(final String revision) {
        this.revision = revision;
        return this;
    }

    public GitLabInstanceRunnersVerifyInfoBuilder platform(final String platform) {
        this.platform = platform;
        return this;
    }

    public GitLabInstanceRunnersVerifyInfoBuilder architecture(final String architecture) {
        this.architecture = architecture;
        return this;
    }

    public GitLabInstanceRunnersVerifyInfoBuilder executor(final String executor) {
        this.executor = executor;
        return this;
    }

    public GitLabInstanceRunnersVerifyInfoBuilder features(final Map<String, Object> features) {
        this.features = features;
        return this;
    }

    public GitLabInstanceRunnersVerifyInfoBuilder config(final GitLabInstanceRunnersVerifyInfoConfig config) {
        this.config = config;
        return this;
    }

    public GitLabInstanceRunnersVerifyInfoBuilder labels(final Map<String, Object> labels) {
        this.labels = labels;
        return this;
    }

    public GitLabInstanceRunnersVerifyInfo build() {
        return new GitLabInstanceRunnersVerifyInfo(name, version, revision, platform, architecture, executor, features, config, labels);
    }
}
