package io.github.piotr_janczukowicz.gitlab.api.users;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabUserPreferences(
        @Nullable Long id,
        @Nullable Long userId,
        @Nullable Boolean viewDiffsFileByFile,
        @Nullable Boolean showWhitespaceInDiffs,
        @Nullable Boolean passUserIdentitiesToCiJwt,
        @Nullable Boolean policyAdvancedEditor,
        @Nullable GitLabUserPreferencesEmojiSkinTone emojiSkinTone,
        @Nullable Boolean mobilePushWorkingHoursEnabled,
        @Nullable Integer mobilePushWorkingHoursStart,
        @Nullable Integer mobilePushWorkingHoursEnd,
        @Nullable List<String> mobilePushWorkingDays,
        @Nullable String mobilePushWorkingHoursTimeZone) {}
