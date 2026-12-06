package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.Map;

@Generated
public final class GitLabWebHookLogBuilder {

    private Long id;
    private String url;
    private String trigger;
    private Map<String, Object> requestHeaders;
    private Map<String, Object> requestData;
    private Map<String, Object> responseHeaders;
    private String responseBody;
    private Double executionDuration;
    private String responseStatus;
    private Instant createdAt;

    private GitLabWebHookLogBuilder() {}

    public static GitLabWebHookLogBuilder builder() {
        return new GitLabWebHookLogBuilder();
    }

    public static GitLabWebHookLogBuilder builder(final GitLabWebHookLog from) {
        return new GitLabWebHookLogBuilder()
                .id(from.id())
                .url(from.url())
                .trigger(from.trigger())
                .requestHeaders(from.requestHeaders())
                .requestData(from.requestData())
                .responseHeaders(from.responseHeaders())
                .responseBody(from.responseBody())
                .executionDuration(from.executionDuration())
                .responseStatus(from.responseStatus())
                .createdAt(from.createdAt());
    }

    public GitLabWebHookLogBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabWebHookLogBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabWebHookLogBuilder trigger(final String trigger) {
        this.trigger = trigger;
        return this;
    }

    public GitLabWebHookLogBuilder requestHeaders(final Map<String, Object> requestHeaders) {
        this.requestHeaders = requestHeaders;
        return this;
    }

    public GitLabWebHookLogBuilder requestData(final Map<String, Object> requestData) {
        this.requestData = requestData;
        return this;
    }

    public GitLabWebHookLogBuilder responseHeaders(final Map<String, Object> responseHeaders) {
        this.responseHeaders = responseHeaders;
        return this;
    }

    public GitLabWebHookLogBuilder responseBody(final String responseBody) {
        this.responseBody = responseBody;
        return this;
    }

    public GitLabWebHookLogBuilder executionDuration(final Double executionDuration) {
        this.executionDuration = executionDuration;
        return this;
    }

    public GitLabWebHookLogBuilder responseStatus(final String responseStatus) {
        this.responseStatus = responseStatus;
        return this;
    }

    public GitLabWebHookLogBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabWebHookLog build() {
        return new GitLabWebHookLog(id, url, trigger, requestHeaders, requestData, responseHeaders, responseBody, executionDuration, responseStatus, createdAt);
    }
}
