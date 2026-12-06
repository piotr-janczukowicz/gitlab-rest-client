package io.github.piotr_janczukowicz.gitlab.api.projectvulnerabilities;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabNote;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabVulnerability;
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
class GitLabProjectVulnerabilitiesApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabProjectVulnerabilitiesApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabProjectVulnerabilitiesApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void list_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/vulnerabilities",
                GitLabApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitLabVulnerability.class, "vulnerability.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/vulnerabilities?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabVulnerability.class, "vulnerability.json") + "]"));

        final List<GitLabVulnerability> items =
                call(api -> api.list("group/sub/project").all());

        assertThat(items).containsExactly(CommonCatalogFixtures.vulnerability(), CommonCatalogFixtures.vulnerability());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/vulnerabilities", 2);
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/vulnerabilities",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabVulnerability.class, "vulnerability.json")));

        final GitLabVulnerability result = call(api -> api.create(
                "group/sub/project", ProjectVulnerabilitiesCatalogFixtures.projectVulnerabilitiesCreatePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.vulnerability());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/vulnerabilities");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/vulnerabilities",
                GitLabApiStubSupport.json(ProjectVulnerabilitiesCatalogFixtures.projectVulnerabilitiesCreatePayload()));
        HTTP.verifyHeader(
                POST, "/api/v4/projects/group%2Fsub%2Fproject/vulnerabilities", "Content-Type", "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/projects/group%2Fsub%2Fproject/vulnerabilities", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectVulnerabilitiesApi, Object> request = api -> api.create(
                "group/sub/project", ProjectVulnerabilitiesCatalogFixtures.projectVulnerabilitiesCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/vulnerabilities");
    }

    @Test
    void listNotes_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/vulnerabilities/3000000000/notes",
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabNote.class, "note.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/projects/group%2Fsub%2Fproject/vulnerabilities/3000000000/notes?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabNote.class, "note.json") + "]"));

        final List<GitLabNote> items =
                call(api -> api.listNotes("group/sub/project", 3_000_000_000L).all());

        assertThat(items).containsExactly(CommonCatalogFixtures.note(), CommonCatalogFixtures.note());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/vulnerabilities/3000000000/notes", 2);
    }

    @Test
    void createNote_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/vulnerabilities/3000000000/notes",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result = call(api -> api.createNote(
                "group/sub/project",
                3_000_000_000L,
                ProjectVulnerabilitiesCatalogFixtures.projectVulnerabilitiesCreateNotePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.note());
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/vulnerabilities/3000000000/notes");
        HTTP.verifyBody(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/vulnerabilities/3000000000/notes",
                GitLabApiStubSupport.json(
                        ProjectVulnerabilitiesCatalogFixtures.projectVulnerabilitiesCreateNotePayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/vulnerabilities/3000000000/notes",
                "Content-Type",
                "application/json");
    }

    @Test
    void createNote_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/projects/group%2Fsub%2Fproject/vulnerabilities/3000000000/notes",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectVulnerabilitiesApi, Object> request = api -> api.createNote(
                "group/sub/project",
                3_000_000_000L,
                ProjectVulnerabilitiesCatalogFixtures.projectVulnerabilitiesCreateNotePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/projects/group%2Fsub%2Fproject/vulnerabilities/3000000000/notes");
    }

    @Test
    void getNote_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/vulnerabilities/3000000000/notes/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabNote.class, "note.json")));

        final Optional<GitLabNote> result =
                call(api -> api.getNote("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.note());
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/vulnerabilities/3000000000/notes/3000000000");
        HTTP.verifyAbsentBody(
                GET, "/api/v4/projects/group%2Fsub%2Fproject/vulnerabilities/3000000000/notes/3000000000");
    }

    @Test
    void getNote_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/projects/group%2Fsub%2Fproject/vulnerabilities/3000000000/notes/3000000000",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabNote> result =
                call(api -> api.getNote("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/projects/group%2Fsub%2Fproject/vulnerabilities/3000000000/notes/3000000000");
    }

    @Test
    void updateNote_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/vulnerabilities/3000000000/notes/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result = call(api -> api.updateNote(
                "group/sub/project",
                3_000_000_000L,
                3_000_000_000L,
                ProjectVulnerabilitiesCatalogFixtures.projectVulnerabilitiesUpdateNotePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.note());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/vulnerabilities/3000000000/notes/3000000000");
        HTTP.verifyBody(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/vulnerabilities/3000000000/notes/3000000000",
                GitLabApiStubSupport.json(
                        ProjectVulnerabilitiesCatalogFixtures.projectVulnerabilitiesUpdateNotePayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/vulnerabilities/3000000000/notes/3000000000",
                "Content-Type",
                "application/json");
    }

    @Test
    void updateNote_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/vulnerabilities/3000000000/notes/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectVulnerabilitiesApi, Object> request = api -> api.updateNote(
                "group/sub/project",
                3_000_000_000L,
                3_000_000_000L,
                ProjectVulnerabilitiesCatalogFixtures.projectVulnerabilitiesUpdateNotePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/vulnerabilities/3000000000/notes/3000000000");
    }

    @Test
    void updateNoteWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/vulnerabilities/3000000000/notes/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabNote.class, "note.json")));

        final GitLabNote result = call(api -> api.updateNote("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEqualTo(CommonCatalogFixtures.note());
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/vulnerabilities/3000000000/notes/3000000000");
        HTTP.verifyAbsentBody(
                PUT, "/api/v4/projects/group%2Fsub%2Fproject/vulnerabilities/3000000000/notes/3000000000");
    }

    @Test
    void updateNoteWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/projects/group%2Fsub%2Fproject/vulnerabilities/3000000000/notes/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectVulnerabilitiesApi, Object> request =
                api -> api.updateNote("group/sub/project", 3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/projects/group%2Fsub%2Fproject/vulnerabilities/3000000000/notes/3000000000");
    }

    @Test
    void deleteNote_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/vulnerabilities/3000000000/notes/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabNote.class, "note.json")));

        final Optional<GitLabNote> result =
                call(api -> api.deleteNote("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.note());
        HTTP.verifyRequested(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/vulnerabilities/3000000000/notes/3000000000");
        HTTP.verifyAbsentBody(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/vulnerabilities/3000000000/notes/3000000000");
    }

    @Test
    void deleteNote_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/vulnerabilities/3000000000/notes/3000000000",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabProjectVulnerabilitiesApi, Object> request =
                api -> api.deleteNote("group/sub/project", 3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/vulnerabilities/3000000000/notes/3000000000");
    }

    @Test
    void deleteNote_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/projects/group%2Fsub%2Fproject/vulnerabilities/3000000000/notes/3000000000",
                GitLabApiStubSupport.noContent());

        final Optional<GitLabNote> result =
                call(api -> api.deleteNote("group/sub/project", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/vulnerabilities/3000000000/notes/3000000000");
        HTTP.verifyAbsentBody(
                DELETE, "/api/v4/projects/group%2Fsub%2Fproject/vulnerabilities/3000000000/notes/3000000000");
    }
}
