package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ehb {
    public static final ehb b = new ehb(cn4.a);
    public final Map a;

    public ehb(Map map) {
        this.a = map;
    }

    public final ehb a(Set set) {
        set.getClass();
        Set set2 = set;
        int iD = kq7.d(kv2.d(set2, 10));
        if (iD < 16) {
            iD = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iD);
        Iterator it = set2.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            Map map = this.a;
            if (!zHasNext) {
                return new ehb(jq7.j(map, linkedHashMap));
            }
            Object next = it.next();
            Long l = (Long) map.get((String) next);
            linkedHashMap.put(next, Long.valueOf((l != null ? l.longValue() : 0L) + 1));
        }
    }

    public final LinkedHashSet b(ehb ehbVar) {
        ehbVar.getClass();
        Map map = this.a;
        Set setKeySet = map.keySet();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj : setKeySet) {
            String str = (String) obj;
            if (!rg6.d(map.get(str), ehbVar.a.get(str))) {
                linkedHashSet.add(obj);
            }
        }
        return linkedHashSet;
    }
}
