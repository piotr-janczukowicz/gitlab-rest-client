package io.github.piotr_janczukowicz.gitlab.api.glql;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGlqlPageInfo(
        @JsonProperty("endCursor") @Nullable String endCursor,
        @JsonProperty("hasNextPage") @Nullable Boolean hasNextPage,
        @JsonProperty("hasPreviousPage") @Nullable Boolean hasPreviousPage,
        @JsonProperty("startCursor") @Nullable String startCursor) {}
