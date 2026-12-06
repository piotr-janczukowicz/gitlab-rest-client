package io.github.piotr_janczukowicz.gitlab.api.broadcastmessages;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabBroadcastMessagesCreatePayloadBuilder {

    private String message;
    private Instant startsAt;
    private Instant endsAt;
    private String color;
    private String font;
    private List<GitLabBroadcastMessagesCreateTargetAccessLevel> targetAccessLevels;
    private String targetPath;
    private GitLabBroadcastMessagesCreateBroadcastType broadcastType;
    private Boolean dismissable;
    private GitLabBroadcastMessagesCreateTheme theme;

    private GitLabBroadcastMessagesCreatePayloadBuilder() {}

    public static GitLabBroadcastMessagesCreatePayloadBuilder builder() {
        return new GitLabBroadcastMessagesCreatePayloadBuilder();
    }

    public static GitLabBroadcastMessagesCreatePayloadBuilder builder(final GitLabBroadcastMessagesCreatePayload from) {
        return new GitLabBroadcastMessagesCreatePayloadBuilder()
                .message(from.message())
                .startsAt(from.startsAt())
                .endsAt(from.endsAt())
                .color(from.color())
                .font(from.font())
                .targetAccessLevels(from.targetAccessLevels())
                .targetPath(from.targetPath())
                .broadcastType(from.broadcastType())
                .dismissable(from.dismissable())
                .theme(from.theme());
    }

    public GitLabBroadcastMessagesCreatePayloadBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitLabBroadcastMessagesCreatePayloadBuilder startsAt(final Instant startsAt) {
        this.startsAt = startsAt;
        return this;
    }

    public GitLabBroadcastMessagesCreatePayloadBuilder endsAt(final Instant endsAt) {
        this.endsAt = endsAt;
        return this;
    }

    public GitLabBroadcastMessagesCreatePayloadBuilder color(final String color) {
        this.color = color;
        return this;
    }

    public GitLabBroadcastMessagesCreatePayloadBuilder font(final String font) {
        this.font = font;
        return this;
    }

    public GitLabBroadcastMessagesCreatePayloadBuilder targetAccessLevels(final List<GitLabBroadcastMessagesCreateTargetAccessLevel> targetAccessLevels) {
        this.targetAccessLevels = targetAccessLevels;
        return this;
    }

    public GitLabBroadcastMessagesCreatePayloadBuilder targetPath(final String targetPath) {
        this.targetPath = targetPath;
        return this;
    }

    public GitLabBroadcastMessagesCreatePayloadBuilder broadcastType(final GitLabBroadcastMessagesCreateBroadcastType broadcastType) {
        this.broadcastType = broadcastType;
        return this;
    }

    public GitLabBroadcastMessagesCreatePayloadBuilder dismissable(final Boolean dismissable) {
        this.dismissable = dismissable;
        return this;
    }

    public GitLabBroadcastMessagesCreatePayloadBuilder theme(final GitLabBroadcastMessagesCreateTheme theme) {
        this.theme = theme;
        return this;
    }

    public GitLabBroadcastMessagesCreatePayload build() {
        return new GitLabBroadcastMessagesCreatePayload(message, startsAt, endsAt, color, font, targetAccessLevels, targetPath, broadcastType, dismissable, theme);
    }
}
