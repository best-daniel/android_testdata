package defpackage;

import com.pickle.client.app.auth.l;
import com.pickle.client.platform.location.RegionLocatorError;
import com.pickle.client.platform.location.b;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class c10 extends utb implements Function1 {
    public final /* synthetic */ int a;
    public int b;
    public final /* synthetic */ w10 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ c10(w10 w10Var, jf3 jf3Var, int i) {
        super(1, jf3Var);
        this.a = i;
        this.c = w10Var;
    }

    @Override // defpackage.rp0
    public final jf3 create(jf3 jf3Var) {
        int i = this.a;
        w10 w10Var = this.c;
        switch (i) {
            case 0:
                return new c10(w10Var, jf3Var, 0);
            case 1:
                return new c10(w10Var, jf3Var, 1);
            case 2:
                return new c10(w10Var, jf3Var, 2);
            case 3:
                return new c10(w10Var, jf3Var, 3);
            case 4:
                return new c10(w10Var, jf3Var, 4);
            case 5:
                return new c10(w10Var, jf3Var, 5);
            case 6:
                return new c10(w10Var, jf3Var, 6);
            default:
                return new c10(w10Var, jf3Var, 7);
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
            case 3:
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
        }
        return ((c10) create(jf3Var)).invokeSuspend(iicVar);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) throws RegionLocatorError {
        int i = this.a;
        iic iicVar = iic.a;
        w10 w10Var = this.c;
        zh3 zh3Var = zh3.a;
        switch (i) {
            case 0:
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
                yn7 yn7Var = w10Var.x;
                this.b = 1;
                Object objX = yn7Var.x(this);
                return objX == zh3Var ? zh3Var : objX;
            case 1:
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
                tfb tfbVar = w10Var.G0;
                this.b = 1;
                Object objV = tfbVar.V(this);
                return objV == zh3Var ? zh3Var : objV;
            case 2:
                b bVar = w10Var.C;
                int i4 = this.b;
                if (i4 != 0) {
                    if (i4 == 1) {
                        mwc.g(obj);
                        return obj;
                    }
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(obj);
                bVar.n();
                this.b = 1;
                Object objD = bVar.d(this);
                return objD == zh3Var ? zh3Var : objD;
            case 3:
                int i5 = this.b;
                if (i5 != 0) {
                    if (i5 == 1) {
                        mwc.g(obj);
                        return obj;
                    }
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mwc.g(obj);
                b bVar2 = w10Var.C;
                this.b = 1;
                Object objJ = bVar2.j(this);
                return objJ == zh3Var ? zh3Var : objJ;
            case 4:
                int i6 = this.b;
                if (i6 == 0) {
                    mwc.g(obj);
                    bh1 bh1Var = w10Var.w;
                    this.b = 1;
                    return bh1Var.a(this) == zh3Var ? zh3Var : iicVar;
                }
                if (i6 == 1) {
                    mwc.g(obj);
                    return iicVar;
                }
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 5:
                int i7 = this.b;
                if (i7 == 0) {
                    mwc.g(obj);
                    l lVar = w10Var.r;
                    this.b = 1;
                    return lVar.a(this) == zh3Var ? zh3Var : iicVar;
                }
                if (i7 == 1) {
                    mwc.g(obj);
                    return iicVar;
                }
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 6:
                int i8 = this.b;
                if (i8 == 0) {
                    mwc.g(obj);
                    bh1 bh1Var2 = w10Var.w;
                    this.b = 1;
                    return bh1Var2.a(this) == zh3Var ? zh3Var : iicVar;
                }
                if (i8 == 1) {
                    mwc.g(obj);
                    return iicVar;
                }
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                int i9 = this.b;
                if (i9 == 0) {
                    mwc.g(obj);
                    bh1 bh1Var3 = w10Var.w;
                    ww8 ww8Var = ww8.f;
                    this.b = 1;
                    obj = bh1Var3.j(ww8Var, this);
                    if (obj == zh3Var) {
                        return zh3Var;
                    }
                } else {
                    if (i9 != 1) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mwc.g(obj);
                }
                return Boolean.valueOf(((ax8) obj).a);
        }
    }
}
