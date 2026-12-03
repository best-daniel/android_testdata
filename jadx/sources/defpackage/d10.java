package defpackage;

import com.pickle.client.protocol.account.AccountApiRequestError;
import java.util.Map;
import kotlin.jvm.functions.Function3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class d10 extends utb implements Function3 {
    public final /* synthetic */ int a;
    public int b;
    public /* synthetic */ String c;
    public /* synthetic */ Map d;
    public final /* synthetic */ w10 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d10(w10 w10Var, jf3 jf3Var, int i) {
        super(3, jf3Var);
        this.a = i;
        this.e = w10Var;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i = this.a;
        iic iicVar = iic.a;
        w10 w10Var = this.e;
        String str = (String) obj;
        Map map = (Map) obj2;
        jf3 jf3Var = (jf3) obj3;
        switch (i) {
            case 0:
                d10 d10Var = new d10(w10Var, jf3Var, 0);
                d10Var.c = str;
                d10Var.d = map;
                return d10Var.invokeSuspend(iicVar);
            default:
                d10 d10Var2 = new d10(w10Var, jf3Var, 1);
                d10Var2.c = str;
                d10Var2.d = map;
                return d10Var2.invokeSuspend(iicVar);
        }
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) throws AccountApiRequestError {
        int i = this.a;
        w10 w10Var = this.e;
        zh3 zh3Var = zh3.a;
        switch (i) {
            case 0:
                String str = this.c;
                Map map = this.d;
                int i2 = this.b;
                if (i2 == 0) {
                    mwc.g(obj);
                    lr8 lr8VarO = eb3.o(str, map);
                    String str2 = (String) lr8VarO.a;
                    Map map2 = (Map) lr8VarO.b;
                    q7 q7Var = w10Var.Q;
                    this.c = null;
                    this.d = null;
                    this.b = 1;
                    obj = q7Var.s(str2, map2, this);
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
                return ((jp6) obj).g();
            default:
                String str3 = this.c;
                Map map3 = this.d;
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
                this.c = null;
                this.d = null;
                this.b = 1;
                Object objC = w10Var.C(str3, map3, this);
                return objC == zh3Var ? zh3Var : objC;
        }
    }
}
