package io.github.piotr_janczukowicz.gitlab.api.mobilepushsubscriptions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabMobilePushSubscriptionsDeleteFilter(String deviceToken) {
    public GitLabMobilePushSubscriptionsDeleteFilter {
        requireNotBlank(deviceToken, "deviceToken");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code deviceToken} redacted
     */
    @Override
    public String toString() {
        return "GitLabMobilePushSubscriptionsDeleteFilter[deviceToken=<redacted>]";
    }

    public static GitLabMobilePushSubscriptionsDeleteFilter of(final String deviceToken) {
        return GitLabMobilePushSubscriptionsDeleteFilterBuilder.builder()
                .deviceToken(deviceToken)
                .build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder().text("device_token", deviceToken).build();
    }
}
