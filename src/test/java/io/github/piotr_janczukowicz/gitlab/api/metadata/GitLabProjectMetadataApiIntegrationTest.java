package io.github.piotr_janczukowicz.gitlab.api.metadata;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabClient;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabNotFoundException;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabProjectMetadataApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectMetadataApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectMetadataApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/metadata",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabMetadata.class, "metadata.json")));

        final GitLabMetadata result = call(GitLabProjectMetadataApi::get);

        assertThat(result).isEqualTo(MetadataCatalogFixtures.metadata());
        HTTP.verifyRequested(GET, "/api/v4/metadata");
        HTTP.verifyAbsentBody(GET, "/api/v4/metadata");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/api/v4/metadata", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectMetadataApi, Object> request = GitLabProjectMetadataApi::get;

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/metadata");
    }

    @Test
    void getVersion_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/version",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabMetadata.class, "metadata.json")));

        final GitLabMetadata result = call(GitLabProjectMetadataApi::getVersion);

        assertThat(result).isEqualTo(MetadataCatalogFixtures.metadata());
        HTTP.verifyRequested(GET, "/api/v4/version");
        HTTP.verifyAbsentBody(GET, "/api/v4/version");
    }

    @Test
    void getVersion_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/api/v4/version", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectMetadataApi, Object> request = GitLabProjectMetadataApi::getVersion;

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/version");
    }
}
