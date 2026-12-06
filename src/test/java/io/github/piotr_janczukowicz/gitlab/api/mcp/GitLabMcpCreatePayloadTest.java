package io.github.piotr_janczukowicz.gitlab.api.mcp;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabMcpCreatePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenJsonrpcIsNull() {
        final GitLabMcpCreatePayloadBuilder builder = GitLabMcpCreatePayloadBuilder.builder(
                        McpCatalogFixtures.mcpCreatePayload())
                .jsonrpc(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("jsonrpc");
    }

    @Test
    void constructor_shouldRefuseNull_whenMethodIsNull() {
        final GitLabMcpCreatePayloadBuilder builder = GitLabMcpCreatePayloadBuilder.builder(
                        McpCatalogFixtures.mcpCreatePayload())
                .method(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("method");
    }

    @Test
    void constructor_shouldRefuse_whenMethodIsTooShort() {
        final GitLabMcpCreatePayloadBuilder builder = GitLabMcpCreatePayloadBuilder.builder(
                        McpCatalogFixtures.mcpCreatePayload())
                .method("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenMethodHasTheMinimumLength() {
        final GitLabMcpCreatePayloadBuilder builder = GitLabMcpCreatePayloadBuilder.builder(
                        McpCatalogFixtures.mcpCreatePayload())
                .method("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
