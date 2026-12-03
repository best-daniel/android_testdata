package defpackage;

import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class d00 extends utb implements Function3 {
    public final /* synthetic */ int a;
    public int b;
    public /* synthetic */ String c;
    public /* synthetic */ boolean d;
    public final /* synthetic */ Object e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d00(Object obj, jf3 jf3Var, int i) {
        super(3, jf3Var);
        this.a = i;
        this.e = obj;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i = this.a;
        iic iicVar = iic.a;
        Object obj4 = this.e;
        String str = (String) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        jf3 jf3Var = (jf3) obj3;
        switch (i) {
            case 0:
                d00 d00Var = new d00((w10) obj4, jf3Var, 0);
                d00Var.c = str;
                d00Var.d = zBooleanValue;
                return d00Var.invokeSuspend(iicVar);
            default:
                d00 d00Var2 = new d00((p73) obj4, jf3Var, 1);
                d00Var2.c = str;
                d00Var2.d = zBooleanValue;
                return d00Var2.invokeSuspend(iicVar);
        }
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i = this.a;
        Object obj2 = this.e;
        zh3 zh3Var = zh3.a;
        switch (i) {
            case 0:
                String str = this.c;
                boolean z = this.d;
                int i2 = this.b;
                if (i2 != 0) {
                    if (i2 == 1) {
                        mwc.g(obj);
                        return obj;
                    }
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(obj);
                fv3 fv3Var = q84.a;
                yk5 yk5Var = in7.a;
                c00 c00Var = new c00((w10) obj2, str, z, null);
                this.c = null;
                this.d = z;
                this.b = 1;
                Object objG = wye.g(yk5Var, c00Var, this);
                return objG == zh3Var ? zh3Var : objG;
            default:
                String str2 = this.c;
                boolean z2 = this.d;
                int i3 = this.b;
                if (i3 != 0) {
                    if (i3 == 1) {
                        mwc.g(obj);
                        return obj;
                    }
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(obj);
                p73 p73Var = (p73) obj2;
                xx3 xx3VarA = wye.a(p73Var.a.c, null, null, new lj1(p73Var, z2, str2, (jf3) null, 6), 3);
                this.c = null;
                this.d = z2;
                this.b = 1;
                Object objW = xx3VarA.w(this);
                return objW == zh3Var ? zh3Var : objW;
        }
    }
}
