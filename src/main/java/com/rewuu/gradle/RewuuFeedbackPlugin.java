package com.rewuu.gradle;

import org.gradle.api.Plugin;
import org.gradle.api.Project;
import org.gradle.api.tasks.TaskProvider;

/**
 * Rewuu Feedback Forms Gradle plugin.
 *
 * <p>Registers two tasks:
 * <ul>
 *   <li>{@code rewuuFormUrl} — validates the configured Rewuu feedback form URL and prints it.</li>
 *   <li>{@code rewuuSnippet} — writes HTML, Markdown and plain-text snippets for the form URL.</li>
 * </ul>
 */
public class RewuuFeedbackPlugin implements Plugin<Project> {
    public static final String GROUP = "Rewuu Feedback Forms";

    @Override
    public void apply(Project project) {
        RewuuFeedbackExtension extension =
                project.getExtensions().create("rewuu", RewuuFeedbackExtension.class);

        TaskProvider<RewuuFormUrlTask> formUrl = project.getTasks().register(
                "rewuuFormUrl", RewuuFormUrlTask.class, task -> {
                    task.setGroup(GROUP);
                    task.setDescription("Validates the configured Rewuu Feedback Forms form URL and prints it.");
                    task.getFormUrl().set(extension.getFormUrl());
                });

        project.getTasks().register(
                "rewuuSnippet", RewuuSnippetTask.class, task -> {
                    task.setGroup(GROUP);
                    task.setDescription("Writes HTML, Markdown and plain-text snippets for the Rewuu feedback form URL.");
                    task.getFormUrl().set(extension.getFormUrl());
                    task.getOutputDirectory().set(
                            project.getLayout().getBuildDirectory().dir(extension.getOutputDirectoryName()));
                });
    }
}
