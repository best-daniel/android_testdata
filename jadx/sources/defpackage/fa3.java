package defpackage;

import java.util.Collections;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.json.b;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class fa3 extends utb implements Function1 {
    public final /* synthetic */ int a;
    public int b;
    public final /* synthetic */ p73 c;
    public final /* synthetic */ String d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fa3(p73 p73Var, String str, jf3 jf3Var, int i) {
        super(1, jf3Var);
        this.a = i;
        this.c = p73Var;
        this.d = str;
    }

    @Override // defpackage.rp0
    public final jf3 create(jf3 jf3Var) {
        int i = this.a;
        String str = this.d;
        p73 p73Var = this.c;
        switch (i) {
            case 0:
                return new fa3(p73Var, str, jf3Var, 0);
            case 1:
                return new fa3(p73Var, str, jf3Var, 1);
            case 2:
                return new fa3(p73Var, str, jf3Var, 2);
            case 3:
                return new fa3(p73Var, str, jf3Var, 3);
            case 4:
                return new fa3(p73Var, str, jf3Var, 4);
            default:
                return new fa3(p73Var, str, jf3Var, 5);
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
        }
        return ((fa3) create(jf3Var)).invokeSuspend(iicVar);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        int i = this.a;
        iic iicVar = iic.a;
        String str = this.d;
        p73 p73Var = this.c;
        zh3 zh3Var = zh3.a;
        switch (i) {
            case 0:
                int i2 = this.b;
                if (i2 == 0) {
                    mwc.g(obj);
                    this.b = 1;
                    obj = eb3.m(p73Var, str, this);
                    if (obj == zh3Var) {
                        return zh3Var;
                    }
                } else {
                    if (i2 != 1) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mwc.g(obj);
                }
                return eb3.n((b) obj);
            case 1:
                int i3 = this.b;
                if (i3 == 0) {
                    mwc.g(obj);
                    this.b = 1;
                    obj = eb3.m(p73Var, str, this);
                    if (obj == zh3Var) {
                        return zh3Var;
                    }
                } else {
                    if (i3 != 1) {
                        oq3.j("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    mwc.g(obj);
                }
                return eb3.n((b) obj);
            case 2:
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
                Map mapSingletonMap = Collections.singletonMap("name", tn6.c(str));
                mapSingletonMap.getClass();
                this.b = 1;
                Object objH = eb3.H(p73Var, "scheduled-action", mapSingletonMap, this);
                return objH == zh3Var ? zh3Var : objH;
            case 3:
                int i5 = this.b;
                if (i5 == 0) {
                    mwc.g(obj);
                    this.b = 1;
                    Object objH2 = eb3.H(p73Var, str, cn4.a, this);
                    return objH2 == zh3Var ? zh3Var : objH2;
                }
                if (i5 == 1) {
                    mwc.g(obj);
                    return obj;
                }
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            case 4:
                int i6 = this.b;
                if (i6 == 0) {
                    mwc.g(obj);
                    peb pebVar = p73Var.a.V;
                    this.b = 1;
                    return pebVar.r(str, this) == zh3Var ? zh3Var : iicVar;
                }
                if (i6 == 1) {
                    mwc.g(obj);
                    return iicVar;
                }
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            default:
                int i7 = this.b;
                if (i7 == 0) {
                    mwc.g(obj);
                    peb pebVar2 = p73Var.a.V;
                    this.b = 1;
                    return pebVar2.F(str, this) == zh3Var ? zh3Var : iicVar;
                }
                if (i7 == 1) {
                    mwc.g(obj);
                    return iicVar;
                }
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
