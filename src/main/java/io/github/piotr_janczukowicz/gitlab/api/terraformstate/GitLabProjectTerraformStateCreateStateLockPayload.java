package io.github.piotr_janczukowicz.gitlab.api.terraformstate;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectTerraformStateCreateStateLockPayload(
        @JsonProperty("ID") String id,
        @JsonProperty("Operation") String operation,
        @JsonProperty("Info") String info,
        @JsonProperty("Who") String who,
        @JsonProperty("Version") String version,
        @JsonProperty("Created") String created,
        @JsonProperty("Path") String path) {
    public GitLabProjectTerraformStateCreateStateLockPayload {
        requireNonNull(id, "id");
        requireMaxLength(id, 255, "id");
        requireNonNull(operation, "operation");
        requireNonNull(info, "info");
        requireNonNull(who, "who");
        requireNonNull(version, "version");
        requireNonNull(created, "created");
        requireNonNull(path, "path");
    }
}
