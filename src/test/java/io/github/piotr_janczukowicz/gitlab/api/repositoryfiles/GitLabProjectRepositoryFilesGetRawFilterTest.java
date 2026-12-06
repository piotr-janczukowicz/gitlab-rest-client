package io.github.piotr_janczukowicz.gitlab.api.repositoryfiles;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectRepositoryFilesGetRawFilterTest {

    @Test
    void constructor_shouldRefuse_whenRefIsTooShort() {
        final GitLabProjectRepositoryFilesGetRawFilterBuilder builder =
                GitLabProjectRepositoryFilesGetRawFilterBuilder.builder(
                                GitLabProjectRepositoryFilesGetRawFilterBuilder.builder()
                                        .ref("ref")
                                        .lfs(true)
                                        .build())
                        .ref("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenRefHasTheMinimumLength() {
        final GitLabProjectRepositoryFilesGetRawFilterBuilder builder =
                GitLabProjectRepositoryFilesGetRawFilterBuilder.builder(
                                GitLabProjectRepositoryFilesGetRawFilterBuilder.builder()
                                        .ref("ref")
                                        .lfs(true)
                                        .build())
                        .ref("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabProjectRepositoryFilesGetRawFilter filter =
                GitLabProjectRepositoryFilesGetRawFilterBuilder.builder()
                        .ref("ref")
                        .lfs(true)
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("ref", "ref"), Map.entry("lfs", "true"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitLabProjectRepositoryFilesGetRawFilter filter =
                GitLabProjectRepositoryFilesGetRawFilterBuilder.builder()
                        .ref("ref")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("ref", "ref"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabProjectRepositoryFilesGetRawFilter filter = GitLabProjectRepositoryFilesGetRawFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
