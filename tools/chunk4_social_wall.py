#!/usr/bin/env python3
"""Chunk 4: social invite + tank wall types o/p/n/az."""
import re
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
AQUAPETS = ROOT / "app/src/main/java/com/bionicpanda/aquapets"
GAME = AQUAPETS / "game"
FQN = "com.bionicpanda.aquapets.game."

RENAMES = [
    ("o", "InviteContact"),
    ("p", "InviteContactDirectory"),
    ("n", "TankWallComment"),
    ("az", "TankWallCommentStore"),
]


def replace_fqn_safe(text, old, new):
    pattern = rf"com\.bionicpanda\.aquapets\.game\.{re.escape(old)}(?![a-z])"
    return re.sub(pattern, FQN + new, text)


def rename_file(old, new):
    old_p = GAME / f"{old}.java"
    new_p = GAME / f"{new}.java"
    if not old_p.exists():
        return
    text = old_p.read_text(encoding="utf-8")
    text = re.sub(rf"\bclass {old}\b", f"class {new}", text)
    text = re.sub(rf"\binterface {old}\b", f"interface {new}", text)
    text = re.sub(rf"Comparable<{old}>", f"Comparable<{new}>", text)
    text = re.sub(rf"compareTo\({old} ", f"compareTo({new} ", text)
    text = re.sub(rf"Comparator<{old}>", f"Comparator<{new}>", text)
    text = re.sub(rf"ArrayList<{old}>", f"ArrayList<{new}>", text)
    text = re.sub(rf"Iterator<{old}>", f"Iterator<{new}>", text)
    new_p.write_text(text, encoding="utf-8", newline="\n")
    old_p.unlink()
    print(f"{old}.java -> {new}.java")


def patch_invite_contact():
    path = GAME / "InviteContact.java"
    if not path.exists():
        return
    t = path.read_text(encoding="utf-8")
    t = t.replace("private String f310a;", "private String contactId;")
    t = t.replace("this.f310a = str", "this.contactId = str")
    t = t.replace("return this.f310a", "return this.contactId")
    t = t.replace("this.f310a +", "this.contactId +")
    t = t.replace("compareTo(InviteContact oVar)", "compareTo(InviteContact other)")
    t = t.replace("oVar.b", "other.b")
    path.write_text(t, encoding="utf-8", newline="\n")


def patch_invite_contact_directory():
    path = GAME / "InviteContactDirectory.java"
    if not path.exists():
        return
    t = path.read_text(encoding="utf-8")
    t = t.replace("new o(", "new InviteContact(")
    t = t.replace("Iterator<o>", "Iterator<InviteContact>")
    t = t.replace("o next", "InviteContact next")
    path.write_text(t, encoding="utf-8", newline="\n")


def patch_tank_wall_comment():
    path = GAME / "TankWallComment.java"
    if not path.exists():
        return
    t = path.read_text(encoding="utf-8")
    t = t.replace("private String f309a;", "private String uuid;")
    t = t.replace("this.f309a", "this.uuid")
    t = t.replace("((n) obj)", "((TankWallComment) obj)")
    t = t.replace("compareTo(n nVar)", "compareTo(TankWallComment other)")
    t = t.replace("compare(n nVar, n nVar2)", "compare(TankWallComment left, TankWallComment right)")
    t = t.replace("nVar.c()", "other.c()")
    t = t.replace("nVar2.b", "right.b")
    t = t.replace("nVar.b", "left.b")
    t = t.replace("nVar.e()", "other.e()")
    path.write_text(t, encoding="utf-8", newline="\n")


def patch_tank_wall_comment_store():
    path = GAME / "TankWallCommentStore.java"
    if not path.exists():
        return
    t = path.read_text(encoding="utf-8")
    t = t.replace("ArrayList<n>", "ArrayList<TankWallComment>")
    t = t.replace("new n(", "new TankWallComment(")
    t = t.replace("Iterator<n>", "Iterator<TankWallComment>")
    t = t.replace("n next", "TankWallComment next")
    t = t.replace("a(n nVar)", "a(TankWallComment comment)")
    t = t.replace("b(n nVar)", "b(TankWallComment comment)")
    path.write_text(t, encoding="utf-8", newline="\n")


def replace_fqn_all():
    for path in AQUAPETS.rglob("*.java"):
        text = path.read_text(encoding="utf-8")
        orig = text
        for old, new in RENAMES:
            text = replace_fqn_safe(text, old, new)
        text = text.replace("import com.bionicpanda.aquapets.game.n;", "import com.bionicpanda.aquapets.game.TankWallComment;")
        text = text.replace("import com.bionicpanda.aquapets.game.o;", "import com.bionicpanda.aquapets.game.InviteContact;")
        text = text.replace("import com.bionicpanda.aquapets.game.p;", "import com.bionicpanda.aquapets.game.InviteContactDirectory;")
        text = text.replace("import com.bionicpanda.aquapets.game.az;", "import com.bionicpanda.aquapets.game.TankWallCommentStore;")
        if text != orig:
            path.write_text(text, encoding="utf-8", newline="\n")


def verify():
    for path in AQUAPETS.rglob("*.java"):
        text = path.read_text(encoding="utf-8")
        for old, new in RENAMES:
            if re.search(rf"com\.bionicpanda\.aquapets\.game\.{old}(?![a-z])", text):
                raise SystemExit(f"Stale reference in {path}: game.{old}")


def main():
    for old, new in RENAMES:
        rename_file(old, new)
    replace_fqn_all()
    patch_invite_contact()
    patch_invite_contact_directory()
    patch_tank_wall_comment()
    patch_tank_wall_comment_store()
    verify()
    print("chunk4 done")


if __name__ == "__main__":
    main()
