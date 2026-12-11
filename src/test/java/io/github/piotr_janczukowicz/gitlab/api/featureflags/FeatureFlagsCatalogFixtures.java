package io.github.piotr_janczukowicz.gitlab.api.featureflags;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import java.time.Instant;
import java.util.List;
import java.util.Map;

public final class FeatureFlagsCatalogFixtures {

    private FeatureFlagsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabFeature feature() {
        return GitLabFeatureBuilder.builder()
                .name("experimental_feature")
                .state("off")
                .gates(List.of(CommonCatalogFixtures.featureGate()))
                .definition(CommonCatalogFixtures.featureDefinition())
                .build();
    }

    public static GitLabFeatureFlag featureFlag() {
        return GitLabFeatureFlagBuilder.builder()
                .name("merge_train")
                .description("merge train feature flag")
                .active(true)
                .version("new_version_flag")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .strategies(List.of(featureFlagStrategy()))
                .build();
    }

    public static GitLabFeatureFlagBasicUserList featureFlagBasicUserList() {
        return GitLabFeatureFlagBasicUserListBuilder.builder()
                .id(3_000_000_000L)
                .iid(3_000_000_000L)
                .name("user_list")
                .userXids("user1,user2")
                .build();
    }

    public static GitLabFeatureFlagScope featureFlagScope() {
        return GitLabFeatureFlagScopeBuilder.builder()
                .id(3_000_000_000L)
                .environmentScope("production")
                .build();
    }

    public static GitLabFeatureFlagSettings featureFlagSettings() {
        return GitLabFeatureFlagSettingsBuilder.builder()
                .minimumRole("developer")
                .build();
    }

    public static GitLabFeatureFlagStrategy featureFlagStrategy() {
        return GitLabFeatureFlagStrategyBuilder.builder()
                .id(3_000_000_000L)
                .name("userWithId")
                .parameters(Map.of("key", "value"))
                .scopes(List.of(featureFlagScope()))
                .userList(featureFlagBasicUserList())
                .build();
    }

    public static GitLabInstanceFeatureFlagsCreatePayload instanceFeatureFlagsCreatePayload() {
        return GitLabInstanceFeatureFlagsCreatePayloadBuilder.builder()
                .value(GitLabInstanceFeatureFlagsCreateValue.of("text"))
                .key(GitLabInstanceFeatureFlagsCreateKey.PERCENTAGE_OF_ACTORS)
                .force(true)
                .build();
    }

    public static GitLabProjectFeatureFlagsCreatePayload projectFeatureFlagsCreatePayload() {
        return GitLabProjectFeatureFlagsCreatePayloadBuilder.builder()
                .name("name")
                .description("description")
                .active(true)
                .version("version")
                .strategies(List.of(projectFeatureFlagsCreateStrategy()))
                .build();
    }

    public static GitLabProjectFeatureFlagsCreateStrategy projectFeatureFlagsCreateStrategy() {
        return GitLabProjectFeatureFlagsCreateStrategyBuilder.builder()
                .name("name")
                .parameters(Map.of("key", "value"))
                .userListId(3_000_000_000L)
                .scopes(List.of(projectFeatureFlagsCreateStrategyScope()))
                .build();
    }

    public static GitLabProjectFeatureFlagsCreateStrategyScope projectFeatureFlagsCreateStrategyScope() {
        return GitLabProjectFeatureFlagsCreateStrategyScopeBuilder.builder()
                .environmentScope("environment_scope")
                .build();
    }

    public static GitLabProjectFeatureFlagsListFilter projectFeatureFlagsListFilter() {
        return GitLabProjectFeatureFlagsListFilterBuilder.builder()
                .scope(GitLabProjectFeatureFlagsListScope.ENABLED)
                .build();
    }

    public static GitLabProjectFeatureFlagsUpdateFeatureFlagsSettingPayload
            projectFeatureFlagsUpdateFeatureFlagsSettingPayload() {
        return GitLabProjectFeatureFlagsUpdateFeatureFlagsSettingPayloadBuilder.builder()
                .minimumRole(GitLabProjectFeatureFlagsUpdateFeatureFlagsSettingMinimumRole.NO_ONE_ALLOWED)
                .build();
    }

    public static GitLabProjectFeatureFlagsUpdatePayload projectFeatureFlagsUpdatePayload() {
        return GitLabProjectFeatureFlagsUpdatePayloadBuilder.builder()
                .name("name")
                .description("description")
                .active(true)
                .strategies(List.of(projectFeatureFlagsUpdateStrategy()))
                .build();
    }

    public static GitLabProjectFeatureFlagsUpdateStrategy projectFeatureFlagsUpdateStrategy() {
        return GitLabProjectFeatureFlagsUpdateStrategyBuilder.builder()
                .id(3_000_000_000L)
                .name("name")
                .parameters(Map.of("key", "value"))
                .userListId(3_000_000_000L)
                .destroy(true)
                .scopes(List.of(projectFeatureFlagsUpdateStrategyScope()))
                .build();
    }

    public static GitLabProjectFeatureFlagsUpdateStrategyScope projectFeatureFlagsUpdateStrategyScope() {
        return GitLabProjectFeatureFlagsUpdateStrategyScopeBuilder.builder()
                .id(3_000_000_000L)
                .environmentScope("environment_scope")
                .destroy(true)
                .build();
    }
}
