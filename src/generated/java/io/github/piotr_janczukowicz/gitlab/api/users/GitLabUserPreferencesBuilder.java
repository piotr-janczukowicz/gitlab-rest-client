package io.github.piotr_janczukowicz.gitlab.api.users;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabUserPreferencesBuilder {

    private Long id;
    private Long userId;
    private Boolean viewDiffsFileByFile;
    private Boolean showWhitespaceInDiffs;
    private Boolean passUserIdentitiesToCiJwt;
    private Boolean policyAdvancedEditor;
    private GitLabUserPreferencesEmojiSkinTone emojiSkinTone;
    private Boolean mobilePushWorkingHoursEnabled;
    private Integer mobilePushWorkingHoursStart;
    private Integer mobilePushWorkingHoursEnd;
    private List<String> mobilePushWorkingDays;
    private String mobilePushWorkingHoursTimeZone;

    private GitLabUserPreferencesBuilder() {}

    public static GitLabUserPreferencesBuilder builder() {
        return new GitLabUserPreferencesBuilder();
    }

    public static GitLabUserPreferencesBuilder builder(final GitLabUserPreferences from) {
        return new GitLabUserPreferencesBuilder()
                .id(from.id())
                .userId(from.userId())
                .viewDiffsFileByFile(from.viewDiffsFileByFile())
                .showWhitespaceInDiffs(from.showWhitespaceInDiffs())
                .passUserIdentitiesToCiJwt(from.passUserIdentitiesToCiJwt())
                .policyAdvancedEditor(from.policyAdvancedEditor())
                .emojiSkinTone(from.emojiSkinTone())
                .mobilePushWorkingHoursEnabled(from.mobilePushWorkingHoursEnabled())
                .mobilePushWorkingHoursStart(from.mobilePushWorkingHoursStart())
                .mobilePushWorkingHoursEnd(from.mobilePushWorkingHoursEnd())
                .mobilePushWorkingDays(from.mobilePushWorkingDays())
                .mobilePushWorkingHoursTimeZone(from.mobilePushWorkingHoursTimeZone());
    }

    public GitLabUserPreferencesBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabUserPreferencesBuilder userId(final Long userId) {
        this.userId = userId;
        return this;
    }

    public GitLabUserPreferencesBuilder viewDiffsFileByFile(final Boolean viewDiffsFileByFile) {
        this.viewDiffsFileByFile = viewDiffsFileByFile;
        return this;
    }

    public GitLabUserPreferencesBuilder showWhitespaceInDiffs(final Boolean showWhitespaceInDiffs) {
        this.showWhitespaceInDiffs = showWhitespaceInDiffs;
        return this;
    }

    public GitLabUserPreferencesBuilder passUserIdentitiesToCiJwt(final Boolean passUserIdentitiesToCiJwt) {
        this.passUserIdentitiesToCiJwt = passUserIdentitiesToCiJwt;
        return this;
    }

    public GitLabUserPreferencesBuilder policyAdvancedEditor(final Boolean policyAdvancedEditor) {
        this.policyAdvancedEditor = policyAdvancedEditor;
        return this;
    }

    public GitLabUserPreferencesBuilder emojiSkinTone(final GitLabUserPreferencesEmojiSkinTone emojiSkinTone) {
        this.emojiSkinTone = emojiSkinTone;
        return this;
    }

    public GitLabUserPreferencesBuilder mobilePushWorkingHoursEnabled(final Boolean mobilePushWorkingHoursEnabled) {
        this.mobilePushWorkingHoursEnabled = mobilePushWorkingHoursEnabled;
        return this;
    }

    public GitLabUserPreferencesBuilder mobilePushWorkingHoursStart(final Integer mobilePushWorkingHoursStart) {
        this.mobilePushWorkingHoursStart = mobilePushWorkingHoursStart;
        return this;
    }

    public GitLabUserPreferencesBuilder mobilePushWorkingHoursEnd(final Integer mobilePushWorkingHoursEnd) {
        this.mobilePushWorkingHoursEnd = mobilePushWorkingHoursEnd;
        return this;
    }

    public GitLabUserPreferencesBuilder mobilePushWorkingDays(final List<String> mobilePushWorkingDays) {
        this.mobilePushWorkingDays = mobilePushWorkingDays;
        return this;
    }

    public GitLabUserPreferencesBuilder mobilePushWorkingHoursTimeZone(final String mobilePushWorkingHoursTimeZone) {
        this.mobilePushWorkingHoursTimeZone = mobilePushWorkingHoursTimeZone;
        return this;
    }

    public GitLabUserPreferences build() {
        return new GitLabUserPreferences(id, userId, viewDiffsFileByFile, showWhitespaceInDiffs, passUserIdentitiesToCiJwt, policyAdvancedEditor, emojiSkinTone, mobilePushWorkingHoursEnabled, mobilePushWorkingHoursStart, mobilePushWorkingHoursEnd, mobilePushWorkingDays, mobilePushWorkingHoursTimeZone);
    }
}
