package io.github.piotr_janczukowicz.gitlab.api.settings;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.json.ValueUnion;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.Map;

@ValueUnion(
        integer = GitLabSettingsUpdateElasticsearchShards.IntegerValue.class,
        object = GitLabSettingsUpdateElasticsearchShards.Fields.class)
public sealed interface GitLabSettingsUpdateElasticsearchShards {

    static GitLabSettingsUpdateElasticsearchShards of(final long value) {
        return new IntegerValue(value);
    }

    static GitLabSettingsUpdateElasticsearchShards of(final Map<String, Object> fields) {
        return new Fields(fields);
    }

    record IntegerValue(@JsonValue long value) implements GitLabSettingsUpdateElasticsearchShards {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public IntegerValue {
            // The value needs no check; this constructor marks the JSON value as the whole record.
        }
    }

    record Fields(@JsonValue Map<String, Object> fields) implements GitLabSettingsUpdateElasticsearchShards {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Fields {
            fields = MapUtils.deepCopy(requireNonNull(fields, "fields"));
        }
    }
}
