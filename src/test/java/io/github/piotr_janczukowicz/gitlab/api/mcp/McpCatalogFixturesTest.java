package io.github.piotr_janczukowicz.gitlab.api.mcp;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class McpCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenMcpCreatePayloadIsCopied() {
        final GitLabMcpCreatePayload fixture = McpCatalogFixtures.mcpCreatePayload();

        assertThat(GitLabMcpCreatePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
