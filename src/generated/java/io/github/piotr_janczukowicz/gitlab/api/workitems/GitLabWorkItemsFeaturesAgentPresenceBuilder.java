package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabUserBasic;

@Generated
public final class GitLabWorkItemsFeaturesAgentPresenceBuilder {

    private String sessionId;
    private String sessionWebPath;
    private String agentName;
    private String agentCatalogWebPath;
    private String sourceType;
    private String sourceLink;
    private GitLabWorkItemsFeaturesAgentPresenceTriggerSource triggerSource;
    private GitLabUserBasic user;
    private GitLabWorkItemsFeaturesAgentPresenceUserPermissions userPermissions;

    private GitLabWorkItemsFeaturesAgentPresenceBuilder() {}

    public static GitLabWorkItemsFeaturesAgentPresenceBuilder builder() {
        return new GitLabWorkItemsFeaturesAgentPresenceBuilder();
    }

    public static GitLabWorkItemsFeaturesAgentPresenceBuilder builder(final GitLabWorkItemsFeaturesAgentPresence from) {
        return new GitLabWorkItemsFeaturesAgentPresenceBuilder()
                .sessionId(from.sessionId())
                .sessionWebPath(from.sessionWebPath())
                .agentName(from.agentName())
                .agentCatalogWebPath(from.agentCatalogWebPath())
                .sourceType(from.sourceType())
                .sourceLink(from.sourceLink())
                .triggerSource(from.triggerSource())
                .user(from.user())
                .userPermissions(from.userPermissions());
    }

    public GitLabWorkItemsFeaturesAgentPresenceBuilder sessionId(final String sessionId) {
        this.sessionId = sessionId;
        return this;
    }

    public GitLabWorkItemsFeaturesAgentPresenceBuilder sessionWebPath(final String sessionWebPath) {
        this.sessionWebPath = sessionWebPath;
        return this;
    }

    public GitLabWorkItemsFeaturesAgentPresenceBuilder agentName(final String agentName) {
        this.agentName = agentName;
        return this;
    }

    public GitLabWorkItemsFeaturesAgentPresenceBuilder agentCatalogWebPath(final String agentCatalogWebPath) {
        this.agentCatalogWebPath = agentCatalogWebPath;
        return this;
    }

    public GitLabWorkItemsFeaturesAgentPresenceBuilder sourceType(final String sourceType) {
        this.sourceType = sourceType;
        return this;
    }

    public GitLabWorkItemsFeaturesAgentPresenceBuilder sourceLink(final String sourceLink) {
        this.sourceLink = sourceLink;
        return this;
    }

    public GitLabWorkItemsFeaturesAgentPresenceBuilder triggerSource(final GitLabWorkItemsFeaturesAgentPresenceTriggerSource triggerSource) {
        this.triggerSource = triggerSource;
        return this;
    }

    public GitLabWorkItemsFeaturesAgentPresenceBuilder user(final GitLabUserBasic user) {
        this.user = user;
        return this;
    }

    public GitLabWorkItemsFeaturesAgentPresenceBuilder userPermissions(final GitLabWorkItemsFeaturesAgentPresenceUserPermissions userPermissions) {
        this.userPermissions = userPermissions;
        return this;
    }

    public GitLabWorkItemsFeaturesAgentPresence build() {
        return new GitLabWorkItemsFeaturesAgentPresence(sessionId, sessionWebPath, agentName, agentCatalogWebPath, sourceType, sourceLink, triggerSource, user, userPermissions);
    }
}
