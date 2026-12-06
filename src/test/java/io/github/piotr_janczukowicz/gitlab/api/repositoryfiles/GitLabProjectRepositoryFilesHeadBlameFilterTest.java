package io.github.piotr_janczukowicz.gitlab.api.repositoryfiles;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectRepositoryFilesHeadBlameFilterTest {

    @Test
    void constructor_shouldRefuseNull_whenRefIsNull() {
        final GitLabProjectRepositoryFilesHeadBlameFilterBuilder builder =
                GitLabProjectRepositoryFilesHeadBlameFilterBuilder.builder(
                                GitLabProjectRepositoryFilesHeadBlameFilterBuilder.builder()
                                        .ref("ref")
                                        .build())
                        .ref(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("ref");
    }

    @Test
    void constructor_shouldRefuseBlank_whenRefIsBlank() {
        final GitLabProjectRepositoryFilesHeadBlameFilterBuilder builder =
                GitLabProjectRepositoryFilesHeadBlameFilterBuilder.builder(
                                GitLabProjectRepositoryFilesHeadBlameFilterBuilder.builder()
                                        .ref("ref")
                                        .build())
                        .ref(" ");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("ref");
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabProjectRepositoryFilesHeadBlameFilter filter =
                GitLabProjectRepositoryFilesHeadBlameFilterBuilder.builder()
                        .ref("ref")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("ref", "ref"));
    }

    @Test
    void toQueryParameters_shouldHoldOnlyTheRequiredParameters_whenBuiltWithOf() {
        final GitLabProjectRepositoryFilesHeadBlameFilter filter =
                GitLabProjectRepositoryFilesHeadBlameFilter.of("ref");

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("ref", "ref"));
    }
}
