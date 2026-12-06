package io.github.piotr_janczukowicz.gitlab.api.offlinetransfers;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabOfflineTransfersCreateImportsGcsAdcConfiguration(String googleProject) {
    public GitLabOfflineTransfersCreateImportsGcsAdcConfiguration {
        requireNonNull(googleProject, "googleProject");
    }
}
