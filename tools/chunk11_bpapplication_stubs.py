#!/usr/bin/env python3
"""Chunk 11: BPApplication catalog types, LogUtil fixes, stub method repair."""
import re
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
AQUAPETS = ROOT / "app/src/main/java/com/bionicpanda/aquapets"
UTIL = AQUAPETS / "utilities"
BP = UTIL / "BPApplication.java"

FEED_CHECK_HELPER = '''
    private static boolean isFeedCheckDue(Date today, Date previous) {
        if (today.getDate() > previous.getDate()) {
            if (today.getMonth() >= previous.getMonth() && today.getYear() >= previous.getYear()) {
                return true;
            }
        }
        if (today.getMonth() > previous.getMonth()) {
            if (today.getYear() == previous.getYear()) {
                return true;
            }
        }
        return today.getYear() > previous.getYear();
    }
'''

GIFT_COOLDOWN_METHOD = '''
    private boolean isGiftCooldownExpired(Date now, Date last) {
        if (now.getYear() > last.getYear()) {
            return true;
        }
        if (now.getYear() < last.getYear()) {
            return false;
        }
        if (now.getMonth() > last.getMonth()) {
            return true;
        }
        if (now.getMonth() < last.getMonth()) {
            return false;
        }
        return now.getDate() > last.getDate();
    }

    private boolean a(String str) {
        if (!this.Q.containsKey(str) || !c()) {
            return false;
        }
        Date now = new Date(this.S);
        Date last = new Date(this.Q.get(str).longValue());
        return isGiftCooldownExpired(now, last);
    }
'''


def fix_logutil_in_utilities():
    for path in UTIL.rglob("*.java"):
        if path.name == "LogUtil.java":
            continue
        t = path.read_text(encoding="utf-8")
        orig = t
        t = re.sub(r"(?<![.\w])c\.a\(", "LogUtil.a(", t)
        t = re.sub(r"(?<![.\w])c\.b\(", "LogUtil.b(", t)
        t = re.sub(r"(?<![.\w])c\.c\(", "LogUtil.c(", t)
        # Sha1HashUtil / DeviceRegistrationJsonBuilder helpers
        t = re.sub(r"(?<![.\w])t\.a\(", "Sha1HashUtil.a(", t)
        t = re.sub(r"(?<![.\w])h\.a\(", "Base64Util.a(", t)
        t = t.replace("PlayerAchievementCatalog & Constants.UNKNOWN", "b & 255")
        t = t.replace("!PlayerAchievementCatalog == null", "b == null")
        t = t.replace("PlayerAchievementCatalog == null", "b == null")
        t = t.replace("FishingMinigame == null", "c == null")
        if t != orig:
            path.write_text(t, encoding="utf-8", newline="\n")


def fix_bpapplication():
    if not BP.exists():
        return
    t = BP.read_text(encoding="utf-8")
    t = t.replace(
        "public static com.bionicpanda.aquapets.game.TankShareFacebookHelper c;",
        "public static com.bionicpanda.aquapets.game.RodDefinition currentRod;",
    )
    t = t.replace(
        "private com.bionicpanda.aquapets.game.TinidreamStatsHelper B;",
        "private com.bionicpanda.aquapets.game.TankBackgroundCatalog tankBackgroundCatalog;",
    )
    t = t.replace(
        "private com.bionicpanda.aquapets.game.SocialFacebookHelper y;",
        "private com.bionicpanda.aquapets.game.RodCatalog rodCatalog;",
    )
    t = t.replace(
        "private com.bionicpanda.aquapets.game.IabSetupFinishedListener E;",
        "private com.bionicpanda.aquapets.utilities.IabSetupFinishedListener billingSetupListener;",
    )
    t = t.replace("if (TankWallComment == null)", "if (n == null)")
    t = t.replace(
        "u.setDeviceInfo(r.b((TelephonyManager) getSystemService(\"phone\"), getContentResolver(), true, u.getUUID()));",
        "u.setDeviceInfo(DeviceRegistrationJsonBuilder.b((TelephonyManager) getSystemService(\"phone\"), getContentResolver(), true, u.getUUID()));",
    )
    t = t.replace("int i2 = (int) (EglConfigChooserBase / 300000);", "int i2 = (int) (j / 300000);")
    t = t.replace("c.b(\"BAIT TO ADD:", "LogUtil.b(\"BAIT TO ADD:")
    t = t.replace("a(new com.bionicpanda.aquapets.game.SocialFacebookHelper(resources));", "setRodCatalog(new com.bionicpanda.aquapets.game.RodCatalog(resources));")
    t = t.replace("a(new com.bionicpanda.aquapets.game.TinidreamStatsHelper(resources));", "setTankBackgroundCatalog(new com.bionicpanda.aquapets.game.TankBackgroundCatalog(resources));")
    t = t.replace("a(new com.bionicpanda.aquapets.game.IabSetupFinishedListener(this, resources));", "setBillingSetupListener(new com.bionicpanda.aquapets.utilities.IabSetupFinishedListener(this, resources));")
    t = re.sub(
        r"public com\.bionicpanda\.aquapets\.game\.SocialFacebookHelper p\(\) \{\s*return this\.y;\s*\}",
        "public com.bionicpanda.aquapets.game.RodCatalog getRodCatalog() {\n        return this.rodCatalog;\n    }\n\n    public com.bionicpanda.aquapets.game.RodCatalog p() {\n        return this.rodCatalog;\n    }",
        t,
    )
    t = re.sub(
        r"public void a\(com\.bionicpanda\.aquapets\.game\.SocialFacebookHelper aqVar\) \{\s*this\.y = aqVar;\s*\}",
        "public void setRodCatalog(com.bionicpanda.aquapets.game.RodCatalog rodCatalog) {\n        this.rodCatalog = rodCatalog;\n    }",
        t,
    )
    t = re.sub(
        r"public com\.bionicpanda\.aquapets\.game\.TinidreamStatsHelper s\(\) \{\s*return this\.B;\s*\}",
        "public com.bionicpanda.aquapets.game.TankBackgroundCatalog getTankBackgroundCatalog() {\n        return this.tankBackgroundCatalog;\n    }\n\n    public com.bionicpanda.aquapets.game.TankBackgroundCatalog s() {\n        return this.tankBackgroundCatalog;\n    }",
        t,
    )
    t = re.sub(
        r"public void a\(com\.bionicpanda\.aquapets\.game\.TinidreamStatsHelper asVar\) \{\s*this\.B = asVar;\s*\}",
        "public void setTankBackgroundCatalog(com.bionicpanda.aquapets.game.TankBackgroundCatalog catalog) {\n        this.tankBackgroundCatalog = catalog;\n    }",
        t,
    )
    t = re.sub(
        r"public com\.bionicpanda\.aquapets\.game\.IabSetupFinishedListener v\(\) \{\s*return this\.E;\s*\}",
        "public com.bionicpanda.aquapets.utilities.IabSetupFinishedListener getBillingSetupListener() {\n        return this.billingSetupListener;\n    }\n\n    public com.bionicpanda.aquapets.utilities.IabSetupFinishedListener v() {\n        return this.billingSetupListener;\n    }",
        t,
    )
    t = re.sub(
        r"public void a\(com\.bionicpanda\.aquapets\.game\.IabSetupFinishedListener ahVar\) \{\s*this\.E = ahVar;\s*\}",
        "public void setBillingSetupListener(com.bionicpanda.aquapets.utilities.IabSetupFinishedListener listener) {\n        this.billingSetupListener = listener;\n    }",
        t,
    )
    if "import com.bionicpanda.aquapets.game.RodDefinition;" not in t:
        t = t.replace(
            "import com.bionicpanda.aquapets.game.PlayerData;",
            "import com.bionicpanda.aquapets.game.PlayerData;\nimport com.bionicpanda.aquapets.game.RodDefinition;\nimport com.bionicpanda.aquapets.game.RodCatalog;\nimport com.bionicpanda.aquapets.game.TankBackgroundCatalog;",
        )
    BP.write_text(t, encoding="utf-8", newline="\n")


def replace_bpapplication_c_field():
    for path in AQUAPETS.rglob("*.java"):
        t = path.read_text(encoding="utf-8")
        orig = t
        t = re.sub(r"\bBPApplication\.c\b", "BPApplication.currentRod", t)
        if t != orig:
            path.write_text(t, encoding="utf-8", newline="\n")


def fix_gifting_stub():
    path = AQUAPETS / "activity/GiftingActivity.java"
    if not path.exists():
        return
    t = path.read_text(encoding="utf-8")
    stub = re.search(
        r'/\* JADX WARN: Removed duplicated region.*?throw new UnsupportedOperationException\("Method not decompiled: com\.bionicpanda\.aquapets\.activity\.GiftingActivity\.a\(java\.lang\.String\):boolean"\);',
        t,
        re.DOTALL,
    )
    if stub:
        t = t[: stub.start()] + GIFT_COOLDOWN_METHOD.strip() + t[stub.end() :]
        path.write_text(t, encoding="utf-8", newline="\n")


def fix_live_wallpaper_e():
    path = AQUAPETS / "activity/LiveWallpaperActivity.java"
    if not path.exists():
        return
    t = path.read_text(encoding="utf-8")
    if FEED_CHECK_HELPER.strip() not in t:
        t = t.replace(
            "public class LiveWallpaperActivity",
            FEED_CHECK_HELPER + "\npublic class LiveWallpaperActivity",
        )
    stub = re.search(
        r'/\* JADX WARN: Removed duplicated region for block: B:11:0x006e.*?throw new UnsupportedOperationException\("Method not decompiled: com\.bionicpanda\.aquapets\.activity\.LiveWallpaperActivity\.e\(\):void"\);',
        t,
        re.DOTALL,
    )
    if not stub:
        return
    body = '''
    public void e() {
        super.e();
        c = BPApplication.b();
        long now = System.currentTimeMillis();
        Date today = new Date(now);
        Date previous = new Date(c.lastLocalFeedCheckTime);
        LogUtil.c("CHECKING LOCAL, today = " + today + ", previous = " + previous);
        if (now - ((BPApplication) getApplication()).q > 3600000L && isFeedCheckDue(today, previous)) {
            com.bionicpanda.aquapets.servercommunication.ApiClient.c((BPApplication) getApplication(), this, "bpapi_success_get_time_check");
        }
        if (c.wallpaperChanged) {
            LogUtil.a("FULL RELOAD!!!!!!!", new Object[0]);
            System.gc();
            a();
            this.f615a.b(b());
            c();
        }
        this.d = (android.hardware.SensorManager) getSystemService("sensor");
        if (!this.d.registerListener(this, this.d.getDefaultSensor(2), 1)) {
            this.d.unregisterListener(this);
        }
    }
'''.strip()
    t = t[: stub.start()] + body + t[stub.end() :]
    path.write_text(t, encoding="utf-8", newline="\n")


def fix_game_canvas_onresume():
    path = AQUAPETS / "activity/GameCanvasActivity.java"
    if not path.exists():
        return
    t = path.read_text(encoding="utf-8")
    if "isFeedCheckDue" not in t:
        t = t.replace(
            "public class GameCanvasActivity",
            FEED_CHECK_HELPER + "\npublic class GameCanvasActivity",
        )
    stub = re.search(
        r'/\* JADX WARN: Code restructure failed: missing block: B:10:0x0082.*?throw new UnsupportedOperationException\("Method not decompiled: com\.bionicpanda\.aquapets\.activity\.GameCanvasActivity\.onResume\(\):void"\);',
        t,
        re.DOTALL,
    )
    if not stub:
        return
    body = '''
    public void onResume() {
        super.onResume();
        com.bionicpanda.aquapets.utilities.LogUtil.a("RESUME CANVAS", new Object[0]);
        long now = System.currentTimeMillis();
        Date today = new Date(now);
        Date previous = new Date(c.lastLocalFeedCheckTime);
        com.bionicpanda.aquapets.utilities.LogUtil.c("CHECKING LOCAL, today = " + today + ", previous = " + previous + ",lastServerCheckTime = " + new Date(this.d.q));
        if (this.d != null && now - this.d.q > 3600000L && isFeedCheckDue(today, previous)) {
            com.bionicpanda.aquapets.utilities.LogUtil.c("GETTING HERE");
            d("bpapi_success_get_time_check");
        }
        if (this.e && c.tankChanged) {
            com.bionicpanda.aquapets.utilities.LogUtil.a("RELOAD TANK ABCDFEGH", new Object[0]);
            System.gc();
            a();
            this.i.b(b());
            c();
            this.e = true;
        }
    }
'''.strip()
    t = t[: stub.start()] + body + t[stub.end() :]
    path.write_text(t, encoding="utf-8", newline="\n")


def main():
    fix_logutil_in_utilities()
    fix_bpapplication()
    replace_bpapplication_c_field()
    fix_gifting_stub()
    fix_live_wallpaper_e()
    fix_game_canvas_onresume()
    print("chunk11 done")


if __name__ == "__main__":
    main()
