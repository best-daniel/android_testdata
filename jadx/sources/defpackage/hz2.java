package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class hz2 {
    public final az2 a;
    public final String b;
    public final LinkedHashMap c;

    public hz2(az2 az2Var, String str, LinkedHashMap linkedHashMap) {
        this.a = az2Var;
        this.b = str;
        this.c = linkedHashMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hz2)) {
            return false;
        }
        hz2 hz2Var = (hz2) obj;
        return this.a.equals(hz2Var.a) && this.b.equals(hz2Var.b) && this.c.equals(hz2Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ksb.h(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        return "CompiledNavLanding(when=" + this.a + ", route=" + this.b + ", params=" + this.c + ")";
    }
}
