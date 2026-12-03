package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@kva
public final class d2b {
    public static final c2b Companion = new c2b();
    public final b19 a;
    public final e19 b;
    public final ld3 c;
    public final bk3 d;
    public final tj3 e;
    public final cp4 f;
    public final ml6 g;
    public final bm6 h;
    public final vq1 i;
    public final mc9 j;
    public final yq1 k;
    public final zqa l;
    public final nv7 m;

    public /* synthetic */ d2b(int i, b19 b19Var, e19 e19Var, ld3 ld3Var, bk3 bk3Var, tj3 tj3Var, cp4 cp4Var, ml6 ml6Var, bm6 bm6Var, vq1 vq1Var, mc9 mc9Var, yq1 yq1Var, zqa zqaVar, nv7 nv7Var) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = b19Var;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = e19Var;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = ld3Var;
        }
        if ((i & 8) == 0) {
            this.d = null;
        } else {
            this.d = bk3Var;
        }
        if ((i & 16) == 0) {
            this.e = null;
        } else {
            this.e = tj3Var;
        }
        if ((i & 32) == 0) {
            this.f = null;
        } else {
            this.f = cp4Var;
        }
        if ((i & 64) == 0) {
            this.g = null;
        } else {
            this.g = ml6Var;
        }
        if ((i & 128) == 0) {
            this.h = null;
        } else {
            this.h = bm6Var;
        }
        if ((i & 256) == 0) {
            this.i = null;
        } else {
            this.i = vq1Var;
        }
        if ((i & 512) == 0) {
            this.j = null;
        } else {
            this.j = mc9Var;
        }
        if ((i & 1024) == 0) {
            this.k = null;
        } else {
            this.k = yq1Var;
        }
        if ((i & 2048) == 0) {
            this.l = null;
        } else {
            this.l = zqaVar;
        }
        if ((i & 4096) == 0) {
            this.m = null;
        } else {
            this.m = nv7Var;
        }
    }

    public final d2b a(Function1 function1) {
        return new d2b(((Boolean) function1.invoke(a2b.a)).booleanValue() ? this.a : null, ((Boolean) function1.invoke(a2b.b)).booleanValue() ? this.b : null, ((Boolean) function1.invoke(a2b.c)).booleanValue() ? this.c : null, ((Boolean) function1.invoke(a2b.d)).booleanValue() ? this.d : null, ((Boolean) function1.invoke(a2b.e)).booleanValue() ? this.e : null, ((Boolean) function1.invoke(a2b.f)).booleanValue() ? this.f : null, ((Boolean) function1.invoke(a2b.g)).booleanValue() ? this.g : null, ((Boolean) function1.invoke(a2b.X)).booleanValue() ? this.h : null, ((Boolean) function1.invoke(a2b.Y)).booleanValue() ? this.i : null, ((Boolean) function1.invoke(a2b.Z)).booleanValue() ? this.j : null, ((Boolean) function1.invoke(a2b.y1)).booleanValue() ? this.k : null, ((Boolean) function1.invoke(a2b.z1)).booleanValue() ? this.l : null, ((Boolean) function1.invoke(a2b.A1)).booleanValue() ? this.m : null);
    }

    public final LinkedHashMap b(ArrayList arrayList) {
        List list = (List) e2b.b.getValue();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list) {
            Set set = ((dhb) obj).a;
            if (!(set instanceof Collection) || !set.isEmpty()) {
                Iterator it = set.iterator();
                while (it.hasNext()) {
                    if (arrayList.contains((a2b) it.next())) {
                        arrayList2.add(obj);
                        break;
                    }
                }
            }
        }
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList2.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            ov2.A(arrayList3, ((dhb) obj2).b.entrySet());
        }
        int iD = kq7.d(kv2.d(arrayList3, 10));
        if (iD < 16) {
            iD = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iD);
        int size2 = arrayList3.size();
        while (i < size2) {
            Object obj3 = arrayList3.get(i);
            i++;
            Map.Entry entry = (Map.Entry) obj3;
            linkedHashMap.put((String) entry.getKey(), ((bb5) entry.getValue()).invoke(this, z1b.e));
        }
        return linkedHashMap;
    }

    public final Object c(a2b a2bVar) {
        a2bVar.getClass();
        switch (a2bVar.ordinal()) {
            case 0:
                return this.a;
            case 1:
                return this.b;
            case 2:
                return this.c;
            case 3:
                return this.d;
            case 4:
                return this.e;
            case 5:
                return this.f;
            case 6:
                return this.g;
            case 7:
                return this.h;
            case 8:
                return this.i;
            case 9:
                return this.j;
            case 10:
                return this.k;
            case 11:
                return this.l;
            case 12:
                return this.m;
            default:
                x21.d();
                return null;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d2b)) {
            return false;
        }
        d2b d2bVar = (d2b) obj;
        return rg6.d(this.a, d2bVar.a) && rg6.d(this.b, d2bVar.b) && rg6.d(this.c, d2bVar.c) && rg6.d(this.d, d2bVar.d) && rg6.d(this.e, d2bVar.e) && rg6.d(this.f, d2bVar.f) && rg6.d(this.g, d2bVar.g) && rg6.d(this.h, d2bVar.h) && rg6.d(this.i, d2bVar.i) && rg6.d(this.j, d2bVar.j) && rg6.d(this.k, d2bVar.k) && rg6.d(this.l, d2bVar.l) && rg6.d(this.m, d2bVar.m);
    }

    public final int hashCode() {
        b19 b19Var = this.a;
        int iHashCode = (b19Var == null ? 0 : b19Var.hashCode()) * 31;
        e19 e19Var = this.b;
        int iHashCode2 = (iHashCode + (e19Var == null ? 0 : e19Var.a.hashCode())) * 31;
        ld3 ld3Var = this.c;
        int iHashCode3 = (iHashCode2 + (ld3Var == null ? 0 : ld3Var.a.hashCode())) * 31;
        bk3 bk3Var = this.d;
        int iHashCode4 = (iHashCode3 + (bk3Var == null ? 0 : bk3Var.hashCode())) * 31;
        tj3 tj3Var = this.e;
        int iHashCode5 = (iHashCode4 + (tj3Var == null ? 0 : tj3Var.hashCode())) * 31;
        cp4 cp4Var = this.f;
        int iHashCode6 = (iHashCode5 + (cp4Var == null ? 0 : cp4Var.hashCode())) * 31;
        ml6 ml6Var = this.g;
        int iHashCode7 = (iHashCode6 + (ml6Var == null ? 0 : ml6Var.hashCode())) * 31;
        bm6 bm6Var = this.h;
        int iHashCode8 = (iHashCode7 + (bm6Var == null ? 0 : bm6Var.hashCode())) * 31;
        vq1 vq1Var = this.i;
        int iHashCode9 = (iHashCode8 + (vq1Var == null ? 0 : vq1Var.hashCode())) * 31;
        mc9 mc9Var = this.j;
        int iHashCode10 = (iHashCode9 + (mc9Var == null ? 0 : mc9Var.hashCode())) * 31;
        yq1 yq1Var = this.k;
        int iHashCode11 = (iHashCode10 + (yq1Var == null ? 0 : yq1Var.hashCode())) * 31;
        zqa zqaVar = this.l;
        int iHashCode12 = (iHashCode11 + (zqaVar == null ? 0 : zqaVar.a.hashCode())) * 31;
        nv7 nv7Var = this.m;
        return iHashCode12 + (nv7Var != null ? nv7Var.a.hashCode() : 0);
    }

    public final String toString() {
        return "SessionSourceValues(plan=" + this.a + ", plans=" + this.b + ", consumables=" + this.c + ", credits=" + this.d + ", creditTerms=" + this.e + ", energy=" + this.f + ", jellyCount=" + this.g + ", jellyRewards=" + this.h + ", characterStatus=" + this.i + ", profile=" + this.j + ", character=" + this.k + ", seenFlags=" + this.l + ", memory=" + this.m + ")";
    }

    public d2b(b19 b19Var, e19 e19Var, ld3 ld3Var, bk3 bk3Var, tj3 tj3Var, cp4 cp4Var, ml6 ml6Var, bm6 bm6Var, vq1 vq1Var, mc9 mc9Var, yq1 yq1Var, zqa zqaVar, nv7 nv7Var) {
        this.a = b19Var;
        this.b = e19Var;
        this.c = ld3Var;
        this.d = bk3Var;
        this.e = tj3Var;
        this.f = cp4Var;
        this.g = ml6Var;
        this.h = bm6Var;
        this.i = vq1Var;
        this.j = mc9Var;
        this.k = yq1Var;
        this.l = zqaVar;
        this.m = nv7Var;
    }

    public /* synthetic */ d2b() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null);
    }
}
