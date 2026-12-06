package io.github.piotr_janczukowicz.gitlab.api.releaselinks;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabReleaseLinkType;

@Generated
public final class GitLabProjectReleaseLinksCreatePayloadBuilder {

    private String name;
    private String url;
    private String directAssetPath;
    private String filepath;
    private GitLabReleaseLinkType linkType;

    private GitLabProjectReleaseLinksCreatePayloadBuilder() {}

    public static GitLabProjectReleaseLinksCreatePayloadBuilder builder() {
        return new GitLabProjectReleaseLinksCreatePayloadBuilder();
    }

    public static GitLabProjectReleaseLinksCreatePayloadBuilder builder(final GitLabProjectReleaseLinksCreatePayload from) {
        return new GitLabProjectReleaseLinksCreatePayloadBuilder()
                .name(from.name())
                .url(from.url())
                .directAssetPath(from.directAssetPath())
                .filepath(from.filepath())
                .linkType(from.linkType());
    }

    public GitLabProjectReleaseLinksCreatePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectReleaseLinksCreatePayloadBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabProjectReleaseLinksCreatePayloadBuilder directAssetPath(final String directAssetPath) {
        this.directAssetPath = directAssetPath;
        return this;
    }

    public GitLabProjectReleaseLinksCreatePayloadBuilder filepath(final String filepath) {
        this.filepath = filepath;
        return this;
    }

    public GitLabProjectReleaseLinksCreatePayloadBuilder linkType(final GitLabReleaseLinkType linkType) {
        this.linkType = linkType;
        return this;
    }

    public GitLabProjectReleaseLinksCreatePayload build() {
        return new GitLabProjectReleaseLinksCreatePayload(name, url, directAssetPath, filepath, linkType);
    }
}
