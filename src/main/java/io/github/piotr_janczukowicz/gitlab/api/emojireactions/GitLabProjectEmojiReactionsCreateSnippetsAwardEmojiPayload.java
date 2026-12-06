package io.github.piotr_janczukowicz.gitlab.api.emojireactions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectEmojiReactionsCreateSnippetsAwardEmojiPayload(String name) {
    public GitLabProjectEmojiReactionsCreateSnippetsAwardEmojiPayload {
        requireNonNull(name, "name");
    }
}
