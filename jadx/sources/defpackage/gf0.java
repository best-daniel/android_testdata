package defpackage;

import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class gf0 extends utb implements Function3 {
    public final /* synthetic */ int a;
    public /* synthetic */ boolean b;
    public /* synthetic */ boolean c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gf0(int i, jf3 jf3Var, int i2) {
        super(i, jf3Var);
        this.a = i2;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i = this.a;
        iic iicVar = iic.a;
        int i2 = 3;
        Boolean bool = (Boolean) obj;
        switch (i) {
            case 0:
                boolean zBooleanValue = bool.booleanValue();
                boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
                gf0 gf0Var = new gf0(i2, (jf3) obj3, 0);
                gf0Var.b = zBooleanValue;
                gf0Var.c = zBooleanValue2;
                return gf0Var.invokeSuspend(iicVar);
            default:
                boolean zBooleanValue3 = bool.booleanValue();
                boolean zBooleanValue4 = ((Boolean) obj2).booleanValue();
                gf0 gf0Var2 = new gf0(i2, (jf3) obj3, 1);
                gf0Var2.b = zBooleanValue3;
                gf0Var2.c = zBooleanValue4;
                return gf0Var2.invokeSuspend(iicVar);
        }
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        switch (this.a) {
            case 0:
                boolean z = this.b;
                boolean z2 = this.c;
                mwc.g(obj);
                return Boolean.valueOf(z && z2);
            default:
                mwc.g(obj);
                return new lr8(Boolean.valueOf(this.b), Boolean.valueOf(this.c));
        }
    }
}
