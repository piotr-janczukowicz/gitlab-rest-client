package io.github.piotr_janczukowicz.gitlab.api.settings;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.json.ValueUnion;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.Map;

@ValueUnion(
        integer = GitLabSettingsUpdateElasticsearchReplicas.IntegerValue.class,
        object = GitLabSettingsUpdateElasticsearchReplicas.Fields.class)
public sealed interface GitLabSettingsUpdateElasticsearchReplicas {

    static GitLabSettingsUpdateElasticsearchReplicas of(final long value) {
        return new IntegerValue(value);
    }

    static GitLabSettingsUpdateElasticsearchReplicas of(final Map<String, Object> fields) {
        return new Fields(fields);
    }

    record IntegerValue(@JsonValue long value) implements GitLabSettingsUpdateElasticsearchReplicas {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public IntegerValue {
            // The value needs no check; this constructor marks the JSON value as the whole record.
        }
    }

    record Fields(@JsonValue Map<String, Object> fields) implements GitLabSettingsUpdateElasticsearchReplicas {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Fields {
            fields = MapUtils.deepCopy(requireNonNull(fields, "fields"));
        }
    }
}
