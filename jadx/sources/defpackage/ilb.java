package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ilb implements n76 {
    public final h89 a;
    public final long b;
    public final Float c;

    public ilb(h89 h89Var, long j, Float f) {
        h89Var.getClass();
        this.a = h89Var;
        this.b = j;
        this.c = f;
    }

    @Override // defpackage.n76
    public final r14 a(r58 r58Var) {
        r58Var.getClass();
        Float f = this.c;
        ww9 ww9Var = f == null ? fjf.a : new ww9(f.floatValue());
        g24 g24Var = new g24(this, 2);
        eda edaVar = new eda(ww9Var, 13);
        wec wecVar = cx9.a;
        return new jlb(this.a, new gp(r58Var, true, Float.NaN, g24Var, edaVar));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ilb)) {
            return false;
        }
        ilb ilbVar = (ilb) obj;
        if (!rg6.d(this.a, ilbVar.a)) {
            return false;
        }
        long j = ilbVar.b;
        int i = qv2.k;
        return ngc.a(this.b, j) && rg6.d(this.c, ilbVar.c);
    }

    @Override // defpackage.n76
    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        int i = qv2.k;
        int iE = hh3.e(iHashCode, this.b, 31);
        Float f = this.c;
        return iE + (f == null ? 0 : f.hashCode());
    }

    public final String toString() {
        return "StateLayerRipple(interactions=" + this.a + ", color=" + qv2.i(this.b) + ", pressedAlpha=" + this.c + ")";
    }
}
