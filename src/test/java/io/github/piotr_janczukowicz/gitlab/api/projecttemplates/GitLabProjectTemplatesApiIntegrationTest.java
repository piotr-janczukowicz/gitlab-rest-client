package io.github.piotr_janczukowicz.gitlab.api.projecttemplates;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabProjectTemplatesGetVariants;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabTemplateList;
import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabClient;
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
class GitLabProjectTemplatesApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectTemplatesApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectTemplatesApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void list_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/templates/dockerfiles",
                GitLabApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitLabTemplateList.class, "template-list.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/templates/dockerfiles?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabTemplateList.class, "template-list.json") + "]"));

        final List<GitLabTemplateList> items = call(api ->
                api.list("group/sub/project", GitLabTemplateType.DOCKERFILES).all());

        assertThat(items).containsExactly(CommonCatalogFixtures.templateList(), CommonCatalogFixtures.templateList());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/templates/dockerfiles", 2);
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/templates/dockerfiles/name",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabProjectTemplatesGetVariants.class, "license.json")));

        final Optional<GitLabProjectTemplatesGetVariants> result =
                call(api -> api.get("group/sub/project", GitLabTemplateType.DOCKERFILES, "name"));

        assertThat(result).contains(CommonCatalogFixtures.license());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/templates/dockerfiles/name");
        HTTP.verifyNoQueryParam(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/templates/dockerfiles/name", "source_template_project_id");
        HTTP.verifyNoQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/templates/dockerfiles/name", "project");
        HTTP.verifyNoQueryParam(GET, "/api/v4/projects/group%2Fsub%2Fproject/templates/dockerfiles/name", "fullname");
        HTTP.verifyAbsentBody(GET, "/api/v4/projects/group%2Fsub%2Fproject/templates/dockerfiles/name");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/templates/dockerfiles/name",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabProjectTemplatesGetVariants> result =
                call(api -> api.get("group/sub/project", GitLabTemplateType.DOCKERFILES, "name"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/templates/dockerfiles/name");
    }
}
