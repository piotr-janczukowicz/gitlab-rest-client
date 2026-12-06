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
class GitLabProjectPipelineSchedulesCreateInputValueTest {

    @Test
    void of_shouldGiveText() {
        final GitLabProjectPipelineSchedulesCreateInputValue value =
                GitLabProjectPipelineSchedulesCreateInputValue.of("text");

        assertThat(value).isEqualTo(new GitLabProjectPipelineSchedulesCreateInputValue.Text("text"));
    }

    @Test
    void of_shouldGiveValues() {
        final GitLabProjectPipelineSchedulesCreateInputValue value =
                GitLabProjectPipelineSchedulesCreateInputValue.of(List.of("a", "b"));

        assertThat(value).isEqualTo(new GitLabProjectPipelineSchedulesCreateInputValue.Values(List.of("a", "b")));
    }

    @Test
    void of_shouldGiveDecimalValue() {
        final GitLabProjectPipelineSchedulesCreateInputValue value =
                GitLabProjectPipelineSchedulesCreateInputValue.of(new BigDecimal("1.5"));

        assertThat(value)
                .isEqualTo(new GitLabProjectPipelineSchedulesCreateInputValue.DecimalValue(new BigDecimal("1.5")));
    }

    @Test
    void of_shouldGiveFlag() {
        final GitLabProjectPipelineSchedulesCreateInputValue value =
                GitLabProjectPipelineSchedulesCreateInputValue.of(true);

        assertThat(value).isEqualTo(new GitLabProjectPipelineSchedulesCreateInputValue.Flag(true));
    }

    @Test
    void constructor_shouldRefuseNull_whenTextValueIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabProjectPipelineSchedulesCreateInputValue.Text(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldRefuseNull_whenDecimalValueValueIsNull() {
        final Throwable thrown =
                catchThrowable(() -> new GitLabProjectPipelineSchedulesCreateInputValue.DecimalValue(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldRefuseNull_whenValuesValuesIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabProjectPipelineSchedulesCreateInputValue.Values(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("values");
    }

    @Test
    void constructor_shouldKeepANullItem_whenValuesHasOne() {
        final GitLabProjectPipelineSchedulesCreateInputValue.Values value =
                new GitLabProjectPipelineSchedulesCreateInputValue.Values(Arrays.asList("a", null));

        assertThat(value.values()).containsExactly("a", null);
    }

    @Test
    void constructor_shouldCopyValues_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final List<Object> source = new ArrayList<>(List.of("a", nested));
        final GitLabProjectPipelineSchedulesCreateInputValue.Values value =
                new GitLabProjectPipelineSchedulesCreateInputValue.Values(source);

        source.clear();
        nested.clear();

        assertThat(value.values()).isEqualTo(List.of("a", Map.of("key", "value")));
    }
}
