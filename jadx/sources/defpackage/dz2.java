package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class dz2 {
    public final String a;
    public final ArrayList b;

    public dz2(String str, ArrayList arrayList) {
        this.a = str;
        this.b = arrayList;
    }

    public final mh8 a() {
        String str = this.a;
        if (str.equals("vertical")) {
            return new mh8(0.5d, 1.0d);
        }
        return str.equals("diagonal") ? new mh8(1.0d, 1.0d) : new mh8(1.0d, 0.5d);
    }

    public final mh8 b() {
        String str = this.a;
        if (str.equals("vertical")) {
            return new mh8(0.5d, 0.0d);
        }
        return str.equals("diagonal") ? new mh8(0.0d, 0.0d) : new mh8(0.0d, 0.5d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dz2)) {
            return false;
        }
        dz2 dz2Var = (dz2) obj;
        return this.a.equals(dz2Var.a) && this.b.equals(dz2Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "CompiledGradient(axis=" + this.a + ", stops=" + this.b + ")";
    }
}
