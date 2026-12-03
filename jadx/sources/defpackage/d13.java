package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class d13 {
    public final String a;
    public final String b;
    public final ty2 c;
    public final c9c d;
    public final Double e;
    public final String f;
    public final boolean g;
    public final boolean h;
    public final String i;
    public final List j;

    public d13(String str, String str2, ty2 ty2Var, c9c c9cVar, Double d, String str3, boolean z, boolean z2, String str4, List list) {
        this.a = str;
        this.b = str2;
        this.c = ty2Var;
        this.d = c9cVar;
        this.e = d;
        this.f = str3;
        this.g = z;
        this.h = z2;
        this.i = str4;
        this.j = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d13)) {
            return false;
        }
        d13 d13Var = (d13) obj;
        return rg6.d(this.a, d13Var.a) && rg6.d(this.b, d13Var.b) && this.c.equals(d13Var.c) && rg6.d(this.d, d13Var.d) && rg6.d(this.e, d13Var.e) && rg6.d(this.f, d13Var.f) && this.g == d13Var.g && this.h == d13Var.h && rg6.d(this.i, d13Var.i) && this.j.equals(d13Var.j);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int iHashCode2 = (this.c.hashCode() + ((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31)) * 31;
        c9c c9cVar = this.d;
        int iHashCode3 = (iHashCode2 + (c9cVar == null ? 0 : c9cVar.hashCode())) * 31;
        Double d = this.e;
        int iHashCode4 = (iHashCode3 + (d == null ? 0 : d.hashCode())) * 31;
        String str3 = this.f;
        int i = ksb.i(ksb.i((iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31, 31, this.g), 31, this.h);
        String str4 = this.i;
        return this.j.hashCode() + ((i + (str4 != null ? str4.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbO = ch0.o("CompiledTextRun(suffixAsset=", this.a, ", suffixLabel=", this.b, ", template=");
        sbO.append(this.c);
        sbO.append(", color=");
        sbO.append(this.d);
        sbO.append(", fontSize=");
        sbO.append(this.e);
        sbO.append(", fontWeight=");
        sbO.append(this.f);
        sbO.append(", underline=");
        oe9.s(sbO, this.g, ", strikethrough=", this.h, ", link=");
        sbO.append(this.i);
        sbO.append(", onTap=");
        sbO.append(this.j);
        sbO.append(")");
        return sbO.toString();
    }
}
