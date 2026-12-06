package io.github.piotr_janczukowicz.gitlab.api.mcp;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabMcpCreateParamsTest {

    @Test
    void of_shouldGiveFields() {
        final GitLabMcpCreateParams value = GitLabMcpCreateParams.of(Map.of("key", "value"));

        assertThat(value).isEqualTo(new GitLabMcpCreateParams.Fields(Map.of("key", "value")));
    }

    @Test
    void of_shouldGiveValues() {
        final GitLabMcpCreateParams value = GitLabMcpCreateParams.of(List.of("a", "b"));

        assertThat(value).isEqualTo(new GitLabMcpCreateParams.Values(List.of("a", "b")));
    }

    @Test
    void constructor_shouldRefuseNull_whenValuesValuesIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabMcpCreateParams.Values(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("values");
    }

    @Test
    void constructor_shouldKeepANullItem_whenValuesHasOne() {
        final GitLabMcpCreateParams.Values value = new GitLabMcpCreateParams.Values(Arrays.asList("a", null));

        assertThat(value.values()).containsExactly("a", null);
    }

    @Test
    void constructor_shouldCopyValues_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final List<Object> source = new ArrayList<>(List.of("a", nested));
        final GitLabMcpCreateParams.Values value = new GitLabMcpCreateParams.Values(source);

        source.clear();
        nested.clear();

        assertThat(value.values()).isEqualTo(List.of("a", Map.of("key", "value")));
    }

    @Test
    void constructor_shouldRefuseNull_whenFieldsFieldsIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabMcpCreateParams.Fields(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("fields");
    }

    @Test
    void constructor_shouldCopyFields_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final Map<String, Object> source = new LinkedHashMap<>();
        source.put("key", null);
        source.put("nested", nested);
        final GitLabMcpCreateParams.Fields value = new GitLabMcpCreateParams.Fields(source);

        source.clear();
        nested.clear();

        assertThat(value.fields()).containsExactly(entry("key", null), entry("nested", Map.of("key", "value")));
    }
}
