package io.github.piotr_janczukowicz.gitlab.api.releaselinks;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabReleaseLinkType;

@Generated
public final class GitLabProjectReleaseLinksUpdatePayloadBuilder {

    private String name;
    private String url;
    private String directAssetPath;
    private String filepath;
    private GitLabReleaseLinkType linkType;

    private GitLabProjectReleaseLinksUpdatePayloadBuilder() {}

    public static GitLabProjectReleaseLinksUpdatePayloadBuilder builder() {
        return new GitLabProjectReleaseLinksUpdatePayloadBuilder();
    }

    public static GitLabProjectReleaseLinksUpdatePayloadBuilder builder(final GitLabProjectReleaseLinksUpdatePayload from) {
        return new GitLabProjectReleaseLinksUpdatePayloadBuilder()
                .name(from.name())
                .url(from.url())
                .directAssetPath(from.directAssetPath())
                .filepath(from.filepath())
                .linkType(from.linkType());
    }

    public GitLabProjectReleaseLinksUpdatePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectReleaseLinksUpdatePayloadBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabProjectReleaseLinksUpdatePayloadBuilder directAssetPath(final String directAssetPath) {
        this.directAssetPath = directAssetPath;
        return this;
    }

    public GitLabProjectReleaseLinksUpdatePayloadBuilder filepath(final String filepath) {
        this.filepath = filepath;
        return this;
    }

    public GitLabProjectReleaseLinksUpdatePayloadBuilder linkType(final GitLabReleaseLinkType linkType) {
        this.linkType = linkType;
        return this;
    }

    public GitLabProjectReleaseLinksUpdatePayload build() {
        return new GitLabProjectReleaseLinksUpdatePayload(name, url, directAssetPath, filepath, linkType);
    }
}
