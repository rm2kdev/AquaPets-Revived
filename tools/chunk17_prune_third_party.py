#!/usr/bin/env python3
"""Prune bundled third-party SDK sources to compile-only stubs/excludes (chunk 17)."""
from __future__ import annotations

import shutil
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
JAVA = ROOT / "app/src/main/java"

FLURRY_KEEP = {
    "com/flurry/android/FlurryAgent.java",
    "com/flurry/android/Constants.java",
    "com/flurry/org/codehaus/jackson/util/MinimalPrettyPrinter.java",
    "com/flurry/org/codehaus/jackson/util/BufferRecycler.java",
    "com/flurry/org/apache/avro/file/DataFileConstants.java",
    "com/flurry/org/apache/http/entity/mime/MIME.java",
}

FLURRY_AGENT_STUB = """\
package com.flurry.android;

import android.content.Context;
import java.util.Map;

/** Compile-only stub; original Flurry SDK pruned for chunk 17. */
public final class FlurryAgent {
    private FlurryAgent() {}

    public static void onStartSession(Context context, String apiKey) {}

    public static void onEndSession(Context context) {}

    public static void logEvent(String eventName, Map<String, String> parameters) {}
}
"""

MINIMAL_PRETTY_PRINTER_STUB = """\
package com.flurry.org.codehaus.jackson.util;

/** Compile-only stub; aquapets uses DEFAULT_ROOT_VALUE_SEPARATOR only. */
public class MinimalPrettyPrinter {
    public static final String DEFAULT_ROOT_VALUE_SEPARATOR = " ";
}
"""

BUFFER_RECYCLER_STUB = """\
package com.flurry.org.codehaus.jackson.util;

/** Compile-only stub; aquapets uses DEFAULT_WRITE_CONCAT_BUFFER_LEN only. */
public class BufferRecycler {
    public static final int DEFAULT_WRITE_CONCAT_BUFFER_LEN = 2000;
}
"""

BAA_A_STUB = """\
package com.b.a.a;

/** Compile-only stub for Mixpanel/Flurry bridge flag. */
public class a {
    public static boolean f47a = false;
}
"""

BAA_B_STUB = """\
package com.b.a.a;

import android.content.Context;

/** Compile-only stub for metrics storage helper. */
public class b {
    public b(Context context) {}

    public void a(long timestamp) {}
}
"""

BAA_D_STUB = """\
package com.b.a.a;

import android.content.Context;

/** Compile-only stub for Mixpanel-style tracker used by FlurryAnalytics. */
public class d {
    public d(Context context, String token) {}

    public void a() {}
}
"""

BAA_E_STUB = """\
package com.b.a.a;

/** Compile-only stub runnable for metrics flush. */
class e implements Runnable {
    e(d owner, Object unused) {}

    @Override
    public void run() {}
}
"""


def prune_flurry() -> int:
    flurry_root = JAVA / "com/flurry"
    if not flurry_root.is_dir():
        return 0
    removed = 0
    for path in sorted(flurry_root.rglob("*")):
        if not path.is_file() or path.suffix != ".java":
            continue
        rel = path.relative_to(JAVA).as_posix()
        if rel not in FLURRY_KEEP:
            path.unlink()
            removed += 1
    # clean empty dirs
    for path in sorted(flurry_root.rglob("*"), reverse=True):
        if path.is_dir() and not any(path.iterdir()):
            path.rmdir()
    stubs = {
        JAVA / "com/flurry/android/FlurryAgent.java": FLURRY_AGENT_STUB,
        JAVA / "com/flurry/org/codehaus/jackson/util/MinimalPrettyPrinter.java": MINIMAL_PRETTY_PRINTER_STUB,
        JAVA / "com/flurry/org/codehaus/jackson/util/BufferRecycler.java": BUFFER_RECYCLER_STUB,
    }
    for path, content in stubs.items():
        path.parent.mkdir(parents=True, exist_ok=True)
        path.write_text(content, encoding="utf-8")
    return removed


def prune_google_ads() -> int:
    ads_root = JAVA / "com/google/ads"
    if not ads_root.is_dir():
        return 0
    count = sum(1 for _ in ads_root.rglob("*.java"))
    shutil.rmtree(ads_root)
    return count


def stub_baa() -> None:
    pkg = JAVA / "com/b/a/a"
    pkg.mkdir(parents=True, exist_ok=True)
    (pkg / "a.java").write_text(BAA_A_STUB, encoding="utf-8")
    (pkg / "b.java").write_text(BAA_B_STUB, encoding="utf-8")
    (pkg / "d.java").write_text(BAA_D_STUB, encoding="utf-8")
    (pkg / "e.java").write_text(BAA_E_STUB, encoding="utf-8")
    c = pkg / "c.java"
    if c.exists():
        c.unlink()


def main() -> None:
    flurry = prune_flurry()
    ads = prune_google_ads()
    stub_baa()
    print(f"Removed {flurry} Flurry sources (kept {len(FLURRY_KEEP)} files as stubs/constants)")
    print(f"Removed {ads} com.google.ads sources")
    print("Wrote com.b.a.a compile stubs")


if __name__ == "__main__":
    main()
