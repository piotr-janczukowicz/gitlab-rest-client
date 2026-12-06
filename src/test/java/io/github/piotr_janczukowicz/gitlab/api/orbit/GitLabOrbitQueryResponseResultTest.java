package io.github.piotr_janczukowicz.gitlab.api.orbit;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabOrbitQueryResponseResultTest {

    @Test
    void of_shouldGiveFields() {
        final GitLabOrbitQueryResponseResult value = GitLabOrbitQueryResponseResult.of(Map.of("key", "value"));

        assertThat(value).isEqualTo(new GitLabOrbitQueryResponseResult.Fields(Map.of("key", "value")));
    }

    @Test
    void of_shouldGiveText() {
        final GitLabOrbitQueryResponseResult value = GitLabOrbitQueryResponseResult.of("text");

        assertThat(value).isEqualTo(new GitLabOrbitQueryResponseResult.Text("text"));
    }

    @Test
    void constructor_shouldRefuseNull_whenTextValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabOrbitQueryResponseResult.Text(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldRefuseNull_whenFieldsFieldsIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabOrbitQueryResponseResult.Fields(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("fields");
    }

    @Test
    void constructor_shouldRefuseNull_whenGitLabOrbitQueryResponseResultUnknownValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabOrbitQueryResponseResultUnknown(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldKeepTheValue_whenGitLabOrbitQueryResponseResultUnknownIsGivenOne() {
        final GitLabOrbitQueryResponseResultUnknown value = new GitLabOrbitQueryResponseResultUnknown(true);

        assertThat((Boolean) value.value()).isTrue();
    }

    @Test
    void toString_shouldNameNoValue_whenGitLabOrbitQueryResponseResultUnknownHoldsAMap() {
        final GitLabOrbitQueryResponseResultUnknown unknown =
                new GitLabOrbitQueryResponseResultUnknown(Map.of("key", "secret-value"));

        assertThat(unknown.toString()).isEqualTo("GitLabOrbitQueryResponseResultUnknown[keys=[key]]");
    }

    @Test
    void toString_shouldNameNoValue_whenGitLabOrbitQueryResponseResultUnknownHoldsAList() {
        final GitLabOrbitQueryResponseResultUnknown unknown =
                new GitLabOrbitQueryResponseResultUnknown(List.of("secret-value"));

        assertThat(unknown.toString()).isEqualTo("GitLabOrbitQueryResponseResultUnknown[type=List]");
    }

    @Test
    void toString_shouldNameNoValue_whenGitLabOrbitQueryResponseResultUnknownHoldsAFlag() {
        final GitLabOrbitQueryResponseResultUnknown unknown = new GitLabOrbitQueryResponseResultUnknown(true);

        assertThat(unknown.toString()).isEqualTo("GitLabOrbitQueryResponseResultUnknown[type=Boolean]");
    }
}
