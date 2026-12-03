package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@kva
public final class e19 {
    public static final d19 Companion = new d19();
    public static final ex6[] b = {tob.c(d17.a, new gd8(9))};
    public static final LinkedHashMap c;
    public final Map a;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("plans.items", new uj3(22));
        linkedHashMap.put("plans.by_id", new uj3(23));
        linkedHashMap.put("plans.max_rank", new uj3(24));
        c = linkedHashMap;
    }

    public /* synthetic */ e19(int i, Map map) {
        if (1 == (i & 1)) {
            this.a = map;
        } else {
            zpf.b(i, 1, c19.a.getDescriptor());
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e19) && rg6.d(this.a, ((e19) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "PlansValues(plans=" + this.a + ")";
    }

    public e19(Map map) {
        map.getClass();
        this.a = map;
    }
}
