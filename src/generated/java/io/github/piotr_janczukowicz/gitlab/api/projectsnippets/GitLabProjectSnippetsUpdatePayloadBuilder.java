package io.github.piotr_janczukowicz.gitlab.api.projectsnippets;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabVisibility;
import java.util.List;

@Generated
public final class GitLabProjectSnippetsUpdatePayloadBuilder {

    private String content;
    private String description;
    private String fileName;
    private String title;
    private GitLabVisibility visibility;
    private List<GitLabProjectSnippetsUpdateFile> files;

    private GitLabProjectSnippetsUpdatePayloadBuilder() {}

    public static GitLabProjectSnippetsUpdatePayloadBuilder builder() {
        return new GitLabProjectSnippetsUpdatePayloadBuilder();
    }

    public static GitLabProjectSnippetsUpdatePayloadBuilder builder(final GitLabProjectSnippetsUpdatePayload from) {
        return new GitLabProjectSnippetsUpdatePayloadBuilder()
                .content(from.content())
                .description(from.description())
                .fileName(from.fileName())
                .title(from.title())
                .visibility(from.visibility())
                .files(from.files());
    }

    public GitLabProjectSnippetsUpdatePayloadBuilder content(final String content) {
        this.content = content;
        return this;
    }

    public GitLabProjectSnippetsUpdatePayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabProjectSnippetsUpdatePayloadBuilder fileName(final String fileName) {
        this.fileName = fileName;
        return this;
    }

    public GitLabProjectSnippetsUpdatePayloadBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabProjectSnippetsUpdatePayloadBuilder visibility(final GitLabVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitLabProjectSnippetsUpdatePayloadBuilder files(final List<GitLabProjectSnippetsUpdateFile> files) {
        this.files = files;
        return this;
    }

    public GitLabProjectSnippetsUpdatePayload build() {
        return new GitLabProjectSnippetsUpdatePayload(content, description, fileName, title, visibility, files);
    }
}
