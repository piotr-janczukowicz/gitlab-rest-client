package io.github.piotr_janczukowicz.gitlab.api.markdownuploads;

public final class MarkdownUploadsCatalogFixtures {

    private MarkdownUploadsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabProjectUpload projectUpload() {
        return GitLabProjectUploadBuilder.builder()
                .id(3_000_000_000L)
                .alt("filename")
                .url("/uploads/secret/filename")
                .fullPath("/-/project/1/uploads/secret/filename")
                .markdown("[filename](/uploads/secret/filename)")
                .build();
    }
}
