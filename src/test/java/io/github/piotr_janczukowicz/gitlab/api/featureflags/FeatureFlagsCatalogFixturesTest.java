package io.github.piotr_janczukowicz.gitlab.api.featureflags;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class FeatureFlagsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenFeatureIsCopied() {
        final GitLabFeature fixture = FeatureFlagsCatalogFixtures.feature();

        assertThat(GitLabFeatureBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenFeatureFlagIsCopied() {
        final GitLabFeatureFlag fixture = FeatureFlagsCatalogFixtures.featureFlag();

        assertThat(GitLabFeatureFlagBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenFeatureFlagBasicUserListIsCopied() {
        final GitLabFeatureFlagBasicUserList fixture = FeatureFlagsCatalogFixtures.featureFlagBasicUserList();

        assertThat(GitLabFeatureFlagBasicUserListBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenFeatureFlagScopeIsCopied() {
        final GitLabFeatureFlagScope fixture = FeatureFlagsCatalogFixtures.featureFlagScope();

        assertThat(GitLabFeatureFlagScopeBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenFeatureFlagSettingsIsCopied() {
        final GitLabFeatureFlagSettings fixture = FeatureFlagsCatalogFixtures.featureFlagSettings();

        assertThat(GitLabFeatureFlagSettingsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenFeatureFlagStrategyIsCopied() {
        final GitLabFeatureFlagStrategy fixture = FeatureFlagsCatalogFixtures.featureFlagStrategy();

        assertThat(GitLabFeatureFlagStrategyBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceFeatureFlagsCreatePayloadIsCopied() {
        final GitLabInstanceFeatureFlagsCreatePayload fixture =
                FeatureFlagsCatalogFixtures.instanceFeatureFlagsCreatePayload();

        assertThat(GitLabInstanceFeatureFlagsCreatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectFeatureFlagsCreatePayloadIsCopied() {
        final GitLabProjectFeatureFlagsCreatePayload fixture =
                FeatureFlagsCatalogFixtures.projectFeatureFlagsCreatePayload();

        assertThat(GitLabProjectFeatureFlagsCreatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectFeatureFlagsCreateStrategyIsCopied() {
        final GitLabProjectFeatureFlagsCreateStrategy fixture =
                FeatureFlagsCatalogFixtures.projectFeatureFlagsCreateStrategy();

        assertThat(GitLabProjectFeatureFlagsCreateStrategyBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectFeatureFlagsCreateStrategyScopeIsCopied() {
        final GitLabProjectFeatureFlagsCreateStrategyScope fixture =
                FeatureFlagsCatalogFixtures.projectFeatureFlagsCreateStrategyScope();

        assertThat(GitLabProjectFeatureFlagsCreateStrategyScopeBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectFeatureFlagsListFilterIsCopied() {
        final GitLabProjectFeatureFlagsListFilter fixture = FeatureFlagsCatalogFixtures.projectFeatureFlagsListFilter();

        assertThat(GitLabProjectFeatureFlagsListFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectFeatureFlagsUpdateFeatureFlagsSettingPayloadIsCopied() {
        final GitLabProjectFeatureFlagsUpdateFeatureFlagsSettingPayload fixture =
                FeatureFlagsCatalogFixtures.projectFeatureFlagsUpdateFeatureFlagsSettingPayload();

        assertThat(GitLabProjectFeatureFlagsUpdateFeatureFlagsSettingPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectFeatureFlagsUpdatePayloadIsCopied() {
        final GitLabProjectFeatureFlagsUpdatePayload fixture =
                FeatureFlagsCatalogFixtures.projectFeatureFlagsUpdatePayload();

        assertThat(GitLabProjectFeatureFlagsUpdatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectFeatureFlagsUpdateStrategyIsCopied() {
        final GitLabProjectFeatureFlagsUpdateStrategy fixture =
                FeatureFlagsCatalogFixtures.projectFeatureFlagsUpdateStrategy();

        assertThat(GitLabProjectFeatureFlagsUpdateStrategyBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectFeatureFlagsUpdateStrategyScopeIsCopied() {
        final GitLabProjectFeatureFlagsUpdateStrategyScope fixture =
                FeatureFlagsCatalogFixtures.projectFeatureFlagsUpdateStrategyScope();

        assertThat(GitLabProjectFeatureFlagsUpdateStrategyScopeBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
