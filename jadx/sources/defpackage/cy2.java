package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlinx.serialization.json.b;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class cy2 {
    public final k14 a;
    public final g9c b;
    public final y28 c;
    public final LinkedHashMap d;
    public final f14 e;
    public final h91 f;
    public final ArrayList g;
    public final Set h;
    public final LinkedHashMap i;
    public final String j;
    public final Map k;
    public final Map l;
    public final String m;
    public final Map n;
    public final Map o;
    public final Map p;
    public final String q;
    public final dpa r;
    public final lw0 s;
    public final b t;

    public cy2(k14 k14Var, g9c g9cVar, y28 y28Var, LinkedHashMap linkedHashMap, f14 f14Var, h91 h91Var, ArrayList arrayList, Set set, LinkedHashMap linkedHashMap2, String str, Map map, Map map2, String str2, Map map3, Map map4, Map map5, String str3, dpa dpaVar, lw0 lw0Var, b bVar) {
        k14Var.getClass();
        map.getClass();
        map2.getClass();
        map3.getClass();
        map5.getClass();
        str3.getClass();
        this.a = k14Var;
        this.b = g9cVar;
        this.c = y28Var;
        this.d = linkedHashMap;
        this.e = f14Var;
        this.f = h91Var;
        this.g = arrayList;
        this.h = set;
        this.i = linkedHashMap2;
        this.j = str;
        this.k = map;
        this.l = map2;
        this.m = str2;
        this.n = map3;
        this.o = map4;
        this.p = map5;
        this.q = str3;
        this.r = dpaVar;
        this.s = lw0Var;
        this.t = bVar;
    }

    public final boolean a(String str) {
        str.getClass();
        String strB = b(str);
        if (strB == null) {
            return false;
        }
        a14 a14Var = (a14) this.d.get(strB);
        Boolean boolValueOf = a14Var != null ? Boolean.valueOf(a14Var.c) : null;
        if (boolValueOf != null) {
            return boolValueOf.booleanValue();
        }
        return false;
    }

    public final String b(String str) {
        Object next;
        str.getClass();
        Iterator it = this.d.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            Map.Entry entry = (Map.Entry) next;
            if (((a14) entry.getValue()).a == z04.ChatCard && rg6.d(((a14) entry.getValue()).b, str)) {
                break;
            }
        }
        Map.Entry entry2 = (Map.Entry) next;
        if (entry2 != null) {
            return (String) entry2.getKey();
        }
        return null;
    }

    public final boolean c(String str) {
        return ((u04) ((i9) this.f.c).b).g().contains(str);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0027  */
    public final w03 d(String str) {
        ex6 ex6Var;
        qy2 qy2Var;
        str.getClass();
        h91 h91Var = this.f;
        synchronized (h91Var.d) {
            ex6Var = (ex6) ((HashMap) h91Var.e).get(str);
        }
        if (ex6Var == null) {
            qy2Var = null;
        } else {
            if (!ex6Var.d()) {
                ex6Var = null;
            }
            if (ex6Var != null) {
                qy2Var = (qy2) ex6Var.getValue();
            } else {
                qy2Var = null;
            }
        }
        if (qy2Var instanceof oy2) {
            return (w03) ((oy2) qy2Var).a;
        }
        if (qy2Var instanceof py2) {
            h91Var.d(new mq4(str), ((py2) qy2Var).a);
            return null;
        }
        if (!rg6.d(qy2Var, ny2.a) && qy2Var != null) {
            x21.d();
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof cy2) {
            cy2 cy2Var = (cy2) obj;
            if (this.a == cy2Var.a && this.b == cy2Var.b && this.c == cy2Var.c && this.d.equals(cy2Var.d) && rg6.d(this.e, cy2Var.e) && this.f == cy2Var.f && this.g.equals(cy2Var.g) && this.h.equals(cy2Var.h) && this.i.equals(cy2Var.i) && rg6.d(this.j, cy2Var.j) && rg6.d(this.k, cy2Var.k) && rg6.d(this.l, cy2Var.l) && rg6.d(this.m, cy2Var.m) && rg6.d(this.n, cy2Var.n) && this.o.equals(cy2Var.o) && rg6.d(this.p, cy2Var.p) && rg6.d(this.q, cy2Var.q) && rg6.d(this.r, cy2Var.r) && rg6.d(this.s, cy2Var.s) && rg6.d(this.t, cy2Var.t)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31;
        f14 f14Var = this.e;
        int iHashCode2 = (this.i.hashCode() + ((this.h.hashCode() + px3.e(this.g, (this.f.hashCode() + ((iHashCode + (f14Var == null ? 0 : f14Var.hashCode())) * 31)) * 31, 31)) * 31)) * 31;
        String str = this.j;
        int iJ = ksb.j(this.l, ksb.j(this.k, (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31, 31), 31);
        String str2 = this.m;
        int iH = ksb.h(ksb.j(this.p, ksb.j(this.o, ksb.j(this.n, (iJ + (str2 == null ? 0 : str2.hashCode())) * 31, 31), 31), 31), 31, this.q);
        dpa dpaVar = this.r;
        int iHashCode3 = (iH + (dpaVar == null ? 0 : dpaVar.hashCode())) * 31;
        lw0 lw0Var = this.s;
        int iHashCode4 = (iHashCode3 + (lw0Var == null ? 0 : lw0Var.hashCode())) * 31;
        b bVar = this.t;
        return iHashCode4 + (bVar != null ? bVar.hashCode() : 0);
    }

    public final String toString() {
        return "CompiledBundle(tier=" + this.a + ", tokens=" + this.b + ", motion=" + this.c + ", routes=" + this.d + ", shell=" + this.e + ", entries=" + this.f + ", overlayItems=" + this.g + ", overlayDefinitionNames=" + this.h + ", onboardingSteps=" + this.i + ", onboardingBackdropComponent=" + this.j + ", images=" + this.k + ", videos=" + this.l + ", assetsBaseUrl=" + this.m + ", samples=" + this.n + ", stageObjects=" + this.o + ", stageObjectAssets=" + this.p + ", language=" + this.q + ", secureProgram=" + this.r + ", blockedWords=" + this.s + ", keyTransferCover=" + this.t + ")";
    }
}
