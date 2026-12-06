package io.github.piotr_janczukowicz.gitlab.api.geo;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGeoReceivePackPayload(String secretToken, GitLabGeoReceivePackData data, String output) {
    public GitLabGeoReceivePackPayload {
        requireNonNull(secretToken, "secretToken");
        requireNonNull(data, "data");
        requireNonNull(output, "output");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code secretToken} redacted
     */
    @Override
    public String toString() {
        return "GitLabGeoReceivePackPayload[secretToken=<redacted>, data=" + data + ", output=" + output + "]";
    }
}
