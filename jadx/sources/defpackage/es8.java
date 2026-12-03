package defpackage;

import okhttp3.Request;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class es8 extends rof {
    public final Class c;

    public es8(Class cls) {
        this.c = cls;
    }

    @Override // defpackage.rof
    public final void a(xs9 xs9Var, Object obj) {
        Request.Builder builder = xs9Var.e;
        Class cls = this.c;
        cls.getClass();
        builder.e = builder.e.b(yo9.a(cls), obj);
    }
}
