package io.github.piotr_janczukowicz.gitlab.api.releases;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabProjectReleasesUpdatePayloadBuilder {

    private String name;
    private String description;
    private Instant releasedAt;
    private List<String> milestones;
    private GitLabProjectReleasesUpdateMilestoneIds milestoneIds;

    private GitLabProjectReleasesUpdatePayloadBuilder() {}

    public static GitLabProjectReleasesUpdatePayloadBuilder builder() {
        return new GitLabProjectReleasesUpdatePayloadBuilder();
    }

    public static GitLabProjectReleasesUpdatePayloadBuilder builder(final GitLabProjectReleasesUpdatePayload from) {
        return new GitLabProjectReleasesUpdatePayloadBuilder()
                .name(from.name())
                .description(from.description())
                .releasedAt(from.releasedAt())
                .milestones(from.milestones())
                .milestoneIds(from.milestoneIds());
    }

    public GitLabProjectReleasesUpdatePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectReleasesUpdatePayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabProjectReleasesUpdatePayloadBuilder releasedAt(final Instant releasedAt) {
        this.releasedAt = releasedAt;
        return this;
    }

    public GitLabProjectReleasesUpdatePayloadBuilder milestones(final List<String> milestones) {
        this.milestones = milestones;
        return this;
    }

    public GitLabProjectReleasesUpdatePayloadBuilder milestoneIds(final GitLabProjectReleasesUpdateMilestoneIds milestoneIds) {
        this.milestoneIds = milestoneIds;
        return this;
    }

    public GitLabProjectReleasesUpdatePayload build() {
        return new GitLabProjectReleasesUpdatePayload(name, description, releasedAt, milestones, milestoneIds);
    }
}
