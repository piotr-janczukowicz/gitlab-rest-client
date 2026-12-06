package io.github.piotr_janczukowicz.gitlab.api.geo;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGeoInfoRefsUploadPackPayload(String secretToken, GitLabGeoInfoRefsUploadPackData data) {
    public GitLabGeoInfoRefsUploadPackPayload {
        requireNonNull(secretToken, "secretToken");
        requireNonNull(data, "data");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code secretToken} redacted
     */
    @Override
    public String toString() {
        return "GitLabGeoInfoRefsUploadPackPayload[secretToken=<redacted>, data=" + data + "]";
    }
}
