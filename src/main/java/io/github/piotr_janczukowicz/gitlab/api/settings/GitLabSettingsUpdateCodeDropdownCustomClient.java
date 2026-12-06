package io.github.piotr_janczukowicz.gitlab.api.settings;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabSettingsUpdateCodeDropdownCustomClient(
        String name,
        @Nullable String sshUrlTemplate,
        @Nullable String httpUrlTemplate) {
    public GitLabSettingsUpdateCodeDropdownCustomClient {
        requireNonNull(name, "name");
    }
}
