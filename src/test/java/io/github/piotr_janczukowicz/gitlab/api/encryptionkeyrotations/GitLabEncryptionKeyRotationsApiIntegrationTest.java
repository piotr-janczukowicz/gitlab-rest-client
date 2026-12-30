package io.github.piotr_janczukowicz.gitlab.api.encryptionkeyrotations;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabClient;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabEncryptionKeyRotationsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabEncryptionKeyRotationsApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabEncryptionKeyRotationsApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void list_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/admin/encryption_key_rotations",
                GitLabApiStubSupport.okJson("["
                        + FileUtils.readString(
                                GitLabCellEncryptionKeyRotation.class, "cell-encryption-key-rotation.json")
                        + "]"));

        final List<GitLabCellEncryptionKeyRotation> result = call(GitLabEncryptionKeyRotationsApi::list);

        assertThat(result).containsExactly(EncryptionKeyRotationsCatalogFixtures.cellEncryptionKeyRotation());
        HTTP.verifyRequested(GET, "/api/v4/admin/encryption_key_rotations");
        HTTP.verifyAbsentBody(GET, "/api/v4/admin/encryption_key_rotations");
    }
}
