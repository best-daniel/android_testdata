package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ba extends utb implements Function1 {
    public final /* synthetic */ int a;
    public gj4 b;
    public int c;
    public final /* synthetic */ bb5 d;
    public final /* synthetic */ String e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ba(bb5 bb5Var, String str, jf3 jf3Var, int i) {
        super(1, jf3Var);
        this.a = i;
        this.d = bb5Var;
        this.e = str;
    }

    @Override // defpackage.rp0
    public final jf3 create(jf3 jf3Var) {
        int i = this.a;
        String str = this.e;
        bb5 bb5Var = this.d;
        switch (i) {
            case 0:
                return new ba(bb5Var, str, jf3Var, 0);
            case 1:
                return new ba(bb5Var, str, jf3Var, 1);
            case 2:
                return new ba(bb5Var, str, jf3Var, 2);
            default:
                return new ba(bb5Var, str, jf3Var, 3);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.a;
        iic iicVar = iic.a;
        jf3 jf3Var = (jf3) obj;
        switch (i) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return ((ba) create(jf3Var)).invokeSuspend(iicVar);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        gj4 gj4Var;
        gj4 gj4Var2;
        gj4 gj4Var3;
        gj4 gj4Var4;
        int i = this.a;
        String str = this.e;
        bb5 bb5Var = this.d;
        zh3 zh3Var = zh3.a;
        switch (i) {
            case 0:
                int i2 = this.c;
                if (i2 == 0) {
                    mwc.g(obj);
                    gj4 gj4Var5 = jc6.d;
                    this.b = gj4Var5;
                    this.c = 1;
                    Object objInvoke = bb5Var.invoke(str, this);
                    if (objInvoke == zh3Var) {
                        return zh3Var;
                    }
                    obj = objInvoke;
                    gj4Var = gj4Var5;
                } else {
                    if (i2 != 1) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    gj4Var = this.b;
                    mwc.g(obj);
                }
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                gj4Var.getClass();
                return gj4.q(zBooleanValue);
            case 1:
                int i3 = this.c;
                if (i3 == 0) {
                    mwc.g(obj);
                    gj4 gj4Var6 = jc6.d;
                    this.b = gj4Var6;
                    this.c = 1;
                    Object objInvoke2 = bb5Var.invoke(str, this);
                    if (objInvoke2 == zh3Var) {
                        return zh3Var;
                    }
                    obj = objInvoke2;
                    gj4Var2 = gj4Var6;
                } else {
                    if (i3 != 1) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    gj4Var2 = this.b;
                    mwc.g(obj);
                }
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                gj4Var2.getClass();
                return gj4.q(zBooleanValue2);
            case 2:
                int i4 = this.c;
                if (i4 == 0) {
                    mwc.g(obj);
                    gj4 gj4Var7 = jc6.d;
                    this.b = gj4Var7;
                    this.c = 1;
                    Object objInvoke3 = bb5Var.invoke(str, this);
                    if (objInvoke3 == zh3Var) {
                        return zh3Var;
                    }
                    obj = objInvoke3;
                    gj4Var3 = gj4Var7;
                } else {
                    if (i4 != 1) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    gj4Var3 = this.b;
                    mwc.g(obj);
                }
                boolean zBooleanValue3 = ((Boolean) obj).booleanValue();
                gj4Var3.getClass();
                return gj4.q(zBooleanValue3);
            default:
                int i5 = this.c;
                if (i5 == 0) {
                    mwc.g(obj);
                    gj4 gj4Var8 = jc6.d;
                    this.b = gj4Var8;
                    this.c = 1;
                    Object objInvoke4 = bb5Var.invoke(str, this);
                    if (objInvoke4 == zh3Var) {
                        return zh3Var;
                    }
                    obj = objInvoke4;
                    gj4Var4 = gj4Var8;
                } else {
                    if (i5 != 1) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    gj4Var4 = this.b;
                    mwc.g(obj);
                }
                boolean zBooleanValue4 = ((Boolean) obj).booleanValue();
                gj4Var4.getClass();
                return gj4.q(zBooleanValue4);
        }
    }
}
