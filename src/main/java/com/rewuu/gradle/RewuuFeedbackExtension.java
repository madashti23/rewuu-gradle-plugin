package com.rewuu.gradle;

import org.gradle.api.model.ObjectFactory;
import org.gradle.api.provider.Property;

import javax.inject.Inject;

/**
 * The {@code rewuu { }} extension block.
 */
public abstract class RewuuFeedbackExtension {
    private final Property<String> formUrl;
    private final Property<String> outputDirectoryName;

    @Inject
    public RewuuFeedbackExtension(ObjectFactory objects) {
        this.formUrl = objects.property(String.class);
        this.outputDirectoryName = objects.property(String.class).convention("rewuu");
    }

    /** The Rewuu feedback form URL, for example {@code https://rewuu.com/f/demo}. */
    public Property<String> getFormUrl() {
        return formUrl;
    }

    /** Folder name inside the build directory where snippets are written. Defaults to {@code rewuu}. */
    public Property<String> getOutputDirectoryName() {
        return outputDirectoryName;
    }
}
