package io.github.piotr_janczukowicz.gitlab.api.geo;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGeoCreateFailuresPayload(long geoNodeId, List<GitLabGeoCreateFailure> failures) {
    public GitLabGeoCreateFailuresPayload {
        failures = ListUtils.copyOf(failures, "failures");
    }
}
