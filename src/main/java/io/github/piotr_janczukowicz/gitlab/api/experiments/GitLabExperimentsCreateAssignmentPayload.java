package io.github.piotr_janczukowicz.gitlab.api.experiments;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMinLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabExperimentsCreateAssignmentPayload(
        String variant, @Nullable Map<String, Object> context) {

    public GitLabExperimentsCreateAssignmentPayload {
        requireNonNull(variant, "variant");
        requireMinLength(variant, 1, "variant");
        context = MapUtils.deepCopy(context);
    }
}
