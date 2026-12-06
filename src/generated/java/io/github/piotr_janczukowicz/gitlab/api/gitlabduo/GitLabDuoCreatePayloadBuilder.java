package io.github.piotr_janczukowicz.gitlab.api.gitlabduo;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class GitLabDuoCreatePayloadBuilder {

    private String diffs;
    private String mrTitle;
    private String mrDescription;
    private Map<String, Object> filesContent;

    private GitLabDuoCreatePayloadBuilder() {}

    public static GitLabDuoCreatePayloadBuilder builder() {
        return new GitLabDuoCreatePayloadBuilder();
    }

    public static GitLabDuoCreatePayloadBuilder builder(final GitLabDuoCreatePayload from) {
        return new GitLabDuoCreatePayloadBuilder()
                .diffs(from.diffs())
                .mrTitle(from.mrTitle())
                .mrDescription(from.mrDescription())
                .filesContent(from.filesContent());
    }

    public GitLabDuoCreatePayloadBuilder diffs(final String diffs) {
        this.diffs = diffs;
        return this;
    }

    public GitLabDuoCreatePayloadBuilder mrTitle(final String mrTitle) {
        this.mrTitle = mrTitle;
        return this;
    }

    public GitLabDuoCreatePayloadBuilder mrDescription(final String mrDescription) {
        this.mrDescription = mrDescription;
        return this;
    }

    public GitLabDuoCreatePayloadBuilder filesContent(final Map<String, Object> filesContent) {
        this.filesContent = filesContent;
        return this;
    }

    public GitLabDuoCreatePayload build() {
        return new GitLabDuoCreatePayload(diffs, mrTitle, mrDescription, filesContent);
    }
}
