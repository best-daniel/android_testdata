package defpackage;

import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class gb3 extends utb implements Function1 {
    public int a;
    public final /* synthetic */ bca b;
    public final /* synthetic */ p73 c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;
    public final /* synthetic */ String f;
    public final /* synthetic */ int g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gb3(bca bcaVar, p73 p73Var, String str, String str2, String str3, int i, jf3 jf3Var) {
        super(1, jf3Var);
        this.b = bcaVar;
        this.c = p73Var;
        this.d = str;
        this.e = str2;
        this.f = str3;
        this.g = i;
    }

    @Override // defpackage.rp0
    public final jf3 create(jf3 jf3Var) {
        return new gb3(this.b, this.c, this.d, this.e, this.f, this.g, jf3Var);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((gb3) create((jf3) obj)).invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) throws Throwable {
        int i = this.a;
        bca bcaVar = this.b;
        if (i == 0) {
            mwc.g(obj);
            vwa vwaVar = bcaVar.b;
            this.a = 1;
            Object objK = vwaVar.k(this);
            zh3 zh3Var = zh3.a;
            if (objK == zh3Var) {
                return zh3Var;
            }
        } else {
            if (i != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(obj);
        }
        String str = this.f;
        xx3 xx3VarK = r93.K(this.c, this.d, null, no2.a, new zn2("offer", this.e, (String) null, (Integer) null, (Integer) null, (List) null, (String) null, (String) null, str.length() == 0 ? null : str, 252), false, 2);
        if (xx3VarK != null) {
            bcaVar.b(this.g, new ad2(this.e, 19));
        }
        return xx3VarK;
    }
}
