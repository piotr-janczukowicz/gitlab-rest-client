package io.github.piotr_janczukowicz.gitlab.api.codesnippets;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabVisibility;
import java.util.List;

@Generated
public final class GitLabCodeSnippetsCreatePayloadBuilder {

    private String title;
    private String description;
    private GitLabVisibility visibility;
    private List<GitLabCodeSnippetsCreateFile> files;
    private String content;
    private String fileName;

    private GitLabCodeSnippetsCreatePayloadBuilder() {}

    public static GitLabCodeSnippetsCreatePayloadBuilder builder() {
        return new GitLabCodeSnippetsCreatePayloadBuilder();
    }

    public static GitLabCodeSnippetsCreatePayloadBuilder builder(final GitLabCodeSnippetsCreatePayload from) {
        return new GitLabCodeSnippetsCreatePayloadBuilder()
                .title(from.title())
                .description(from.description())
                .visibility(from.visibility())
                .files(from.files())
                .content(from.content())
                .fileName(from.fileName());
    }

    public GitLabCodeSnippetsCreatePayloadBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabCodeSnippetsCreatePayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabCodeSnippetsCreatePayloadBuilder visibility(final GitLabVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitLabCodeSnippetsCreatePayloadBuilder files(final List<GitLabCodeSnippetsCreateFile> files) {
        this.files = files;
        return this;
    }

    public GitLabCodeSnippetsCreatePayloadBuilder content(final String content) {
        this.content = content;
        return this;
    }

    public GitLabCodeSnippetsCreatePayloadBuilder fileName(final String fileName) {
        this.fileName = fileName;
        return this;
    }

    public GitLabCodeSnippetsCreatePayload build() {
        return new GitLabCodeSnippetsCreatePayload(title, description, visibility, files, content, fileName);
    }
}
