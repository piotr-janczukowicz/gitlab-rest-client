package io.github.piotr_janczukowicz.gitlab.api.search;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectSearchListFilterTest {

    @Test
    void constructor_shouldRefuseNull_whenSearchIsNull() {
        final GitLabProjectSearchListFilterBuilder builder = GitLabProjectSearchListFilterBuilder.builder(
                        GitLabProjectSearchListFilterBuilder.builder()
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
                                .build())
                .search(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("search");
    }

    @Test
    void constructor_shouldRefuseBlank_whenSearchIsBlank() {
        final GitLabProjectSearchListFilterBuilder builder = GitLabProjectSearchListFilterBuilder.builder(
                        GitLabProjectSearchListFilterBuilder.builder()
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
                                .build())
                .search(" ");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("search");
    }

    @Test
    void constructor_shouldRefuseNull_whenScopeIsNull() {
        final GitLabProjectSearchListFilterBuilder builder = GitLabProjectSearchListFilterBuilder.builder(
                        GitLabProjectSearchListFilterBuilder.builder()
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
                                .build())
                .scope(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("scope");
    }

    @Test
    void constructor_shouldCopyType_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabProjectSearchListFilter value = GitLabProjectSearchListFilterBuilder.builder(
                        GitLabProjectSearchListFilterBuilder.builder()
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
                                .build())
                .type(source)
                .build();

        source.clear();

        assertThat(value.type()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldCopyFields_whenSourceChanges() {
        final List<GitLabProjectSearchListField> source = new ArrayList<>(List.of(GitLabProjectSearchListField.TITLE));
        final GitLabProjectSearchListFilter value = GitLabProjectSearchListFilterBuilder.builder(
                        GitLabProjectSearchListFilterBuilder.builder()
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
                                .build())
                .fields(source)
                .build();

        source.clear();

        assertThat(value.fields()).isEqualTo(List.of(GitLabProjectSearchListField.TITLE));
    }

    @Test
    void constructor_shouldRefuse_whenNumContextLinesIsBelowTheMinimum() {
        final GitLabProjectSearchListFilterBuilder builder = GitLabProjectSearchListFilterBuilder.builder(
                        GitLabProjectSearchListFilterBuilder.builder()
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
                                .build())
                .numContextLines(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenNumContextLinesIsTheMinimum() {
        final GitLabProjectSearchListFilterBuilder builder = GitLabProjectSearchListFilterBuilder.builder(
                        GitLabProjectSearchListFilterBuilder.builder()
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
                                .build())
                .numContextLines(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenNumContextLinesIsAboveTheMaximum() {
        final GitLabProjectSearchListFilterBuilder builder = GitLabProjectSearchListFilterBuilder.builder(
                        GitLabProjectSearchListFilterBuilder.builder()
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
                                .build())
                .numContextLines(21);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenNumContextLinesIsTheMaximum() {
        final GitLabProjectSearchListFilterBuilder builder = GitLabProjectSearchListFilterBuilder.builder(
                        GitLabProjectSearchListFilterBuilder.builder()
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
                                .build())
                .numContextLines(20);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenLabelNameHasTooManyItems() {
        final GitLabProjectSearchListFilterBuilder builder = GitLabProjectSearchListFilterBuilder.builder(
                        GitLabProjectSearchListFilterBuilder.builder()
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
                                .build())
                .labelName(List.of(
                        "item-0", "item-1", "item-2", "item-3", "item-4", "item-5", "item-6", "item-7", "item-8",
                        "item-9", "item-10", "item-11", "item-12", "item-13", "item-14", "item-15", "item-16",
                        "item-17", "item-18", "item-19", "item-20", "item-21", "item-22", "item-23", "item-24",
                        "item-25", "item-26", "item-27", "item-28", "item-29", "item-30"));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldLeaveLabelNameNull_whenLabelNameIsNull() {
        final GitLabProjectSearchListFilter value = GitLabProjectSearchListFilterBuilder.builder(
                        GitLabProjectSearchListFilterBuilder.builder()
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
                                .build())
                .labelName(null)
                .build();

        assertThat(value.labelName()).isNull();
    }

    @Test
    void constructor_shouldCopyLabelName_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabProjectSearchListFilter value = GitLabProjectSearchListFilterBuilder.builder(
                        GitLabProjectSearchListFilterBuilder.builder()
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
                                .build())
                .labelName(source)
                .build();

        source.clear();

        assertThat(value.labelName()).isEqualTo(List.of("item-0"));
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabProjectSearchListFilter filter = GitLabProjectSearchListFilterBuilder.builder()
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

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("search", "search"),
                        Map.entry("scope", "issues"),
                        Map.entry("ref", "ref"),
                        Map.entry("state", "all"),
                        Map.entry("confidential", "true"),
                        Map.entry("type", "type"),
                        Map.entry("fields", "title"),
                        Map.entry("num_context_lines", "1"),
                        Map.entry("regex", "true"),
                        Map.entry("source_branch", "source_branch"),
                        Map.entry("target_branch", "target_branch"),
                        Map.entry("author_username", "author_username"),
                        Map.entry("label_name", "label_name"),
                        Map.entry("not[source_branch]", "not[source_branch]"),
                        Map.entry("not[target_branch]", "not[target_branch]"),
                        Map.entry("not[author_username]", "not[author_username]"));
    }

    @Test
    void toQueryParameters_shouldHoldOnlyTheRequiredParameters_whenBuiltWithOf() {
        final GitLabProjectSearchListFilter filter =
                GitLabProjectSearchListFilter.of("search", GitLabProjectSearchListScope.ISSUES);

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("search", "search"), Map.entry("scope", "issues"));
    }
}
