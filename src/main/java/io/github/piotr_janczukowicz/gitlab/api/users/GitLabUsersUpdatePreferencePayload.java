package io.github.piotr_janczukowicz.gitlab.api.users;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireBetween;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabUsersUpdatePreferencePayload(
        @Nullable Boolean viewDiffsFileByFile,
        @Nullable Boolean showWhitespaceInDiffs,
        @Nullable Boolean passUserIdentitiesToCiJwt,
        @Nullable Boolean policyAdvancedEditor,
        @Nullable GitLabUsersUpdatePreferenceEmojiSkinTone emojiSkinTone,
        @Nullable Boolean mobilePushWorkingHoursEnabled,
        @Nullable Integer mobilePushWorkingHoursStart,
        @Nullable Integer mobilePushWorkingHoursEnd,
        @Nullable List<GitLabUsersUpdatePreferenceMobilePushWorkingDay> mobilePushWorkingDays,
        @Nullable String mobilePushWorkingHoursTimeZone) {
    public GitLabUsersUpdatePreferencePayload {
        requireBetween(mobilePushWorkingHoursStart, 0, 1439, "mobilePushWorkingHoursStart");
        requireBetween(mobilePushWorkingHoursEnd, 0, 1439, "mobilePushWorkingHoursEnd");
        mobilePushWorkingDays = ListUtils.copy(mobilePushWorkingDays);
        requireMaxLength(mobilePushWorkingHoursTimeZone, 64, "mobilePushWorkingHoursTimeZone");
        if (viewDiffsFileByFile == null
                && showWhitespaceInDiffs == null
                && passUserIdentitiesToCiJwt == null
                && policyAdvancedEditor == null
                && emojiSkinTone == null
                && mobilePushWorkingHoursEnabled == null
                && mobilePushWorkingHoursStart == null
                && mobilePushWorkingHoursEnd == null
                && mobilePushWorkingDays == null
                && mobilePushWorkingHoursTimeZone == null) {
            throw new IllegalArgumentException(
                    "at least one of viewDiffsFileByFile, showWhitespaceInDiffs, passUserIdentitiesToCiJwt, policyAdvancedEditor, emojiSkinTone, mobilePushWorkingHoursEnabled, mobilePushWorkingHoursStart, mobilePushWorkingHoursEnd, mobilePushWorkingDays or mobilePushWorkingHoursTimeZone is required");
        }
    }
}
