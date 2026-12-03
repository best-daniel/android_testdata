package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class de6 implements Function1 {
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ xo8 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ de6(xo8 xo8Var, boolean z) {
        this.b = xo8Var;
        this.c = z;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        xo8 xo8Var = this.b;
        switch (i) {
            case 0:
                ((b94) obj).getClass();
                return new lf6(this.c, xo8Var);
            default:
                pc6 pc6Var = (pc6) obj;
                pc6Var.getClass();
                return pc6.a(pc6Var, xo8Var.b, null, null, false, false, false, null, null, null, false, null, null, null, false, this.c, false, 0.0d, null, null, null, null, 0.0d, 0.0d, null, 0.0d, 0.0d, null, false, null, null, -65538);
        }
    }

    public /* synthetic */ de6(boolean z, xo8 xo8Var) {
        this.c = z;
        this.b = xo8Var;
    }
}
