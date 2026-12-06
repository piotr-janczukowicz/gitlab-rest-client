package io.github.piotr_janczukowicz.gitlab.api.settings;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabSettingsUpdateDuoNamespaceAccessRule(
        @Nullable GitLabSettingsUpdateDuoNamespaceAccessRuleThroughNamespace throughNamespace, List<String> features) {
    public GitLabSettingsUpdateDuoNamespaceAccessRule {
        features = ListUtils.copyOf(features, "features");
    }
}
