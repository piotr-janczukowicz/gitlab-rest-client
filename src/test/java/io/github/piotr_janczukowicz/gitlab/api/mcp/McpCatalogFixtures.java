package io.github.piotr_janczukowicz.gitlab.api.mcp;

import java.util.Map;

public final class McpCatalogFixtures {

    private McpCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabMcpCreatePayload mcpCreatePayload() {
        return GitLabMcpCreatePayloadBuilder.builder()
                .jsonrpc(GitLabMcpCreateJsonrpc.N_2_0)
                .method("method")
                .id(GitLabMcpCreateId.of(2L))
                .params(GitLabMcpCreateParams.of(Map.of("key", "value")))
                .build();
    }
}
