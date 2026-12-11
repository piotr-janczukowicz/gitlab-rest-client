package io.github.piotr_janczukowicz.gitlab.api.projects;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectSearchMlMlflowApiMlflowRunOrderByTest {

    @Test
    void of_shouldGiveText() {
        final GitLabProjectSearchMlMlflowApiMlflowRunOrderBy value =
                GitLabProjectSearchMlMlflowApiMlflowRunOrderBy.of("text");

        assertThat(value).isEqualTo(new GitLabProjectSearchMlMlflowApiMlflowRunOrderBy.Text("text"));
    }

    @Test
    void of_shouldGiveTexts() {
        final GitLabProjectSearchMlMlflowApiMlflowRunOrderBy value =
                GitLabProjectSearchMlMlflowApiMlflowRunOrderBy.of(List.of("a", "b"));

        assertThat(value).isEqualTo(new GitLabProjectSearchMlMlflowApiMlflowRunOrderBy.Texts(List.of("a", "b")));
    }

    @Test
    void constructor_shouldRefuseNull_whenTextValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabProjectSearchMlMlflowApiMlflowRunOrderBy.Text(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldRefuseNull_whenTextsValuesIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabProjectSearchMlMlflowApiMlflowRunOrderBy.Texts(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("values");
    }

    @Test
    void constructor_shouldRefuse_whenATextsItemIsNull() {
        final Throwable thrown = catchThrowable(
                () -> new GitLabProjectSearchMlMlflowApiMlflowRunOrderBy.Texts(Arrays.asList("a", null)));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("must not contain null elements");
    }

    @Test
    void constructor_shouldCopyTexts_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("a", "b"));
        final GitLabProjectSearchMlMlflowApiMlflowRunOrderBy.Texts value =
                new GitLabProjectSearchMlMlflowApiMlflowRunOrderBy.Texts(source);

        source.clear();

        assertThat(value.values()).isEqualTo(List.of("a", "b"));
    }

    @Test
    void values_shouldGiveTheTextAsTheOnlyItem() {
        assertThat(GitLabProjectSearchMlMlflowApiMlflowRunOrderBy.of("text").values())
                .isEqualTo(List.of("text"));
    }

    @Test
    void values_shouldGiveTheTexts() {
        assertThat(GitLabProjectSearchMlMlflowApiMlflowRunOrderBy.of(List.of("a", "b"))
                        .values())
                .isEqualTo(List.of("a", "b"));
    }

    @Test
    void values_shouldRefuseChanges() {
        final Throwable thrown = catchThrowable(() -> GitLabProjectSearchMlMlflowApiMlflowRunOrderBy.of("text")
                .values()
                .add("other"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }
}
