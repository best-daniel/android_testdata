package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class c3b extends w08 {
    public final e3b b;
    public final boolean c;
    public final long d;
    public final long e;

    public c3b(e3b e3bVar, boolean z, long j, long j2) {
        this.b = e3bVar;
        this.c = z;
        this.d = j;
        this.e = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c3b)) {
            return false;
        }
        c3b c3bVar = (c3b) obj;
        if (!ja4.b(3.0f, 3.0f) || !rg6.d(this.b, c3bVar.b) || this.c != c3bVar.c) {
            return false;
        }
        long j = c3bVar.d;
        int i = qv2.k;
        return ngc.a(this.d, j) && ngc.a(this.e, c3bVar.e);
    }

    @Override // defpackage.w08
    public final t08 f() {
        return new zu0(new ej8(this, 9));
    }

    @Override // defpackage.w08
    public final void h(t08 t08Var) {
        we8 we8Var;
        zu0 zu0Var = (zu0) t08Var;
        ej8 ej8Var = new ej8(this, 9);
        zu0Var.C1 = ej8Var;
        if (zu0Var.a.B1 && (we8Var = anf.h(zu0Var, 2).D1) != null) {
            we8Var.B1(ej8Var, true);
        }
    }

    public final int hashCode() {
        int i = ksb.i((this.b.hashCode() + (Float.hashCode(3.0f) * 31)) * 31, 31, this.c);
        int i2 = qv2.k;
        return Long.hashCode(this.e) + hh3.e(i, this.d, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ShadowGraphicsLayerElement(elevation=");
        sb.append((Object) ja4.c(3.0f));
        sb.append(", shape=");
        sb.append(this.b);
        sb.append(", clip=");
        sb.append(this.c);
        sb.append(", ambientColor=");
        qq6.n(this.d, ", spotColor=", sb);
        sb.append((Object) qv2.i(this.e));
        sb.append(')');
        return sb.toString();
    }
}
