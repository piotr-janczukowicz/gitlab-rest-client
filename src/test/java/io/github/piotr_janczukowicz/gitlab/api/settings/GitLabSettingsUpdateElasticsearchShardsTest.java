package io.github.piotr_janczukowicz.gitlab.api.settings;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.Assertions.entry;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSettingsUpdateElasticsearchShardsTest {

    @Test
    void of_shouldGiveIntegerValue() {
        final GitLabSettingsUpdateElasticsearchShards value = GitLabSettingsUpdateElasticsearchShards.of(2L);

        assertThat(value).isEqualTo(new GitLabSettingsUpdateElasticsearchShards.IntegerValue(2L));
    }

    @Test
    void of_shouldGiveFields() {
        final GitLabSettingsUpdateElasticsearchShards value =
                GitLabSettingsUpdateElasticsearchShards.of(Map.of("key", "value"));

        assertThat(value).isEqualTo(new GitLabSettingsUpdateElasticsearchShards.Fields(Map.of("key", "value")));
    }

    @Test
    void constructor_shouldRefuseNull_whenFieldsFieldsIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabSettingsUpdateElasticsearchShards.Fields(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("fields");
    }

    @Test
    void constructor_shouldCopyFields_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final Map<String, Object> source = new LinkedHashMap<>();
        source.put("key", null);
        source.put("nested", nested);
        final GitLabSettingsUpdateElasticsearchShards.Fields value =
                new GitLabSettingsUpdateElasticsearchShards.Fields(source);

        source.clear();
        nested.clear();

        assertThat(value.fields()).containsExactly(entry("key", null), entry("nested", Map.of("key", "value")));
    }
}
