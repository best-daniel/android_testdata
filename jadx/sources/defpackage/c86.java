package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class c86 extends utb implements bb5 {
    public final /* synthetic */ int a;
    public /* synthetic */ float b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c86(int i, jf3 jf3Var, int i2) {
        super(i, jf3Var);
        this.a = i2;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        switch (this.a) {
            case 0:
                c86 c86Var = new c86(2, jf3Var, 0);
                c86Var.b = ((Number) obj).floatValue();
                return c86Var;
            default:
                c86 c86Var2 = new c86(2, jf3Var, 1);
                c86Var2.b = ((Number) obj).floatValue();
                return c86Var2;
        }
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        iic iicVar = iic.a;
        float fFloatValue = ((Number) obj).floatValue();
        jf3 jf3Var = (jf3) obj2;
        switch (i) {
            case 0:
                break;
        }
        return ((c86) create(Float.valueOf(fFloatValue), jf3Var)).invokeSuspend(iicVar);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        switch (this.a) {
            case 0:
                mwc.g(obj);
                return Boolean.valueOf(this.b > 0.0f);
            default:
                float f = this.b;
                mwc.g(obj);
                return Boolean.valueOf(f <= 0.0f);
        }
    }
}
