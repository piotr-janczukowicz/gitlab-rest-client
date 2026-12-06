package io.github.piotr_janczukowicz.gitlab.api.protectedtags;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNoNullElements;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabProtectedRefAccessLevel;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectProtectedTagsCreatePayload(
        String name,
        @Nullable GitLabProtectedRefAccessLevel createAccessLevel,

        @Nullable List<Map<String, Object>> allowedToCreate) {
    public GitLabProjectProtectedTagsCreatePayload {
        requireNonNull(name, "name");
        if (allowedToCreate != null) {
            allowedToCreate = ListUtils.deepCopy(requireNoNullElements(allowedToCreate, "allowedToCreate"));
        }
    }
}
