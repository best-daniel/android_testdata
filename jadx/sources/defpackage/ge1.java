package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ge1 {
    public final String a;
    public final List b;
    public final List c;
    public final ArrayList d;
    public final jh1 e;
    public final int f;
    public final Map g;
    public final int h;
    public final Map i;
    public final List j;
    public final List k;
    public final Map l;
    public final oy7 m;
    public final ie1 n;

    public ge1(String str, List list, List list2, ArrayList arrayList, jh1 jh1Var, int i, LinkedHashMap linkedHashMap, int i2, go7 go7Var, List list3, List list4, ie1 ie1Var) {
        oy7 oy7Var = new oy7();
        str.getClass();
        this.a = str;
        this.b = list;
        this.c = list2;
        this.d = arrayList;
        this.e = jh1Var;
        this.f = i;
        this.g = linkedHashMap;
        this.h = i2;
        this.i = go7Var;
        this.j = list3;
        this.k = list4;
        this.l = cn4.a;
        this.m = oy7Var;
        this.n = ie1Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ge1)) {
            return false;
        }
        ge1 ge1Var = (ge1) obj;
        return rg6.d(this.a, ge1Var.a) && this.b.equals(ge1Var.b) && this.c.equals(ge1Var.c) && rg6.d(this.d, ge1Var.d) && rg6.d(this.e, ge1Var.e) && this.f == ge1Var.f && this.g.equals(ge1Var.g) && this.h == ge1Var.h && this.i.equals(ge1Var.i) && this.j.equals(ge1Var.j) && this.k.equals(ge1Var.k) && this.l.equals(ge1Var.l) && this.m.equals(ge1Var.m) && this.n.equals(ge1Var.n);
    }

    public final int hashCode() {
        int iB = ch0.b(ch0.b(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        ArrayList arrayList = this.d;
        int iHashCode = (iB + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        jh1 jh1Var = this.e;
        return (this.n.hashCode() + ((this.m.hashCode() + ksb.j(this.l, ch0.b(ch0.b(ksb.j(this.i, px3.c(1, px3.c(this.h, ksb.j(this.g, px3.c(this.f, (iHashCode + (jh1Var != null ? jh1Var.hashCode() : 0)) * 31, 31), 31), 31), 31), 31), 31, this.j), 31, this.k), 29791)) * 31)) * 31;
    }

    public final String toString() {
        return "Config(camera=" + ((Object) te1.b(this.a)) + ", streams=" + this.b + ", exclusiveStreamGroups=" + this.c + ", input=" + this.d + ", postviewStream=" + this.e + ", sessionTemplate=" + ((Object) qt9.b(this.f)) + ", sessionParameters=" + this.g + ", sessionMode=" + ((Object) g1f.d(this.h)) + ", defaultTemplate=" + ((Object) qt9.b(1)) + ", defaultParameters=" + this.i + ", defaultListeners=" + this.j + ", graphStateListeners=" + this.k + ", requiredParameters=" + this.l + ", cameraBackendId=" + ((Object) "null") + ", customCameraBackend=null, metadataTransform=" + this.m + ", flags=" + this.n + ", sessionColorSpace=" + ((Object) "null") + ')';
    }
}
