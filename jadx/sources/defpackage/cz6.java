package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class cz6 extends t08 implements oc4 {
    public fz6 C1;

    @Override // defpackage.t08
    public final void S0() {
        this.C1.j = this;
    }

    @Override // defpackage.t08
    public final void T0() {
        fz6 fz6Var = this.C1;
        fz6Var.e();
        fz6Var.b = null;
        fz6Var.c = -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof cz6) && rg6.d(this.C1, ((cz6) obj).C1);
    }

    public final int hashCode() {
        return this.C1.hashCode();
    }

    public final String toString() {
        return "DisplayingDisappearingItemsNode(animator=" + this.C1 + ')';
    }

    @Override // defpackage.oc4
    public final void w0(nw6 nw6Var) {
        si1 si1Var = nw6Var.a;
        ArrayList arrayList = this.C1.i;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            zy6 zy6Var = (zy6) arrayList.get(i);
            pi5 pi5Var = zy6Var.m;
            if (pi5Var != null) {
                long j = zy6Var.l;
                long j2 = pi5Var.t;
                float f = ((int) (j >> 32)) - ((int) (j2 >> 32));
                float f2 = ((int) (j & 4294967295L)) - ((int) (4294967295L & j2));
                ((h9d) si1Var.b.a).z(f, f2);
                try {
                    zid.c(nw6Var, pi5Var);
                    ((h9d) si1Var.b.a).z(-f, -f2);
                } catch (Throwable th) {
                    ((h9d) si1Var.b.a).z(-f, -f2);
                    throw th;
                }
            }
        }
        nw6Var.a();
    }
}
