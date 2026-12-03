package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class dhb {
    public final Set a;
    public final LinkedHashMap b;

    public dhb(Set set, Map map, Function1 function1) {
        map.getClass();
        this.a = set;
        LinkedHashMap linkedHashMap = new LinkedHashMap(kq7.d(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            linkedHashMap.put(entry.getKey(), new zz9(6, function1, (bb5) entry.getValue()));
        }
        this.b = linkedHashMap;
    }
}
