package io.github.piotr_janczukowicz.gitlab.api.runners;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabInstanceRunnersUpdatePayloadBuilder {

    private String description;
    private Boolean active;
    private Boolean paused;
    private List<String> tagList;
    private Boolean runUntagged;
    private Boolean locked;
    private GitLabInstanceRunnersUpdateAccessLevel accessLevel;
    private Integer maximumTimeout;
    private String maintenanceNote;

    private GitLabInstanceRunnersUpdatePayloadBuilder() {}

    public static GitLabInstanceRunnersUpdatePayloadBuilder builder() {
        return new GitLabInstanceRunnersUpdatePayloadBuilder();
    }

    public static GitLabInstanceRunnersUpdatePayloadBuilder builder(final GitLabInstanceRunnersUpdatePayload from) {
        return new GitLabInstanceRunnersUpdatePayloadBuilder()
                .description(from.description())
                .active(from.active())
                .paused(from.paused())
                .tagList(from.tagList())
                .runUntagged(from.runUntagged())
                .locked(from.locked())
                .accessLevel(from.accessLevel())
                .maximumTimeout(from.maximumTimeout())
                .maintenanceNote(from.maintenanceNote());
    }

    public GitLabInstanceRunnersUpdatePayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabInstanceRunnersUpdatePayloadBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabInstanceRunnersUpdatePayloadBuilder paused(final Boolean paused) {
        this.paused = paused;
        return this;
    }

    public GitLabInstanceRunnersUpdatePayloadBuilder tagList(final List<String> tagList) {
        this.tagList = tagList;
        return this;
    }

    public GitLabInstanceRunnersUpdatePayloadBuilder runUntagged(final Boolean runUntagged) {
        this.runUntagged = runUntagged;
        return this;
    }

    public GitLabInstanceRunnersUpdatePayloadBuilder locked(final Boolean locked) {
        this.locked = locked;
        return this;
    }

    public GitLabInstanceRunnersUpdatePayloadBuilder accessLevel(final GitLabInstanceRunnersUpdateAccessLevel accessLevel) {
        this.accessLevel = accessLevel;
        return this;
    }

    public GitLabInstanceRunnersUpdatePayloadBuilder maximumTimeout(final Integer maximumTimeout) {
        this.maximumTimeout = maximumTimeout;
        return this;
    }

    public GitLabInstanceRunnersUpdatePayloadBuilder maintenanceNote(final String maintenanceNote) {
        this.maintenanceNote = maintenanceNote;
        return this;
    }

    public GitLabInstanceRunnersUpdatePayload build() {
        return new GitLabInstanceRunnersUpdatePayload(description, active, paused, tagList, runUntagged, locked, accessLevel, maximumTimeout, maintenanceNote);
    }
}
