package defpackage;

import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class dj6 {
    public final i25 a;
    public final List b;
    public final fj6 c;
    public final fj6 d;
    public final h25 e;
    public final LinkedHashMap f;
    public final gj6 g;

    public dj6(i25 i25Var, List list, fj6 fj6Var, fj6 fj6Var2, h25 h25Var, LinkedHashMap linkedHashMap, gj6 gj6Var) {
        this.a = i25Var;
        this.b = list;
        this.c = fj6Var;
        this.d = fj6Var2;
        this.e = h25Var;
        this.f = linkedHashMap;
        this.g = gj6Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dj6)) {
            return false;
        }
        dj6 dj6Var = (dj6) obj;
        return this.a.equals(dj6Var.a) && this.b.equals(dj6Var.b) && this.c.equals(dj6Var.c) && this.d.equals(dj6Var.d) && this.e.equals(dj6Var.e) && this.f.equals(dj6Var.f) && rg6.d(this.g, dj6Var.g);
    }

    public final int hashCode() {
        int iHashCode = (this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ch0.b(this.a.hashCode() * 31, 31, this.b)) * 31)) * 31)) * 31)) * 31;
        gj6 gj6Var = this.g;
        return iHashCode + (gj6Var == null ? 0 : gj6Var.hashCode());
    }

    public final String toString() {
        return "Cell(rect=" + this.a + ", size=" + this.b + ", leftEye=" + this.c + ", rightEye=" + this.d + ", eyeColor=" + this.e + ", recolor=" + this.f + ", halo=" + this.g + ")";
    }
}
