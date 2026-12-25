#!/usr/bin/env node
// Checks the public wording of the Rewuu Feedback Forms Gradle plugin against
// the listing contract.
//
// Allowed public strings: Company "Rewuu", Product "Rewuu Feedback Forms",
// Category "AI customer feedback software".
//
// Banned: interview, AI survey generator, CSAT, NPS, ratings, feedback
// analytics, competitor names, internal architecture/model details, and any
// talk of backlinks, dofollow/nofollow, SEO, link building, rankings or
// traffic. Run before anything is published (Plugin Portal listing, README).
import { readdir, readFile } from 'node:fs/promises';
import { join, dirname, relative } from 'node:path';
import { fileURLToPath } from 'node:url';

const root = join(dirname(fileURLToPath(import.meta.url)), '..');

const banned = [
  ['interview', /\binterview(?:s|ed|ing)?\b/i],
  ['AI survey generator', /\bAI survey generator\b/i],
  ['CSAT', /\bCSAT\b/i],
  ['NPS', /\bNPS\b/i],
  ['ratings', /\bratings?\b/i],
  ['feedback analytics', /\bfeedback analytics?\b/i],
  ['survey wording', /\bsurvey(?:s|ed)?\b/i],
  [
    'competitor name',
    /\b(?:Typeform|SurveyMonkey|Qualtrics|Google Forms|Jotform|Hotjar|Medallia|Delighted|AskNicely|Survicate|Formbricks|Fillout|Nicereply|Zonka|GetFeedback|Alchemer|SoGoSurvey|LimeSurvey)\b/i,
  ],
  [
    'model or provider name',
    /\b(?:GPT(?:-[0-9A-Za-z.]+)?|ChatGPT|OpenAI|Anthropic|Claude|Gemini|Llama|Mistral|DeepSeek|LLM|prompt(?:s|ing)?|embedding(?:s)?|transformer|fine-tun(?:e|ed|ing)|vector (?:store|database)|inference)\b/i,
  ],
  ['backlink talk', /\b(?:backlinks?|dofollow|nofollow|do-follow|no-follow|link building|link-building|off-page)\b/i],
  ['SEO', /\bSEO\b/i],
  ['rankings', /\brank(?:ing|ings)\b/i],
  ['traffic', /\btraffic\b/i],
  ['domain authority', /\b(?:domain authority|page ?rank|DR|DA)\b/],
];

const targets = [
  'README.md',
  'CHANGELOG.md',
  'LICENSE',
  'build.gradle.kts',
  'settings.gradle.kts',
  'src/main/java/com/rewuu/gradle/RewuuFeedbackPlugin.java',
  'src/main/java/com/rewuu/gradle/RewuuFeedbackExtension.java',
  'src/main/java/com/rewuu/gradle/RewuuFormUrl.java',
  'src/main/java/com/rewuu/gradle/RewuuFormUrlTask.java',
  'src/main/java/com/rewuu/gradle/RewuuSnippetTask.java',
];

const failures = [];
const scanned = [];

for (const target of targets) {
  let text;
  try {
    text = await readFile(join(root, target), 'utf8');
  } catch {
    failures.push(`missing public-copy file: ${target}`);
    continue;
  }
  scanned.push(target);
  text.split('\n').forEach((line, index) => {
    // The snippet task writes a rel="noopener" attribute in generated HTML,
    // which is not backlink talk; the banned pattern only flags dofollow/nofollow.
    for (const [label, pattern] of banned) {
      const match = line.match(pattern);
      if (match) failures.push(`${target}:${index + 1}: banned ${label}: ${JSON.stringify(match[0])}`);
    }
  });
}

if (failures.length) {
  console.error(`Wording scan failed (${failures.length}):`);
  for (const f of failures) console.error(`- ${f}`);
  process.exit(1);
}

console.log(
  `Wording scan passed: ${scanned.length} files, ${banned.length} patterns, 0 matches.`
);
