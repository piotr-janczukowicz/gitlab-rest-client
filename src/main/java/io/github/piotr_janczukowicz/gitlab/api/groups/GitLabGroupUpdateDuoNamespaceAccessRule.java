package io.github.piotr_janczukowicz.gitlab.api.groups;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupUpdateDuoNamespaceAccessRule(
        @Nullable GitLabGroupUpdateDuoNamespaceAccessRuleThroughNamespace throughNamespace, List<String> features) {
    public GitLabGroupUpdateDuoNamespaceAccessRule {
        features = ListUtils.copyOf(features, "features");
    }
}
