package io.github.piotr_janczukowicz.gitlab.api.containerregistryprotectiontagrules;

public final class ContainerRegistryProtectionTagRulesCatalogFixtures {

    private ContainerRegistryProtectionTagRulesCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabContainerTagRuleCreatePayload containerTagRuleCreatePayload() {
        return GitLabContainerTagRuleCreatePayloadBuilder.builder()
                .tagNamePattern("tag_name_pattern")
                .minimumAccessLevelForPush(GitLabContainerTagRuleCreateMinimumAccessLevelForPush.MAINTAINER)
                .minimumAccessLevelForDelete(GitLabContainerTagRuleCreateMinimumAccessLevelForDelete.MAINTAINER)
                .build();
    }

    public static GitLabContainerTagRuleUpdatePayload containerTagRuleUpdatePayload() {
        return GitLabContainerTagRuleUpdatePayloadBuilder.builder()
                .tagNamePattern("tag_name_pattern")
                .minimumAccessLevelForPush(GitLabContainerTagRuleUpdateMinimumAccessLevelForPush.MAINTAINER)
                .minimumAccessLevelForDelete(GitLabContainerTagRuleUpdateMinimumAccessLevelForDelete.MAINTAINER)
                .build();
    }

    public static GitLabProjectContainerRegistryProtectionTagRule projectContainerRegistryProtectionTagRule() {
        return GitLabProjectContainerRegistryProtectionTagRuleBuilder.builder()
                .id(3_000_000_000L)
                .projectId(3_000_000_000L)
                .tagNamePattern("v*-release")
                .minimumAccessLevelForPush("maintainer")
                .minimumAccessLevelForDelete("maintainer")
                .build();
    }
}
