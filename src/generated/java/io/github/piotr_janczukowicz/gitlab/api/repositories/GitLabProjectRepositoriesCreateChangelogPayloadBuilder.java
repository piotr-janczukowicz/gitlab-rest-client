package io.github.piotr_janczukowicz.gitlab.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabProjectRepositoriesCreateChangelogPayloadBuilder {

    private String version;
    private String from;
    private String to;
    private Instant date;
    private String trailer;
    private String configFile;
    private String configFileRef;
    private String branch;
    private String file;
    private String message;

    private GitLabProjectRepositoriesCreateChangelogPayloadBuilder() {}

    public static GitLabProjectRepositoriesCreateChangelogPayloadBuilder builder() {
        return new GitLabProjectRepositoriesCreateChangelogPayloadBuilder();
    }

    public static GitLabProjectRepositoriesCreateChangelogPayloadBuilder builder(final GitLabProjectRepositoriesCreateChangelogPayload source) {
        return new GitLabProjectRepositoriesCreateChangelogPayloadBuilder()
                .version(source.version())
                .from(source.from())
                .to(source.to())
                .date(source.date())
                .trailer(source.trailer())
                .configFile(source.configFile())
                .configFileRef(source.configFileRef())
                .branch(source.branch())
                .file(source.file())
                .message(source.message());
    }

    public GitLabProjectRepositoriesCreateChangelogPayloadBuilder version(final String version) {
        this.version = version;
        return this;
    }

    public GitLabProjectRepositoriesCreateChangelogPayloadBuilder from(final String from) {
        this.from = from;
        return this;
    }

    public GitLabProjectRepositoriesCreateChangelogPayloadBuilder to(final String to) {
        this.to = to;
        return this;
    }

    public GitLabProjectRepositoriesCreateChangelogPayloadBuilder date(final Instant date) {
        this.date = date;
        return this;
    }

    public GitLabProjectRepositoriesCreateChangelogPayloadBuilder trailer(final String trailer) {
        this.trailer = trailer;
        return this;
    }

    public GitLabProjectRepositoriesCreateChangelogPayloadBuilder configFile(final String configFile) {
        this.configFile = configFile;
        return this;
    }

    public GitLabProjectRepositoriesCreateChangelogPayloadBuilder configFileRef(final String configFileRef) {
        this.configFileRef = configFileRef;
        return this;
    }

    public GitLabProjectRepositoriesCreateChangelogPayloadBuilder branch(final String branch) {
        this.branch = branch;
        return this;
    }

    public GitLabProjectRepositoriesCreateChangelogPayloadBuilder file(final String file) {
        this.file = file;
        return this;
    }

    public GitLabProjectRepositoriesCreateChangelogPayloadBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitLabProjectRepositoriesCreateChangelogPayload build() {
        return new GitLabProjectRepositoriesCreateChangelogPayload(version, from, to, date, trailer, configFile, configFileRef, branch, file, message);
    }
}
