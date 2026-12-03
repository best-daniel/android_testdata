package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class a10 implements l8 {
    public final /* synthetic */ int a;
    public final /* synthetic */ w10 b;
    public final /* synthetic */ String c;

    public /* synthetic */ a10(w10 w10Var, String str, int i) {
        this.a = i;
        this.b = w10Var;
        this.c = str;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0040  */
    @Override // defpackage.l8
    public final Object a(r7 r7Var, jf3 jf3Var) {
        z00 z00Var;
        int i = this.a;
        iic iicVar = iic.a;
        String str = this.c;
        w10 w10Var = this.b;
        switch (i) {
            case 0:
                if (jf3Var instanceof z00) {
                    z00Var = (z00) jf3Var;
                    int i2 = z00Var.c;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        z00Var.c = i2 - Integer.MIN_VALUE;
                    } else {
                        z00Var = new z00(this, (kf3) jf3Var);
                    }
                } else {
                    z00Var = new z00(this, (kf3) jf3Var);
                }
                Object obj = z00Var.a;
                int i3 = z00Var.c;
                if (i3 == 0) {
                    mwc.g(obj);
                    w10Var.Y.h();
                    fa2 fa2Var = w10Var.v0;
                    z00Var.c = 1;
                    Object objX = fa2Var.x(str, z00Var);
                    zh3 zh3Var = zh3.a;
                    if (objX == zh3Var) {
                        return zh3Var;
                    }
                } else {
                    if (i3 != 1) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mwc.g(obj);
                }
                w10Var.e1 = null;
                return iicVar;
            default:
                ny7 ny7Var = w10Var.s0;
                ny7Var.getClass();
                str.getClass();
                if (rg6.d((String) ny7Var.d, str)) {
                    ny7Var.d = null;
                    ny7Var.b = null;
                    pk pkVar = (pk) ny7Var.c;
                    if (pkVar != null) {
                        pkVar.invoke();
                    }
                }
                return iicVar;
        }
    }
}
