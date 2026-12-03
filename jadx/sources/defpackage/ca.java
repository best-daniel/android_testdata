package defpackage;

import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.json.c;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ca extends utb implements Function1 {
    public int a;
    public final /* synthetic */ db5 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ String f;
    public final /* synthetic */ dt0 g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ca(db5 db5Var, String str, String str2, boolean z, String str3, dt0 dt0Var, jf3 jf3Var) {
        super(1, jf3Var);
        this.b = db5Var;
        this.c = str;
        this.d = str2;
        this.e = z;
        this.f = str3;
        this.g = dt0Var;
    }

    @Override // defpackage.rp0
    public final jf3 create(jf3 jf3Var) {
        return new ca(this.b, this.c, this.d, this.e, this.f, this.g, jf3Var);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        return ((ca) create((jf3) obj)).invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        String str;
        int i = this.a;
        if (i == 0) {
            mwc.g(obj);
            Boolean boolValueOf = Boolean.valueOf(this.e);
            this.a = 1;
            obj = this.b.invoke(this.c, this.d, boolValueOf, this);
            zh3 zh3Var = zh3.a;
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
        jc6 jc6Var = (jc6) obj;
        if (jc6Var.a && (str = this.f) != null) {
            Map map = jc6Var.c;
            if (map == null) {
                map = cn4.a;
            }
            this.g.h(str, new c(map), null);
        }
        return jc6Var;
    }
}
