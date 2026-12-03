package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ei0 {
    public final xsb a;
    public final xsb b;
    public final ArrayList c;

    public ei0(xsb xsbVar, xsb xsbVar2, ArrayList arrayList) {
        if (xsbVar == null) {
            s16.u("Null primarySurfaceEdge");
            throw null;
        }
        this.a = xsbVar;
        if (xsbVar2 == null) {
            s16.u("Null secondarySurfaceEdge");
            throw null;
        }
        this.b = xsbVar2;
        this.c = arrayList;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ei0)) {
            return false;
        }
        ei0 ei0Var = (ei0) obj;
        return this.a.equals(ei0Var.a) && this.b.equals(ei0Var.b) && this.c.equals(ei0Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() ^ ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003);
    }

    public final String toString() {
        return "In{primarySurfaceEdge=" + this.a + ", secondarySurfaceEdge=" + this.b + ", outConfigs=" + this.c + "}";
    }
}
