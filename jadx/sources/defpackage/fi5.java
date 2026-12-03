package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class fi5 {
    public final n78 a = new n78();

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(kf3 kf3Var) {
        ei5 ei5Var;
        n78 n78Var;
        if (kf3Var instanceof ei5) {
            ei5Var = (ei5) kf3Var;
            int i = ei5Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                ei5Var.d = i - Integer.MIN_VALUE;
            } else {
                ei5Var = new ei5(this, kf3Var);
            }
        } else {
            ei5Var = new ei5(this, kf3Var);
        }
        Object obj = ei5Var.b;
        int i2 = ei5Var.d;
        if (i2 == 0) {
            mwc.g(obj);
            n78Var = this.a;
            ei5Var.a = n78Var;
            ei5Var.d = 1;
            Object objF = n78Var.f(ei5Var);
            zh3 zh3Var = zh3.a;
            if (objF == zh3Var) {
                return zh3Var;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n78Var = ei5Var.a;
            mwc.g(obj);
        }
        return new o78(n78Var);
    }
}
