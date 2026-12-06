package io.github.piotr_janczukowicz.gitlab.api.terraformstate;

public final class TerraformStateCatalogFixtures {

    private TerraformStateCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabProjectTerraformStateCallStateFilter projectTerraformStateCallStateFilter() {
        return GitLabProjectTerraformStateCallStateFilterBuilder.builder()
                .lockId("ID")
                .build();
    }

    public static GitLabProjectTerraformStateCreateStateLockPayload projectTerraformStateCreateStateLockPayload() {
        return GitLabProjectTerraformStateCreateStateLockPayloadBuilder.builder()
                .id("ID")
                .operation("Operation")
                .info("Info")
                .who("Who")
                .version("Version")
                .created("Created")
                .path("Path")
                .build();
    }

    public static GitLabProjectTerraformStateDeleteStateLockFilter projectTerraformStateDeleteStateLockFilter() {
        return GitLabProjectTerraformStateDeleteStateLockFilterBuilder.builder()
                .lockId("ID")
                .build();
    }

    public static GitLabProjectTerraformStateRuleCreatePayload projectTerraformStateRuleCreatePayload() {
        return GitLabProjectTerraformStateRuleCreatePayloadBuilder.builder()
                .stateName("state_name")
                .minimumAccessLevelForWrite(GitLabProjectTerraformStateRuleCreateMinimumAccessLevelForWrite.DEVELOPER)
                .allowedFrom(GitLabProjectTerraformStateRuleCreateAllowedFrom.ANYWHERE)
                .build();
    }

    public static GitLabProjectTerraformStateRuleUpdatePayload projectTerraformStateRuleUpdatePayload() {
        return GitLabProjectTerraformStateRuleUpdatePayloadBuilder.builder()
                .stateName("state_name")
                .minimumAccessLevelForWrite(GitLabProjectTerraformStateRuleUpdateMinimumAccessLevelForWrite.DEVELOPER)
                .allowedFrom(GitLabProjectTerraformStateRuleUpdateAllowedFrom.ANYWHERE)
                .build();
    }

    public static GitLabTerraformStateProtectionRule terraformStateProtectionRule() {
        return GitLabTerraformStateProtectionRuleBuilder.builder()
                .id(3_000_000_000L)
                .projectId(3_000_000_000L)
                .stateName("production")
                .minimumAccessLevelForWrite("maintainer")
                .allowedFrom("ci_only")
                .build();
    }
}
