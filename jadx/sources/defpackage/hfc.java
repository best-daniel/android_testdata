package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class hfc implements gq6 {
    public final ms2 a;
    public final List b;
    public final int c;

    public hfc(ms2 ms2Var, List list, boolean z) {
        list.getClass();
        this.a = ms2Var;
        this.b = list;
        this.c = z ? 1 : 0;
    }

    @Override // defpackage.gq6
    public final boolean a() {
        return (this.c & 1) != 0;
    }

    @Override // defpackage.gq6
    public final List c() {
        return this.b;
    }

    @Override // defpackage.gq6
    public final vp6 d() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof hfc)) {
            return false;
        }
        hfc hfcVar = (hfc) obj;
        return this.a.equals(hfcVar.a) && rg6.d(this.b, hfcVar.b) && this.c == hfcVar.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + ch0.b(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        String name;
        String strV;
        Class clsB = r0f.b(this.a);
        if (!clsB.isArray()) {
            name = clsB.getName();
        } else if (clsB.equals(boolean[].class)) {
            name = "kotlin.BooleanArray";
        } else if (clsB.equals(char[].class)) {
            name = "kotlin.CharArray";
        } else if (clsB.equals(byte[].class)) {
            name = "kotlin.ByteArray";
        } else if (clsB.equals(short[].class)) {
            name = "kotlin.ShortArray";
        } else if (clsB.equals(int[].class)) {
            name = "kotlin.IntArray";
        } else if (clsB.equals(float[].class)) {
            name = "kotlin.FloatArray";
        } else if (clsB.equals(long[].class)) {
            name = "kotlin.LongArray";
        } else {
            name = clsB.equals(double[].class) ? "kotlin.DoubleArray" : "kotlin.Array";
        }
        if (this.b.isEmpty()) {
            strV = "";
        } else {
            strV = jv2.V(this.b, ", ", "<", ">", new bxb(this), 24);
        }
        return (name + strV + (a() ? "?" : "")).concat(" (Kotlin reflection is not available)");
    }
}
