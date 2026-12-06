package io.github.piotr_janczukowicz.gitlab.api.personalaccesstokens;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectAssociationDetailsAccessLevels(
        @Nullable Integer projectAccessLevel, @Nullable Integer groupAccessLevel) {}
