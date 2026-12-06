package io.github.piotr_janczukowicz.gitlab.api.unleash;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabUnleashCallClientFeaturesFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabUnleashCallClientFeaturesFilter filter = GitLabUnleashCallClientFeaturesFilterBuilder.builder()
                .instanceId("instance_id")
                .appName("app_name")
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("instance_id", "instance_id"), Map.entry("app_name", "app_name"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitLabUnleashCallClientFeaturesFilter filter = GitLabUnleashCallClientFeaturesFilterBuilder.builder()
                .instanceId("instance_id")
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("instance_id", "instance_id"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabUnleashCallClientFeaturesFilter filter = GitLabUnleashCallClientFeaturesFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
