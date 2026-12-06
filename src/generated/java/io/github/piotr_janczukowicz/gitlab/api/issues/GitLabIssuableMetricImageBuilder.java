package io.github.piotr_janczukowicz.gitlab.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabIssuableMetricImageBuilder {

    private Long id;
    private Instant createdAt;
    private String filename;
    private String filePath;
    private String url;
    private String urlText;

    private GitLabIssuableMetricImageBuilder() {}

    public static GitLabIssuableMetricImageBuilder builder() {
        return new GitLabIssuableMetricImageBuilder();
    }

    public static GitLabIssuableMetricImageBuilder builder(final GitLabIssuableMetricImage from) {
        return new GitLabIssuableMetricImageBuilder()
                .id(from.id())
                .createdAt(from.createdAt())
                .filename(from.filename())
                .filePath(from.filePath())
                .url(from.url())
                .urlText(from.urlText());
    }

    public GitLabIssuableMetricImageBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabIssuableMetricImageBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabIssuableMetricImageBuilder filename(final String filename) {
        this.filename = filename;
        return this;
    }

    public GitLabIssuableMetricImageBuilder filePath(final String filePath) {
        this.filePath = filePath;
        return this;
    }

    public GitLabIssuableMetricImageBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabIssuableMetricImageBuilder urlText(final String urlText) {
        this.urlText = urlText;
        return this;
    }

    public GitLabIssuableMetricImage build() {
        return new GitLabIssuableMetricImage(id, createdAt, filename, filePath, url, urlText);
    }
}
