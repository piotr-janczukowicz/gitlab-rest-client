package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectCreateSecurityScansSastPayloadBuilder {

    private String filePath;
    private String content;

    private GitLabProjectCreateSecurityScansSastPayloadBuilder() {}

    public static GitLabProjectCreateSecurityScansSastPayloadBuilder builder() {
        return new GitLabProjectCreateSecurityScansSastPayloadBuilder();
    }

    public static GitLabProjectCreateSecurityScansSastPayloadBuilder builder(final GitLabProjectCreateSecurityScansSastPayload from) {
        return new GitLabProjectCreateSecurityScansSastPayloadBuilder()
                .filePath(from.filePath())
                .content(from.content());
    }

    public GitLabProjectCreateSecurityScansSastPayloadBuilder filePath(final String filePath) {
        this.filePath = filePath;
        return this;
    }

    public GitLabProjectCreateSecurityScansSastPayloadBuilder content(final String content) {
        this.content = content;
        return this;
    }

    public GitLabProjectCreateSecurityScansSastPayload build() {
        return new GitLabProjectCreateSecurityScansSastPayload(filePath, content);
    }
}
