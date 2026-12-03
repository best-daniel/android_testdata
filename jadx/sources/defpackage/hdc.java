package defpackage;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hdc {
    public final sw4 a;
    public final e9b b;
    public final so1 c;
    public final haa d;
    public final boolean e;
    public final Map f;

    public /* synthetic */ hdc(sw4 sw4Var, e9b e9bVar, so1 so1Var, haa haaVar, LinkedHashMap linkedHashMap, int i) {
        this((i & 1) != 0 ? null : sw4Var, (i & 2) != 0 ? null : e9bVar, (i & 4) != 0 ? null : so1Var, (i & 8) != 0 ? null : haaVar, (i & 32) == 0, (i & 64) != 0 ? cn4.a : linkedHashMap);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hdc)) {
            return false;
        }
        hdc hdcVar = (hdc) obj;
        return rg6.d(this.a, hdcVar.a) && rg6.d(this.b, hdcVar.b) && rg6.d(this.c, hdcVar.c) && rg6.d(this.d, hdcVar.d) && this.e == hdcVar.e && rg6.d(this.f, hdcVar.f);
    }

    public final int hashCode() {
        sw4 sw4Var = this.a;
        int iHashCode = (sw4Var == null ? 0 : sw4Var.hashCode()) * 31;
        e9b e9bVar = this.b;
        int iHashCode2 = (iHashCode + (e9bVar == null ? 0 : e9bVar.hashCode())) * 31;
        so1 so1Var = this.c;
        int iHashCode3 = (iHashCode2 + (so1Var == null ? 0 : so1Var.hashCode())) * 31;
        haa haaVar = this.d;
        return this.f.hashCode() + ksb.i((iHashCode3 + (haaVar != null ? haaVar.hashCode() : 0)) * 961, 31, this.e);
    }

    public final String toString() {
        return "TransitionData(fade=" + this.a + ", slide=" + this.b + ", changeSize=" + this.c + ", scale=" + this.d + ", veil=null, hold=" + this.e + ", effectsMap=" + this.f + ')';
    }

    public hdc(sw4 sw4Var, e9b e9bVar, so1 so1Var, haa haaVar, boolean z, Map map) {
        this.a = sw4Var;
        this.b = e9bVar;
        this.c = so1Var;
        this.d = haaVar;
        this.e = z;
        this.f = map;
    }
}
