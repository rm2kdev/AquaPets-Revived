import re
from pathlib import Path
ROOT = Path(r"c:/Users/domin/Documents/GitHub/AquaPets-Revived/AquaPets-Revived")
files = [
"app/src/main/java/com/bionicpanda/aquapets/game/w.java",
"app/src/main/java/com/bionicpanda/aquapets/game/m.java",
"app/src/main/java/com/bionicpanda/aquapets/game/l.java",
"app/src/main/java/com/bionicpanda/aquapets/utilities/BPApplication.java",
"app/src/main/java/com/bionicpanda/aquapets/activity/a.java",
"app/src/main/java/com/bionicpanda/aquapets/activity/w.java",
"app/src/main/java/com/bionicpanda/aquapets/activity/ManageTankActivity.java",
"app/src/main/java/com/bionicpanda/aquapets/activity/k.java",
"app/src/main/java/com/bionicpanda/aquapets/activity/FishAchievementActivity.java",
"app/src/main/java/com/bionicpanda/aquapets/activity/i.java",
"app/src/main/java/com/bionicpanda/aquapets/activity/IconSelectionActivity.java",
"app/src/main/java/com/bionicpanda/aquapets/activity/GameMainMenuActivity.java",
"app/src/main/java/com/bionicpanda/aquapets/widgets/f.java",
"app/src/main/java/com/bionicpanda/aquapets/widgets/m.java",
"app/src/main/java/com/bionicpanda/aquapets/widgets/h.java",
"app/src/main/java/com/bionicpanda/aquapets/widgets/k.java",
]
FIELD_MAP = [("f326a","id"),("b","name"),("c","category"),("d","graphicPath"),("e","iconName"),("f","maxSpeed"),("g","acceleration"),("h","parallaxLayer"),("i","isStationary"),("j","tankZonePreferred"),("k","prefersUpperTankZone"),("l","tankZoneElasticity"),("m","description"),("n","isNew"),("o","flockSize"),("p","avoidFishId"),("q","harassFishId"),("r","rarity"),("s","displaySize"),("t","acceptedFoodIds"),("u","schoolMateIds")]
PREFIXES = [r"vVar\d*", r"mVar\.f308a", r"BPApplication\.f338a", r"BPApplication\.f", r"this\.f388a", r"this\.J", r"value", r"a2", r"a3", r"\bL", r"\bJ"]
TYPE_PATTERNS = [(r"com\.bionicpanda\.aquapets\.game\.v\b","com.bionicpanda.aquapets.game.FishDefinition"),(r"import com\.bionicpanda\.aquapets\.game\.v;","import com.bionicpanda.aquapets.game.FishDefinition;"),(r"\bHashMap<String,\s*v>","HashMap<String, FishDefinition>"),(r"\bArrayList<\s*v>","ArrayList<FishDefinition>"),(r"\bComparable<\s*v>","Comparable<FishDefinition>"),(r"\bnew v\(\)","new FishDefinition()"),(r"\bcompareTo\(\s*v\b","compareTo(FishDefinition"),(r"(?<![\w.])v f308a\b","FishDefinition f308a"),(r"\bm\(l lVar, v vVar\b","m(l lVar, FishDefinition vVar"),(r"\bpublic v a\(String","public FishDefinition a(String"),(r"(?<![\w.])v a2\b","FishDefinition a2"),(r"(?<![\w.])v a3\b","FishDefinition a3"),(r"\bv vVar2\b","FishDefinition vVar2"),(r"\bv vVar3\b","FishDefinition vVar3"),(r"\bv vVar4\b","FishDefinition vVar4"),(r"\bv vVar42\b","FishDefinition vVar42"),(r"\bv vVar\b","FishDefinition vVar")]
for rel in files:
    p = ROOT / rel
    t = p.read_text(encoding="utf-8")
    for pat, repl in TYPE_PATTERNS:
        t = re.sub(pat, repl, t)
    for old, new in FIELD_MAP:
        for prefix in PREFIXES:
            t = re.sub(rf"({prefix})\.{old}\b", rf"\1.{new}", t)
    p.write_text(t, encoding="utf-8", newline="\n")
    print("Updated", rel)
print("Done")
