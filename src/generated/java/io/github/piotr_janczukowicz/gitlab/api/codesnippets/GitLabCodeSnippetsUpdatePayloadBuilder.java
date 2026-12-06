package io.github.piotr_janczukowicz.gitlab.api.codesnippets;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabVisibility;
import java.util.List;

@Generated
public final class GitLabCodeSnippetsUpdatePayloadBuilder {

    private String content;
    private String description;
    private String fileName;
    private String title;
    private GitLabVisibility visibility;
    private List<GitLabCodeSnippetsUpdateFile> files;

    private GitLabCodeSnippetsUpdatePayloadBuilder() {}

    public static GitLabCodeSnippetsUpdatePayloadBuilder builder() {
        return new GitLabCodeSnippetsUpdatePayloadBuilder();
    }

    public static GitLabCodeSnippetsUpdatePayloadBuilder builder(final GitLabCodeSnippetsUpdatePayload from) {
        return new GitLabCodeSnippetsUpdatePayloadBuilder()
                .content(from.content())
                .description(from.description())
                .fileName(from.fileName())
                .title(from.title())
                .visibility(from.visibility())
                .files(from.files());
    }

    public GitLabCodeSnippetsUpdatePayloadBuilder content(final String content) {
        this.content = content;
        return this;
    }

    public GitLabCodeSnippetsUpdatePayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabCodeSnippetsUpdatePayloadBuilder fileName(final String fileName) {
        this.fileName = fileName;
        return this;
    }

    public GitLabCodeSnippetsUpdatePayloadBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabCodeSnippetsUpdatePayloadBuilder visibility(final GitLabVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitLabCodeSnippetsUpdatePayloadBuilder files(final List<GitLabCodeSnippetsUpdateFile> files) {
        this.files = files;
        return this;
    }

    public GitLabCodeSnippetsUpdatePayload build() {
        return new GitLabCodeSnippetsUpdatePayload(content, description, fileName, title, visibility, files);
    }
}
