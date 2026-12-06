package io.github.piotr_janczukowicz.gitlab.api.discussions;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabNote;
import java.util.List;

@Generated
public final class GitLabDiscussionBuilder {

    private String id;
    private Boolean individualNote;
    private Boolean resolvable;
    private Boolean resolved;
    private List<GitLabNote> notes;

    private GitLabDiscussionBuilder() {}

    public static GitLabDiscussionBuilder builder() {
        return new GitLabDiscussionBuilder();
    }

    public static GitLabDiscussionBuilder builder(final GitLabDiscussion from) {
        return new GitLabDiscussionBuilder()
                .id(from.id())
                .individualNote(from.individualNote())
                .resolvable(from.resolvable())
                .resolved(from.resolved())
                .notes(from.notes());
    }

    public GitLabDiscussionBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabDiscussionBuilder individualNote(final Boolean individualNote) {
        this.individualNote = individualNote;
        return this;
    }

    public GitLabDiscussionBuilder resolvable(final Boolean resolvable) {
        this.resolvable = resolvable;
        return this;
    }

    public GitLabDiscussionBuilder resolved(final Boolean resolved) {
        this.resolved = resolved;
        return this;
    }

    public GitLabDiscussionBuilder notes(final List<GitLabNote> notes) {
        this.notes = notes;
        return this;
    }

    public GitLabDiscussion build() {
        return new GitLabDiscussion(id, individualNote, resolvable, resolved, notes);
    }
}
