package io.github.piotr_janczukowicz.gitlab.api.projectcicdjobtokenscope;

public final class ProjectCiCdJobTokenScopeCatalogFixtures {

    private ProjectCiCdJobTokenScopeCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabGroupScopeLink groupScopeLink() {
        return GitLabGroupScopeLinkBuilder.builder()
                .sourceProjectId(3_000_000_000L)
                .targetGroupId(3_000_000_000L)
                .build();
    }

    public static GitLabProjectCiCdJobTokenScopeCreateAllowlistPayload
            projectCiCdJobTokenScopeCreateAllowlistPayload() {
        return GitLabProjectCiCdJobTokenScopeCreateAllowlistPayloadBuilder.builder()
                .targetProjectId(3_000_000_000L)
                .build();
    }

    public static GitLabProjectCiCdJobTokenScopeCreateGroupsAllowlistPayload
            projectCiCdJobTokenScopeCreateGroupsAllowlistPayload() {
        return GitLabProjectCiCdJobTokenScopeCreateGroupsAllowlistPayloadBuilder.builder()
                .targetGroupId(3_000_000_000L)
                .build();
    }

    public static GitLabProjectCiCdJobTokenScopeUpdatePayload projectCiCdJobTokenScopeUpdatePayload() {
        return GitLabProjectCiCdJobTokenScopeUpdatePayloadBuilder.builder()
                .enabled(true)
                .build();
    }

    public static GitLabProjectJobTokenScope projectJobTokenScope() {
        return GitLabProjectJobTokenScopeBuilder.builder()
                .inboundEnabled(true)
                .outboundEnabled(true)
                .build();
    }

    public static GitLabProjectScopeLink projectScopeLink() {
        return GitLabProjectScopeLinkBuilder.builder()
                .sourceProjectId(3_000_000_000L)
                .targetProjectId(3_000_000_000L)
                .build();
    }
}
