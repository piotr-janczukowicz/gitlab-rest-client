package io.github.piotr_janczukowicz.gitlab.api.tags;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabTagSignature(
        @Nullable GitLabTagSignatureType signatureType,

        @Nullable Map<String, Object> signature) {}
