package io.github.piotr_janczukowicz.gitlab.api.search;

import java.util.List;

public final class SearchCatalogFixtures {

    private SearchCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabAiSemanticCodeGroupedResult aiSemanticCodeGroupedResult() {
        return GitLabAiSemanticCodeGroupedResultBuilder.builder()
                .path("app/models/user.rb")
                .blobId("abc123def456")
                .fileUrl("https://gitlab.com/group/project/-/blob/main/user.rb")
                .score(1.5)
                .snippetRanges(List.of(aiSemanticCodeSnippetRange()))
                .build();
    }

    public static GitLabAiSemanticCodeResponse aiSemanticCodeResponse() {
        return GitLabAiSemanticCodeResponseBuilder.builder()
                .confidence("high")
                .results(List.of(aiSemanticCodeGroupedResult()))
                .build();
    }

    public static GitLabAiSemanticCodeSnippetRange aiSemanticCodeSnippetRange() {
        return GitLabAiSemanticCodeSnippetRangeBuilder.builder()
                .startLine(1)
                .endLine(1)
                .content("def authenticate\n  ...\nend")
                .score(1.5)
                .build();
    }

    public static GitLabGroupSearchListFilter groupSearchListFilter() {
        return GitLabGroupSearchListFilterBuilder.builder()
                .search("search")
                .scope(GitLabGroupSearchListScope.WIKI_BLOBS)
                .state(GitLabGroupSearchListState.ALL)
                .confidential(true)
                .type(List.of("type"))
                .includeArchived(true)
                .fields(List.of(GitLabGroupSearchListField.TITLE))
                .excludeForks(true)
                .numContextLines(1)
                .regex(true)
                .sourceBranch("source_branch")
                .targetBranch("target_branch")
                .authorUsername("author_username")
                .labelName(List.of("label_name"))
                .notSourceBranch("not[source_branch]")
                .notTargetBranch("not[target_branch]")
                .notAuthorUsername("not[author_username]")
                .build();
    }

    public static GitLabInstanceSearchListFilter instanceSearchListFilter() {
        return GitLabInstanceSearchListFilterBuilder.builder()
                .search("search")
                .scope(GitLabInstanceSearchListScope.WIKI_BLOBS)
                .state(GitLabInstanceSearchListState.ALL)
                .confidential(true)
                .type(List.of("type"))
                .includeArchived(true)
                .fields(List.of(GitLabInstanceSearchListField.TITLE))
                .excludeForks(true)
                .numContextLines(1)
                .regex(true)
                .sourceBranch("source_branch")
                .targetBranch("target_branch")
                .authorUsername("author_username")
                .labelName(List.of("label_name"))
                .notSourceBranch("not[source_branch]")
                .notTargetBranch("not[target_branch]")
                .notAuthorUsername("not[author_username]")
                .build();
    }

    public static GitLabProjectSearchGetSemanticFilter projectSearchGetSemanticFilter() {
        return GitLabProjectSearchGetSemanticFilterBuilder.builder()
                .q("q")
                .directoryPath("directory_path")
                .knn(1)
                .limit(1)
                .build();
    }

    public static GitLabProjectSearchListFilter projectSearchListFilter() {
        return GitLabProjectSearchListFilterBuilder.builder()
                .search("search")
                .scope(GitLabProjectSearchListScope.ISSUES)
                .ref("ref")
                .state(GitLabProjectSearchListState.ALL)
                .confidential(true)
                .type(List.of("type"))
                .fields(List.of(GitLabProjectSearchListField.TITLE))
                .numContextLines(1)
                .regex(true)
                .sourceBranch("source_branch")
                .targetBranch("target_branch")
                .authorUsername("author_username")
                .labelName(List.of("label_name"))
                .notSourceBranch("not[source_branch]")
                .notTargetBranch("not[target_branch]")
                .notAuthorUsername("not[author_username]")
                .build();
    }
}
