package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hp2 extends utb implements bb5 {
    public final /* synthetic */ int a;
    public int b;
    public final /* synthetic */ float c;
    public final /* synthetic */ Object d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hp2(Object obj, float f, jf3 jf3Var, int i) {
        super(2, jf3Var);
        this.a = i;
        this.d = obj;
        this.c = f;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        int i = this.a;
        float f = this.c;
        Object obj2 = this.d;
        switch (i) {
            case 0:
                return new hp2((jp2) obj2, f, jf3Var, 0);
            case 1:
                return new hp2((w4b) obj2, f, jf3Var, 1);
            default:
                return new hp2((v79) obj2, f, jf3Var, 2);
        }
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        iic iicVar = iic.a;
        xh3 xh3Var = (xh3) obj;
        jf3 jf3Var = (jf3) obj2;
        switch (i) {
            case 0:
                break;
            case 1:
                break;
        }
        return ((hp2) create(xh3Var, jf3Var)).invokeSuspend(iicVar);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0082  */
    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objB;
        int i = this.a;
        iic iicVar = iic.a;
        float f = this.c;
        Object obj2 = this.d;
        zh3 zh3Var = zh3.a;
        switch (i) {
            case 0:
                int i2 = this.b;
                if (i2 != 0) {
                    if (i2 == 1) {
                        mwc.g(obj);
                        return iicVar;
                    }
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(obj);
                yr yrVar = ((jp2) obj2).a;
                Float f2 = new Float(f);
                rib ribVarA = a92.c.a();
                this.b = 1;
                return yr.a(yrVar, f2, ribVarA, null, null, this, 12) == zh3Var ? zh3Var : iicVar;
            case 1:
                int i3 = this.b;
                if (i3 != 0) {
                    if (i3 == 1) {
                        mwc.g(obj);
                        return iicVar;
                    }
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(obj);
                this.b = 1;
                ej ejVar = ((w4b) obj2).d;
                Object value = ((tbb) ((y68) ejVar.g)).getValue();
                Object objC = ejVar.c(ejVar.h(), f, value);
                boolean zBooleanValue = ((Boolean) ((Function1) ejVar.d).invoke(objC)).booleanValue();
                f78 f78Var = f78.a;
                if (zBooleanValue) {
                    objB = ejVar.b(objC, f78Var, new ui(ejVar, f, null), this);
                    if (objB != zh3Var) {
                        objB = iicVar;
                    }
                    if (objB != zh3Var) {
                        objB = iicVar;
                    }
                } else {
                    objB = ejVar.b(value, f78Var, new ui(ejVar, f, null), this);
                    if (objB != zh3Var) {
                        objB = iicVar;
                    }
                    if (objB != zh3Var) {
                        objB = iicVar;
                    }
                }
                if (objB != zh3Var) {
                    objB = iicVar;
                }
                return objB == zh3Var ? zh3Var : iicVar;
            default:
                int i4 = this.b;
                if (i4 != 0) {
                    if (i4 == 1) {
                        mwc.g(obj);
                        return iicVar;
                    }
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(obj);
                yr yrVar2 = ((v79) obj2).D1;
                Float f3 = new Float(f);
                this.b = 1;
                return yrVar2.g(this, f3) == zh3Var ? zh3Var : iicVar;
        }
    }
}
