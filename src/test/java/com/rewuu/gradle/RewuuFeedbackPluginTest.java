package com.rewuu.gradle;

import org.gradle.testkit.runner.BuildResult;
import org.gradle.testkit.runner.GradleRunner;
import org.gradle.testkit.runner.TaskOutcome;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class RewuuFeedbackPluginTest {

    @TempDir
    Path projectDir;

    private void writeBuildFile(String formUrl) throws IOException {
        String build = "plugins {\n"
                + "    id(\"com.rewuu.feedback\")\n"
                + "}\n\n"
                + "rewuu {\n"
                + "    formUrl.set(\"" + formUrl + "\")\n"
                + "}\n";
        Files.write(projectDir.resolve("settings.gradle"), "rootProject.name = \"demo\"\n".getBytes(StandardCharsets.UTF_8));
        Files.write(projectDir.resolve("build.gradle"), build.getBytes(StandardCharsets.UTF_8));
    }

    private GradleRunner runner(String... args) {
        return GradleRunner.create()
                .withProjectDir(projectDir.toFile())
                .withPluginClasspath()
                .withArguments(args)
                .forwardOutput();
    }

    @Test
    void formUrlTaskPrintsTheConfiguredUrl() throws IOException {
        writeBuildFile("https://rewuu.com/f/product-demo");
        BuildResult result = runner("rewuuFormUrl").build();
        assertEquals(TaskOutcome.SUCCESS, result.task(":rewuuFormUrl").getOutcome());
        assertTrue(result.getOutput().contains("Rewuu feedback form URL: https://rewuu.com/f/product-demo (slug: product-demo)"));
    }

    @Test
    void formUrlTaskFailsForAnInvalidUrl() throws IOException {
        writeBuildFile("https://example.com/f/product-demo");
        BuildResult result = runner("rewuuFormUrl").buildAndFail();
        assertEquals(TaskOutcome.FAILED, result.task(":rewuuFormUrl").getOutcome());
        assertTrue(result.getOutput().contains("must point to rewuu.com"));
    }

    @Test
    void snippetTaskWritesHtmlMarkdownAndText() throws IOException {
        writeBuildFile("https://rewuu.com/f/product-demo");
        BuildResult result = runner("rewuuSnippet").build();
        assertEquals(TaskOutcome.SUCCESS, result.task(":rewuuSnippet").getOutcome());

        Path out = projectDir.resolve("build/rewuu");
        String html = Files.readString(out.resolve("feedback-snippet.html"));
        String markdown = Files.readString(out.resolve("feedback-snippet.md"));
        String email = Files.readString(out.resolve("feedback-snippet.txt"));

        assertTrue(html.contains("https://rewuu.com/f/product-demo"));
        assertTrue(html.contains("data-rewuu-form=\"product-demo\""));
        assertTrue(markdown.contains("[Open the Rewuu feedback form](https://rewuu.com/f/product-demo)"));
        assertTrue(email.contains("https://rewuu.com/f/product-demo"));
    }
}
