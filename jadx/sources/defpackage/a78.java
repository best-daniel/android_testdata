package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class a78 implements z68 {
    public final clb a;
    public final bb5 b;

    public a78(clb clbVar, bb5 bb5Var) {
        this.a = clbVar;
        this.b = bb5Var;
    }

    @Override // defpackage.z68
    public final boolean a(Object obj, Object obj2) {
        return this.a.a(obj, obj2);
    }

    @Override // defpackage.v68
    public final void c() {
        this.a.c();
        throw null;
    }

    @Override // defpackage.u25
    public final Object collect(x25 x25Var, jf3 jf3Var) {
        this.a.collect(x25Var, jf3Var);
        return zh3.a;
    }

    @Override // defpackage.v68
    public final boolean d(Object obj) {
        this.a.setValue(obj);
        return true;
    }

    @Override // defpackage.v68, defpackage.x25
    public final Object emit(Object obj, jf3 jf3Var) {
        this.a.emit(obj, jf3Var);
        return iic.a;
    }

    @Override // defpackage.v68
    public final zkb f() {
        return this.a.f();
    }

    public final Object g(fq6 fq6Var) {
        fq6Var.getClass();
        if (rg6.d(s14.b.get(), Boolean.TRUE)) {
            s14.a.set(this);
        }
        return this.a.getValue();
    }

    @Override // defpackage.z68, defpackage.zkb
    public final Object getValue() {
        return this.a.getValue();
    }

    public final void h(Object obj, fq6 fq6Var) {
        fq6Var.getClass();
        clb clbVar = this.a;
        Object value = clbVar.getValue();
        clbVar.setValue(obj);
        bb5 bb5Var = this.b;
        if (bb5Var != null) {
            bb5Var.invoke(obj, value);
        }
    }

    @Override // defpackage.z68
    public final void setValue(Object obj) {
        this.a.setValue(obj);
    }
}
