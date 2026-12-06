package io.github.piotr_janczukowicz.gitlab.api.groupmarkdownuploads;

public final class GroupMarkdownUploadsCatalogFixtures {

    private GroupMarkdownUploadsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabGroupUpload groupUpload() {
        return GitLabGroupUploadBuilder.builder()
                .id(3_000_000_000L)
                .alt("alt")
                .url("url")
                .fullPath("full_path")
                .markdown("markdown")
                .build();
    }
}
