package io.github.piotr_janczukowicz.gitlab.api.users;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabUsersUpdatePreferencePayloadBuilder {

    private Boolean viewDiffsFileByFile;
    private Boolean showWhitespaceInDiffs;
    private Boolean passUserIdentitiesToCiJwt;
    private Boolean policyAdvancedEditor;
    private GitLabUsersUpdatePreferenceEmojiSkinTone emojiSkinTone;
    private Boolean mobilePushWorkingHoursEnabled;
    private Integer mobilePushWorkingHoursStart;
    private Integer mobilePushWorkingHoursEnd;
    private List<GitLabUsersUpdatePreferenceMobilePushWorkingDay> mobilePushWorkingDays;
    private String mobilePushWorkingHoursTimeZone;

    private GitLabUsersUpdatePreferencePayloadBuilder() {}

    public static GitLabUsersUpdatePreferencePayloadBuilder builder() {
        return new GitLabUsersUpdatePreferencePayloadBuilder();
    }

    public static GitLabUsersUpdatePreferencePayloadBuilder builder(final GitLabUsersUpdatePreferencePayload from) {
        return new GitLabUsersUpdatePreferencePayloadBuilder()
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

    public GitLabUsersUpdatePreferencePayloadBuilder viewDiffsFileByFile(final Boolean viewDiffsFileByFile) {
        this.viewDiffsFileByFile = viewDiffsFileByFile;
        return this;
    }

    public GitLabUsersUpdatePreferencePayloadBuilder showWhitespaceInDiffs(final Boolean showWhitespaceInDiffs) {
        this.showWhitespaceInDiffs = showWhitespaceInDiffs;
        return this;
    }

    public GitLabUsersUpdatePreferencePayloadBuilder passUserIdentitiesToCiJwt(final Boolean passUserIdentitiesToCiJwt) {
        this.passUserIdentitiesToCiJwt = passUserIdentitiesToCiJwt;
        return this;
    }

    public GitLabUsersUpdatePreferencePayloadBuilder policyAdvancedEditor(final Boolean policyAdvancedEditor) {
        this.policyAdvancedEditor = policyAdvancedEditor;
        return this;
    }

    public GitLabUsersUpdatePreferencePayloadBuilder emojiSkinTone(final GitLabUsersUpdatePreferenceEmojiSkinTone emojiSkinTone) {
        this.emojiSkinTone = emojiSkinTone;
        return this;
    }

    public GitLabUsersUpdatePreferencePayloadBuilder mobilePushWorkingHoursEnabled(final Boolean mobilePushWorkingHoursEnabled) {
        this.mobilePushWorkingHoursEnabled = mobilePushWorkingHoursEnabled;
        return this;
    }

    public GitLabUsersUpdatePreferencePayloadBuilder mobilePushWorkingHoursStart(final Integer mobilePushWorkingHoursStart) {
        this.mobilePushWorkingHoursStart = mobilePushWorkingHoursStart;
        return this;
    }

    public GitLabUsersUpdatePreferencePayloadBuilder mobilePushWorkingHoursEnd(final Integer mobilePushWorkingHoursEnd) {
        this.mobilePushWorkingHoursEnd = mobilePushWorkingHoursEnd;
        return this;
    }

    public GitLabUsersUpdatePreferencePayloadBuilder mobilePushWorkingDays(final List<GitLabUsersUpdatePreferenceMobilePushWorkingDay> mobilePushWorkingDays) {
        this.mobilePushWorkingDays = mobilePushWorkingDays;
        return this;
    }

    public GitLabUsersUpdatePreferencePayloadBuilder mobilePushWorkingHoursTimeZone(final String mobilePushWorkingHoursTimeZone) {
        this.mobilePushWorkingHoursTimeZone = mobilePushWorkingHoursTimeZone;
        return this;
    }

    public GitLabUsersUpdatePreferencePayload build() {
        return new GitLabUsersUpdatePreferencePayload(viewDiffsFileByFile, showWhitespaceInDiffs, passUserIdentitiesToCiJwt, policyAdvancedEditor, emojiSkinTone, mobilePushWorkingHoursEnabled, mobilePushWorkingHoursStart, mobilePushWorkingHoursEnd, mobilePushWorkingDays, mobilePushWorkingHoursTimeZone);
    }
}
