package io.github.piotr_janczukowicz.gitlab.api.conanv2distributions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabPackageConanRevisionBuilder {

    private String revision;
    private Instant time;

    private GitLabPackageConanRevisionBuilder() {}

    public static GitLabPackageConanRevisionBuilder builder() {
        return new GitLabPackageConanRevisionBuilder();
    }

    public static GitLabPackageConanRevisionBuilder builder(final GitLabPackageConanRevision from) {
        return new GitLabPackageConanRevisionBuilder()
                .revision(from.revision())
                .time(from.time());
    }

    public GitLabPackageConanRevisionBuilder revision(final String revision) {
        this.revision = revision;
        return this;
    }

    public GitLabPackageConanRevisionBuilder time(final Instant time) {
        this.time = time;
        return this;
    }

    public GitLabPackageConanRevision build() {
        return new GitLabPackageConanRevision(revision, time);
    }
}
