package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class f13 {
    public final az2 a;
    public final String b;
    public final ArrayList c;

    public f13(az2 az2Var, String str, ArrayList arrayList) {
        this.a = az2Var;
        this.b = str;
        this.c = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f13)) {
            return false;
        }
        f13 f13Var = (f13) obj;
        return this.a.equals(f13Var.a) && this.b.equals(f13Var.b) && this.c.equals(f13Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ksb.h(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return "CompiledTextRunGroup(source=" + this.a + ", itemName=" + this.b + ", cases=" + this.c + ")";
    }
}
