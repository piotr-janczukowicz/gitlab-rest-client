package io.github.piotr_janczukowicz.gitlab.api.glql;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGlqlData(
        @Nullable Integer count,
        @JsonProperty("pageInfo") @Nullable GitLabGlqlPageInfo pageInfo) {}
