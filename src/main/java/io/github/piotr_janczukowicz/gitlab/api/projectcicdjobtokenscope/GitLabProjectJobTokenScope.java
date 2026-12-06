package io.github.piotr_janczukowicz.gitlab.api.projectcicdjobtokenscope;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectJobTokenScope(
        @Nullable Boolean inboundEnabled,
        @Deprecated @Nullable Boolean outboundEnabled) {}
