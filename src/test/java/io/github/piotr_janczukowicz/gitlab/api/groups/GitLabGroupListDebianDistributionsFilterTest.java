package io.github.piotr_janczukowicz.gitlab.api.groups;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupListDebianDistributionsFilterTest {

    @Test
    void constructor_shouldRefuse_whenCodenameDoesNotMatchThePattern() {
        final GitLabGroupListDebianDistributionsFilterBuilder builder =
                GitLabGroupListDebianDistributionsFilterBuilder.builder(
                                GitLabGroupListDebianDistributionsFilterBuilder.builder()
                                        .codename("codename")
                                        .suite("suite")
                                        .origin("origin")
                                        .label("label")
                                        .version("1.0-1")
                                        .description("description")
                                        .validTimeDurationSeconds(1)
                                        .components(List.of("component"))
                                        .architectures(List.of("architecture"))
                                        .build())
                        .codename("!");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("codename");
    }

    @Test
    void constructor_shouldRefuse_whenSuiteDoesNotMatchThePattern() {
        final GitLabGroupListDebianDistributionsFilterBuilder builder =
                GitLabGroupListDebianDistributionsFilterBuilder.builder(
                                GitLabGroupListDebianDistributionsFilterBuilder.builder()
                                        .codename("codename")
                                        .suite("suite")
                                        .origin("origin")
                                        .label("label")
                                        .version("1.0-1")
                                        .description("description")
                                        .validTimeDurationSeconds(1)
                                        .components(List.of("component"))
                                        .architectures(List.of("architecture"))
                                        .build())
                        .suite("!");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("suite");
    }

    @Test
    void constructor_shouldRefuse_whenOriginDoesNotMatchThePattern() {
        final GitLabGroupListDebianDistributionsFilterBuilder builder =
                GitLabGroupListDebianDistributionsFilterBuilder.builder(
                                GitLabGroupListDebianDistributionsFilterBuilder.builder()
                                        .codename("codename")
                                        .suite("suite")
                                        .origin("origin")
                                        .label("label")
                                        .version("1.0-1")
                                        .description("description")
                                        .validTimeDurationSeconds(1)
                                        .components(List.of("component"))
                                        .architectures(List.of("architecture"))
                                        .build())
                        .origin("!");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("origin");
    }

    @Test
    void constructor_shouldRefuse_whenLabelDoesNotMatchThePattern() {
        final GitLabGroupListDebianDistributionsFilterBuilder builder =
                GitLabGroupListDebianDistributionsFilterBuilder.builder(
                                GitLabGroupListDebianDistributionsFilterBuilder.builder()
                                        .codename("codename")
                                        .suite("suite")
                                        .origin("origin")
                                        .label("label")
                                        .version("1.0-1")
                                        .description("description")
                                        .validTimeDurationSeconds(1)
                                        .components(List.of("component"))
                                        .architectures(List.of("architecture"))
                                        .build())
                        .label("!");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("label");
    }

    @Test
    void constructor_shouldRefuse_whenVersionDoesNotMatchThePattern() {
        final GitLabGroupListDebianDistributionsFilterBuilder builder =
                GitLabGroupListDebianDistributionsFilterBuilder.builder(
                                GitLabGroupListDebianDistributionsFilterBuilder.builder()
                                        .codename("codename")
                                        .suite("suite")
                                        .origin("origin")
                                        .label("label")
                                        .version("1.0-1")
                                        .description("description")
                                        .validTimeDurationSeconds(1)
                                        .components(List.of("component"))
                                        .architectures(List.of("architecture"))
                                        .build())
                        .version("x");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("version");
    }

    @Test
    void constructor_shouldCopyComponents_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabGroupListDebianDistributionsFilter value = GitLabGroupListDebianDistributionsFilterBuilder.builder(
                        GitLabGroupListDebianDistributionsFilterBuilder.builder()
                                .codename("codename")
                                .suite("suite")
                                .origin("origin")
                                .label("label")
                                .version("1.0-1")
                                .description("description")
                                .validTimeDurationSeconds(1)
                                .components(List.of("component"))
                                .architectures(List.of("architecture"))
                                .build())
                .components(source)
                .build();

        source.clear();

        assertThat(value.components()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldCopyArchitectures_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabGroupListDebianDistributionsFilter value = GitLabGroupListDebianDistributionsFilterBuilder.builder(
                        GitLabGroupListDebianDistributionsFilterBuilder.builder()
                                .codename("codename")
                                .suite("suite")
                                .origin("origin")
                                .label("label")
                                .version("1.0-1")
                                .description("description")
                                .validTimeDurationSeconds(1)
                                .components(List.of("component"))
                                .architectures(List.of("architecture"))
                                .build())
                .architectures(source)
                .build();

        source.clear();

        assertThat(value.architectures()).isEqualTo(List.of("item-0"));
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabGroupListDebianDistributionsFilter filter =
                GitLabGroupListDebianDistributionsFilterBuilder.builder()
                        .codename("codename")
                        .suite("suite")
                        .origin("origin")
                        .label("label")
                        .version("1.0-1")
                        .description("description")
                        .validTimeDurationSeconds(1)
                        .components(List.of("component"))
                        .architectures(List.of("architecture"))
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("codename", "codename"),
                        Map.entry("suite", "suite"),
                        Map.entry("origin", "origin"),
                        Map.entry("label", "label"),
                        Map.entry("version", "1.0-1"),
                        Map.entry("description", "description"),
                        Map.entry("valid_time_duration_seconds", "1"),
                        Map.entry("components", "component"),
                        Map.entry("architectures", "architecture"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitLabGroupListDebianDistributionsFilter filter =
                GitLabGroupListDebianDistributionsFilterBuilder.builder()
                        .codename("codename")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("codename", "codename"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabGroupListDebianDistributionsFilter filter = GitLabGroupListDebianDistributionsFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }

    @Test
    void toQueryParameters_shouldJoinTheValues_whenComponentsHasTwo() {
        final GitLabGroupListDebianDistributionsFilter filter = GitLabGroupListDebianDistributionsFilterBuilder.builder(
                        GitLabGroupListDebianDistributionsFilter.empty())
                .components(List.of("a", "b"))
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsEntry("components", "a,b");
    }

    @Test
    void toQueryParameters_shouldJoinTheValues_whenArchitecturesHasTwo() {
        final GitLabGroupListDebianDistributionsFilter filter = GitLabGroupListDebianDistributionsFilterBuilder.builder(
                        GitLabGroupListDebianDistributionsFilter.empty())
                .architectures(List.of("a", "b"))
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsEntry("architectures", "a,b");
    }
}
