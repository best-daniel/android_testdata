package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class dx5 {
    public final ex5 a;
    public final List b;
    public final int c;
    public final int d;

    public /* synthetic */ dx5(int i, int i2, int i3) {
        this((i3 & 1) != 0 ? ex5.MEMORY : ex5.SILENT, bn4.a, (i3 & 4) != 0 ? 5242880 : i, (i3 & 8) != 0 ? 2048 : i2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dx5)) {
            return false;
        }
        dx5 dx5Var = (dx5) obj;
        return this.a == dx5Var.a && rg6.d(this.b, dx5Var.b) && this.c == dx5Var.c && this.d == dx5Var.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + px3.c(this.c, ch0.b(this.a.hashCode() * 31, 31, this.b), 31);
    }

    public final String toString() {
        return "Storage(mode=" + this.a + ", entries=" + this.b + ", quota=" + this.c + ", keyLimit=" + this.d + ")";
    }

    public dx5(ex5 ex5Var, List list, int i, int i2) {
        ex5Var.getClass();
        list.getClass();
        this.a = ex5Var;
        this.b = list;
        this.c = i;
        this.d = i2;
    }
}
