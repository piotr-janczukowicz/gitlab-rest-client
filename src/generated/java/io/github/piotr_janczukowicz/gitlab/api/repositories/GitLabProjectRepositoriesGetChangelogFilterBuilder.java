package io.github.piotr_janczukowicz.gitlab.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabProjectRepositoriesGetChangelogFilterBuilder {

    private String version;
    private String from;
    private String to;
    private Instant date;
    private String trailer;
    private String configFile;
    private String configFileRef;

    private GitLabProjectRepositoriesGetChangelogFilterBuilder() {}

    public static GitLabProjectRepositoriesGetChangelogFilterBuilder builder() {
        return new GitLabProjectRepositoriesGetChangelogFilterBuilder();
    }

    public static GitLabProjectRepositoriesGetChangelogFilterBuilder builder(final GitLabProjectRepositoriesGetChangelogFilter source) {
        return new GitLabProjectRepositoriesGetChangelogFilterBuilder()
                .version(source.version())
                .from(source.from())
                .to(source.to())
                .date(source.date())
                .trailer(source.trailer())
                .configFile(source.configFile())
                .configFileRef(source.configFileRef());
    }

    public GitLabProjectRepositoriesGetChangelogFilterBuilder version(final String version) {
        this.version = version;
        return this;
    }

    public GitLabProjectRepositoriesGetChangelogFilterBuilder from(final String from) {
        this.from = from;
        return this;
    }

    public GitLabProjectRepositoriesGetChangelogFilterBuilder to(final String to) {
        this.to = to;
        return this;
    }

    public GitLabProjectRepositoriesGetChangelogFilterBuilder date(final Instant date) {
        this.date = date;
        return this;
    }

    public GitLabProjectRepositoriesGetChangelogFilterBuilder trailer(final String trailer) {
        this.trailer = trailer;
        return this;
    }

    public GitLabProjectRepositoriesGetChangelogFilterBuilder configFile(final String configFile) {
        this.configFile = configFile;
        return this;
    }

    public GitLabProjectRepositoriesGetChangelogFilterBuilder configFileRef(final String configFileRef) {
        this.configFileRef = configFileRef;
        return this;
    }

    public GitLabProjectRepositoriesGetChangelogFilter build() {
        return new GitLabProjectRepositoriesGetChangelogFilter(version, from, to, date, trailer, configFile, configFileRef);
    }
}
