package io.github.piotr_janczukowicz.gitlab.api.geo;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGeoInfoRefsReceivePackData(String glId, String primaryRepo) {
    public GitLabGeoInfoRefsReceivePackData {
        requireNonNull(glId, "glId");
        requireNonNull(primaryRepo, "primaryRepo");
    }
}
