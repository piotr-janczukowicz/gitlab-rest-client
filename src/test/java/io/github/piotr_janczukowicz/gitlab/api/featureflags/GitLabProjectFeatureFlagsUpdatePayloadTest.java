package io.github.piotr_janczukowicz.gitlab.api.featureflags;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectFeatureFlagsUpdatePayloadTest {

    @Test
    void constructor_shouldCopyStrategies_whenSourceChanges() {
        final List<GitLabProjectFeatureFlagsUpdateStrategy> source =
                new ArrayList<>(List.of(FeatureFlagsCatalogFixtures.projectFeatureFlagsUpdateStrategy()));
        final GitLabProjectFeatureFlagsUpdatePayload value = GitLabProjectFeatureFlagsUpdatePayloadBuilder.builder(
                        FeatureFlagsCatalogFixtures.projectFeatureFlagsUpdatePayload())
                .strategies(source)
                .build();

        source.clear();

        assertThat(value.strategies())
                .isEqualTo(List.of(FeatureFlagsCatalogFixtures.projectFeatureFlagsUpdateStrategy()));
    }
}
