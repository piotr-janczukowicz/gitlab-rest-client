package io.github.piotr_janczukowicz.gitlab.api.pipelineschedules;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectPipelineSchedulesUpdateInputValueTest {

    @Test
    void of_shouldGiveText() {
        final GitLabProjectPipelineSchedulesUpdateInputValue value =
                GitLabProjectPipelineSchedulesUpdateInputValue.of("text");

        assertThat(value).isEqualTo(new GitLabProjectPipelineSchedulesUpdateInputValue.Text("text"));
    }

    @Test
    void of_shouldGiveValues() {
        final GitLabProjectPipelineSchedulesUpdateInputValue value =
                GitLabProjectPipelineSchedulesUpdateInputValue.of(List.of("a", "b"));

        assertThat(value).isEqualTo(new GitLabProjectPipelineSchedulesUpdateInputValue.Values(List.of("a", "b")));
    }

    @Test
    void of_shouldGiveDecimalValue() {
        final GitLabProjectPipelineSchedulesUpdateInputValue value =
                GitLabProjectPipelineSchedulesUpdateInputValue.of(new BigDecimal("1.5"));

        assertThat(value)
                .isEqualTo(new GitLabProjectPipelineSchedulesUpdateInputValue.DecimalValue(new BigDecimal("1.5")));
    }

    @Test
    void of_shouldGiveFlag() {
        final GitLabProjectPipelineSchedulesUpdateInputValue value =
                GitLabProjectPipelineSchedulesUpdateInputValue.of(true);

        assertThat(value).isEqualTo(new GitLabProjectPipelineSchedulesUpdateInputValue.Flag(true));
    }

    @Test
    void constructor_shouldRefuseNull_whenTextValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabProjectPipelineSchedulesUpdateInputValue.Text(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldRefuseNull_whenDecimalValueValueIsNull() {
        final Throwable thrown =
                catchThrowable(() -> new GitLabProjectPipelineSchedulesUpdateInputValue.DecimalValue(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldRefuseNull_whenValuesValuesIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabProjectPipelineSchedulesUpdateInputValue.Values(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("values");
    }

    @Test
    void constructor_shouldKeepANullItem_whenValuesHasOne() {
        final GitLabProjectPipelineSchedulesUpdateInputValue.Values value =
                new GitLabProjectPipelineSchedulesUpdateInputValue.Values(Arrays.asList("a", null));

        assertThat(value.values()).containsExactly("a", null);
    }

    @Test
    void constructor_shouldCopyValues_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final List<Object> source = new ArrayList<>(List.of("a", nested));
        final GitLabProjectPipelineSchedulesUpdateInputValue.Values value =
                new GitLabProjectPipelineSchedulesUpdateInputValue.Values(source);

        source.clear();
        nested.clear();

        assertThat(value.values()).isEqualTo(List.of("a", Map.of("key", "value")));
    }
}
