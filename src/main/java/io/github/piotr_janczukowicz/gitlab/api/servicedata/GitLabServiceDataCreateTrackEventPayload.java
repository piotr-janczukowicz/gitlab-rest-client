package io.github.piotr_janczukowicz.gitlab.api.servicedata;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNoNullElements;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireSizeAtMost;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabServiceDataCreateTrackEventPayload(List<Map<String, Object>> events) {
    public GitLabServiceDataCreateTrackEventPayload {
        events = ListUtils.deepCopy(requireNoNullElements(requireSizeAtMost(events, 50, "events"), "events"));
    }
}
