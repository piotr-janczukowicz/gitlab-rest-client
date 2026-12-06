package io.github.piotr_janczukowicz.gitlab.api.terraformstate;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectTerraformStateDeleteStateLockFilterTest {

    @Test
    void constructor_shouldRefuse_whenLockIdIsTooLong() {
        final GitLabProjectTerraformStateDeleteStateLockFilterBuilder builder =
                GitLabProjectTerraformStateDeleteStateLockFilterBuilder.builder(
                                GitLabProjectTerraformStateDeleteStateLockFilterBuilder.builder()
                                        .lockId("ID")
                                        .build())
                        .lockId("x".repeat(256));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenLockIdHasTheMaximumLength() {
        final GitLabProjectTerraformStateDeleteStateLockFilterBuilder builder =
                GitLabProjectTerraformStateDeleteStateLockFilterBuilder.builder(
                                GitLabProjectTerraformStateDeleteStateLockFilterBuilder.builder()
                                        .lockId("ID")
                                        .build())
                        .lockId("x".repeat(255));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabProjectTerraformStateDeleteStateLockFilter filter =
                GitLabProjectTerraformStateDeleteStateLockFilterBuilder.builder()
                        .lockId("ID")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("ID", "ID"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabProjectTerraformStateDeleteStateLockFilter filter =
                GitLabProjectTerraformStateDeleteStateLockFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
