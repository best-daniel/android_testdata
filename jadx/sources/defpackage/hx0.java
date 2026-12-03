package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hx0 extends w08 {
    public final float b;
    public final rgb c;
    public final e3b d;

    public hx0(float f, rgb rgbVar, e3b e3bVar) {
        this.b = f;
        this.c = rgbVar;
        this.d = e3bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hx0)) {
            return false;
        }
        hx0 hx0Var = (hx0) obj;
        return ja4.b(this.b, hx0Var.b) && this.c.equals(hx0Var.c) && rg6.d(this.d, hx0Var.d);
    }

    @Override // defpackage.w08
    public final t08 f() {
        return new gx0(this.b, this.c, this.d);
    }

    @Override // defpackage.w08
    public final void h(t08 t08Var) {
        gx0 gx0Var = (gx0) t08Var;
        float f = gx0Var.F1;
        y51 y51Var = gx0Var.I1;
        float f2 = this.b;
        if (!ja4.b(f, f2)) {
            gx0Var.F1 = f2;
            y51Var.a1();
        }
        rgb rgbVar = gx0Var.G1;
        rgb rgbVar2 = this.c;
        if (!rg6.d(rgbVar, rgbVar2)) {
            gx0Var.G1 = rgbVar2;
            y51Var.a1();
        }
        e3b e3bVar = gx0Var.H1;
        e3b e3bVar2 = this.d;
        if (rg6.d(e3bVar, e3bVar2)) {
            return;
        }
        gx0Var.H1 = e3bVar2;
        y51Var.a1();
        gwe.d(gx0Var);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + (Float.hashCode(this.b) * 31)) * 31);
    }

    public final String toString() {
        return "BorderModifierNodeElement(width=" + ((Object) ja4.c(this.b)) + ", brush=" + this.c + ", shape=" + this.d + ')';
    }
}
