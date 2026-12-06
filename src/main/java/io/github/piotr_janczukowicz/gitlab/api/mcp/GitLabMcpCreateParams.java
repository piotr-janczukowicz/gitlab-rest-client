package io.github.piotr_janczukowicz.gitlab.api.mcp;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.json.ValueUnion;
import io.github.piotr_janczukowicz.util.ListUtils;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.List;
import java.util.Map;

@ValueUnion(array = GitLabMcpCreateParams.Values.class, object = GitLabMcpCreateParams.Fields.class)
public sealed interface GitLabMcpCreateParams {

    static GitLabMcpCreateParams of(final Map<String, Object> fields) {
        return new Fields(fields);
    }

    static GitLabMcpCreateParams of(final List<Object> values) {
        return new Values(values);
    }

    record Fields(@JsonValue Map<String, Object> fields) implements GitLabMcpCreateParams {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Fields {
            fields = MapUtils.deepCopy(requireNonNull(fields, "fields"));
        }
    }

    record Values(@JsonValue List<Object> values) implements GitLabMcpCreateParams {
        @JsonCreator(mode = JsonCreator.Mode.DELEGATING)
        public Values {
            values = ListUtils.deepCopy(requireNonNull(values, "values"));
        }
    }
}
