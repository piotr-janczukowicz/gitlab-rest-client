package io.github.piotr_janczukowicz.gitlab.api.users;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitLabUsersUpdatePreferencePayloadTest {

    @Test
    void constructor_shouldRefuse_whenMobilePushWorkingHoursStartIsBelowTheMinimum() {
        final GitLabUsersUpdatePreferencePayloadBuilder builder = GitLabUsersUpdatePreferencePayloadBuilder.builder(
                        UsersCatalogFixtures.usersUpdatePreferencePayload())
                .viewDiffsFileByFile(null)
                .showWhitespaceInDiffs(null)
                .passUserIdentitiesToCiJwt(null)
                .policyAdvancedEditor(null)
                .emojiSkinTone(null)
                .mobilePushWorkingHoursEnabled(null)
                .mobilePushWorkingHoursEnd(null)
                .mobilePushWorkingDays(null)
                .mobilePushWorkingHoursTimeZone(null)
                .mobilePushWorkingHoursStart(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenMobilePushWorkingHoursStartIsTheMinimum() {
        final GitLabUsersUpdatePreferencePayloadBuilder builder = GitLabUsersUpdatePreferencePayloadBuilder.builder(
                        UsersCatalogFixtures.usersUpdatePreferencePayload())
                .viewDiffsFileByFile(null)
                .showWhitespaceInDiffs(null)
                .passUserIdentitiesToCiJwt(null)
                .policyAdvancedEditor(null)
                .emojiSkinTone(null)
                .mobilePushWorkingHoursEnabled(null)
                .mobilePushWorkingHoursEnd(null)
                .mobilePushWorkingDays(null)
                .mobilePushWorkingHoursTimeZone(null)
                .mobilePushWorkingHoursStart(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenMobilePushWorkingHoursStartIsAboveTheMaximum() {
        final GitLabUsersUpdatePreferencePayloadBuilder builder = GitLabUsersUpdatePreferencePayloadBuilder.builder(
                        UsersCatalogFixtures.usersUpdatePreferencePayload())
                .viewDiffsFileByFile(null)
                .showWhitespaceInDiffs(null)
                .passUserIdentitiesToCiJwt(null)
                .policyAdvancedEditor(null)
                .emojiSkinTone(null)
                .mobilePushWorkingHoursEnabled(null)
                .mobilePushWorkingHoursEnd(null)
                .mobilePushWorkingDays(null)
                .mobilePushWorkingHoursTimeZone(null)
                .mobilePushWorkingHoursStart(1440);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenMobilePushWorkingHoursStartIsTheMaximum() {
        final GitLabUsersUpdatePreferencePayloadBuilder builder = GitLabUsersUpdatePreferencePayloadBuilder.builder(
                        UsersCatalogFixtures.usersUpdatePreferencePayload())
                .viewDiffsFileByFile(null)
                .showWhitespaceInDiffs(null)
                .passUserIdentitiesToCiJwt(null)
                .policyAdvancedEditor(null)
                .emojiSkinTone(null)
                .mobilePushWorkingHoursEnabled(null)
                .mobilePushWorkingHoursEnd(null)
                .mobilePushWorkingDays(null)
                .mobilePushWorkingHoursTimeZone(null)
                .mobilePushWorkingHoursStart(1439);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenMobilePushWorkingHoursEndIsBelowTheMinimum() {
        final GitLabUsersUpdatePreferencePayloadBuilder builder = GitLabUsersUpdatePreferencePayloadBuilder.builder(
                        UsersCatalogFixtures.usersUpdatePreferencePayload())
                .viewDiffsFileByFile(null)
                .showWhitespaceInDiffs(null)
                .passUserIdentitiesToCiJwt(null)
                .policyAdvancedEditor(null)
                .emojiSkinTone(null)
                .mobilePushWorkingHoursEnabled(null)
                .mobilePushWorkingHoursStart(null)
                .mobilePushWorkingDays(null)
                .mobilePushWorkingHoursTimeZone(null)
                .mobilePushWorkingHoursEnd(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenMobilePushWorkingHoursEndIsTheMinimum() {
        final GitLabUsersUpdatePreferencePayloadBuilder builder = GitLabUsersUpdatePreferencePayloadBuilder.builder(
                        UsersCatalogFixtures.usersUpdatePreferencePayload())
                .viewDiffsFileByFile(null)
                .showWhitespaceInDiffs(null)
                .passUserIdentitiesToCiJwt(null)
                .policyAdvancedEditor(null)
                .emojiSkinTone(null)
                .mobilePushWorkingHoursEnabled(null)
                .mobilePushWorkingHoursStart(null)
                .mobilePushWorkingDays(null)
                .mobilePushWorkingHoursTimeZone(null)
                .mobilePushWorkingHoursEnd(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenMobilePushWorkingHoursEndIsAboveTheMaximum() {
        final GitLabUsersUpdatePreferencePayloadBuilder builder = GitLabUsersUpdatePreferencePayloadBuilder.builder(
                        UsersCatalogFixtures.usersUpdatePreferencePayload())
                .viewDiffsFileByFile(null)
                .showWhitespaceInDiffs(null)
                .passUserIdentitiesToCiJwt(null)
                .policyAdvancedEditor(null)
                .emojiSkinTone(null)
                .mobilePushWorkingHoursEnabled(null)
                .mobilePushWorkingHoursStart(null)
                .mobilePushWorkingDays(null)
                .mobilePushWorkingHoursTimeZone(null)
                .mobilePushWorkingHoursEnd(1440);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenMobilePushWorkingHoursEndIsTheMaximum() {
        final GitLabUsersUpdatePreferencePayloadBuilder builder = GitLabUsersUpdatePreferencePayloadBuilder.builder(
                        UsersCatalogFixtures.usersUpdatePreferencePayload())
                .viewDiffsFileByFile(null)
                .showWhitespaceInDiffs(null)
                .passUserIdentitiesToCiJwt(null)
                .policyAdvancedEditor(null)
                .emojiSkinTone(null)
                .mobilePushWorkingHoursEnabled(null)
                .mobilePushWorkingHoursStart(null)
                .mobilePushWorkingDays(null)
                .mobilePushWorkingHoursTimeZone(null)
                .mobilePushWorkingHoursEnd(1439);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldCopyMobilePushWorkingDays_whenSourceChanges() {
        final List<GitLabUsersUpdatePreferenceMobilePushWorkingDay> source =
                new ArrayList<>(List.of(GitLabUsersUpdatePreferenceMobilePushWorkingDay.MONDAY));
        final GitLabUsersUpdatePreferencePayload value = GitLabUsersUpdatePreferencePayloadBuilder.builder(
                        UsersCatalogFixtures.usersUpdatePreferencePayload())
                .viewDiffsFileByFile(null)
                .showWhitespaceInDiffs(null)
                .passUserIdentitiesToCiJwt(null)
                .policyAdvancedEditor(null)
                .emojiSkinTone(null)
                .mobilePushWorkingHoursEnabled(null)
                .mobilePushWorkingHoursStart(null)
                .mobilePushWorkingHoursEnd(null)
                .mobilePushWorkingHoursTimeZone(null)
                .mobilePushWorkingDays(source)
                .build();

        source.clear();

        assertThat(value.mobilePushWorkingDays())
                .isEqualTo(List.of(GitLabUsersUpdatePreferenceMobilePushWorkingDay.MONDAY));
    }

    @Test
    void constructor_shouldRefuse_whenMobilePushWorkingHoursTimeZoneIsTooLong() {
        final GitLabUsersUpdatePreferencePayloadBuilder builder = GitLabUsersUpdatePreferencePayloadBuilder.builder(
                        UsersCatalogFixtures.usersUpdatePreferencePayload())
                .viewDiffsFileByFile(null)
                .showWhitespaceInDiffs(null)
                .passUserIdentitiesToCiJwt(null)
                .policyAdvancedEditor(null)
                .emojiSkinTone(null)
                .mobilePushWorkingHoursEnabled(null)
                .mobilePushWorkingHoursStart(null)
                .mobilePushWorkingHoursEnd(null)
                .mobilePushWorkingDays(null)
                .mobilePushWorkingHoursTimeZone("x".repeat(65));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenMobilePushWorkingHoursTimeZoneHasTheMaximumLength() {
        final GitLabUsersUpdatePreferencePayloadBuilder builder = GitLabUsersUpdatePreferencePayloadBuilder.builder(
                        UsersCatalogFixtures.usersUpdatePreferencePayload())
                .viewDiffsFileByFile(null)
                .showWhitespaceInDiffs(null)
                .passUserIdentitiesToCiJwt(null)
                .policyAdvancedEditor(null)
                .emojiSkinTone(null)
                .mobilePushWorkingHoursEnabled(null)
                .mobilePushWorkingHoursStart(null)
                .mobilePushWorkingHoursEnd(null)
                .mobilePushWorkingDays(null)
                .mobilePushWorkingHoursTimeZone("x".repeat(64));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenNoRequiredSetIsGiven() {
        final GitLabUsersUpdatePreferencePayloadBuilder builder = GitLabUsersUpdatePreferencePayloadBuilder.builder(
                        UsersCatalogFixtures.usersUpdatePreferencePayload())
                .viewDiffsFileByFile(null)
                .showWhitespaceInDiffs(null)
                .passUserIdentitiesToCiJwt(null)
                .policyAdvancedEditor(null)
                .emojiSkinTone(null)
                .mobilePushWorkingHoursEnabled(null)
                .mobilePushWorkingHoursStart(null)
                .mobilePushWorkingHoursEnd(null)
                .mobilePushWorkingDays(null)
                .mobilePushWorkingHoursTimeZone(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(
                        "at least one of viewDiffsFileByFile, showWhitespaceInDiffs, passUserIdentitiesToCiJwt, policyAdvancedEditor, emojiSkinTone, mobilePushWorkingHoursEnabled, mobilePushWorkingHoursStart, mobilePushWorkingHoursEnd, mobilePushWorkingDays or mobilePushWorkingHoursTimeZone is required");
    }

    private static GitLabUsersUpdatePreferencePayloadBuilder valid() {
        return GitLabUsersUpdatePreferencePayloadBuilder.builder(UsersCatalogFixtures.usersUpdatePreferencePayload());
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of(
                        "only view diffs file by file is given",
                        valid().viewDiffsFileByFile(true)
                                .showWhitespaceInDiffs(null)
                                .passUserIdentitiesToCiJwt(null)
                                .policyAdvancedEditor(null)
                                .emojiSkinTone(null)
                                .mobilePushWorkingHoursEnabled(null)
                                .mobilePushWorkingHoursStart(null)
                                .mobilePushWorkingHoursEnd(null)
                                .mobilePushWorkingDays(null)
                                .mobilePushWorkingHoursTimeZone(null)),
                Arguments.of(
                        "only show whitespace in diffs is given",
                        valid().viewDiffsFileByFile(null)
                                .showWhitespaceInDiffs(true)
                                .passUserIdentitiesToCiJwt(null)
                                .policyAdvancedEditor(null)
                                .emojiSkinTone(null)
                                .mobilePushWorkingHoursEnabled(null)
                                .mobilePushWorkingHoursStart(null)
                                .mobilePushWorkingHoursEnd(null)
                                .mobilePushWorkingDays(null)
                                .mobilePushWorkingHoursTimeZone(null)),
                Arguments.of(
                        "only pass user identities to ci jwt is given",
                        valid().viewDiffsFileByFile(null)
                                .showWhitespaceInDiffs(null)
                                .passUserIdentitiesToCiJwt(true)
                                .policyAdvancedEditor(null)
                                .emojiSkinTone(null)
                                .mobilePushWorkingHoursEnabled(null)
                                .mobilePushWorkingHoursStart(null)
                                .mobilePushWorkingHoursEnd(null)
                                .mobilePushWorkingDays(null)
                                .mobilePushWorkingHoursTimeZone(null)),
                Arguments.of(
                        "only policy advanced editor is given",
                        valid().viewDiffsFileByFile(null)
                                .showWhitespaceInDiffs(null)
                                .passUserIdentitiesToCiJwt(null)
                                .policyAdvancedEditor(true)
                                .emojiSkinTone(null)
                                .mobilePushWorkingHoursEnabled(null)
                                .mobilePushWorkingHoursStart(null)
                                .mobilePushWorkingHoursEnd(null)
                                .mobilePushWorkingDays(null)
                                .mobilePushWorkingHoursTimeZone(null)),
                Arguments.of(
                        "only emoji skin tone is given",
                        valid().viewDiffsFileByFile(null)
                                .showWhitespaceInDiffs(null)
                                .passUserIdentitiesToCiJwt(null)
                                .policyAdvancedEditor(null)
                                .emojiSkinTone(GitLabUsersUpdatePreferenceEmojiSkinTone.DEFAULT)
                                .mobilePushWorkingHoursEnabled(null)
                                .mobilePushWorkingHoursStart(null)
                                .mobilePushWorkingHoursEnd(null)
                                .mobilePushWorkingDays(null)
                                .mobilePushWorkingHoursTimeZone(null)),
                Arguments.of(
                        "only mobile push working hours enabled is given",
                        valid().viewDiffsFileByFile(null)
                                .showWhitespaceInDiffs(null)
                                .passUserIdentitiesToCiJwt(null)
                                .policyAdvancedEditor(null)
                                .emojiSkinTone(null)
                                .mobilePushWorkingHoursEnabled(true)
                                .mobilePushWorkingHoursStart(null)
                                .mobilePushWorkingHoursEnd(null)
                                .mobilePushWorkingDays(null)
                                .mobilePushWorkingHoursTimeZone(null)),
                Arguments.of(
                        "only mobile push working hours start is given",
                        valid().viewDiffsFileByFile(null)
                                .showWhitespaceInDiffs(null)
                                .passUserIdentitiesToCiJwt(null)
                                .policyAdvancedEditor(null)
                                .emojiSkinTone(null)
                                .mobilePushWorkingHoursEnabled(null)
                                .mobilePushWorkingHoursStart(1)
                                .mobilePushWorkingHoursEnd(null)
                                .mobilePushWorkingDays(null)
                                .mobilePushWorkingHoursTimeZone(null)),
                Arguments.of(
                        "only mobile push working hours end is given",
                        valid().viewDiffsFileByFile(null)
                                .showWhitespaceInDiffs(null)
                                .passUserIdentitiesToCiJwt(null)
                                .policyAdvancedEditor(null)
                                .emojiSkinTone(null)
                                .mobilePushWorkingHoursEnabled(null)
                                .mobilePushWorkingHoursStart(null)
                                .mobilePushWorkingHoursEnd(1)
                                .mobilePushWorkingDays(null)
                                .mobilePushWorkingHoursTimeZone(null)),
                Arguments.of(
                        "only mobile push working days is given",
                        valid().viewDiffsFileByFile(null)
                                .showWhitespaceInDiffs(null)
                                .passUserIdentitiesToCiJwt(null)
                                .policyAdvancedEditor(null)
                                .emojiSkinTone(null)
                                .mobilePushWorkingHoursEnabled(null)
                                .mobilePushWorkingHoursStart(null)
                                .mobilePushWorkingHoursEnd(null)
                                .mobilePushWorkingDays(List.of(GitLabUsersUpdatePreferenceMobilePushWorkingDay.MONDAY))
                                .mobilePushWorkingHoursTimeZone(null)),
                Arguments.of(
                        "only mobile push working hours time zone is given",
                        valid().viewDiffsFileByFile(null)
                                .showWhitespaceInDiffs(null)
                                .passUserIdentitiesToCiJwt(null)
                                .policyAdvancedEditor(null)
                                .emojiSkinTone(null)
                                .mobilePushWorkingHoursEnabled(null)
                                .mobilePushWorkingHoursStart(null)
                                .mobilePushWorkingHoursEnd(null)
                                .mobilePushWorkingDays(null)
                                .mobilePushWorkingHoursTimeZone("item")));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitLabUsersUpdatePreferencePayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
