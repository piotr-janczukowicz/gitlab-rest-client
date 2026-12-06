package io.github.piotr_janczukowicz.gitlab.api.terraformstate;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectTerraformStateCallStateFilterTest {

    @Test
    void constructor_shouldRefuse_whenLockIdIsTooLong() {
        final GitLabProjectTerraformStateCallStateFilterBuilder builder =
                GitLabProjectTerraformStateCallStateFilterBuilder.builder(
                                GitLabProjectTerraformStateCallStateFilterBuilder.builder()
                                        .lockId("ID")
                                        .build())
                        .lockId("x".repeat(256));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenLockIdHasTheMaximumLength() {
        final GitLabProjectTerraformStateCallStateFilterBuilder builder =
                GitLabProjectTerraformStateCallStateFilterBuilder.builder(
                                GitLabProjectTerraformStateCallStateFilterBuilder.builder()
                                        .lockId("ID")
                                        .build())
                        .lockId("x".repeat(255));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabProjectTerraformStateCallStateFilter filter =
                GitLabProjectTerraformStateCallStateFilterBuilder.builder()
                        .lockId("ID")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("ID", "ID"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabProjectTerraformStateCallStateFilter filter = GitLabProjectTerraformStateCallStateFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
