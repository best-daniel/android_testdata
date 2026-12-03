package defpackage;

import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class in1 extends utb implements bb5 {
    public final /* synthetic */ int a = 1;
    public int b;
    public /* synthetic */ Object c;
    public final /* synthetic */ float d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public in1(float f, fu fuVar, lo9 lo9Var, jf3 jf3Var) {
        super(2, jf3Var);
        this.d = f;
        this.e = fuVar;
        this.f = lo9Var;
    }

    @Override // defpackage.rp0
    public final jf3 create(Object obj, jf3 jf3Var) {
        int i = this.a;
        Object obj2 = this.f;
        Object obj3 = this.e;
        float f = this.d;
        switch (i) {
            case 0:
                in1 in1Var = new in1((pz0) obj3, (yia) obj2, f, jf3Var);
                in1Var.c = obj;
                return in1Var;
            default:
                in1 in1Var2 = new in1(f, (fu) obj3, (lo9) obj2, jf3Var);
                in1Var2.c = obj;
                return in1Var2;
        }
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        iic iicVar = iic.a;
        switch (i) {
            case 0:
                return ((in1) create((xh3) obj, (jf3) obj2)).invokeSuspend(iicVar);
            default:
                return ((in1) create((fja) obj, (jf3) obj2)).invokeSuspend(iicVar);
        }
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) throws Throwable {
        float fFloatValue;
        Object objW;
        int i = this.a;
        Object obj2 = this.f;
        Object obj3 = this.e;
        zh3 zh3Var = zh3.a;
        switch (i) {
            case 0:
                pz0 pz0Var = (pz0) obj3;
                xh3 xh3Var = (xh3) this.c;
                int i2 = this.b;
                jf3 jf3Var = null;
                try {
                    try {
                        if (i2 == 0) {
                            mwc.g(obj);
                            xx3 xx3VarA = wye.a(xh3Var, null, bi3.d, new hn1(pz0Var, (yia) obj2, this.d, jf3Var, 0), 1);
                            pz0Var.c = xx3VarA;
                            this.c = xh3Var;
                            this.b = 1;
                            objW = xx3VarA.w(this);
                            if (objW == zh3Var) {
                                return zh3Var;
                            }
                        } else {
                            if (i2 != 1) {
                                oq3.j("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            mwc.g(obj);
                            objW = obj;
                        }
                        fFloatValue = ((Number) objW).floatValue();
                        pz0Var.c = null;
                    } catch (CancellationException unused) {
                        qkf.e(xh3Var);
                        pz0Var.c = null;
                        fFloatValue = 0.0f;
                    }
                    return new Float(fFloatValue);
                } catch (Throwable th) {
                    pz0Var.c = null;
                    throw th;
                }
            default:
                int i3 = this.b;
                if (i3 == 0) {
                    mwc.g(obj);
                    int i4 = 4;
                    zz9 zz9Var = new zz9(i4, (lo9) obj2, (fja) this.c);
                    this.b = 1;
                    if (m6f.c(0.0f, this.d, (fu) obj3, zz9Var, this, 4) == zh3Var) {
                        return zh3Var;
                    }
                } else {
                    if (i3 != 1) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mwc.g(obj);
                }
                return iic.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public in1(pz0 pz0Var, yia yiaVar, float f, jf3 jf3Var) {
        super(2, jf3Var);
        this.e = pz0Var;
        this.f = yiaVar;
        this.d = f;
    }
}
