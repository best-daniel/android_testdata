package defpackage;

import com.pickle.client.protocol.account.AccountApiRequestError;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class i10 extends utb implements db5 {
    public final /* synthetic */ int a;
    public int b;
    public /* synthetic */ String c;
    public /* synthetic */ int d;
    public /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i10(Object obj, jf3 jf3Var, int i) {
        super(4, jf3Var);
        this.a = i;
        this.f = obj;
    }

    @Override // defpackage.db5
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i = this.a;
        iic iicVar = iic.a;
        Object obj5 = this.f;
        String str = (String) obj;
        switch (i) {
            case 0:
                int iIntValue = ((Number) obj3).intValue();
                i10 i10Var = new i10((w10) obj5, (jf3) obj4, 0);
                i10Var.c = str;
                i10Var.e = (String) obj2;
                i10Var.d = iIntValue;
                return i10Var.invokeSuspend(iicVar);
            default:
                int iIntValue2 = ((Number) obj2).intValue();
                i10 i10Var2 = new i10((yaa) obj5, (jf3) obj4, 1);
                i10Var2.c = str;
                i10Var2.d = iIntValue2;
                i10Var2.e = (Map) obj3;
                return i10Var2.invokeSuspend(iicVar);
        }
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) throws AccountApiRequestError {
        int i = this.a;
        Object obj2 = this.f;
        zh3 zh3Var = zh3.a;
        switch (i) {
            case 0:
                String str = this.c;
                String str2 = (String) this.e;
                int i2 = this.d;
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
                this.e = null;
                this.d = i2;
                this.b = 1;
                LinkedHashMap linkedHashMap = w10.g2;
                Object objF = ((w10) obj2).f(str, str2, i2, this);
                return objF == zh3Var ? zh3Var : objF;
            default:
                String str3 = this.c;
                int i4 = this.d;
                Map map = (Map) this.e;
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
                this.c = null;
                this.e = null;
                this.d = i4;
                this.b = 1;
                Object objD = ((yaa) obj2).D(str3, i4, map, this);
                return objD == zh3Var ? zh3Var : objD;
        }
    }
}
