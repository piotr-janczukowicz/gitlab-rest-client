package io.github.piotr_janczukowicz.gitlab.api.conanv2distributions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectConanV2DistributionsCallV2ConansSearchFilterTest {

    @Test
    void constructor_shouldRefuseNull_whenQIsNull() {
        final GitLabProjectConanV2DistributionsCallV2ConansSearchFilterBuilder builder =
                GitLabProjectConanV2DistributionsCallV2ConansSearchFilterBuilder.builder(
                                GitLabProjectConanV2DistributionsCallV2ConansSearchFilterBuilder.builder()
                                        .q("q")
                                        .ignorecase(true)
                                        .build())
                        .q(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("q");
    }

    @Test
    void constructor_shouldRefuseBlank_whenQIsBlank() {
        final GitLabProjectConanV2DistributionsCallV2ConansSearchFilterBuilder builder =
                GitLabProjectConanV2DistributionsCallV2ConansSearchFilterBuilder.builder(
                                GitLabProjectConanV2DistributionsCallV2ConansSearchFilterBuilder.builder()
                                        .q("q")
                                        .ignorecase(true)
                                        .build())
                        .q(" ");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("q");
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabProjectConanV2DistributionsCallV2ConansSearchFilter filter =
                GitLabProjectConanV2DistributionsCallV2ConansSearchFilterBuilder.builder()
                        .q("q")
                        .ignorecase(true)
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("q", "q"), Map.entry("ignorecase", "true"));
    }

    @Test
    void toQueryParameters_shouldHoldOnlyTheRequiredParameters_whenBuiltWithOf() {
        final GitLabProjectConanV2DistributionsCallV2ConansSearchFilter filter =
                GitLabProjectConanV2DistributionsCallV2ConansSearchFilter.of("q");

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("q", "q"));
    }
}
