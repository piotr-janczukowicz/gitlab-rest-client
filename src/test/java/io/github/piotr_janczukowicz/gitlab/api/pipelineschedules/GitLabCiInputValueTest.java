package io.github.piotr_janczukowicz.gitlab.api.pipelineschedules;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCiInputValueTest {

    @Test
    void of_shouldGiveText() {
        final GitLabCiInputValue value = GitLabCiInputValue.of("text");

        assertThat(value).isEqualTo(new GitLabCiInputValue.Text("text"));
    }

    @Test
    void of_shouldGiveValues() {
        final GitLabCiInputValue value = GitLabCiInputValue.of(List.of("a", "b"));

        assertThat(value).isEqualTo(new GitLabCiInputValue.Values(List.of("a", "b")));
    }

    @Test
    void of_shouldGiveDecimalValue() {
        final GitLabCiInputValue value = GitLabCiInputValue.of(new BigDecimal("1.5"));

        assertThat(value).isEqualTo(new GitLabCiInputValue.DecimalValue(new BigDecimal("1.5")));
    }

    @Test
    void of_shouldGiveFlag() {
        final GitLabCiInputValue value = GitLabCiInputValue.of(true);

        assertThat(value).isEqualTo(new GitLabCiInputValue.Flag(true));
    }

    @Test
    void constructor_shouldRefuseNull_whenTextValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabCiInputValue.Text(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldRefuseNull_whenDecimalValueValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabCiInputValue.DecimalValue(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldRefuseNull_whenValuesValuesIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabCiInputValue.Values(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("values");
    }

    @Test
    void constructor_shouldKeepANullItem_whenValuesHasOne() {
        final GitLabCiInputValue.Values value = new GitLabCiInputValue.Values(Arrays.asList("a", null));

        assertThat(value.values()).containsExactly("a", null);
    }

    @Test
    void constructor_shouldRefuseNull_whenGitLabCiInputValueUnknownValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabCiInputValueUnknown(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldKeepTheValue_whenGitLabCiInputValueUnknownIsGivenOne() {
        final GitLabCiInputValueUnknown value = new GitLabCiInputValueUnknown(true);

        assertThat((Boolean) value.value()).isTrue();
    }

    @Test
    void toString_shouldNameNoValue_whenGitLabCiInputValueUnknownHoldsAMap() {
        final GitLabCiInputValueUnknown unknown = new GitLabCiInputValueUnknown(Map.of("key", "secret-value"));

        assertThat(unknown.toString()).isEqualTo("GitLabCiInputValueUnknown[keys=[key]]");
    }

    @Test
    void toString_shouldNameNoValue_whenGitLabCiInputValueUnknownHoldsAList() {
        final GitLabCiInputValueUnknown unknown = new GitLabCiInputValueUnknown(List.of("secret-value"));

        assertThat(unknown.toString()).isEqualTo("GitLabCiInputValueUnknown[type=List]");
    }

    @Test
    void toString_shouldNameNoValue_whenGitLabCiInputValueUnknownHoldsAFlag() {
        final GitLabCiInputValueUnknown unknown = new GitLabCiInputValueUnknown(true);

        assertThat(unknown.toString()).isEqualTo("GitLabCiInputValueUnknown[type=Boolean]");
    }
}
