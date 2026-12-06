package io.github.piotr_janczukowicz.gitlab.api.jobsartifacts;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectJobsArtifactsGetFileType {
    ACCESSIBILITY("accessibility"),
    API_FUZZING("api_fuzzing"),
    ARCHIVE("archive"),
    COBERTURA("cobertura"),
    JACOCO("jacoco"),
    CODEQUALITY("codequality"),
    CONTAINER_SCANNING("container_scanning"),
    DAST("dast"),
    DEPENDENCY_SCANNING("dependency_scanning"),
    DOTENV("dotenv"),
    JUNIT("junit"),
    LICENSE_SCANNING("license_scanning"),
    LSIF("lsif"),
    METRICS("metrics"),
    PERFORMANCE("performance"),
    BROWSER_PERFORMANCE("browser_performance"),
    LOAD_PERFORMANCE("load_performance"),
    SAST("sast"),
    SECRET_DETECTION("secret_detection"),
    REQUIREMENTS("requirements"),
    REQUIREMENTS_V2("requirements_v2"),
    CLUSTER_IMAGE_SCANNING("cluster_image_scanning"),
    CYCLONEDX("cyclonedx"),
    SARIF("sarif");

    private static final EnumUtils.ValueIndex<GitLabProjectJobsArtifactsGetFileType> VALUE_INDEX =
            EnumUtils.index(GitLabProjectJobsArtifactsGetFileType.class, GitLabProjectJobsArtifactsGetFileType::value);

    private final String value;

    GitLabProjectJobsArtifactsGetFileType(final String value) {
        this.value = value;
    }

    @JsonValue
    public String value() {
        return value;
    }

    /**
     * Resolves the constant that has {@code value}.
     *
     * @param value the value of a constant
     * @return the matching constant
     * @throws NullPointerException if {@code value} is {@code null}
     * @throws IllegalArgumentException if no constant has {@code value}
     */
    @JsonCreator
    public static GitLabProjectJobsArtifactsGetFileType of(final String value) {
        return VALUE_INDEX.require(value, "project jobs artifacts get file type");
    }
}
