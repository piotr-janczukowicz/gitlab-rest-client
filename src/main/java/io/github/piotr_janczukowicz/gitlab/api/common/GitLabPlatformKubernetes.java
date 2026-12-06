package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabPlatformKubernetes(
        @Nullable String apiUrl,
        @Nullable String namespace,
        @Nullable String authorizationType,
        @Nullable String caCert) {}
