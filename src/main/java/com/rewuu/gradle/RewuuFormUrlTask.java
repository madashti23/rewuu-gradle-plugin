package com.rewuu.gradle;

import org.gradle.api.DefaultTask;
import org.gradle.api.provider.Property;
import org.gradle.api.tasks.Input;
import org.gradle.api.tasks.TaskAction;

/**
 * Validates the configured Rewuu feedback form URL and prints it together with its slug.
 */
@org.gradle.work.DisableCachingByDefault(because = "Only checks and prints the configured form URL")
public abstract class RewuuFormUrlTask extends DefaultTask {
    @Input
    public abstract Property<String> getFormUrl();

    @TaskAction
    public void check() {
        String url = RewuuFormUrl.validate(getFormUrl().getOrNull());
        String slug = RewuuFormUrl.slugOf(url);
        String message = "Rewuu feedback form URL: " + url + " (slug: " + slug + ")";
        getLogger().lifecycle(message);
        System.out.println(message);
    }
}
