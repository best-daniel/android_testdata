package defpackage;

import io.livekit.android.room.a;
import io.livekit.android.room.d;
import java.io.Serializable;
import java.util.LinkedHashMap;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.json.b;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class aa extends utb implements Function1 {
    public final /* synthetic */ Object X;
    public final /* synthetic */ int a = 0;
    public int b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Serializable f;
    public final /* synthetic */ Object g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aa(db5 db5Var, String str, LinkedHashMap linkedHashMap, lh9 lh9Var, dt0 dt0Var, String str2, jf3 jf3Var) {
        super(1, jf3Var);
        this.e = db5Var;
        this.c = str;
        this.f = linkedHashMap;
        this.g = lh9Var;
        this.X = dt0Var;
        this.d = str2;
    }

    @Override // defpackage.rp0
    public final jf3 create(jf3 jf3Var) {
        int i = this.a;
        Object obj = this.X;
        Object obj2 = this.g;
        Serializable serializable = this.f;
        Object obj3 = this.e;
        switch (i) {
            case 0:
                String str = this.d;
                return new aa((db5) obj3, this.c, (LinkedHashMap) serializable, (lh9) obj2, (dt0) obj, str, jf3Var);
            default:
                return new aa((a) obj3, this.c, this.d, (ma7) serializable, (String) obj2, (ua7) obj, jf3Var);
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
        }
        return ((aa) create(jf3Var)).invokeSuspend(iicVar);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        ag4 ag4Var;
        switch (this.a) {
            case 0:
                zh3 zh3Var = zh3.a;
                int i = this.b;
                if (i == 0) {
                    mwc.g(obj);
                    i13 i13VarB = zif.b();
                    if (!((Boolean) ((db5) this.e).invoke(this.c, (LinkedHashMap) this.f, (lh9) this.g, new s9(0, i13VarB))).booleanValue()) {
                        i13VarB.S(null);
                    }
                    this.b = 1;
                    obj = i13VarB.w(this);
                    if (obj == zh3Var) {
                        return zh3Var;
                    }
                } else {
                    if (i != 1) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mwc.g(obj);
                }
                b bVar = (b) obj;
                if (bVar == null) {
                    gj4 gj4Var = jc6.d;
                    return gj4.j("");
                }
                ((dt0) this.X).h(this.d, bVar, null);
                return jc6.e;
            default:
                zh3 zh3Var2 = zh3.a;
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
                a aVar = (a) this.e;
                String str = this.c;
                String str2 = this.d;
                ma7 ma7Var = (ma7) this.f;
                String str3 = (String) this.g;
                ua7 ua7Var = (ua7) this.X;
                this.b = 1;
                ji1 ji1Var = new ji1(1, kxe.j(this));
                ji1Var.u();
                synchronized (aVar.k) {
                    aVar.k.put(str, ji1Var);
                }
                ji1Var.w(new gr(9, aVar, str, ji1Var));
                d dVar = aVar.a;
                dVar.getClass();
                str.getClass();
                str2.getClass();
                ua7Var.getClass();
                yy9 yy9Var = dVar.m;
                j97 j97Var = (yy9Var == null || (ag4Var = yy9Var.c) == null) ? j97.NONE : ag4Var.b;
                ua7Var.g();
                ((va7) ua7Var.b).x(str);
                ua7Var.g();
                ((va7) ua7Var.b).D(str2);
                ua7Var.g();
                ((va7) ua7Var.b).H(ma7Var);
                if (str3 != null) {
                    ua7Var.g();
                    ((va7) ua7Var.b).G(str3);
                } else {
                    ua7Var.g();
                    ((va7) ua7Var.b).u();
                }
                ua7Var.g();
                ((va7) ua7Var.b).A(j97Var);
                dc7 dc7VarS = fc7.s();
                dc7VarS.g();
                ((fc7) dc7VarS.b).t((va7) ua7Var.d());
                dVar.q((fc7) dc7VarS.d());
                Object objS = ji1Var.s();
                return objS == zh3Var2 ? zh3Var2 : objS;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aa(a aVar, String str, String str2, ma7 ma7Var, String str3, ua7 ua7Var, jf3 jf3Var) {
        super(1, jf3Var);
        this.e = aVar;
        this.c = str;
        this.d = str2;
        this.f = ma7Var;
        this.g = str3;
        this.X = ua7Var;
    }
}
