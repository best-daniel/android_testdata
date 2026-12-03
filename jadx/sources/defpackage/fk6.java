package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class fk6 {
    public final String a;
    public final String b;
    public final f25 c;
    public final float d;
    public final ArrayList e;
    public final boolean f;
    public final f25 g;
    public final ek6 h;
    public final LinkedHashMap i;

    public fk6(String str, String str2, f25 f25Var, float f, ArrayList arrayList, boolean z, f25 f25Var2, ek6 ek6Var, LinkedHashMap linkedHashMap) {
        str.getClass();
        this.a = str;
        this.b = str2;
        this.c = f25Var;
        this.d = f;
        this.e = arrayList;
        this.f = z;
        this.g = f25Var2;
        this.h = ek6Var;
        this.i = linkedHashMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fk6)) {
            return false;
        }
        fk6 fk6Var = (fk6) obj;
        return rg6.d(this.a, fk6Var.a) && this.b.equals(fk6Var.b) && this.c.equals(fk6Var.c) && Float.compare(this.d, fk6Var.d) == 0 && this.e.equals(fk6Var.e) && this.f == fk6Var.f && this.g.equals(fk6Var.g) && rg6.d(this.h, fk6Var.h) && this.i.equals(fk6Var.i);
    }

    public final int hashCode() {
        int iHashCode = (this.g.hashCode() + ksb.i(px3.e(this.e, ksb.f((this.c.hashCode() + ksb.h(this.a.hashCode() * 31, 31, this.b)) * 31, this.d, 31), 31), 31, this.f)) * 31;
        ek6 ek6Var = this.h;
        return this.i.hashCode() + ((iHashCode + (ek6Var == null ? 0 : ek6Var.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sbO = ch0.o("JaumProp(id=", this.a, ", texture=", this.b, ", size=");
        sbO.append(this.c);
        sbO.append(", pixelsPerUnit=");
        sbO.append(this.d);
        sbO.append(", outline=");
        sbO.append(this.e);
        sbO.append(", grounded=");
        sbO.append(this.f);
        sbO.append(", anchor=");
        sbO.append(this.g);
        sbO.append(", light=");
        sbO.append(this.h);
        sbO.append(", placements=");
        sbO.append(this.i);
        sbO.append(")");
        return sbO.toString();
    }
}
