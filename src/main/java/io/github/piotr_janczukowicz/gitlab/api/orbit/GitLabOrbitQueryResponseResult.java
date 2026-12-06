package io.github.piotr_janczukowicz.gitlab.api.orbit;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.json.ValueUnion;
import java.util.Map;

@ValueUnion(
        string = GitLabOrbitQueryResponseResult.Text.class,
        object = GitLabOrbitQueryResponseResult.Fields.class,
        unknown = GitLabOrbitQueryResponseResultUnknown.class)
public sealed interface GitLabOrbitQueryResponseResult
        permits GitLabOrbitQueryResponseResult.Fields,
                GitLabOrbitQueryResponseResult.Text,
                GitLabOrbitQueryResponseResultUnknown {

    static GitLabOrbitQueryResponseResult of(final Map<String, Object> fields) {
        return new Fields(fields);
    }

    static GitLabOrbitQueryResponseResult of(final String value) {
        return new Text(value);
    }

    record Fields(@JsonValue Map<String, Object> fields) implements GitLabOrbitQueryResponseResult {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Fields {
            requireNonNull(fields, "fields");
        }
    }

    record Text(@JsonValue String value) implements GitLabOrbitQueryResponseResult {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Text {
            requireNonNull(value, "value");
        }
    }
}
