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
class GitLabSettingsUpdateElasticsearchReplicasTest {

    @Test
    void of_shouldGiveIntegerValue() {
        final GitLabSettingsUpdateElasticsearchReplicas value = GitLabSettingsUpdateElasticsearchReplicas.of(2L);

        assertThat(value).isEqualTo(new GitLabSettingsUpdateElasticsearchReplicas.IntegerValue(2L));
    }

    @Test
    void of_shouldGiveFields() {
        final GitLabSettingsUpdateElasticsearchReplicas value =
                GitLabSettingsUpdateElasticsearchReplicas.of(Map.of("key", "value"));

        assertThat(value).isEqualTo(new GitLabSettingsUpdateElasticsearchReplicas.Fields(Map.of("key", "value")));
    }

    @Test
    void constructor_shouldRefuseNull_whenFieldsFieldsIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabSettingsUpdateElasticsearchReplicas.Fields(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("fields");
    }

    @Test
    void constructor_shouldCopyFields_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final Map<String, Object> source = new LinkedHashMap<>();
        source.put("key", null);
        source.put("nested", nested);
        final GitLabSettingsUpdateElasticsearchReplicas.Fields value =
                new GitLabSettingsUpdateElasticsearchReplicas.Fields(source);

        source.clear();
        nested.clear();

        assertThat(value.fields()).containsExactly(entry("key", null), entry("nested", Map.of("key", "value")));
    }
}
