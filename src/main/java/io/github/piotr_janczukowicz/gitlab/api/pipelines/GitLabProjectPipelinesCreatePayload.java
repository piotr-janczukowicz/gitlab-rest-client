package io.github.piotr_janczukowicz.gitlab.api.pipelines;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectPipelinesCreatePayload(
        String ref,
        @Nullable List<GitLabProjectPipelinesCreateVariable> variables,

        @Nullable Map<String, Object> inputs) {
    public GitLabProjectPipelinesCreatePayload {
        requireNonNull(ref, "ref");
        variables = ListUtils.copy(variables);
        inputs = MapUtils.deepCopy(inputs);
    }
}
