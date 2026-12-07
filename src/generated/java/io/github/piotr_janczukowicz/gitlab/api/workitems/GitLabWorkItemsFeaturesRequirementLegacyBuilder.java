package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkItemsFeaturesRequirementLegacyBuilder {

    private Long legacyIid;

    private GitLabWorkItemsFeaturesRequirementLegacyBuilder() {}

    public static GitLabWorkItemsFeaturesRequirementLegacyBuilder builder() {
        return new GitLabWorkItemsFeaturesRequirementLegacyBuilder();
    }

    public static GitLabWorkItemsFeaturesRequirementLegacyBuilder builder(final GitLabWorkItemsFeaturesRequirementLegacy from) {
        return new GitLabWorkItemsFeaturesRequirementLegacyBuilder()
                .legacyIid(from.legacyIid());
    }

    public GitLabWorkItemsFeaturesRequirementLegacyBuilder legacyIid(final Long legacyIid) {
        this.legacyIid = legacyIid;
        return this;
    }

    public GitLabWorkItemsFeaturesRequirementLegacy build() {
        return new GitLabWorkItemsFeaturesRequirementLegacy(legacyIid);
    }
}
