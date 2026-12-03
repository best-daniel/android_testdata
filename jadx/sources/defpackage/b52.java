package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class b52 implements n52 {
    public final List a;
    public final List b;

    public b52(List list, List list2) {
        list.getClass();
        this.a = list;
        this.b = list2;
    }

    public static b52 b(b52 b52Var, List list, ArrayList arrayList, int i) {
        if ((i & 1) != 0) {
            list = b52Var.a;
        }
        List list2 = arrayList;
        if ((i & 2) != 0) {
            list2 = b52Var.b;
        }
        list.getClass();
        list2.getClass();
        return new b52(list, list2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b52)) {
            return false;
        }
        b52 b52Var = (b52) obj;
        return rg6.d(this.a, b52Var.a) && rg6.d(this.b, b52Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Card(blocks=" + this.a + ", itemIndices=" + this.b + ")";
    }
}
