package io.github.piotr_janczukowicz.gitlab.api.projectpushrules;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabProjectPushRulesUpdatePayloadTest {

    @Test
    void constructor_shouldRefuse_whenNoRequiredSetIsGiven() {
        final GitLabProjectPushRulesUpdatePayloadBuilder builder = GitLabProjectPushRulesUpdatePayloadBuilder.builder(
                        ProjectPushRulesCatalogFixtures.projectPushRulesUpdatePayload())
                .denyDeleteTag(null)
                .memberCheck(null)
                .preventSecrets(null)
                .commitMessageRegex(null)
                .commitMessageNegativeRegex(null)
                .branchNameRegex(null)
                .authorEmailRegex(null)
                .fileNameRegex(null)
                .maxFileSize(null)
                .commitCommitterCheck(null)
                .commitCommitterNameCheck(null)
                .rejectUnsignedCommits(null)
                .rejectNonDcoCommits(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(
                        "at least one of denyDeleteTag, memberCheck, preventSecrets, commitMessageRegex, commitMessageNegativeRegex, branchNameRegex, authorEmailRegex, fileNameRegex, maxFileSize, commitCommitterCheck, commitCommitterNameCheck, rejectUnsignedCommits or rejectNonDcoCommits is required");
    }

    private static GitLabProjectPushRulesUpdatePayloadBuilder valid() {
        return GitLabProjectPushRulesUpdatePayloadBuilder.builder(
                ProjectPushRulesCatalogFixtures.projectPushRulesUpdatePayload());
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of(
                        "only deny delete tag is given",
                        valid().denyDeleteTag(true)
                                .memberCheck(null)
                                .preventSecrets(null)
                                .commitMessageRegex(null)
                                .commitMessageNegativeRegex(null)
                                .branchNameRegex(null)
                                .authorEmailRegex(null)
                                .fileNameRegex(null)
                                .maxFileSize(null)
                                .commitCommitterCheck(null)
                                .commitCommitterNameCheck(null)
                                .rejectUnsignedCommits(null)
                                .rejectNonDcoCommits(null)),
                Arguments.of(
                        "only member check is given",
                        valid().denyDeleteTag(null)
                                .memberCheck(true)
                                .preventSecrets(null)
                                .commitMessageRegex(null)
                                .commitMessageNegativeRegex(null)
                                .branchNameRegex(null)
                                .authorEmailRegex(null)
                                .fileNameRegex(null)
                                .maxFileSize(null)
                                .commitCommitterCheck(null)
                                .commitCommitterNameCheck(null)
                                .rejectUnsignedCommits(null)
                                .rejectNonDcoCommits(null)),
                Arguments.of(
                        "only prevent secrets is given",
                        valid().denyDeleteTag(null)
                                .memberCheck(null)
                                .preventSecrets(true)
                                .commitMessageRegex(null)
                                .commitMessageNegativeRegex(null)
                                .branchNameRegex(null)
                                .authorEmailRegex(null)
                                .fileNameRegex(null)
                                .maxFileSize(null)
                                .commitCommitterCheck(null)
                                .commitCommitterNameCheck(null)
                                .rejectUnsignedCommits(null)
                                .rejectNonDcoCommits(null)),
                Arguments.of(
                        "only commit message regex is given",
                        valid().denyDeleteTag(null)
                                .memberCheck(null)
                                .preventSecrets(null)
                                .commitMessageRegex("item")
                                .commitMessageNegativeRegex(null)
                                .branchNameRegex(null)
                                .authorEmailRegex(null)
                                .fileNameRegex(null)
                                .maxFileSize(null)
                                .commitCommitterCheck(null)
                                .commitCommitterNameCheck(null)
                                .rejectUnsignedCommits(null)
                                .rejectNonDcoCommits(null)),
                Arguments.of(
                        "only commit message negative regex is given",
                        valid().denyDeleteTag(null)
                                .memberCheck(null)
                                .preventSecrets(null)
                                .commitMessageRegex(null)
                                .commitMessageNegativeRegex("item")
                                .branchNameRegex(null)
                                .authorEmailRegex(null)
                                .fileNameRegex(null)
                                .maxFileSize(null)
                                .commitCommitterCheck(null)
                                .commitCommitterNameCheck(null)
                                .rejectUnsignedCommits(null)
                                .rejectNonDcoCommits(null)),
                Arguments.of(
                        "only branch name regex is given",
                        valid().denyDeleteTag(null)
                                .memberCheck(null)
                                .preventSecrets(null)
                                .commitMessageRegex(null)
                                .commitMessageNegativeRegex(null)
                                .branchNameRegex("item")
                                .authorEmailRegex(null)
                                .fileNameRegex(null)
                                .maxFileSize(null)
                                .commitCommitterCheck(null)
                                .commitCommitterNameCheck(null)
                                .rejectUnsignedCommits(null)
                                .rejectNonDcoCommits(null)),
                Arguments.of(
                        "only author email regex is given",
                        valid().denyDeleteTag(null)
                                .memberCheck(null)
                                .preventSecrets(null)
                                .commitMessageRegex(null)
                                .commitMessageNegativeRegex(null)
                                .branchNameRegex(null)
                                .authorEmailRegex("item")
                                .fileNameRegex(null)
                                .maxFileSize(null)
                                .commitCommitterCheck(null)
                                .commitCommitterNameCheck(null)
                                .rejectUnsignedCommits(null)
                                .rejectNonDcoCommits(null)),
                Arguments.of(
                        "only file name regex is given",
                        valid().denyDeleteTag(null)
                                .memberCheck(null)
                                .preventSecrets(null)
                                .commitMessageRegex(null)
                                .commitMessageNegativeRegex(null)
                                .branchNameRegex(null)
                                .authorEmailRegex(null)
                                .fileNameRegex("item")
                                .maxFileSize(null)
                                .commitCommitterCheck(null)
                                .commitCommitterNameCheck(null)
                                .rejectUnsignedCommits(null)
                                .rejectNonDcoCommits(null)),
                Arguments.of(
                        "only max file size is given",
                        valid().denyDeleteTag(null)
                                .memberCheck(null)
                                .preventSecrets(null)
                                .commitMessageRegex(null)
                                .commitMessageNegativeRegex(null)
                                .branchNameRegex(null)
                                .authorEmailRegex(null)
                                .fileNameRegex(null)
                                .maxFileSize(3_000_000_000L)
                                .commitCommitterCheck(null)
                                .commitCommitterNameCheck(null)
                                .rejectUnsignedCommits(null)
                                .rejectNonDcoCommits(null)),
                Arguments.of(
                        "only commit committer check is given",
                        valid().denyDeleteTag(null)
                                .memberCheck(null)
                                .preventSecrets(null)
                                .commitMessageRegex(null)
                                .commitMessageNegativeRegex(null)
                                .branchNameRegex(null)
                                .authorEmailRegex(null)
                                .fileNameRegex(null)
                                .maxFileSize(null)
                                .commitCommitterCheck(true)
                                .commitCommitterNameCheck(null)
                                .rejectUnsignedCommits(null)
                                .rejectNonDcoCommits(null)),
                Arguments.of(
                        "only commit committer name check is given",
                        valid().denyDeleteTag(null)
                                .memberCheck(null)
                                .preventSecrets(null)
                                .commitMessageRegex(null)
                                .commitMessageNegativeRegex(null)
                                .branchNameRegex(null)
                                .authorEmailRegex(null)
                                .fileNameRegex(null)
                                .maxFileSize(null)
                                .commitCommitterCheck(null)
                                .commitCommitterNameCheck(true)
                                .rejectUnsignedCommits(null)
                                .rejectNonDcoCommits(null)),
                Arguments.of(
                        "only reject unsigned commits is given",
                        valid().denyDeleteTag(null)
                                .memberCheck(null)
                                .preventSecrets(null)
                                .commitMessageRegex(null)
                                .commitMessageNegativeRegex(null)
                                .branchNameRegex(null)
                                .authorEmailRegex(null)
                                .fileNameRegex(null)
                                .maxFileSize(null)
                                .commitCommitterCheck(null)
                                .commitCommitterNameCheck(null)
                                .rejectUnsignedCommits(true)
                                .rejectNonDcoCommits(null)),
                Arguments.of(
                        "only reject non dco commits is given",
                        valid().denyDeleteTag(null)
                                .memberCheck(null)
                                .preventSecrets(null)
                                .commitMessageRegex(null)
                                .commitMessageNegativeRegex(null)
                                .branchNameRegex(null)
                                .authorEmailRegex(null)
                                .fileNameRegex(null)
                                .maxFileSize(null)
                                .commitCommitterCheck(null)
                                .commitCommitterNameCheck(null)
                                .rejectUnsignedCommits(null)
                                .rejectNonDcoCommits(true)));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitLabProjectPushRulesUpdatePayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
