package io.github.piotr_janczukowicz.gitlab.api.linkedepics;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabRelatedEpic;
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
class GitLabGroupLinkedEpicsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabGroupLinkedEpicsApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabGroupLinkedEpicsApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void list_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/related_epics",
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabRelatedEpic.class, "related-epic.json") + "]"));

        final List<GitLabRelatedEpic> result = call(api -> api.list("group/sub/project", 3_000_000_000L));

        assertThat(result).containsExactly(CommonCatalogFixtures.relatedEpic());
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/related_epics");
        HTTP.verifyAbsentBody(GET, "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/related_epics");
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/related_epics",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabRelatedEpicLink.class, "related-epic-link.json")));

        final GitLabRelatedEpicLink result = call(api -> api.create(
                "group/sub/project", 3_000_000_000L, LinkedEpicsCatalogFixtures.groupLinkedEpicsCreatePayload()));

        assertThat(result).isEqualTo(LinkedEpicsCatalogFixtures.relatedEpicLink());
        HTTP.verifyRequested(POST, "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/related_epics");
        HTTP.verifyBody(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/related_epics",
                GitLabApiStubSupport.json(LinkedEpicsCatalogFixtures.groupLinkedEpicsCreatePayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/related_epics",
                "Content-Type",
                "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/related_epics",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupLinkedEpicsApi, Object> request = api -> api.create(
                "group/sub/project", 3_000_000_000L, LinkedEpicsCatalogFixtures.groupLinkedEpicsCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/related_epics");
    }

    @Test
    void delete_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/related_epics/3000000000",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabRelatedEpicLink.class, "related-epic-link.json")));

        final Optional<GitLabRelatedEpicLink> result =
                call(api -> api.delete("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).contains(LinkedEpicsCatalogFixtures.relatedEpicLink());
        HTTP.verifyRequested(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/related_epics/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/related_epics/3000000000");
    }

    @Test
    void delete_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/related_epics/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupLinkedEpicsApi, Object> request =
                api -> api.delete("group/sub/project", 3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/related_epics/3000000000");
    }

    @Test
    void delete_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/related_epics/3000000000",
                GitLabApiStubSupport.noContent());

        final Optional<GitLabRelatedEpicLink> result =
                call(api -> api.delete("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/related_epics/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/epics/3000000000/related_epics/3000000000");
    }
}
