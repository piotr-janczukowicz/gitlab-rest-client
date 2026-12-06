package io.github.piotr_janczukowicz.gitlab.api.alertmanagementalerts;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabMetricImageBuilder {

    private Long id;
    private Instant createdAt;
    private String filename;
    private String filePath;
    private String url;
    private String urlText;

    private GitLabMetricImageBuilder() {}

    public static GitLabMetricImageBuilder builder() {
        return new GitLabMetricImageBuilder();
    }

    public static GitLabMetricImageBuilder builder(final GitLabMetricImage from) {
        return new GitLabMetricImageBuilder()
                .id(from.id())
                .createdAt(from.createdAt())
                .filename(from.filename())
                .filePath(from.filePath())
                .url(from.url())
                .urlText(from.urlText());
    }

    public GitLabMetricImageBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabMetricImageBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabMetricImageBuilder filename(final String filename) {
        this.filename = filename;
        return this;
    }

    public GitLabMetricImageBuilder filePath(final String filePath) {
        this.filePath = filePath;
        return this;
    }

    public GitLabMetricImageBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabMetricImageBuilder urlText(final String urlText) {
        this.urlText = urlText;
        return this;
    }

    public GitLabMetricImage build() {
        return new GitLabMetricImage(id, createdAt, filename, filePath, url, urlText);
    }
}
