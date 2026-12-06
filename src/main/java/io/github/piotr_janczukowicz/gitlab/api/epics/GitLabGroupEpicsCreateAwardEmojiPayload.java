package io.github.piotr_janczukowicz.gitlab.api.epics;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupEpicsCreateAwardEmojiPayload(String name) {
    public GitLabGroupEpicsCreateAwardEmojiPayload {
        requireNonNull(name, "name");
    }
}
