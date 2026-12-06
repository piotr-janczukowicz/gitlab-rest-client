package io.github.piotr_janczukowicz.gitlab.api.orbit;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabOrbitSkillSummaryBuilder {

    private String name;
    private String version;
    private String compatibility;
    private String description;

    private GitLabOrbitSkillSummaryBuilder() {}

    public static GitLabOrbitSkillSummaryBuilder builder() {
        return new GitLabOrbitSkillSummaryBuilder();
    }

    public static GitLabOrbitSkillSummaryBuilder builder(final GitLabOrbitSkillSummary from) {
        return new GitLabOrbitSkillSummaryBuilder()
                .name(from.name())
                .version(from.version())
                .compatibility(from.compatibility())
                .description(from.description());
    }

    public GitLabOrbitSkillSummaryBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabOrbitSkillSummaryBuilder version(final String version) {
        this.version = version;
        return this;
    }

    public GitLabOrbitSkillSummaryBuilder compatibility(final String compatibility) {
        this.compatibility = compatibility;
        return this;
    }

    public GitLabOrbitSkillSummaryBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabOrbitSkillSummary build() {
        return new GitLabOrbitSkillSummary(name, version, compatibility, description);
    }
}
