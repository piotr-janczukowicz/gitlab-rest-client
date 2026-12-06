package io.github.piotr_janczukowicz.gitlab.api.saml;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabAccessLevel;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupSamlCreatePayload(
        String samlGroupName,
        GitLabAccessLevel accessLevel,
        @Nullable Long memberRoleId,
        @Nullable String provider) {
    public GitLabGroupSamlCreatePayload {
        requireNonNull(samlGroupName, "samlGroupName");
        requireNonNull(accessLevel, "accessLevel");
    }
}
