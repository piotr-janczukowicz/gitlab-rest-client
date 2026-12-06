package io.github.piotr_janczukowicz.gitlab.api.jobsartifacts;

public final class JobsArtifactsCatalogFixtures {

    private JobsArtifactsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabCiJobArtifactEntry ciJobArtifactEntry() {
        return GitLabCiJobArtifactEntryBuilder.builder()
                .name("index.html")
                .path("coverage/index.html")
                .type(GitLabCiJobArtifactEntryType.FILE)
                .size(3_000_000_000L)
                .mode("100644")
                .build();
    }

    public static GitLabProjectJobsArtifactsCallFilter projectJobsArtifactsCallFilter() {
        return GitLabProjectJobsArtifactsCallFilterBuilder.builder()
                .jobToken("job_token")
                .build();
    }

    public static GitLabProjectJobsArtifactsGetFilter projectJobsArtifactsGetFilter() {
        return GitLabProjectJobsArtifactsGetFilterBuilder.builder()
                .fileType(GitLabProjectJobsArtifactsGetFileType.ACCESSIBILITY)
                .jobToken("job_token")
                .downloadMode(GitLabProjectJobsArtifactsGetDownloadMode.PROXY)
                .build();
    }

    public static GitLabProjectJobsArtifactsListTreeFilter projectJobsArtifactsListTreeFilter() {
        return GitLabProjectJobsArtifactsListTreeFilterBuilder.builder()
                .path("path")
                .recursive(true)
                .jobToken("job_token")
                .build();
    }
}
