package io.github.piotr_janczukowicz.gitlab.api.groups;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GroupsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenAiSettingsIsCopied() {
        final GitLabAiSettings fixture = GroupsCatalogFixtures.aiSettings();

        assertThat(GitLabAiSettingsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBillableMemberIsCopied() {
        final GitLabBillableMember fixture = GroupsCatalogFixtures.billableMember();

        assertThat(GitLabBillableMemberBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenClusterGroupIsCopied() {
        final GitLabClusterGroup fixture = GroupsCatalogFixtures.clusterGroup();

        assertThat(GitLabClusterGroupBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupApprovalRuleIsCopied() {
        final GitLabGroupApprovalRule fixture = GroupsCatalogFixtures.groupApprovalRule();

        assertThat(GitLabGroupApprovalRuleBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupClusterUserCreatePayloadIsCopied() {
        final GitLabGroupClusterUserCreatePayload fixture = GroupsCatalogFixtures.groupClusterUserCreatePayload();

        assertThat(GitLabGroupClusterUserCreatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupClusterUserCreatePlatformKubernetesAttributesIsCopied() {
        final GitLabGroupClusterUserCreatePlatformKubernetesAttributes fixture =
                GroupsCatalogFixtures.groupClusterUserCreatePlatformKubernetesAttributes();

        assertThat(GitLabGroupClusterUserCreatePlatformKubernetesAttributesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupCreateAiSettingsAttributesIsCopied() {
        final GitLabGroupCreateAiSettingsAttributes fixture = GroupsCatalogFixtures.groupCreateAiSettingsAttributes();

        assertThat(GitLabGroupCreateAiSettingsAttributesBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupCreateApprovalRulePayloadIsCopied() {
        final GitLabGroupCreateApprovalRulePayload fixture = GroupsCatalogFixtures.groupCreateApprovalRulePayload();

        assertThat(GitLabGroupCreateApprovalRulePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupCreateDebianDistributionPayloadIsCopied() {
        final GitLabGroupCreateDebianDistributionPayload fixture =
                GroupsCatalogFixtures.groupCreateDebianDistributionPayload();

        assertThat(GitLabGroupCreateDebianDistributionPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupCreateDefaultBranchProtectionDefaultsIsCopied() {
        final GitLabGroupCreateDefaultBranchProtectionDefaults fixture =
                GroupsCatalogFixtures.groupCreateDefaultBranchProtectionDefaults();

        assertThat(GitLabGroupCreateDefaultBranchProtectionDefaultsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupCreateDefaultBranchProtectionDefaultsAllowedToMergeIsCopied() {
        final GitLabGroupCreateDefaultBranchProtectionDefaultsAllowedToMerge fixture =
                GroupsCatalogFixtures.groupCreateDefaultBranchProtectionDefaultsAllowedToMerge();

        assertThat(GitLabGroupCreateDefaultBranchProtectionDefaultsAllowedToMergeBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupCreateDefaultBranchProtectionDefaultsAllowedToPushIsCopied() {
        final GitLabGroupCreateDefaultBranchProtectionDefaultsAllowedToPush fixture =
                GroupsCatalogFixtures.groupCreateDefaultBranchProtectionDefaultsAllowedToPush();

        assertThat(GitLabGroupCreateDefaultBranchProtectionDefaultsAllowedToPushBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupCreateDependencyListExportPayloadIsCopied() {
        final GitLabGroupCreateDependencyListExportPayload fixture =
                GroupsCatalogFixtures.groupCreateDependencyListExportPayload();

        assertThat(GitLabGroupCreateDependencyListExportPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupCreateFoundationalAgentsStatuseIsCopied() {
        final GitLabGroupCreateFoundationalAgentsStatuse fixture =
                GroupsCatalogFixtures.groupCreateFoundationalAgentsStatuse();

        assertThat(GitLabGroupCreateFoundationalAgentsStatuseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupCreatePayloadIsCopied() {
        final GitLabGroupCreatePayload fixture = GroupsCatalogFixtures.groupCreatePayload();

        assertThat(GitLabGroupCreatePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupCreateRepositoryStorageMovePayloadIsCopied() {
        final GitLabGroupCreateRepositoryStorageMovePayload fixture =
                GroupsCatalogFixtures.groupCreateRepositoryStorageMovePayload();

        assertThat(GitLabGroupCreateRepositoryStorageMovePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupDeleteDebianDistributionFilterIsCopied() {
        final GitLabGroupDeleteDebianDistributionFilter fixture =
                GroupsCatalogFixtures.groupDeleteDebianDistributionFilter();

        assertThat(GitLabGroupDeleteDebianDistributionFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupDeleteManageResourceAccessTokenFilterIsCopied() {
        final GitLabGroupDeleteManageResourceAccessTokenFilter fixture =
                GroupsCatalogFixtures.groupDeleteManageResourceAccessTokenFilter();

        assertThat(GitLabGroupDeleteManageResourceAccessTokenFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupDetailIsCopied() {
        final GitLabGroupDetail fixture = GroupsCatalogFixtures.groupDetail();

        assertThat(GitLabGroupDetailBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupDetailDefaultBranchProtectionDefaultsIsCopied() {
        final GitLabGroupDetailDefaultBranchProtectionDefaults fixture =
                GroupsCatalogFixtures.groupDetailDefaultBranchProtectionDefaults();

        assertThat(GitLabGroupDetailDefaultBranchProtectionDefaultsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupDetailDefaultBranchProtectionDefaultsAllowedToMergeIsCopied() {
        final GitLabGroupDetailDefaultBranchProtectionDefaultsAllowedToMerge fixture =
                GroupsCatalogFixtures.groupDetailDefaultBranchProtectionDefaultsAllowedToMerge();

        assertThat(GitLabGroupDetailDefaultBranchProtectionDefaultsAllowedToMergeBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupDetailDefaultBranchProtectionDefaultsAllowedToPushIsCopied() {
        final GitLabGroupDetailDefaultBranchProtectionDefaultsAllowedToPush fixture =
                GroupsCatalogFixtures.groupDetailDefaultBranchProtectionDefaultsAllowedToPush();

        assertThat(GitLabGroupDetailDefaultBranchProtectionDefaultsAllowedToPushBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupDetailStatisticsIsCopied() {
        final GitLabGroupDetailStatistics fixture = GroupsCatalogFixtures.groupDetailStatistics();

        assertThat(GitLabGroupDetailStatisticsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupGetFilterIsCopied() {
        final GitLabGroupGetFilter fixture = GroupsCatalogFixtures.groupGetFilter();

        assertThat(GitLabGroupGetFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupGetPackagesNugetQueryFilterIsCopied() {
        final GitLabGroupGetPackagesNugetQueryFilter fixture = GroupsCatalogFixtures.groupGetPackagesNugetQueryFilter();

        assertThat(GitLabGroupGetPackagesNugetQueryFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupListAuditEventsFilterIsCopied() {
        final GitLabGroupListAuditEventsFilter fixture = GroupsCatalogFixtures.groupListAuditEventsFilter();

        assertThat(GitLabGroupListAuditEventsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupListBillableMembersFilterIsCopied() {
        final GitLabGroupListBillableMembersFilter fixture = GroupsCatalogFixtures.groupListBillableMembersFilter();

        assertThat(GitLabGroupListBillableMembersFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupListDebianDistributionsFilterIsCopied() {
        final GitLabGroupListDebianDistributionsFilter fixture =
                GroupsCatalogFixtures.groupListDebianDistributionsFilter();

        assertThat(GitLabGroupListDebianDistributionsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupListDescendantGroupsFilterIsCopied() {
        final GitLabGroupListDescendantGroupsFilter fixture = GroupsCatalogFixtures.groupListDescendantGroupsFilter();

        assertThat(GitLabGroupListDescendantGroupsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupListFilterIsCopied() {
        final GitLabGroupListFilter fixture = GroupsCatalogFixtures.groupListFilter();

        assertThat(GitLabGroupListFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupListGroupFilterIsCopied() {
        final GitLabGroupListGroupFilter fixture = GroupsCatalogFixtures.groupListGroupFilter();

        assertThat(GitLabGroupListGroupFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupListInvitedGroupsFilterIsCopied() {
        final GitLabGroupListInvitedGroupsFilter fixture = GroupsCatalogFixtures.groupListInvitedGroupsFilter();

        assertThat(GitLabGroupListInvitedGroupsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupListManagePersonalAccessTokensFilterIsCopied() {
        final GitLabGroupListManagePersonalAccessTokensFilter fixture =
                GroupsCatalogFixtures.groupListManagePersonalAccessTokensFilter();

        assertThat(GitLabGroupListManagePersonalAccessTokensFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupListManageResourceAccessTokensFilterIsCopied() {
        final GitLabGroupListManageResourceAccessTokensFilter fixture =
                GroupsCatalogFixtures.groupListManageResourceAccessTokensFilter();

        assertThat(GitLabGroupListManageResourceAccessTokensFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupListManageSshKeysFilterIsCopied() {
        final GitLabGroupListManageSshKeysFilter fixture = GroupsCatalogFixtures.groupListManageSshKeysFilter();

        assertThat(GitLabGroupListManageSshKeysFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupListPackagesFilterIsCopied() {
        final GitLabGroupListPackagesFilter fixture = GroupsCatalogFixtures.groupListPackagesFilter();

        assertThat(GitLabGroupListPackagesFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupListProjectsFilterIsCopied() {
        final GitLabGroupListProjectsFilter fixture = GroupsCatalogFixtures.groupListProjectsFilter();

        assertThat(GitLabGroupListProjectsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupListProjectsSharedFilterIsCopied() {
        final GitLabGroupListProjectsSharedFilter fixture = GroupsCatalogFixtures.groupListProjectsSharedFilter();

        assertThat(GitLabGroupListProjectsSharedFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupListProvisionedUsersFilterIsCopied() {
        final GitLabGroupListProvisionedUsersFilter fixture = GroupsCatalogFixtures.groupListProvisionedUsersFilter();

        assertThat(GitLabGroupListProvisionedUsersFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupListRunnersFilterIsCopied() {
        final GitLabGroupListRunnersFilter fixture = GroupsCatalogFixtures.groupListRunnersFilter();

        assertThat(GitLabGroupListRunnersFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupListSamlUsersFilterIsCopied() {
        final GitLabGroupListSamlUsersFilter fixture = GroupsCatalogFixtures.groupListSamlUsersFilter();

        assertThat(GitLabGroupListSamlUsersFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupListSharedFilterIsCopied() {
        final GitLabGroupListSharedFilter fixture = GroupsCatalogFixtures.groupListSharedFilter();

        assertThat(GitLabGroupListSharedFilterBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupListTransferLocationsFilterIsCopied() {
        final GitLabGroupListTransferLocationsFilter fixture = GroupsCatalogFixtures.groupListTransferLocationsFilter();

        assertThat(GitLabGroupListTransferLocationsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupRotateManagePersonalAccessTokenPayloadIsCopied() {
        final GitLabGroupRotateManagePersonalAccessTokenPayload fixture =
                GroupsCatalogFixtures.groupRotateManagePersonalAccessTokenPayload();

        assertThat(GitLabGroupRotateManagePersonalAccessTokenPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupRotateManageResourceAccessTokenPayloadIsCopied() {
        final GitLabGroupRotateManageResourceAccessTokenPayload fixture =
                GroupsCatalogFixtures.groupRotateManageResourceAccessTokenPayload();

        assertThat(GitLabGroupRotateManageResourceAccessTokenPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupSharePayloadIsCopied() {
        final GitLabGroupSharePayload fixture = GroupsCatalogFixtures.groupSharePayload();

        assertThat(GitLabGroupSharePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupTransferPayloadIsCopied() {
        final GitLabGroupTransferPayload fixture = GroupsCatalogFixtures.groupTransferPayload();

        assertThat(GitLabGroupTransferPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupTransferToOrganizationPayloadIsCopied() {
        final GitLabGroupTransferToOrganizationPayload fixture =
                GroupsCatalogFixtures.groupTransferToOrganizationPayload();

        assertThat(GitLabGroupTransferToOrganizationPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupUpdateAiSettingsAttributesIsCopied() {
        final GitLabGroupUpdateAiSettingsAttributes fixture = GroupsCatalogFixtures.groupUpdateAiSettingsAttributes();

        assertThat(GitLabGroupUpdateAiSettingsAttributesBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupUpdateApprovalRulePayloadIsCopied() {
        final GitLabGroupUpdateApprovalRulePayload fixture = GroupsCatalogFixtures.groupUpdateApprovalRulePayload();

        assertThat(GitLabGroupUpdateApprovalRulePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupUpdateClusterPayloadIsCopied() {
        final GitLabGroupUpdateClusterPayload fixture = GroupsCatalogFixtures.groupUpdateClusterPayload();

        assertThat(GitLabGroupUpdateClusterPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupUpdateClusterPlatformKubernetesAttributesIsCopied() {
        final GitLabGroupUpdateClusterPlatformKubernetesAttributes fixture =
                GroupsCatalogFixtures.groupUpdateClusterPlatformKubernetesAttributes();

        assertThat(GitLabGroupUpdateClusterPlatformKubernetesAttributesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupUpdateDebianDistributionPayloadIsCopied() {
        final GitLabGroupUpdateDebianDistributionPayload fixture =
                GroupsCatalogFixtures.groupUpdateDebianDistributionPayload();

        assertThat(GitLabGroupUpdateDebianDistributionPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupUpdateDefaultBranchProtectionDefaultsIsCopied() {
        final GitLabGroupUpdateDefaultBranchProtectionDefaults fixture =
                GroupsCatalogFixtures.groupUpdateDefaultBranchProtectionDefaults();

        assertThat(GitLabGroupUpdateDefaultBranchProtectionDefaultsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupUpdateDefaultBranchProtectionDefaultsAllowedToMergeIsCopied() {
        final GitLabGroupUpdateDefaultBranchProtectionDefaultsAllowedToMerge fixture =
                GroupsCatalogFixtures.groupUpdateDefaultBranchProtectionDefaultsAllowedToMerge();

        assertThat(GitLabGroupUpdateDefaultBranchProtectionDefaultsAllowedToMergeBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupUpdateDefaultBranchProtectionDefaultsAllowedToPushIsCopied() {
        final GitLabGroupUpdateDefaultBranchProtectionDefaultsAllowedToPush fixture =
                GroupsCatalogFixtures.groupUpdateDefaultBranchProtectionDefaultsAllowedToPush();

        assertThat(GitLabGroupUpdateDefaultBranchProtectionDefaultsAllowedToPushBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupUpdateDuoNamespaceAccessRuleIsCopied() {
        final GitLabGroupUpdateDuoNamespaceAccessRule fixture =
                GroupsCatalogFixtures.groupUpdateDuoNamespaceAccessRule();

        assertThat(GitLabGroupUpdateDuoNamespaceAccessRuleBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupUpdateDuoNamespaceAccessRuleThroughNamespaceIsCopied() {
        final GitLabGroupUpdateDuoNamespaceAccessRuleThroughNamespace fixture =
                GroupsCatalogFixtures.groupUpdateDuoNamespaceAccessRuleThroughNamespace();

        assertThat(GitLabGroupUpdateDuoNamespaceAccessRuleThroughNamespaceBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupUpdateFoundationalAgentsStatuseIsCopied() {
        final GitLabGroupUpdateFoundationalAgentsStatuse fixture =
                GroupsCatalogFixtures.groupUpdateFoundationalAgentsStatuse();

        assertThat(GitLabGroupUpdateFoundationalAgentsStatuseBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupUpdatePayloadIsCopied() {
        final GitLabGroupUpdatePayload fixture = GroupsCatalogFixtures.groupUpdatePayload();

        assertThat(GitLabGroupUpdatePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupUpdateSamlPayloadIsCopied() {
        final GitLabGroupUpdateSamlPayload fixture = GroupsCatalogFixtures.groupUpdateSamlPayload();

        assertThat(GitLabGroupUpdateSamlPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupUpdateScimPayloadIsCopied() {
        final GitLabGroupUpdateScimPayload fixture = GroupsCatalogFixtures.groupUpdateScimPayload();

        assertThat(GitLabGroupUpdateScimPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSshKeyWithUserIdIsCopied() {
        final GitLabSshKeyWithUserId fixture = GroupsCatalogFixtures.sshKeyWithUserId();

        assertThat(GitLabSshKeyWithUserIdBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
