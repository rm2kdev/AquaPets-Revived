package a.a.c;

import a.a.OAuthHelper;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.SortedSet;
import java.util.TreeMap;
import java.util.TreeSet;

/* loaded from: classes.dex */
public class a implements Serializable, Map<String, SortedSet<String>> {

    /* renamed from: a, reason: collision with root package name */
    private TreeMap<String, SortedSet<String>> f11a = new TreeMap<>();

    @Override // java.util.Map
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public SortedSet<String> put(String str, SortedSet<String> sortedSet) {
        return this.f11a.put(str, sortedSet);
    }

    public SortedSet<String> a(String str, SortedSet<String> sortedSet, boolean z) {
        if (!z) {
            return this.f11a.put(str, sortedSet);
        }
        remove(str);
        Iterator<String> it = sortedSet.iterator();
        while (it.hasNext()) {
            a(str, it.next(), true);
        }
        return get((Object) str);
    }

    public String a(String str, String str2) {
        return a(str, str2, false);
    }

    public String a(String str, String str2, boolean z) {
        SortedSet<String> sortedSet = this.f11a.get(str);
        if (sortedSet == null) {
            sortedSet = new TreeSet<>();
            TreeMap<String, SortedSet<String>> treeMap = this.f11a;
            if (z) {
                str = OAuthHelper.a(str);
            }
            treeMap.put(str, sortedSet);
        }
        if (str2 != null) {
            if (z) {
                str2 = OAuthHelper.a(str2);
            }
            sortedSet.add(str2);
        }
        return str2;
    }

    @Override // java.util.Map
    public void putAll(Map<? extends String, ? extends SortedSet<String>> map) {
        this.f11a.putAll(map);
    }

    public void a(Map<? extends String, ? extends SortedSet<String>> map, boolean z) {
        if (z) {
            for (String str : map.keySet()) {
                a(str, map.get(str), true);
            }
            return;
        }
        this.f11a.putAll(map);
    }

    public void a(String[] strArr, boolean z) {
        for (int i = 0; i < strArr.length - 1; i += 2) {
            a(strArr[i], strArr[i + 1], z);
        }
    }

    @Override // java.util.Map
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public SortedSet<String> get(Object obj) {
        return this.f11a.get(obj);
    }

    public String b(Object obj) {
        return a(obj, false);
    }

    public String a(Object obj, boolean z) {
        SortedSet<String> sortedSet = this.f11a.get(obj);
        if (sortedSet == null || sortedSet.isEmpty()) {
            return null;
        }
        String first = sortedSet.first();
        return z ? OAuthHelper.b(first) : first;
    }

    public String c(Object obj) {
        StringBuilder sb = new StringBuilder();
        String a2 = OAuthHelper.a((String) obj);
        SortedSet<String> sortedSet = this.f11a.get(a2);
        if (sortedSet == null) {
            return ((Object) a2) + "=";
        }
        Iterator<String> it = sortedSet.iterator();
        while (it.hasNext()) {
            sb.append(((Object) a2) + "=" + it.next());
            if (it.hasNext()) {
                sb.append("&");
            }
        }
        return sb.toString();
    }

    public String a(String str) {
        String b = b(str);
        if (b == null) {
            return null;
        }
        return str + "=\"" + b + "\"";
    }

    @Override // java.util.Map
    public boolean containsKey(Object obj) {
        return this.f11a.containsKey(obj);
    }

    @Override // java.util.Map
    public boolean containsValue(Object obj) {
        Iterator<SortedSet<String>> it = this.f11a.values().iterator();
        while (it.hasNext()) {
            if (it.next().contains(obj)) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map
    public int size() {
        int i = 0;
        Iterator<String> it = this.f11a.keySet().iterator();
        while (true) {
            int i2 = i;
            if (it.hasNext()) {
                i = this.f11a.get(it.next()).size() + i2;
            } else {
                return i2;
            }
        }
    }

    @Override // java.util.Map
    public boolean isEmpty() {
        return this.f11a.isEmpty();
    }

    @Override // java.util.Map
    public void clear() {
        this.f11a.clear();
    }

    @Override // java.util.Map
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public SortedSet<String> remove(Object obj) {
        return this.f11a.remove(obj);
    }

    @Override // java.util.Map
    public Set<String> keySet() {
        return this.f11a.keySet();
    }

    @Override // java.util.Map
    public Collection<SortedSet<String>> values() {
        return this.f11a.values();
    }

    @Override // java.util.Map
    public Set<Map.Entry<String, SortedSet<String>>> entrySet() {
        return this.f11a.entrySet();
    }
}
