package io.github.piotr_janczukowicz.gitlab.api.runners;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceRunnersCreateInfoBuilder {

    private String name;
    private String version;
    private String revision;
    private String platform;
    private String architecture;

    private GitLabInstanceRunnersCreateInfoBuilder() {}

    public static GitLabInstanceRunnersCreateInfoBuilder builder() {
        return new GitLabInstanceRunnersCreateInfoBuilder();
    }

    public static GitLabInstanceRunnersCreateInfoBuilder builder(final GitLabInstanceRunnersCreateInfo from) {
        return new GitLabInstanceRunnersCreateInfoBuilder()
                .name(from.name())
                .version(from.version())
                .revision(from.revision())
                .platform(from.platform())
                .architecture(from.architecture());
    }

    public GitLabInstanceRunnersCreateInfoBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabInstanceRunnersCreateInfoBuilder version(final String version) {
        this.version = version;
        return this;
    }

    public GitLabInstanceRunnersCreateInfoBuilder revision(final String revision) {
        this.revision = revision;
        return this;
    }

    public GitLabInstanceRunnersCreateInfoBuilder platform(final String platform) {
        this.platform = platform;
        return this;
    }

    public GitLabInstanceRunnersCreateInfoBuilder architecture(final String architecture) {
        this.architecture = architecture;
        return this;
    }

    public GitLabInstanceRunnersCreateInfo build() {
        return new GitLabInstanceRunnersCreateInfo(name, version, revision, platform, architecture);
    }
}
