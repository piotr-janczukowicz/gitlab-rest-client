package io.github.piotr_janczukowicz.gitlab.api.users;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabUserPreferencesEmojiSkinToneTest extends AbstractOpenStringEnumTest<GitLabUserPreferencesEmojiSkinTone> {

    GitLabUserPreferencesEmojiSkinToneTest() {
        super(
                GitLabUserPreferencesEmojiSkinTone.class,
                GitLabUserPreferencesEmojiSkinTone::of,
                GitLabUserPreferencesEmojiSkinTone::value,
                "unknown-value",
                GitLabUserPreferencesEmojiSkinTone.UNRECOGNIZED);
    }
}
