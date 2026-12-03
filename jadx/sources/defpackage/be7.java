package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class be7 extends t58 {
    public final v8d l;
    public a37 m;
    public ce7 n;

    public be7(v8d v8dVar) {
        this.l = v8dVar;
        if (v8dVar.a == null) {
            v8dVar.a = this;
        } else {
            oq3.j("There is already a listener registered");
            throw null;
        }
    }

    @Override // defpackage.e77
    public final void g() {
        v8d v8dVar = this.l;
        v8dVar.b = true;
        v8dVar.d = false;
        v8dVar.c = false;
        v8dVar.i.drainPermits();
        v8dVar.c();
        v8dVar.g = new h80(v8dVar);
        v8dVar.a();
    }

    @Override // defpackage.e77
    public final void h() {
        this.l.b = false;
    }

    @Override // defpackage.e77
    public final void i(hh8 hh8Var) {
        super.i(hh8Var);
        this.m = null;
        this.n = null;
    }

    public final void l() {
        a37 a37Var = this.m;
        ce7 ce7Var = this.n;
        if (a37Var == null || ce7Var == null) {
            return;
        }
        super.i(ce7Var);
        e(a37Var, ce7Var);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(64);
        sb.append("LoaderInfo{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append(" #0 : ");
        amf.a(this.l, sb);
        sb.append("}}");
        return sb.toString();
    }
}
