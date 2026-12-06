package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabSamlGroupLink(
        @Nullable String name,
        @Nullable GitLabAccessLevel accessLevel,
        @Nullable Long memberRoleId,
        @Nullable String provider) {}
