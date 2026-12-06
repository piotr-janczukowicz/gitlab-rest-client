package io.github.piotr_janczukowicz.gitlab.api.keys;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabKeysCreateUserGpgKeyPayload(String key) {
    public GitLabKeysCreateUserGpgKeyPayload {
        requireNonNull(key, "key");
    }
}
