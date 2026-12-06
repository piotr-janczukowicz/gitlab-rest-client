package io.github.piotr_janczukowicz.gitlab.api.integrations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectIntegrationsWorkdayServicePayload(
        String peopleReportUrl,
        String workforceUnitsReportUrl,
        String tokenUrl,
        String clientId,
        String clientSecret,
        String refreshToken,
        @Nullable Boolean useInheritedSettings) {
    public GitLabProjectIntegrationsWorkdayServicePayload {
        requireNonNull(peopleReportUrl, "peopleReportUrl");
        requireNonNull(workforceUnitsReportUrl, "workforceUnitsReportUrl");
        requireNonNull(tokenUrl, "tokenUrl");
        requireNonNull(clientId, "clientId");
        requireNonNull(clientSecret, "clientSecret");
        requireNonNull(refreshToken, "refreshToken");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code clientSecret}, {@code refreshToken} redacted
     */
    @Override
    public String toString() {
        return "GitLabProjectIntegrationsWorkdayServicePayload[peopleReportUrl=" + peopleReportUrl
                + ", workforceUnitsReportUrl=" + workforceUnitsReportUrl + ", tokenUrl=" + tokenUrl + ", clientId="
                + clientId + ", clientSecret=<redacted>, refreshToken=<redacted>, useInheritedSettings="
                + useInheritedSettings + "]";
    }
}
