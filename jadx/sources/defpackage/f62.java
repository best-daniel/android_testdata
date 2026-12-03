package defpackage;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class f62 {
    public final int a;
    public final int b;
    public final Set c;
    public final String d;

    public f62(int i, int i2, Set set, String str) {
        this.a = i;
        this.b = i2;
        this.c = set;
        this.d = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f62)) {
            return false;
        }
        f62 f62Var = (f62) obj;
        return this.a == f62Var.a && this.b == f62Var.b && this.c.equals(f62Var.c) && rg6.d(this.d, f62Var.d);
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + px3.c(this.b, Integer.hashCode(this.a) * 31, 31)) * 31;
        String str = this.d;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sbN = ch0.n("Run(start=", this.a, ", end=", this.b, ", intents=");
        sbN.append(this.c);
        sbN.append(", link=");
        sbN.append(this.d);
        sbN.append(")");
        return sbN.toString();
    }
}
