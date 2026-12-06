package io.github.piotr_janczukowicz.gitlab.api.linkedepics;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupLinkedEpicsCreatePayloadBuilder {

    private String targetGroupId;
    private long targetEpicIid;
    private GitLabGroupLinkedEpicsCreateLinkType linkType;

    private GitLabGroupLinkedEpicsCreatePayloadBuilder() {}

    public static GitLabGroupLinkedEpicsCreatePayloadBuilder builder() {
        return new GitLabGroupLinkedEpicsCreatePayloadBuilder();
    }

    public static GitLabGroupLinkedEpicsCreatePayloadBuilder builder(final GitLabGroupLinkedEpicsCreatePayload from) {
        return new GitLabGroupLinkedEpicsCreatePayloadBuilder()
                .targetGroupId(from.targetGroupId())
                .targetEpicIid(from.targetEpicIid())
                .linkType(from.linkType());
    }

    public GitLabGroupLinkedEpicsCreatePayloadBuilder targetGroupId(final String targetGroupId) {
        this.targetGroupId = targetGroupId;
        return this;
    }

    public GitLabGroupLinkedEpicsCreatePayloadBuilder targetEpicIid(final long targetEpicIid) {
        this.targetEpicIid = targetEpicIid;
        return this;
    }

    public GitLabGroupLinkedEpicsCreatePayloadBuilder linkType(final GitLabGroupLinkedEpicsCreateLinkType linkType) {
        this.linkType = linkType;
        return this;
    }

    public GitLabGroupLinkedEpicsCreatePayload build() {
        return new GitLabGroupLinkedEpicsCreatePayload(targetGroupId, targetEpicIid, linkType);
    }
}
