package io.github.piotr_janczukowicz.gitlab.api.resourcegroup;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabCiJobBasic;
import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabClient;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabNotFoundException;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitLabProjectResourceGroupApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectResourceGroupApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectResourceGroupApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void list_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/resource_groups",
                GitLabApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitLabCiResourceGroup.class, "ci-resource-group.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/resource_groups?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabCiResourceGroup.class, "ci-resource-group.json") + "]"));

        final List<GitLabCiResourceGroup> items =
                call(api -> api.list("group/sub/project").all());

        assertThat(items)
                .containsExactly(
                        ResourceGroupCatalogFixtures.ciResourceGroup(), ResourceGroupCatalogFixtures.ciResourceGroup());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/resource_groups", 2);
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/resource_groups/key",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabCiResourceGroup.class, "ci-resource-group.json")));

        final Optional<GitLabCiResourceGroup> result = call(api -> api.get("group/sub/project", "key"));

        assertThat(result).contains(ResourceGroupCatalogFixtures.ciResourceGroup());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/resource_groups/key");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/resource_groups/key");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/api/v4/projects/group%2Fsub%2Fproject/resource_groups/key", GitLabApiStubSupport.notFound());

        final Optional<GitLabCiResourceGroup> result = call(api -> api.get("group/sub/project", "key"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/resource_groups/key");
    }

    @Test
    void update_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/resource_groups/key",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabCiResourceGroup.class, "ci-resource-group.json")));

        final GitLabCiResourceGroup result = call(api -> api.update(
                "group/sub/project", "key", ResourceGroupCatalogFixtures.projectResourceGroupUpdatePayload()));

        assertThat(result).isEqualTo(ResourceGroupCatalogFixtures.ciResourceGroup());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/resource_groups/key");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/resource_groups/key",
                GitLabApiStubSupport.json(ResourceGroupCatalogFixtures.projectResourceGroupUpdatePayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/resource_groups/key", "Content-Type", "application/json");
    }

    @Test
    void update_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/resource_groups/key", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectResourceGroupApi, Object> request = api -> api.update(
                "group/sub/project", "key", ResourceGroupCatalogFixtures.projectResourceGroupUpdatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/resource_groups/key");
    }

    @Test
    void updateWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/resource_groups/key",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabCiResourceGroup.class, "ci-resource-group.json")));

        final GitLabCiResourceGroup result = call(api -> api.update("group/sub/project", "key"));

        assertThat(result).isEqualTo(ResourceGroupCatalogFixtures.ciResourceGroup());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/resource_groups/key");
        HTTP.verifyAbsentBody(PUT, "/api/v4/projects/group%2Fsub%2Fproject/resource_groups/key");
    }

    @Test
    void updateWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/projects/group%2Fsub%2Fproject/resource_groups/key", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectResourceGroupApi, Object> request = api -> api.update("group/sub/project", "key");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/resource_groups/key");
    }

    @Test
    void getCurrentJob_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/resource_groups/key/current_job",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabCiJobBasic.class, "ci-job-basic.json")));

        final Optional<GitLabCiJobBasic> result = call(api -> api.getCurrentJob("group/sub/project", "key"));

        assertThat(result).contains(CommonCatalogFixtures.ciJobBasic());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/resource_groups/key/current_job");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/resource_groups/key/current_job");
    }

    @Test
    void getCurrentJob_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/resource_groups/key/current_job",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabCiJobBasic> result = call(api -> api.getCurrentJob("group/sub/project", "key"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/resource_groups/key/current_job");
    }

    @Test
    void listUpcomingJobs_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/resource_groups/key/upcoming_jobs",
                GitLabApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitLabCiJobBasic.class, "ci-job-basic.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/resource_groups/key/upcoming_jobs?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabCiJobBasic.class, "ci-job-basic.json") + "]"));

        final List<GitLabCiJobBasic> items =
                call(api -> api.listUpcomingJobs("group/sub/project", "key").all());

        assertThat(items).containsExactly(CommonCatalogFixtures.ciJobBasic(), CommonCatalogFixtures.ciJobBasic());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/resource_groups/key/upcoming_jobs", 2);
    }
}
