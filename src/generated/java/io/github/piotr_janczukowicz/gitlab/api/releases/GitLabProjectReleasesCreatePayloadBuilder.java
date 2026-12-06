package io.github.piotr_janczukowicz.gitlab.api.releases;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabProjectReleasesCreatePayloadBuilder {

    private String tagName;
    private String tagMessage;
    private String name;
    private String description;
    private String ref;
    private GitLabProjectReleasesCreateAssets assets;
    private List<String> milestones;
    private GitLabProjectReleasesCreateMilestoneIds milestoneIds;
    private Instant releasedAt;
    private Boolean legacyCatalogPublish;

    private GitLabProjectReleasesCreatePayloadBuilder() {}

    public static GitLabProjectReleasesCreatePayloadBuilder builder() {
        return new GitLabProjectReleasesCreatePayloadBuilder();
    }

    public static GitLabProjectReleasesCreatePayloadBuilder builder(final GitLabProjectReleasesCreatePayload from) {
        return new GitLabProjectReleasesCreatePayloadBuilder()
                .tagName(from.tagName())
                .tagMessage(from.tagMessage())
                .name(from.name())
                .description(from.description())
                .ref(from.ref())
                .assets(from.assets())
                .milestones(from.milestones())
                .milestoneIds(from.milestoneIds())
                .releasedAt(from.releasedAt())
                .legacyCatalogPublish(from.legacyCatalogPublish());
    }

    public GitLabProjectReleasesCreatePayloadBuilder tagName(final String tagName) {
        this.tagName = tagName;
        return this;
    }

    public GitLabProjectReleasesCreatePayloadBuilder tagMessage(final String tagMessage) {
        this.tagMessage = tagMessage;
        return this;
    }

    public GitLabProjectReleasesCreatePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectReleasesCreatePayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabProjectReleasesCreatePayloadBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitLabProjectReleasesCreatePayloadBuilder assets(final GitLabProjectReleasesCreateAssets assets) {
        this.assets = assets;
        return this;
    }

    public GitLabProjectReleasesCreatePayloadBuilder milestones(final List<String> milestones) {
        this.milestones = milestones;
        return this;
    }

    public GitLabProjectReleasesCreatePayloadBuilder milestoneIds(final GitLabProjectReleasesCreateMilestoneIds milestoneIds) {
        this.milestoneIds = milestoneIds;
        return this;
    }

    public GitLabProjectReleasesCreatePayloadBuilder releasedAt(final Instant releasedAt) {
        this.releasedAt = releasedAt;
        return this;
    }

    public GitLabProjectReleasesCreatePayloadBuilder legacyCatalogPublish(final Boolean legacyCatalogPublish) {
        this.legacyCatalogPublish = legacyCatalogPublish;
        return this;
    }

    public GitLabProjectReleasesCreatePayload build() {
        return new GitLabProjectReleasesCreatePayload(tagName, tagMessage, name, description, ref, assets, milestones, milestoneIds, releasedAt, legacyCatalogPublish);
    }
}
