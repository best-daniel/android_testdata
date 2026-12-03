package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class b54 {
    public final ArrayList a;
    public final int b;
    public final long c;

    public b54(ArrayList arrayList, int i, long j) {
        this.a = arrayList;
        this.b = i;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b54)) {
            return false;
        }
        b54 b54Var = (b54) obj;
        return this.a.equals(b54Var.a) && this.b == b54Var.b && this.c == b54Var.c;
    }

    public final int hashCode() {
        return Long.hashCode(this.c) + px3.c(this.b, this.a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Snapshot(units=");
        sb.append(this.a);
        sb.append(", count=");
        sb.append(this.b);
        sb.append(", closedAtNanos=");
        return ksb.n(this.c, ")", sb);
    }
}
