package io.github.piotr_janczukowicz.gitlab.api.rollouts;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabRolloutsCreateChannelToken(String channelName, String token) {
    public GitLabRolloutsCreateChannelToken {
        requireNonNull(channelName, "channelName");
        requireMaxLength(channelName, 255, "channelName");
        requireNonNull(token, "token");
        requireMaxLength(token, 4096, "token");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code token} redacted
     */
    @Override
    public String toString() {
        return "GitLabRolloutsCreateChannelToken[channelName=" + channelName + ", token=<redacted>]";
    }
}
