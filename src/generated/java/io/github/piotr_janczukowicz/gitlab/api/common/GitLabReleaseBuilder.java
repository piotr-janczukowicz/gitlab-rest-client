package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabReleaseBuilder {

    private String name;
    private String tagName;
    private String description;
    private Instant createdAt;
    private Instant releasedAt;
    private Boolean upcomingRelease;
    private String descriptionHtml;
    private GitLabUserBasic author;
    private GitLabCommit commit;
    private List<GitLabMilestoneWithStats> milestones;
    private String commitPath;
    private String tagPath;
    private GitLabReleaseAssets assets;
    private List<GitLabReleaseEvidence> evidences;
    private GitLabReleaseLinks links;
    private List<String> warnings;

    private GitLabReleaseBuilder() {}

    public static GitLabReleaseBuilder builder() {
        return new GitLabReleaseBuilder();
    }

    public static GitLabReleaseBuilder builder(final GitLabRelease from) {
        return new GitLabReleaseBuilder()
                .name(from.name())
                .tagName(from.tagName())
                .description(from.description())
                .createdAt(from.createdAt())
                .releasedAt(from.releasedAt())
                .upcomingRelease(from.upcomingRelease())
                .descriptionHtml(from.descriptionHtml())
                .author(from.author())
                .commit(from.commit())
                .milestones(from.milestones())
                .commitPath(from.commitPath())
                .tagPath(from.tagPath())
                .assets(from.assets())
                .evidences(from.evidences())
                .links(from.links())
                .warnings(from.warnings());
    }

    public GitLabReleaseBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabReleaseBuilder tagName(final String tagName) {
        this.tagName = tagName;
        return this;
    }

    public GitLabReleaseBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabReleaseBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabReleaseBuilder releasedAt(final Instant releasedAt) {
        this.releasedAt = releasedAt;
        return this;
    }

    public GitLabReleaseBuilder upcomingRelease(final Boolean upcomingRelease) {
        this.upcomingRelease = upcomingRelease;
        return this;
    }

    public GitLabReleaseBuilder descriptionHtml(final String descriptionHtml) {
        this.descriptionHtml = descriptionHtml;
        return this;
    }

    public GitLabReleaseBuilder author(final GitLabUserBasic author) {
        this.author = author;
        return this;
    }

    public GitLabReleaseBuilder commit(final GitLabCommit commit) {
        this.commit = commit;
        return this;
    }

    public GitLabReleaseBuilder milestones(final List<GitLabMilestoneWithStats> milestones) {
        this.milestones = milestones;
        return this;
    }

    public GitLabReleaseBuilder commitPath(final String commitPath) {
        this.commitPath = commitPath;
        return this;
    }

    public GitLabReleaseBuilder tagPath(final String tagPath) {
        this.tagPath = tagPath;
        return this;
    }

    public GitLabReleaseBuilder assets(final GitLabReleaseAssets assets) {
        this.assets = assets;
        return this;
    }

    public GitLabReleaseBuilder evidences(final List<GitLabReleaseEvidence> evidences) {
        this.evidences = evidences;
        return this;
    }

    public GitLabReleaseBuilder links(final GitLabReleaseLinks links) {
        this.links = links;
        return this;
    }

    public GitLabReleaseBuilder warnings(final List<String> warnings) {
        this.warnings = warnings;
        return this;
    }

    public GitLabRelease build() {
        return new GitLabRelease(name, tagName, description, createdAt, releasedAt, upcomingRelease, descriptionHtml, author, commit, milestones, commitPath, tagPath, assets, evidences, links, warnings);
    }
}
