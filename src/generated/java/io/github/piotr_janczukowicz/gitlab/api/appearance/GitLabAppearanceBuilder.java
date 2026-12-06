package io.github.piotr_janczukowicz.gitlab.api.appearance;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabAppearanceBuilder {

    private String title;
    private String description;
    private String pwaName;
    private String pwaShortName;
    private String pwaDescription;
    private String logo;
    private String pwaIcon;
    private String headerLogo;
    private String favicon;
    private String newProjectGuidelines;
    private String memberGuidelines;
    private String profileImageGuidelines;
    private String headerMessage;
    private String footerMessage;
    private String messageBackgroundColor;
    private String messageFontColor;
    private Boolean emailHeaderAndFooterEnabled;
    private String siteName;

    private GitLabAppearanceBuilder() {}

    public static GitLabAppearanceBuilder builder() {
        return new GitLabAppearanceBuilder();
    }

    public static GitLabAppearanceBuilder builder(final GitLabAppearance from) {
        return new GitLabAppearanceBuilder()
                .title(from.title())
                .description(from.description())
                .pwaName(from.pwaName())
                .pwaShortName(from.pwaShortName())
                .pwaDescription(from.pwaDescription())
                .logo(from.logo())
                .pwaIcon(from.pwaIcon())
                .headerLogo(from.headerLogo())
                .favicon(from.favicon())
                .newProjectGuidelines(from.newProjectGuidelines())
                .memberGuidelines(from.memberGuidelines())
                .profileImageGuidelines(from.profileImageGuidelines())
                .headerMessage(from.headerMessage())
                .footerMessage(from.footerMessage())
                .messageBackgroundColor(from.messageBackgroundColor())
                .messageFontColor(from.messageFontColor())
                .emailHeaderAndFooterEnabled(from.emailHeaderAndFooterEnabled())
                .siteName(from.siteName());
    }

    public GitLabAppearanceBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabAppearanceBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabAppearanceBuilder pwaName(final String pwaName) {
        this.pwaName = pwaName;
        return this;
    }

    public GitLabAppearanceBuilder pwaShortName(final String pwaShortName) {
        this.pwaShortName = pwaShortName;
        return this;
    }

    public GitLabAppearanceBuilder pwaDescription(final String pwaDescription) {
        this.pwaDescription = pwaDescription;
        return this;
    }

    public GitLabAppearanceBuilder logo(final String logo) {
        this.logo = logo;
        return this;
    }

    public GitLabAppearanceBuilder pwaIcon(final String pwaIcon) {
        this.pwaIcon = pwaIcon;
        return this;
    }

    public GitLabAppearanceBuilder headerLogo(final String headerLogo) {
        this.headerLogo = headerLogo;
        return this;
    }

    public GitLabAppearanceBuilder favicon(final String favicon) {
        this.favicon = favicon;
        return this;
    }

    public GitLabAppearanceBuilder newProjectGuidelines(final String newProjectGuidelines) {
        this.newProjectGuidelines = newProjectGuidelines;
        return this;
    }

    public GitLabAppearanceBuilder memberGuidelines(final String memberGuidelines) {
        this.memberGuidelines = memberGuidelines;
        return this;
    }

    public GitLabAppearanceBuilder profileImageGuidelines(final String profileImageGuidelines) {
        this.profileImageGuidelines = profileImageGuidelines;
        return this;
    }

    public GitLabAppearanceBuilder headerMessage(final String headerMessage) {
        this.headerMessage = headerMessage;
        return this;
    }

    public GitLabAppearanceBuilder footerMessage(final String footerMessage) {
        this.footerMessage = footerMessage;
        return this;
    }

    public GitLabAppearanceBuilder messageBackgroundColor(final String messageBackgroundColor) {
        this.messageBackgroundColor = messageBackgroundColor;
        return this;
    }

    public GitLabAppearanceBuilder messageFontColor(final String messageFontColor) {
        this.messageFontColor = messageFontColor;
        return this;
    }

    public GitLabAppearanceBuilder emailHeaderAndFooterEnabled(final Boolean emailHeaderAndFooterEnabled) {
        this.emailHeaderAndFooterEnabled = emailHeaderAndFooterEnabled;
        return this;
    }

    public GitLabAppearanceBuilder siteName(final String siteName) {
        this.siteName = siteName;
        return this;
    }

    public GitLabAppearance build() {
        return new GitLabAppearance(title, description, pwaName, pwaShortName, pwaDescription, logo, pwaIcon, headerLogo, favicon, newProjectGuidelines, memberGuidelines, profileImageGuidelines, headerMessage, footerMessage, messageBackgroundColor, messageFontColor, emailHeaderAndFooterEnabled, siteName);
    }
}
