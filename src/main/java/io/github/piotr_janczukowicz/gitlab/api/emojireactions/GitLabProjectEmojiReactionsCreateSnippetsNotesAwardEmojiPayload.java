package io.github.piotr_janczukowicz.gitlab.api.emojireactions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectEmojiReactionsCreateSnippetsNotesAwardEmojiPayload(String name) {
    public GitLabProjectEmojiReactionsCreateSnippetsNotesAwardEmojiPayload {
        requireNonNull(name, "name");
    }
}
