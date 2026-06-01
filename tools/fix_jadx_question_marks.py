#!/usr/bin/env python3
"""Replace JADX ?? type-inference placeholders with concrete types."""
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]

REPLACEMENTS = [
    (
        ROOT / "app/src/main/java/com/flurry/org/codehaus/jackson/map/introspect/JacksonAnnotationIntrospector.java",
        "        ?? init = _constructStdTypeResolverBuilder.init(jsonTypeInfo.use(), typeIdResolverInstance);",
        "        TypeResolverBuilder<?> init = _constructStdTypeResolverBuilder.init(jsonTypeInfo.use(), typeIdResolverInstance);",
    ),
    (
        ROOT / "app/src/main/java/twitter4j/auth/AuthorizationFactory.java",
        "            ?? oAuthAuthorization = new OAuthAuthorization(configuration);",
        "            OAuthAuthorization oAuthAuthorization = new OAuthAuthorization(configuration);",
    ),
    (
        ROOT / "app/src/main/java/com/flurry/org/codehaus/jackson/map/deser/std/EnumDeserializer.java",
        "        ?? r0;",
        "        Enum<?> r0;",
    ),
    (
        ROOT / "app/src/main/java/twitter4j/internal/org/json/JSONObject.java",
        "                        ?? l = new Long(str);",
        "                        Long l = new Long(str);",
    ),
    (
        ROOT / "app/src/main/java/com/flurry/android/cc.java",
        "                            ?? append = new StringBuilder().append(\"entry: \").append(entry.getKey()).append(\"=\");",
        "                            StringBuilder append = new StringBuilder().append(\"entry: \").append(entry.getKey()).append(\"=\");",
    ),
    (
        ROOT / "app/src/main/java/com/flurry/android/cc.java",
        "                            ?? value = entry.getValue();",
        "                            java.util.List<String> value = entry.getValue();",
    ),
    (
        ROOT / "app/src/main/java/com/flurry/android/o.java",
        "            ?? exists = fileStreamPath.exists();",
        "            boolean exists = fileStreamPath.exists();",
    ),
    (
        ROOT / "app/src/main/java/com/flurry/android/FlurryDataSenderBlockInfo.java",
        '        ?? r2 = "Writing FlurryDataSenderBlockInfo: " + this.au.getAbsolutePath();',
        '        String r2 = "Writing FlurryDataSenderBlockInfo: " + this.au.getAbsolutePath();',
    ),
    (
        ROOT / "app/src/main/java/com/flurry/android/FlurryDataSenderBlockInfo.java",
        '            ?? r2 = "Reading FlurryDataSenderBlockInfo: " + this.au.getAbsolutePath();',
        '            String r2 = "Reading FlurryDataSenderBlockInfo: " + this.au.getAbsolutePath();',
    ),
]


def main() -> None:
    for path, old, new in REPLACEMENTS:
        text = path.read_text(encoding="utf-8")
        if old not in text:
            raise SystemExit(f"missing expected text in {path}")
        path.write_text(text.replace(old, new, 1), encoding="utf-8")
        print(f"fixed {path.relative_to(ROOT)}")


if __name__ == "__main__":
    main()
