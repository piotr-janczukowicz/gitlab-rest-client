package io.github.piotr_janczukowicz.gitlab.api.attestations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabListSpec;
import io.github.piotr_janczukowicz.gitlab.client.GitLabResourceApi;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabApiException;
import io.github.piotr_janczukowicz.gitlab.pagination.GitLabPage;
import io.github.piotr_janczukowicz.gitlab.pagination.GitLabPageRequest;
import io.github.piotr_janczukowicz.json.JsonType;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.List;
import java.util.Map;

public final class GitLabProjectAttestationsApi extends GitLabResourceApi {
    private static final String PARAM_ID = "id";
    private static final PathTemplate LIST_SIGNING_CERTIFICATES =
            PathTemplate.of("/projects/{id}/attestations/signing_certificates");
    private static final PathTemplate LIST = PathTemplate.of("/projects/{id}/attestations/{subject_digest}");
    private static final PathTemplate CALL_DOWNLOAD =
            PathTemplate.of("/projects/{id}/attestations/{attestation_iid}/download");
    private static final JsonType<List<GitLabSupplyChainSigningCertificate>>
            SUPPLY_CHAIN_SIGNING_CERTIFICATE_LIST_TYPE = JsonTypes.listOf(GitLabSupplyChainSigningCertificate.class);
    private static final JsonType<List<GitLabSupplyChainAttestation>> SUPPLY_CHAIN_ATTESTATION_LIST_TYPE =
            JsonTypes.listOf(GitLabSupplyChainAttestation.class);
    private static final GitLabListSpec<GitLabSupplyChainSigningCertificate> SUPPLY_CHAIN_SIGNING_CERTIFICATE_SPEC =
            GitLabListSpec.pages(SUPPLY_CHAIN_SIGNING_CERTIFICATE_LIST_TYPE);

    public GitLabProjectAttestationsApi(final GitLabCaller caller) {
        super(caller);
    }

    /**
     * List signing certificates ({@code GET /projects/{id}/attestations/signing_certificates}).
     *
     * @param id the id
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabSupplyChainSigningCertificate> listSigningCertificates(final String id) throws IOException {
        return listSigningCertificates(id, GitLabPageRequest.byPage());
    }

    /**
     * List signing certificates ({@code GET /projects/{id}/attestations/signing_certificates}).
     *
     * @param id the id
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabSupplyChainSigningCertificate> listSigningCertificates(
            final String id, final GitLabPageRequest request) throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(request, "request");
        return list(LIST_SIGNING_CERTIFICATES, Map.of(), request, SUPPLY_CHAIN_SIGNING_CERTIFICATE_SPEC, id);
    }

    /**
     * List ({@code GET /projects/{id}/attestations/{subject_digest}}).
     *
     * @param id the id
     * @param subjectDigest the subject digest
     * @return the items
     * @throws IllegalArgumentException if {@code id} or {@code subjectDigest} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public List<GitLabSupplyChainAttestation> list(final String id, final String subjectDigest) throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNotBlank(subjectDigest, "subjectDigest");
        return caller.fetch(get(LIST, id, subjectDigest), SUPPLY_CHAIN_ATTESTATION_LIST_TYPE);
    }

    /**
     * Call download ({@code GET /projects/{id}/attestations/{attestation_iid}/download}).
     *
     * @param id the id
     * @param attestationIid the attestation iid
     * @throws IllegalArgumentException if {@code id} or {@code attestationIid} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public void callDownload(final String id, final String attestationIid) throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNotBlank(attestationIid, "attestationIid");
        caller.send(get(CALL_DOWNLOAD, id, attestationIid));
    }
}
