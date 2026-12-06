package io.github.piotr_janczukowicz.gitlab.api.settings;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabElasticIndexSetting(
        @Nullable String aliasName,
        @Nullable Integer numberOfShards,
        @Nullable Integer numberOfReplicas) {}
