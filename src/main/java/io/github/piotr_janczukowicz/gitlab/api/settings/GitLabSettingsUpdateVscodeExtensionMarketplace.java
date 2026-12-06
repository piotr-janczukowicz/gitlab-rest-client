package io.github.piotr_janczukowicz.gitlab.api.settings;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabSettingsUpdateVscodeExtensionMarketplace(
        @Nullable Boolean enabled,
        @Nullable String preset,

        @Nullable Map<String, Object> customValues) {
    public GitLabSettingsUpdateVscodeExtensionMarketplace {
        customValues = MapUtils.deepCopy(customValues);
    }
}
