package io.github.piotr_janczukowicz.gitlab.api.groupandprojectmigrationbydirecttransfer;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupAndProjectMigrationByDirectTransferCreateConfiguration(String url, String accessToken) {
    public GitLabGroupAndProjectMigrationByDirectTransferCreateConfiguration {
        requireNonNull(url, "url");
        requireNonNull(accessToken, "accessToken");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code accessToken} redacted
     */
    @Override
    public String toString() {
        return "GitLabGroupAndProjectMigrationByDirectTransferCreateConfiguration[url=" + url
                + ", accessToken=<redacted>]";
    }
}
