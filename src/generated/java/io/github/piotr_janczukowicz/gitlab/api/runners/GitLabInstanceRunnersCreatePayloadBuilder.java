package io.github.piotr_janczukowicz.gitlab.api.runners;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabInstanceRunnersCreatePayloadBuilder {

    private String token;
    private String description;
    private String maintainerNote;
    private String maintenanceNote;
    private GitLabInstanceRunnersCreateInfo info;
    private Boolean active;
    private Boolean paused;
    private Boolean locked;
    private GitLabInstanceRunnersCreateAccessLevel accessLevel;
    private Boolean runUntagged;
    private List<String> tagList;
    private Integer maximumTimeout;

    private GitLabInstanceRunnersCreatePayloadBuilder() {}

    public static GitLabInstanceRunnersCreatePayloadBuilder builder() {
        return new GitLabInstanceRunnersCreatePayloadBuilder();
    }

    public static GitLabInstanceRunnersCreatePayloadBuilder builder(final GitLabInstanceRunnersCreatePayload from) {
        return new GitLabInstanceRunnersCreatePayloadBuilder()
                .token(from.token())
                .description(from.description())
                .maintainerNote(from.maintainerNote())
                .maintenanceNote(from.maintenanceNote())
                .info(from.info())
                .active(from.active())
                .paused(from.paused())
                .locked(from.locked())
                .accessLevel(from.accessLevel())
                .runUntagged(from.runUntagged())
                .tagList(from.tagList())
                .maximumTimeout(from.maximumTimeout());
    }

    public GitLabInstanceRunnersCreatePayloadBuilder token(final String token) {
        this.token = token;
        return this;
    }

    public GitLabInstanceRunnersCreatePayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabInstanceRunnersCreatePayloadBuilder maintainerNote(final String maintainerNote) {
        this.maintainerNote = maintainerNote;
        return this;
    }

    public GitLabInstanceRunnersCreatePayloadBuilder maintenanceNote(final String maintenanceNote) {
        this.maintenanceNote = maintenanceNote;
        return this;
    }

    public GitLabInstanceRunnersCreatePayloadBuilder info(final GitLabInstanceRunnersCreateInfo info) {
        this.info = info;
        return this;
    }

    public GitLabInstanceRunnersCreatePayloadBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabInstanceRunnersCreatePayloadBuilder paused(final Boolean paused) {
        this.paused = paused;
        return this;
    }

    public GitLabInstanceRunnersCreatePayloadBuilder locked(final Boolean locked) {
        this.locked = locked;
        return this;
    }

    public GitLabInstanceRunnersCreatePayloadBuilder accessLevel(final GitLabInstanceRunnersCreateAccessLevel accessLevel) {
        this.accessLevel = accessLevel;
        return this;
    }

    public GitLabInstanceRunnersCreatePayloadBuilder runUntagged(final Boolean runUntagged) {
        this.runUntagged = runUntagged;
        return this;
    }

    public GitLabInstanceRunnersCreatePayloadBuilder tagList(final List<String> tagList) {
        this.tagList = tagList;
        return this;
    }

    public GitLabInstanceRunnersCreatePayloadBuilder maximumTimeout(final Integer maximumTimeout) {
        this.maximumTimeout = maximumTimeout;
        return this;
    }

    public GitLabInstanceRunnersCreatePayload build() {
        return new GitLabInstanceRunnersCreatePayload(token, description, maintainerNote, maintenanceNote, info, active, paused, locked, accessLevel, runUntagged, tagList, maximumTimeout);
    }
}
