package io.github.piotr_janczukowicz.gitlab.api.jobs;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectJobsPlayPayload(
        @Nullable List<GitLabProjectJobsPlayJobVariablesAttribute> jobVariablesAttributes,

        @Nullable Map<String, Object> jobInputs) {
    public GitLabProjectJobsPlayPayload {
        jobVariablesAttributes = ListUtils.copy(jobVariablesAttributes);
        jobInputs = MapUtils.deepCopy(jobInputs);
    }
}
