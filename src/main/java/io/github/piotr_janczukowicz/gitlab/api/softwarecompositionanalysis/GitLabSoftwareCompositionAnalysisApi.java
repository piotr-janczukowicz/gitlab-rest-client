package io.github.piotr_janczukowicz.gitlab.api.softwarecompositionanalysis;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabResourceApi;
import io.github.piotr_janczukowicz.gitlab.client.GitLabTier;
import io.github.piotr_janczukowicz.gitlab.client.RequiresTier;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabApiException;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabTierException;
import io.github.piotr_janczukowicz.http.HttpStatus;
import io.github.piotr_janczukowicz.http.MultipartFormData;
import io.github.piotr_janczukowicz.http.client.HttpAcceptedPolling;
import io.github.piotr_janczukowicz.http.client.HttpComputed;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.Optional;

public final class GitLabSoftwareCompositionAnalysisApi extends GitLabResourceApi {
    private static final PathTemplate AUTHORIZE = PathTemplate.of("/jobs/{id}/sbom_scans/authorize");
    private static final PathTemplate CREATE = PathTemplate.of("/jobs/{id}/sbom_scans");
    private static final PathTemplate GET = PathTemplate.of("/jobs/{id}/sbom_scans/{sbom_digest}");

    public GitLabSoftwareCompositionAnalysisApi(final GitLabCaller caller) {
        super(caller);
    }

    /**
     * Authorize ({@code POST /jobs/{id}/sbom_scans/authorize}).
     *
     * @param id the id
     * @param payload the request body
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     * @throws GitLabTierException if the configured tier is lower than ultimate
     */
    @RequiresTier(GitLabTier.ULTIMATE)
    public void authorize(final long id, final GitLabSoftwareCompositionAnalysisAuthorizePayload payload)
            throws IOException {
        requireTier(GitLabTier.ULTIMATE, "postApiV4JobsIdSbomScansAuthorize");
        requireNonNull(payload, "payload");
        caller.send(caller.json(post(AUTHORIZE, id), payload));
    }

    /**
     * Authorize ({@code POST /jobs/{id}/sbom_scans/authorize}).
     *
     * @param id the id
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     * @throws GitLabTierException if the configured tier is lower than ultimate
     */
    @RequiresTier(GitLabTier.ULTIMATE)
    public void authorize(final long id) throws IOException {
        requireTier(GitLabTier.ULTIMATE, "postApiV4JobsIdSbomScansAuthorize");
        caller.send(post(AUTHORIZE, id));
    }

    /**
     * Create ({@code POST /jobs/{id}/sbom_scans}).
     *
     * @param id the id
     * @param form the form to send
     * @return the resource
     * @throws NullPointerException if {@code form} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     * @throws GitLabTierException if the configured tier is lower than ultimate
     */
    @RequiresTier(GitLabTier.ULTIMATE)
    public GitLabSecurityVulnerabilityScanningSbomScan create(final long id, final MultipartFormData form)
            throws IOException {
        requireTier(GitLabTier.ULTIMATE, "postApiV4JobsIdSbomScans");
        requireNonNull(form, "form");
        return caller.fetch(
                caller.multipart(post(CREATE, id), form), GitLabSecurityVulnerabilityScanningSbomScan.class);
    }

    /**
     * Get ({@code GET /jobs/{id}/sbom_scans/{sbom_digest}}).
     *
     * @param id the id
     * @param sbomScanId the sbom scan id
     * @return the resource, or empty while the answer is still being computed (HTTP 202) or has no data
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     * @throws GitLabTierException if the configured tier is lower than ultimate
     */
    @RequiresTier(GitLabTier.ULTIMATE)
    public Optional<GitLabSecurityVulnerabilityScanningSbomScan> get(final long id, final long sbomScanId)
            throws IOException {
        requireTier(GitLabTier.ULTIMATE, "getApiV4JobsIdSbomScansSbomScanId");
        return caller.fetchExcept(
                get(GET, id, sbomScanId),
                GitLabSecurityVulnerabilityScanningSbomScan.class,
                HttpStatus.ACCEPTED,
                HttpStatus.NO_CONTENT);
    }

    /**
     * Get ({@code GET /jobs/{id}/sbom_scans/{sbom_digest}}).
     *
     * @param id the id
     * @param sbomScanId the sbom scan id
     * @param polling the number of tries and the pause between them
     * @return the result, HttpComputed.NotReady when the server is still computing after the last try, or
     *     HttpComputed.NoData when it has none
     * @throws NullPointerException if {@code polling} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     * @throws GitLabTierException if the configured tier is lower than ultimate
     */
    @RequiresTier(GitLabTier.ULTIMATE)
    public HttpComputed<GitLabSecurityVulnerabilityScanningSbomScan> get(
            final long id, final long sbomScanId, final HttpAcceptedPolling polling) throws IOException {
        requireTier(GitLabTier.ULTIMATE, "getApiV4JobsIdSbomScansSbomScanId");
        requireNonNull(polling, "polling");
        return caller.awaitFetch(get(GET, id, sbomScanId), GitLabSecurityVulnerabilityScanningSbomScan.class, polling);
    }

    /**
     * Create by sbom digest ({@code POST /jobs/{id}/sbom_scans/{sbom_digest}}).
     *
     * @param id the id
     * @param sbomDigest the sbom digest
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code sbomDigest} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     * @throws GitLabTierException if the configured tier is lower than ultimate
     */
    @RequiresTier(GitLabTier.ULTIMATE)
    public GitLabSecurityVulnerabilityScanningSbomScan createBySbomDigest(
            final long id,
            final String sbomDigest,
            final GitLabSoftwareCompositionAnalysisCreateBySbomDigestPayload payload)
            throws IOException {
        requireTier(GitLabTier.ULTIMATE, "postApiV4JobsIdSbomScansSbomDigest");
        requireNotBlank(sbomDigest, "sbomDigest");
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(post(GET, id, sbomDigest), payload), GitLabSecurityVulnerabilityScanningSbomScan.class);
    }
}
