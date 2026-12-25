package com.rewuu.gradle;

import java.net.URI;
import java.util.regex.Pattern;

/**
 * Validation and formatting helpers for Rewuu Feedback Forms form URLs.
 *
 * <p>A Rewuu feedback form URL looks like {@code https://rewuu.com/f/<slug>},
 * where the slug is made of letters, digits, hyphens or underscores.
 */
public final class RewuuFormUrl {
    private static final Pattern SLUG = Pattern.compile("[A-Za-z0-9][A-Za-z0-9_-]*");
    private static final String HOST = "rewuu.com";

    private RewuuFormUrl() {}

    /**
     * Checks that the given value is a valid Rewuu feedback form URL.
     *
     * @param raw the configured URL
     * @return the trimmed URL when valid
     * @throws IllegalArgumentException when the URL is missing or malformed
     */
    public static String validate(String raw) {
        if (raw == null || raw.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "No Rewuu feedback form URL configured. Set rewuu { formUrl.set(\"https://rewuu.com/f/<slug>\") } in build.gradle.");
        }
        String value = raw.trim();
        URI uri;
        try {
            uri = URI.create(value);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException(
                    "Rewuu feedback form URL is not a valid URL: " + value + " (expected https://rewuu.com/f/<slug>)");
        }
        if (!"https".equalsIgnoreCase(uri.getScheme())) {
            throw new IllegalArgumentException(
                    "Rewuu feedback form URL must use https: " + value + " (expected https://rewuu.com/f/<slug>)");
        }
        if (uri.getHost() == null || !HOST.equalsIgnoreCase(uri.getHost())) {
            throw new IllegalArgumentException(
                    "Rewuu feedback form URL must point to " + HOST + ": " + value + " (expected https://rewuu.com/f/<slug>)");
        }
        String path = uri.getPath() == null ? "" : uri.getPath();
        if (!path.startsWith("/f/")) {
            throw new IllegalArgumentException(
                    "Rewuu feedback form URL must use the /f/<slug> path: " + value + " (expected https://rewuu.com/f/<slug>)");
        }
        String slug = path.substring("/f/".length());
        if (slug.endsWith("/")) {
            slug = slug.substring(0, slug.length() - 1);
        }
        if (!SLUG.matcher(slug).matches()) {
            throw new IllegalArgumentException(
                    "Rewuu feedback form slug is invalid: \"" + slug + "\" (letters, digits, hyphens and underscores only)");
        }
        return "https://rewuu.com/f/" + slug;
    }

    /** Returns the slug part of a validated form URL. */
    public static String slugOf(String validatedUrl) {
        return validatedUrl.substring("https://rewuu.com/f/".length());
    }
}
