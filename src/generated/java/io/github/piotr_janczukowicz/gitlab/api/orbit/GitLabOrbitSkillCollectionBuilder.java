package io.github.piotr_janczukowicz.gitlab.api.orbit;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabOrbitSkillCollectionBuilder {

    private List<GitLabOrbitSkillSummary> skills;
    private String serverVersion;

    private GitLabOrbitSkillCollectionBuilder() {}

    public static GitLabOrbitSkillCollectionBuilder builder() {
        return new GitLabOrbitSkillCollectionBuilder();
    }

    public static GitLabOrbitSkillCollectionBuilder builder(final GitLabOrbitSkillCollection from) {
        return new GitLabOrbitSkillCollectionBuilder()
                .skills(from.skills())
                .serverVersion(from.serverVersion());
    }

    public GitLabOrbitSkillCollectionBuilder skills(final List<GitLabOrbitSkillSummary> skills) {
        this.skills = skills;
        return this;
    }

    public GitLabOrbitSkillCollectionBuilder serverVersion(final String serverVersion) {
        this.serverVersion = serverVersion;
        return this;
    }

    public GitLabOrbitSkillCollection build() {
        return new GitLabOrbitSkillCollection(skills, serverVersion);
    }
}
