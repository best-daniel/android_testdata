package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlinx.serialization.json.b;
import kotlinx.serialization.json.c;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class dpa {
    public final String a;
    public final Map b;
    public final cpa c;
    public final b d;
    public final b e;

    public dpa(String str, Map map, cpa cpaVar, b bVar, b bVar2) {
        this.a = str;
        this.b = map;
        this.c = cpaVar;
        this.d = bVar;
        this.e = bVar2;
    }

    public final c a() {
        go7 go7Var = new go7();
        go7Var.put("source", tn6.c(this.a));
        Map map = this.b;
        LinkedHashMap linkedHashMap = new LinkedHashMap(kq7.d(map.size()));
        for (Map.Entry entry : map.entrySet()) {
            linkedHashMap.put(entry.getKey(), tn6.c((String) entry.getValue()));
        }
        go7Var.put("signatures", new c(linkedHashMap));
        b bVar = this.d;
        if (bVar != null) {
        }
        b bVar2 = this.e;
        if (bVar2 != null) {
            go7Var.put("provenance", bVar2);
        }
        return new c(go7Var.b());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dpa)) {
            return false;
        }
        dpa dpaVar = (dpa) obj;
        return this.a.equals(dpaVar.a) && this.b.equals(dpaVar.b) && this.c == dpaVar.c && rg6.d(this.d, dpaVar.d) && rg6.d(this.e, dpaVar.e);
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + ksb.j(this.b, this.a.hashCode() * 31, 31)) * 31;
        b bVar = this.d;
        int iHashCode2 = (iHashCode + (bVar == null ? 0 : bVar.hashCode())) * 31;
        b bVar2 = this.e;
        return iHashCode2 + (bVar2 != null ? bVar2.hashCode() : 0);
    }

    public final String toString() {
        return "SecureProgramDocument(source=" + this.a + ", signatures=" + this.b + ", origin=" + this.c + ", release=" + this.d + ", provenance=" + this.e + ")";
    }
}
