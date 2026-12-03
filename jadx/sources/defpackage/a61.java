package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class a61 implements p24 {
    public t21 a = gj4.f;
    public yn7 b;
    public qo c;

    public final pi5 a() {
        qo qoVar = this.c;
        qoVar.getClass();
        return ((ni5) qoVar.invoke()).b();
    }

    public final yn7 b(Function1 function1) {
        return d(new z51(0, function1));
    }

    @Override // defpackage.p24
    public final float c() {
        return this.a.c().c();
    }

    public final yn7 d(Function1 function1) {
        yn7 yn7Var = new yn7(23, false);
        yn7Var.b = function1;
        this.b = yn7Var;
        return yn7Var;
    }

    @Override // defpackage.p24
    public final float d0() {
        return this.a.c().d0();
    }
}
