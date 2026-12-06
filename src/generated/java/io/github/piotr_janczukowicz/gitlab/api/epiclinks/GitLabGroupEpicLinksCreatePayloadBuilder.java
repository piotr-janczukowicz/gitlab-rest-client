package io.github.piotr_janczukowicz.gitlab.api.epiclinks;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupEpicLinksCreatePayloadBuilder {

    private String title;
    private Boolean confidential;

    private GitLabGroupEpicLinksCreatePayloadBuilder() {}

    public static GitLabGroupEpicLinksCreatePayloadBuilder builder() {
        return new GitLabGroupEpicLinksCreatePayloadBuilder();
    }

    public static GitLabGroupEpicLinksCreatePayloadBuilder builder(final GitLabGroupEpicLinksCreatePayload from) {
        return new GitLabGroupEpicLinksCreatePayloadBuilder()
                .title(from.title())
                .confidential(from.confidential());
    }

    public GitLabGroupEpicLinksCreatePayloadBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabGroupEpicLinksCreatePayloadBuilder confidential(final Boolean confidential) {
        this.confidential = confidential;
        return this;
    }

    public GitLabGroupEpicLinksCreatePayload build() {
        return new GitLabGroupEpicLinksCreatePayload(title, confidential);
    }
}
