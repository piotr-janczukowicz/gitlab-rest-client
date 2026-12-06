package io.github.piotr_janczukowicz.gitlab.api.packages;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectPackagesAuthorizeGenericByPathPayload(
        @Nullable GitLabProjectPackagesAuthorizeGenericByPathStatus status) {}
