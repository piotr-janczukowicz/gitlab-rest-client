package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabEpicBaseEntityBuilder {

    private Long id;
    private Long iid;
    private String title;
    private String url;
    private Long groupId;
    private String humanReadableEndDate;
    private String humanReadableTimestamp;

    private GitLabEpicBaseEntityBuilder() {}

    public static GitLabEpicBaseEntityBuilder builder() {
        return new GitLabEpicBaseEntityBuilder();
    }

    public static GitLabEpicBaseEntityBuilder builder(final GitLabEpicBaseEntity from) {
        return new GitLabEpicBaseEntityBuilder()
                .id(from.id())
                .iid(from.iid())
                .title(from.title())
                .url(from.url())
                .groupId(from.groupId())
                .humanReadableEndDate(from.humanReadableEndDate())
                .humanReadableTimestamp(from.humanReadableTimestamp());
    }

    public GitLabEpicBaseEntityBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabEpicBaseEntityBuilder iid(final Long iid) {
        this.iid = iid;
        return this;
    }

    public GitLabEpicBaseEntityBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabEpicBaseEntityBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitLabEpicBaseEntityBuilder groupId(final Long groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabEpicBaseEntityBuilder humanReadableEndDate(final String humanReadableEndDate) {
        this.humanReadableEndDate = humanReadableEndDate;
        return this;
    }

    public GitLabEpicBaseEntityBuilder humanReadableTimestamp(final String humanReadableTimestamp) {
        this.humanReadableTimestamp = humanReadableTimestamp;
        return this;
    }

    public GitLabEpicBaseEntity build() {
        return new GitLabEpicBaseEntity(id, iid, title, url, groupId, humanReadableEndDate, humanReadableTimestamp);
    }
}
