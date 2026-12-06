package io.github.piotr_janczukowicz.gitlab.api.protectedcontainerregistry;

public final class ProtectedContainerRegistryCatalogFixtures {

    private ProtectedContainerRegistryCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabContainerRegistryRuleCreatePayload containerRegistryRuleCreatePayload() {
        return GitLabContainerRegistryRuleCreatePayloadBuilder.builder()
                .repositoryPathPattern("repository_path_pattern")
                .minimumAccessLevelForPush(GitLabContainerRegistryRuleCreateMinimumAccessLevelForPush.MAINTAINER)
                .build();
    }

    public static GitLabContainerRegistryRuleUpdatePayload containerRegistryRuleUpdatePayload() {
        return GitLabContainerRegistryRuleUpdatePayloadBuilder.builder()
                .repositoryPathPattern("repository_path_pattern")
                .minimumAccessLevelForPush(GitLabContainerRegistryRuleUpdateMinimumAccessLevelForPush.MAINTAINER)
                .minimumAccessLevelForDelete(GitLabContainerRegistryRuleUpdateMinimumAccessLevelForDelete.MAINTAINER)
                .build();
    }

    public static GitLabProjectContainerRegistryProtectionRule projectContainerRegistryProtectionRule() {
        return GitLabProjectContainerRegistryProtectionRuleBuilder.builder()
                .id(3_000_000_000L)
                .projectId(3_000_000_000L)
                .repositoryPathPattern("flightjs/flight0")
                .minimumAccessLevelForPush("maintainer")
                .minimumAccessLevelForDelete("maintainer")
                .build();
    }
}
