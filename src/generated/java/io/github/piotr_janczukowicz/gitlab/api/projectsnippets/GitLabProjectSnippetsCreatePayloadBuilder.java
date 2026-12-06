package io.github.piotr_janczukowicz.gitlab.api.projectsnippets;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabVisibility;
import java.util.List;

@Generated
public final class GitLabProjectSnippetsCreatePayloadBuilder {

    private String title;
    private String description;
    private GitLabVisibility visibility;
    private List<GitLabProjectSnippetsCreateFile> files;
    private String content;
    private String fileName;

    private GitLabProjectSnippetsCreatePayloadBuilder() {}

    public static GitLabProjectSnippetsCreatePayloadBuilder builder() {
        return new GitLabProjectSnippetsCreatePayloadBuilder();
    }

    public static GitLabProjectSnippetsCreatePayloadBuilder builder(final GitLabProjectSnippetsCreatePayload from) {
        return new GitLabProjectSnippetsCreatePayloadBuilder()
                .title(from.title())
                .description(from.description())
                .visibility(from.visibility())
                .files(from.files())
                .content(from.content())
                .fileName(from.fileName());
    }

    public GitLabProjectSnippetsCreatePayloadBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabProjectSnippetsCreatePayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabProjectSnippetsCreatePayloadBuilder visibility(final GitLabVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitLabProjectSnippetsCreatePayloadBuilder files(final List<GitLabProjectSnippetsCreateFile> files) {
        this.files = files;
        return this;
    }

    public GitLabProjectSnippetsCreatePayloadBuilder content(final String content) {
        this.content = content;
        return this;
    }

    public GitLabProjectSnippetsCreatePayloadBuilder fileName(final String fileName) {
        this.fileName = fileName;
        return this;
    }

    public GitLabProjectSnippetsCreatePayload build() {
        return new GitLabProjectSnippetsCreatePayload(title, description, visibility, files, content, fileName);
    }
}
