package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hr8 implements b25 {
    public final ozb a;
    public final dr8 b;

    public hr8(ozb ozbVar, dr8 dr8Var) {
        this.a = ozbVar;
        this.b = dr8Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // defpackage.b25
    public final Object a(yia yiaVar, float f, jf3 jf3Var) {
        gr8 gr8Var;
        if (jf3Var instanceof gr8) {
            gr8Var = (gr8) jf3Var;
            int i = gr8Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                gr8Var.c = i - Integer.MIN_VALUE;
            } else {
                gr8Var = new gr8(this, (kf3) jf3Var);
            }
        } else {
            gr8Var = new gr8(this, (kf3) jf3Var);
        }
        Object objF = gr8Var.a;
        int i2 = gr8Var.c;
        if (i2 == 0) {
            mwc.g(objF);
            c08 c08Var = new c08(10, this, yiaVar);
            gr8Var.c = 1;
            objF = this.a.f(yiaVar, f, c08Var, gr8Var);
            zh3 zh3Var = zh3.a;
            if (objF == zh3Var) {
                return zh3Var;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(objF);
        }
        float fFloatValue = ((Number) objF).floatValue();
        dr8 dr8Var = this.b;
        if (dr8Var.k() != 0.0f && Math.abs(dr8Var.k()) < 0.001d) {
            dr8Var.r(dr8Var.d.c(), 0.0f);
        } else {
            new Float(dr8Var.k());
        }
        return new Float(fFloatValue);
    }
}
