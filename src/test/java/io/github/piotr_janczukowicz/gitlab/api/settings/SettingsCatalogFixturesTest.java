package io.github.piotr_janczukowicz.gitlab.api.settings;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class SettingsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenApplicationSettingIsCopied() {
        final GitLabApplicationSetting fixture = SettingsCatalogFixtures.applicationSetting();

        assertThat(GitLabApplicationSettingBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenApplicationSettingAllowIsCopied() {
        final GitLabApplicationSettingAllow fixture = SettingsCatalogFixtures.applicationSettingAllow();

        assertThat(GitLabApplicationSettingAllowBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenApplicationSettingCiIsCopied() {
        final GitLabApplicationSettingCi fixture = SettingsCatalogFixtures.applicationSettingCi();

        assertThat(GitLabApplicationSettingCiBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenApplicationSettingContainerIsCopied() {
        final GitLabApplicationSettingContainer fixture = SettingsCatalogFixtures.applicationSettingContainer();

        assertThat(GitLabApplicationSettingContainerBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenApplicationSettingDefaultIsCopied() {
        final GitLabApplicationSettingDefault fixture = SettingsCatalogFixtures.applicationSettingDefault();

        assertThat(GitLabApplicationSettingDefaultBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenApplicationSettingDefaultBranchProtectionDefaultsIsCopied() {
        final GitLabApplicationSettingDefaultBranchProtectionDefaults fixture =
                SettingsCatalogFixtures.applicationSettingDefaultBranchProtectionDefaults();

        assertThat(GitLabApplicationSettingDefaultBranchProtectionDefaultsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenApplicationSettingDefaultBranchProtectionDefaultsAllowedToMergeIsCopied() {
        final GitLabApplicationSettingDefaultBranchProtectionDefaultsAllowedToMerge fixture =
                SettingsCatalogFixtures.applicationSettingDefaultBranchProtectionDefaultsAllowedToMerge();

        assertThat(GitLabApplicationSettingDefaultBranchProtectionDefaultsAllowedToMergeBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenApplicationSettingDefaultBranchProtectionDefaultsAllowedToPushIsCopied() {
        final GitLabApplicationSettingDefaultBranchProtectionDefaultsAllowedToPush fixture =
                SettingsCatalogFixtures.applicationSettingDefaultBranchProtectionDefaultsAllowedToPush();

        assertThat(GitLabApplicationSettingDefaultBranchProtectionDefaultsAllowedToPushBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenApplicationSettingDuoIsCopied() {
        final GitLabApplicationSettingDuo fixture = SettingsCatalogFixtures.applicationSettingDuo();

        assertThat(GitLabApplicationSettingDuoBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenApplicationSettingElasticsearchIsCopied() {
        final GitLabApplicationSettingElasticsearch fixture = SettingsCatalogFixtures.applicationSettingElasticsearch();

        assertThat(GitLabApplicationSettingElasticsearchBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenApplicationSettingExternalIsCopied() {
        final GitLabApplicationSettingExternal fixture = SettingsCatalogFixtures.applicationSettingExternal();

        assertThat(GitLabApplicationSettingExternalBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenApplicationSettingGlobalIsCopied() {
        final GitLabApplicationSettingGlobal fixture = SettingsCatalogFixtures.applicationSettingGlobal();

        assertThat(GitLabApplicationSettingGlobalBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenApplicationSettingGroupIsCopied() {
        final GitLabApplicationSettingGroup fixture = SettingsCatalogFixtures.applicationSettingGroup();

        assertThat(GitLabApplicationSettingGroupBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenApplicationSettingLockIsCopied() {
        final GitLabApplicationSettingLock fixture = SettingsCatalogFixtures.applicationSettingLock();

        assertThat(GitLabApplicationSettingLockBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenApplicationSettingMaxIsCopied() {
        final GitLabApplicationSettingMax fixture = SettingsCatalogFixtures.applicationSettingMax();

        assertThat(GitLabApplicationSettingMaxBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenApplicationSettingMergeIsCopied() {
        final GitLabApplicationSettingMerge fixture = SettingsCatalogFixtures.applicationSettingMerge();

        assertThat(GitLabApplicationSettingMergeBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenApplicationSettingOtherIsCopied() {
        final GitLabApplicationSettingOther fixture = SettingsCatalogFixtures.applicationSettingOther();

        assertThat(GitLabApplicationSettingOtherBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenApplicationSettingOtherAdditionalIsCopied() {
        final GitLabApplicationSettingOtherAdditional fixture =
                SettingsCatalogFixtures.applicationSettingOtherAdditional();

        assertThat(GitLabApplicationSettingOtherAdditionalBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenApplicationSettingOtherFurtherIsCopied() {
        final GitLabApplicationSettingOtherFurther fixture = SettingsCatalogFixtures.applicationSettingOtherFurther();

        assertThat(GitLabApplicationSettingOtherFurtherBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenApplicationSettingOtherMoreIsCopied() {
        final GitLabApplicationSettingOtherMore fixture = SettingsCatalogFixtures.applicationSettingOtherMore();

        assertThat(GitLabApplicationSettingOtherMoreBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenApplicationSettingPipelineIsCopied() {
        final GitLabApplicationSettingPipeline fixture = SettingsCatalogFixtures.applicationSettingPipeline();

        assertThat(GitLabApplicationSettingPipelineBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenApplicationSettingProjectIsCopied() {
        final GitLabApplicationSettingProject fixture = SettingsCatalogFixtures.applicationSettingProject();

        assertThat(GitLabApplicationSettingProjectBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenApplicationSettingRunnerIsCopied() {
        final GitLabApplicationSettingRunner fixture = SettingsCatalogFixtures.applicationSettingRunner();

        assertThat(GitLabApplicationSettingRunnerBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenApplicationSettingThrottleIsCopied() {
        final GitLabApplicationSettingThrottle fixture = SettingsCatalogFixtures.applicationSettingThrottle();

        assertThat(GitLabApplicationSettingThrottleBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenApplicationSettingUserIsCopied() {
        final GitLabApplicationSettingUser fixture = SettingsCatalogFixtures.applicationSettingUser();

        assertThat(GitLabApplicationSettingUserBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenApplicationSettingUsersIsCopied() {
        final GitLabApplicationSettingUsers fixture = SettingsCatalogFixtures.applicationSettingUsers();

        assertThat(GitLabApplicationSettingUsersBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenApplicationSettingZoektIsCopied() {
        final GitLabApplicationSettingZoekt fixture = SettingsCatalogFixtures.applicationSettingZoekt();

        assertThat(GitLabApplicationSettingZoektBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenElasticIndexSettingIsCopied() {
        final GitLabElasticIndexSetting fixture = SettingsCatalogFixtures.elasticIndexSetting();

        assertThat(GitLabElasticIndexSettingBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSettingsUpdateAllowIsCopied() {
        final GitLabSettingsUpdateAllow fixture = SettingsCatalogFixtures.settingsUpdateAllow();

        assertThat(GitLabSettingsUpdateAllowBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSettingsUpdateCiIsCopied() {
        final GitLabSettingsUpdateCi fixture = SettingsCatalogFixtures.settingsUpdateCi();

        assertThat(GitLabSettingsUpdateCiBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSettingsUpdateCodeDropdownCustomClientIsCopied() {
        final GitLabSettingsUpdateCodeDropdownCustomClient fixture =
                SettingsCatalogFixtures.settingsUpdateCodeDropdownCustomClient();

        assertThat(GitLabSettingsUpdateCodeDropdownCustomClientBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSettingsUpdateDefaultIsCopied() {
        final GitLabSettingsUpdateDefault fixture = SettingsCatalogFixtures.settingsUpdateDefault();

        assertThat(GitLabSettingsUpdateDefaultBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSettingsUpdateDefaultBranchProtectionDefaultsIsCopied() {
        final GitLabSettingsUpdateDefaultBranchProtectionDefaults fixture =
                SettingsCatalogFixtures.settingsUpdateDefaultBranchProtectionDefaults();

        assertThat(GitLabSettingsUpdateDefaultBranchProtectionDefaultsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSettingsUpdateDefaultBranchProtectionDefaultsAllowedToMergeIsCopied() {
        final GitLabSettingsUpdateDefaultBranchProtectionDefaultsAllowedToMerge fixture =
                SettingsCatalogFixtures.settingsUpdateDefaultBranchProtectionDefaultsAllowedToMerge();

        assertThat(GitLabSettingsUpdateDefaultBranchProtectionDefaultsAllowedToMergeBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSettingsUpdateDefaultBranchProtectionDefaultsAllowedToPushIsCopied() {
        final GitLabSettingsUpdateDefaultBranchProtectionDefaultsAllowedToPush fixture =
                SettingsCatalogFixtures.settingsUpdateDefaultBranchProtectionDefaultsAllowedToPush();

        assertThat(GitLabSettingsUpdateDefaultBranchProtectionDefaultsAllowedToPushBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSettingsUpdateDependencyManagementSettingsIsCopied() {
        final GitLabSettingsUpdateDependencyManagementSettings fixture =
                SettingsCatalogFixtures.settingsUpdateDependencyManagementSettings();

        assertThat(GitLabSettingsUpdateDependencyManagementSettingsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSettingsUpdateDuoIsCopied() {
        final GitLabSettingsUpdateDuo fixture = SettingsCatalogFixtures.settingsUpdateDuo();

        assertThat(GitLabSettingsUpdateDuoBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSettingsUpdateDuoNamespaceAccessRuleIsCopied() {
        final GitLabSettingsUpdateDuoNamespaceAccessRule fixture =
                SettingsCatalogFixtures.settingsUpdateDuoNamespaceAccessRule();

        assertThat(GitLabSettingsUpdateDuoNamespaceAccessRuleBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSettingsUpdateDuoNamespaceAccessRuleThroughNamespaceIsCopied() {
        final GitLabSettingsUpdateDuoNamespaceAccessRuleThroughNamespace fixture =
                SettingsCatalogFixtures.settingsUpdateDuoNamespaceAccessRuleThroughNamespace();

        assertThat(GitLabSettingsUpdateDuoNamespaceAccessRuleThroughNamespaceBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSettingsUpdateElasticsearchIsCopied() {
        final GitLabSettingsUpdateElasticsearch fixture = SettingsCatalogFixtures.settingsUpdateElasticsearch();

        assertThat(GitLabSettingsUpdateElasticsearchBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSettingsUpdateExternalIsCopied() {
        final GitLabSettingsUpdateExternal fixture = SettingsCatalogFixtures.settingsUpdateExternal();

        assertThat(GitLabSettingsUpdateExternalBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSettingsUpdateGlobalIsCopied() {
        final GitLabSettingsUpdateGlobal fixture = SettingsCatalogFixtures.settingsUpdateGlobal();

        assertThat(GitLabSettingsUpdateGlobalBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSettingsUpdateGroupIsCopied() {
        final GitLabSettingsUpdateGroup fixture = SettingsCatalogFixtures.settingsUpdateGroup();

        assertThat(GitLabSettingsUpdateGroupBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSettingsUpdateLockIsCopied() {
        final GitLabSettingsUpdateLock fixture = SettingsCatalogFixtures.settingsUpdateLock();

        assertThat(GitLabSettingsUpdateLockBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSettingsUpdateMaxIsCopied() {
        final GitLabSettingsUpdateMax fixture = SettingsCatalogFixtures.settingsUpdateMax();

        assertThat(GitLabSettingsUpdateMaxBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSettingsUpdateMergeIsCopied() {
        final GitLabSettingsUpdateMerge fixture = SettingsCatalogFixtures.settingsUpdateMerge();

        assertThat(GitLabSettingsUpdateMergeBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSettingsUpdateOtherIsCopied() {
        final GitLabSettingsUpdateOther fixture = SettingsCatalogFixtures.settingsUpdateOther();

        assertThat(GitLabSettingsUpdateOtherBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSettingsUpdateOtherAdditionalIsCopied() {
        final GitLabSettingsUpdateOtherAdditional fixture = SettingsCatalogFixtures.settingsUpdateOtherAdditional();

        assertThat(GitLabSettingsUpdateOtherAdditionalBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSettingsUpdateOtherFurtherIsCopied() {
        final GitLabSettingsUpdateOtherFurther fixture = SettingsCatalogFixtures.settingsUpdateOtherFurther();

        assertThat(GitLabSettingsUpdateOtherFurtherBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSettingsUpdateOtherMoreIsCopied() {
        final GitLabSettingsUpdateOtherMore fixture = SettingsCatalogFixtures.settingsUpdateOtherMore();

        assertThat(GitLabSettingsUpdateOtherMoreBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSettingsUpdatePayloadIsCopied() {
        final GitLabSettingsUpdatePayload fixture = SettingsCatalogFixtures.settingsUpdatePayload();

        assertThat(GitLabSettingsUpdatePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSettingsUpdatePipelineIsCopied() {
        final GitLabSettingsUpdatePipeline fixture = SettingsCatalogFixtures.settingsUpdatePipeline();

        assertThat(GitLabSettingsUpdatePipelineBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSettingsUpdateProjectIsCopied() {
        final GitLabSettingsUpdateProject fixture = SettingsCatalogFixtures.settingsUpdateProject();

        assertThat(GitLabSettingsUpdateProjectBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSettingsUpdateRunnerIsCopied() {
        final GitLabSettingsUpdateRunner fixture = SettingsCatalogFixtures.settingsUpdateRunner();

        assertThat(GitLabSettingsUpdateRunnerBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSettingsUpdateThrottleIsCopied() {
        final GitLabSettingsUpdateThrottle fixture = SettingsCatalogFixtures.settingsUpdateThrottle();

        assertThat(GitLabSettingsUpdateThrottleBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSettingsUpdateUserIsCopied() {
        final GitLabSettingsUpdateUser fixture = SettingsCatalogFixtures.settingsUpdateUser();

        assertThat(GitLabSettingsUpdateUserBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSettingsUpdateUsersIsCopied() {
        final GitLabSettingsUpdateUsers fixture = SettingsCatalogFixtures.settingsUpdateUsers();

        assertThat(GitLabSettingsUpdateUsersBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSettingsUpdateVscodeExtensionMarketplaceIsCopied() {
        final GitLabSettingsUpdateVscodeExtensionMarketplace fixture =
                SettingsCatalogFixtures.settingsUpdateVscodeExtensionMarketplace();

        assertThat(GitLabSettingsUpdateVscodeExtensionMarketplaceBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSettingsUpdateZoektIsCopied() {
        final GitLabSettingsUpdateZoekt fixture = SettingsCatalogFixtures.settingsUpdateZoekt();

        assertThat(GitLabSettingsUpdateZoektBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
