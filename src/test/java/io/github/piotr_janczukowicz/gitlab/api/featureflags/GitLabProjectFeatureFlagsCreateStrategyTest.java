package io.github.piotr_janczukowicz.gitlab.api.featureflags;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectFeatureFlagsCreateStrategyTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitLabProjectFeatureFlagsCreateStrategyBuilder builder =
                GitLabProjectFeatureFlagsCreateStrategyBuilder.builder(
                                FeatureFlagsCatalogFixtures.projectFeatureFlagsCreateStrategy())
                        .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldLeaveParametersNull_whenParametersIsNull() {
        final GitLabProjectFeatureFlagsCreateStrategy value = GitLabProjectFeatureFlagsCreateStrategyBuilder.builder(
                        FeatureFlagsCatalogFixtures.projectFeatureFlagsCreateStrategy())
                .parameters(null)
                .build();

        assertThat(value.parameters()).isNull();
    }

    @Test
    void constructor_shouldKeepANullValue_whenParametersHasOne() {
        final Map<String, Object> values = new HashMap<>();
        values.put("k", null);

        final GitLabProjectFeatureFlagsCreateStrategy value = GitLabProjectFeatureFlagsCreateStrategyBuilder.builder(
                        FeatureFlagsCatalogFixtures.projectFeatureFlagsCreateStrategy())
                .parameters(values)
                .build();

        assertThat(value.parameters()).containsEntry("k", null);
    }

    @Test
    void constructor_shouldCopyParameters_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final Map<String, Object> source = new HashMap<>(Map.of("key", nested));
        final GitLabProjectFeatureFlagsCreateStrategy value = GitLabProjectFeatureFlagsCreateStrategyBuilder.builder(
                        FeatureFlagsCatalogFixtures.projectFeatureFlagsCreateStrategy())
                .parameters(source)
                .build();

        source.clear();
        nested.clear();

        assertThat(value.parameters()).isEqualTo(Map.of("key", Map.of("key", "value")));
    }

    @Test
    void constructor_shouldCopyScopes_whenSourceChanges() {
        final List<GitLabProjectFeatureFlagsCreateStrategyScope> source =
                new ArrayList<>(List.of(FeatureFlagsCatalogFixtures.projectFeatureFlagsCreateStrategyScope()));
        final GitLabProjectFeatureFlagsCreateStrategy value = GitLabProjectFeatureFlagsCreateStrategyBuilder.builder(
                        FeatureFlagsCatalogFixtures.projectFeatureFlagsCreateStrategy())
                .scopes(source)
                .build();

        source.clear();

        assertThat(value.scopes())
                .isEqualTo(List.of(FeatureFlagsCatalogFixtures.projectFeatureFlagsCreateStrategyScope()));
    }
}
