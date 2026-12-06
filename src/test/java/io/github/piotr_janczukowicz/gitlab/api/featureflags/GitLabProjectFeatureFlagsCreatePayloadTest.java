package io.github.piotr_janczukowicz.gitlab.api.featureflags;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectFeatureFlagsCreatePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitLabProjectFeatureFlagsCreatePayloadBuilder builder =
                GitLabProjectFeatureFlagsCreatePayloadBuilder.builder(
                                FeatureFlagsCatalogFixtures.projectFeatureFlagsCreatePayload())
                        .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldCopyStrategies_whenSourceChanges() {
        final List<GitLabProjectFeatureFlagsCreateStrategy> source =
                new ArrayList<>(List.of(FeatureFlagsCatalogFixtures.projectFeatureFlagsCreateStrategy()));
        final GitLabProjectFeatureFlagsCreatePayload value = GitLabProjectFeatureFlagsCreatePayloadBuilder.builder(
                        FeatureFlagsCatalogFixtures.projectFeatureFlagsCreatePayload())
                .strategies(source)
                .build();

        source.clear();

        assertThat(value.strategies())
                .isEqualTo(List.of(FeatureFlagsCatalogFixtures.projectFeatureFlagsCreateStrategy()));
    }
}
