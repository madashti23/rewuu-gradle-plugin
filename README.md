# Rewuu Feedback Forms — Gradle plugin

A small Gradle plugin for [Rewuu](https://rewuu.com) Feedback Forms. Rewuu Feedback Forms is AI customer feedback software.

The plugin adds two tasks to any JVM or Android project:

| Task | What it does |
|---|---|
| `rewuuFormUrl` | Checks the configured Rewuu feedback form URL and prints it with its slug. Fails the build with a clear message when the URL is missing or malformed. |
| `rewuuSnippet` | Writes ready-to-paste HTML, Markdown and plain-text email snippets for your feedback form to `build/rewuu/`. |

## Apply the plugin

```groovy
plugins {
    id "com.rewuu.feedback" version "0.1.0"
}
```

```kotlin
plugins {
    id("com.rewuu.feedback") version "0.1.0"
}
```

## Configure

```groovy
rewuu {
    formUrl.set("https://rewuu.com/f/product-demo") // your Rewuu feedback form URL
    outputDirectoryName.set("rewuu")                // optional, default "rewuu"
}
```

A Rewuu feedback form URL has the shape `https://rewuu.com/f/<slug>`, where `<slug>` is the form's short name.
The plugin accepts letters, digits, hyphens and underscores in the slug.

## Run

```bash
./gradlew rewuuFormUrl
./gradlew rewuuSnippet
```

`rewuuFormUrl` output:

```
Rewuu feedback form URL: https://rewuu.com/f/product-demo (slug: product-demo)
```

`rewuuSnippet` writes three files:

- `build/rewuu/feedback-snippet.html` — a small `<section>` block with a link to the form.
- `build/rewuu/feedback-snippet.md` — a Markdown paragraph and link.
- `build/rewuu/feedback-snippet.txt` — a short plain-text message you can paste into an email.

## Requirements

- Gradle 8.6 or newer
- Java 17 or newer

## Build from source

```bash
./gradlew test
./gradlew build
```

## License

MIT — see [LICENSE](LICENSE).
