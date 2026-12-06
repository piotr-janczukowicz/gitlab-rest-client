package io.github.piotr_janczukowicz.gitlab.api.metadata;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabMetadataKas(
        @Nullable Boolean enabled,
        @JsonProperty("externalUrl") @Nullable String externalUrl,
        @JsonProperty("externalK8sProxyUrl") @Nullable String externalK8sProxyUrl,
        @Nullable String version) {}
