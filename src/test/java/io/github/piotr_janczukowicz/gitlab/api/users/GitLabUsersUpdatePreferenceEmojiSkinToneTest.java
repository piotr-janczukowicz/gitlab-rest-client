package io.github.piotr_janczukowicz.gitlab.api.users;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabUsersUpdatePreferenceEmojiSkinToneTest
        extends AbstractClosedStringEnumTest<GitLabUsersUpdatePreferenceEmojiSkinTone> {

    GitLabUsersUpdatePreferenceEmojiSkinToneTest() {
        super(
                GitLabUsersUpdatePreferenceEmojiSkinTone.class,
                GitLabUsersUpdatePreferenceEmojiSkinTone::of,
                GitLabUsersUpdatePreferenceEmojiSkinTone::value,
                "unknown-value");
    }
}
