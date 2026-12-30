package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkItemsFeaturesAgentPresenceUserPermissionsBuilder {

    private Boolean readDuoWorkflow;

    private GitLabWorkItemsFeaturesAgentPresenceUserPermissionsBuilder() {}

    public static GitLabWorkItemsFeaturesAgentPresenceUserPermissionsBuilder builder() {
        return new GitLabWorkItemsFeaturesAgentPresenceUserPermissionsBuilder();
    }

    public static GitLabWorkItemsFeaturesAgentPresenceUserPermissionsBuilder builder(final GitLabWorkItemsFeaturesAgentPresenceUserPermissions from) {
        return new GitLabWorkItemsFeaturesAgentPresenceUserPermissionsBuilder()
                .readDuoWorkflow(from.readDuoWorkflow());
    }

    public GitLabWorkItemsFeaturesAgentPresenceUserPermissionsBuilder readDuoWorkflow(final Boolean readDuoWorkflow) {
        this.readDuoWorkflow = readDuoWorkflow;
        return this;
    }

    public GitLabWorkItemsFeaturesAgentPresenceUserPermissions build() {
        return new GitLabWorkItemsFeaturesAgentPresenceUserPermissions(readDuoWorkflow);
    }
}
