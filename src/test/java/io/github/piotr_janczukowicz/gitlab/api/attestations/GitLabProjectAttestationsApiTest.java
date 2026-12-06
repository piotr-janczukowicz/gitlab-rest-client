package io.github.piotr_janczukowicz.gitlab.api.attestations;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabNotFoundException;
import io.github.piotr_janczukowicz.gitlab.pagination.GitLabKeysetRequest;
import io.github.piotr_janczukowicz.gitlab.pagination.GitLabPage;
import io.github.piotr_janczukowicz.gitlab.pagination.GitLabPageNumberRequest;
import io.github.piotr_janczukowicz.gitlab.pagination.GitLabPageRequest;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitLabProjectAttestationsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitLabProjectAttestationsApi api() {
        return new GitLabProjectAttestationsApi(GitLabApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitLabProjectAttestationsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listSigningCertificates_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabSupplyChainSigningCertificate.class,
                                        "supply-chain-signing-certificate.json")
                                + "]"));

        final GitLabPage<GitLabSupplyChainSigningCertificate> page = api().listSigningCertificates("group/sub/project");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(AttestationsCatalogFixtures.supplyChainSigningCertificate());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/attestations/signing_certificates");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listSigningCertificates_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitLabSupplyChainSigningCertificate.class,
                                        "supply-chain-signing-certificate.json")
                                + "]"));

        final GitLabPage<GitLabSupplyChainSigningCertificate> page =
                api().listSigningCertificates("group/sub/project", GitLabPageNumberRequest.of(2));
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(AttestationsCatalogFixtures.supplyChainSigningCertificate());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/attestations/signing_certificates");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listSigningCertificates_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitLabProjectAttestationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listSigningCertificates("group/sub/project", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listSigningCertificates_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitLabProjectAttestationsApi api = api();
        final GitLabPageRequest request = GitLabKeysetRequest.of("id", "asc");

        final Throwable thrown = catchThrowable(() -> api.listSigningCertificates("group/sub/project", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a KEYSET page request");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listSigningCertificates_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectAttestationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listSigningCertificates(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void list_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitLabSupplyChainAttestation.class, "supply-chain-attestation.json")
                                + "]"));

        final List<GitLabSupplyChainAttestation> result = api().list("group/sub/project", "subject_digest");
        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(AttestationsCatalogFixtures.supplyChainAttestation());
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/attestations/subject_digest");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void list_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectAttestationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.list(value, "subject_digest"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void callDownload_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().callDownload("group/sub/project", "attestation_iid");

        final HttpRequest request = GitLabApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitLabApiTestClients.line(request))
                    .isEqualTo("GET /api/v4/projects/group%2Fsub%2Fproject/attestations/attestation_iid/download");
            softly.assertThat(GitLabApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void callDownload_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().callDownload("group/sub/project", "attestation_iid"));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void callDownload_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitLabProjectAttestationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.callDownload(value, "attestation_iid"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("id");
        GitLabApiTestClients.verifyNoRequest(transport);
    }
}
