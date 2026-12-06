package io.github.piotr_janczukowicz.gitlab.api.codesearch;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireAtLeast;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.json.OptionalNull;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabCodeSearchUpdateNamespacePayload(
        @Nullable OptionalNull<Integer> numberOfReplicasOverride) {
    public GitLabCodeSearchUpdateNamespacePayload {
        if (numberOfReplicasOverride != null) {
            requireAtLeast(numberOfReplicasOverride.value(), 1, "numberOfReplicasOverride");
        }
    }
}
