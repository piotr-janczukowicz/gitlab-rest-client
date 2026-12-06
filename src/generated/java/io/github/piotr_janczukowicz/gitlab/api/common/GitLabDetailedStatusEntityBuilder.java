package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class GitLabDetailedStatusEntityBuilder {

    private String icon;
    private String text;
    private String label;
    private String group;
    private String tooltip;
    private Boolean hasDetails;
    private String detailsPath;
    private Map<String, Object> illustration;
    private String favicon;
    private GitLabDetailedStatusEntityAction action;

    private GitLabDetailedStatusEntityBuilder() {}

    public static GitLabDetailedStatusEntityBuilder builder() {
        return new GitLabDetailedStatusEntityBuilder();
    }

    public static GitLabDetailedStatusEntityBuilder builder(final GitLabDetailedStatusEntity from) {
        return new GitLabDetailedStatusEntityBuilder()
                .icon(from.icon())
                .text(from.text())
                .label(from.label())
                .group(from.group())
                .tooltip(from.tooltip())
                .hasDetails(from.hasDetails())
                .detailsPath(from.detailsPath())
                .illustration(from.illustration())
                .favicon(from.favicon())
                .action(from.action());
    }

    public GitLabDetailedStatusEntityBuilder icon(final String icon) {
        this.icon = icon;
        return this;
    }

    public GitLabDetailedStatusEntityBuilder text(final String text) {
        this.text = text;
        return this;
    }

    public GitLabDetailedStatusEntityBuilder label(final String label) {
        this.label = label;
        return this;
    }

    public GitLabDetailedStatusEntityBuilder group(final String group) {
        this.group = group;
        return this;
    }

    public GitLabDetailedStatusEntityBuilder tooltip(final String tooltip) {
        this.tooltip = tooltip;
        return this;
    }

    public GitLabDetailedStatusEntityBuilder hasDetails(final Boolean hasDetails) {
        this.hasDetails = hasDetails;
        return this;
    }

    public GitLabDetailedStatusEntityBuilder detailsPath(final String detailsPath) {
        this.detailsPath = detailsPath;
        return this;
    }

    public GitLabDetailedStatusEntityBuilder illustration(final Map<String, Object> illustration) {
        this.illustration = illustration;
        return this;
    }

    public GitLabDetailedStatusEntityBuilder favicon(final String favicon) {
        this.favicon = favicon;
        return this;
    }

    public GitLabDetailedStatusEntityBuilder action(final GitLabDetailedStatusEntityAction action) {
        this.action = action;
        return this;
    }

    public GitLabDetailedStatusEntity build() {
        return new GitLabDetailedStatusEntity(icon, text, label, group, tooltip, hasDetails, detailsPath, illustration, favicon, action);
    }
}
