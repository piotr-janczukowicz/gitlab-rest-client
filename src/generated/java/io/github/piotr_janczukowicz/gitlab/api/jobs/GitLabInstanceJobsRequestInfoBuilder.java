package io.github.piotr_janczukowicz.gitlab.api.jobs;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class GitLabInstanceJobsRequestInfoBuilder {

    private String name;
    private String version;
    private String revision;
    private String platform;
    private String architecture;
    private String executor;
    private Map<String, Object> features;
    private GitLabInstanceJobsRequestInfoConfig config;
    private Map<String, Object> labels;

    private GitLabInstanceJobsRequestInfoBuilder() {}

    public static GitLabInstanceJobsRequestInfoBuilder builder() {
        return new GitLabInstanceJobsRequestInfoBuilder();
    }

    public static GitLabInstanceJobsRequestInfoBuilder builder(final GitLabInstanceJobsRequestInfo from) {
        return new GitLabInstanceJobsRequestInfoBuilder()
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

    public GitLabInstanceJobsRequestInfoBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabInstanceJobsRequestInfoBuilder version(final String version) {
        this.version = version;
        return this;
    }

    public GitLabInstanceJobsRequestInfoBuilder revision(final String revision) {
        this.revision = revision;
        return this;
    }

    public GitLabInstanceJobsRequestInfoBuilder platform(final String platform) {
        this.platform = platform;
        return this;
    }

    public GitLabInstanceJobsRequestInfoBuilder architecture(final String architecture) {
        this.architecture = architecture;
        return this;
    }

    public GitLabInstanceJobsRequestInfoBuilder executor(final String executor) {
        this.executor = executor;
        return this;
    }

    public GitLabInstanceJobsRequestInfoBuilder features(final Map<String, Object> features) {
        this.features = features;
        return this;
    }

    public GitLabInstanceJobsRequestInfoBuilder config(final GitLabInstanceJobsRequestInfoConfig config) {
        this.config = config;
        return this;
    }

    public GitLabInstanceJobsRequestInfoBuilder labels(final Map<String, Object> labels) {
        this.labels = labels;
        return this;
    }

    public GitLabInstanceJobsRequestInfo build() {
        return new GitLabInstanceJobsRequestInfo(name, version, revision, platform, architecture, executor, features, config, labels);
    }
}
