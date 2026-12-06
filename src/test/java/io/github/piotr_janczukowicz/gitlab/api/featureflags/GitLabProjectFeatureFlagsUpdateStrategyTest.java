package io.github.piotr_janczukowicz.gitlab.api.featureflags;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectFeatureFlagsUpdateStrategyTest {

    @Test
    void constructor_shouldLeaveParametersNull_whenParametersIsNull() {
        final GitLabProjectFeatureFlagsUpdateStrategy value = GitLabProjectFeatureFlagsUpdateStrategyBuilder.builder(
                        FeatureFlagsCatalogFixtures.projectFeatureFlagsUpdateStrategy())
                .parameters(null)
                .build();

        assertThat(value.parameters()).isNull();
    }

    @Test
    void constructor_shouldKeepANullValue_whenParametersHasOne() {
        final Map<String, Object> values = new HashMap<>();
        values.put("k", null);

        final GitLabProjectFeatureFlagsUpdateStrategy value = GitLabProjectFeatureFlagsUpdateStrategyBuilder.builder(
                        FeatureFlagsCatalogFixtures.projectFeatureFlagsUpdateStrategy())
                .parameters(values)
                .build();

        assertThat(value.parameters()).containsEntry("k", null);
    }

    @Test
    void constructor_shouldCopyParameters_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final Map<String, Object> source = new HashMap<>(Map.of("key", nested));
        final GitLabProjectFeatureFlagsUpdateStrategy value = GitLabProjectFeatureFlagsUpdateStrategyBuilder.builder(
                        FeatureFlagsCatalogFixtures.projectFeatureFlagsUpdateStrategy())
                .parameters(source)
                .build();

        source.clear();
        nested.clear();

        assertThat(value.parameters()).isEqualTo(Map.of("key", Map.of("key", "value")));
    }

    @Test
    void constructor_shouldCopyScopes_whenSourceChanges() {
        final List<GitLabProjectFeatureFlagsUpdateStrategyScope> source =
                new ArrayList<>(List.of(FeatureFlagsCatalogFixtures.projectFeatureFlagsUpdateStrategyScope()));
        final GitLabProjectFeatureFlagsUpdateStrategy value = GitLabProjectFeatureFlagsUpdateStrategyBuilder.builder(
                        FeatureFlagsCatalogFixtures.projectFeatureFlagsUpdateStrategy())
                .scopes(source)
                .build();

        source.clear();

        assertThat(value.scopes())
                .isEqualTo(List.of(FeatureFlagsCatalogFixtures.projectFeatureFlagsUpdateStrategyScope()));
    }
}
