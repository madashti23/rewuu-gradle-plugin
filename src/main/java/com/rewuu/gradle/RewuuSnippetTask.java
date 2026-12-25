package com.rewuu.gradle;

import org.gradle.api.DefaultTask;
import org.gradle.api.file.DirectoryProperty;
import org.gradle.api.provider.Property;
import org.gradle.api.tasks.Input;
import org.gradle.api.tasks.OutputDirectory;
import org.gradle.api.tasks.TaskAction;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Locale;

/**
 * Writes HTML, Markdown and plain-text snippets that point to a Rewuu feedback form URL.
 */
@org.gradle.api.tasks.CacheableTask
public abstract class RewuuSnippetTask extends DefaultTask {
    @Input
    public abstract Property<String> getFormUrl();

    @OutputDirectory
    public abstract DirectoryProperty getOutputDirectory();

    @TaskAction
    public void writeSnippets() throws IOException {
        String url = RewuuFormUrl.validate(getFormUrl().getOrNull());
        String slug = RewuuFormUrl.slugOf(url);
        String safeSlug = slug.replace('_', '-');
        Path out = getOutputDirectory().get().getAsFile().toPath();
        Files.createDirectories(out);

        String html = "<section class=\"rewuu-feedback\" data-rewuu-form=\"" + safeSlug + "\">\n"
                + "  <h2>Share your feedback</h2>\n"
                + "  <p>Tell us what you think so we can improve.</p>\n"
                + "  <p><a href=\"" + url + "\" target=\"_blank\" rel=\"noopener\">Open the Rewuu feedback form</a></p>\n"
                + "</section>\n";

        String markdown = "# Share your feedback\n\n"
                + "Tell us what you think so we can improve.\n\n"
                + "[Open the Rewuu feedback form](" + url + ")\n";

        String email = "Hi there,\n\n"
                + "We would love your feedback on your recent experience.\n"
                + "It takes about a minute: " + url + "\n\n"
                + "Thank you,\n"
                + "The team\n";

        Files.write(out.resolve("feedback-snippet.html"), html.getBytes(StandardCharsets.UTF_8));
        Files.write(out.resolve("feedback-snippet.md"), markdown.getBytes(StandardCharsets.UTF_8));
        Files.write(out.resolve("feedback-snippet.txt"), email.getBytes(StandardCharsets.UTF_8));

        String message = String.format(Locale.ROOT,
                "Wrote Rewuu feedback snippets for %s to %s (feedback-snippet.html, feedback-snippet.md, feedback-snippet.txt)",
                url, out);
        getLogger().lifecycle(message);
    }
}
