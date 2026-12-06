package io.github.piotr_janczukowicz.gitlab.api.personalaccesstokens;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupAssociationDetails(
        @Nullable Long id,
        @Nullable String webUrl,
        @Nullable String name,
        @Nullable Long parentId,
        @Nullable Long organizationId,
        @Nullable Integer accessLevels,
        @Nullable String visibility) {}
