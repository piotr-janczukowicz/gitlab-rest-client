package io.github.piotr_janczukowicz.gitlab.api.attestations;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabClient;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabNotFoundException;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoConsumer;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabProjectAttestationsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectAttestationsApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectAttestationsApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabProjectAttestationsApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabProjectAttestationsApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void listSigningCertificates_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/attestations/signing_certificates",
                GitLabApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitLabSupplyChainSigningCertificate.class,
                                        "supply-chain-signing-certificate.json")
                                + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/attestations/signing_certificates?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("["
                        + FileUtils.readString(
                                GitLabSupplyChainSigningCertificate.class, "supply-chain-signing-certificate.json")
                        + "]"));

        final List<GitLabSupplyChainSigningCertificate> items =
                call(api -> api.listSigningCertificates("group/sub/project").all());

        assertThat(items)
                .containsExactly(
                        AttestationsCatalogFixtures.supplyChainSigningCertificate(),
                        AttestationsCatalogFixtures.supplyChainSigningCertificate());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/attestations/signing_certificates", 2);
    }

    @Test
    void list_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/attestations/subject_digest",
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabSupplyChainAttestation.class, "supply-chain-attestation.json")
                                + "]"));

        final List<GitLabSupplyChainAttestation> result = call(api -> api.list("group/sub/project", "subject_digest"));

        assertThat(result).containsExactly(AttestationsCatalogFixtures.supplyChainAttestation());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/attestations/subject_digest");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/attestations/subject_digest");
    }

    @Test
    void callDownload_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/attestations/attestation_iid/download",
                GitLabApiStubSupport.noContent());

        run(api -> api.callDownload("group/sub/project", "attestation_iid"));

        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/attestations/attestation_iid/download");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/attestations/attestation_iid/download");
    }

    @Test
    void callDownload_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/attestations/attestation_iid/download",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabProjectAttestationsApi> request =
                api -> api.callDownload("group/sub/project", "attestation_iid");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/attestations/attestation_iid/download");
    }
}
