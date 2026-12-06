package io.github.piotr_janczukowicz.gitlab.api.conanv2distributions;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabPackageConanRecipeRevisions(
        @Nullable String reference, @Nullable List<GitLabPackageConanRevision> revisions) {}
