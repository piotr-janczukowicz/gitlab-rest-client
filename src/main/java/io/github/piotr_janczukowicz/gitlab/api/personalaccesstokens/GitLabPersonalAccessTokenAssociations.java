package io.github.piotr_janczukowicz.gitlab.api.personalaccesstokens;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabPersonalAccessTokenAssociations(
        @Nullable List<GitLabGroupAssociationDetails> groups,
        @Nullable List<GitLabProjectAssociationDetails> projects) {}
