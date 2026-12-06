package io.github.piotr_janczukowicz.gitlab.api.glql;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMinLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGlqlCreatePayload(
        String glqlYaml, @Nullable String after) {
    public GitLabGlqlCreatePayload {
        requireNonNull(glqlYaml, "glqlYaml");
        requireMinLength(glqlYaml, 1, "glqlYaml");
    }
}
