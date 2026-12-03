package defpackage;

import android.content.Context;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class bl6 {
    public static final /* synthetic */ fq6[] d = {new od9(k91.NO_RECEIVER, bl6.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0)};
    public final String a;
    public final ThreadLocal b;
    public final op3 c;

    public bl6(Context context, String str) {
        nn6 nn6Var;
        context.getClass();
        this.a = str;
        this.b = new ThreadLocal();
        int i = 0;
        r26 r26Var = new r26(new al6(this, i), 19);
        al6 al6Var = new al6(this, 1);
        fv3 fv3Var = q84.a;
        ut3 ut3Var = ut3.c;
        xrb xrbVarB = f6f.b();
        ut3Var.getClass();
        cf3 cf3VarA = qkf.a(jkf.u(ut3Var, xrbVarB));
        s07 s07Var = new s07(str, r26Var, al6Var, cf3VarA);
        d[0].getClass();
        nn6 nn6Var2 = (nn6) s07Var.b;
        if (nn6Var2 == null) {
            synchronized (s07Var.a) {
                try {
                    if (((nn6) s07Var.b) == null) {
                        Context applicationContext = context.getApplicationContext();
                        applicationContext.getClass();
                        List list = (List) al6Var.invoke(applicationContext);
                        ge6 ge6Var = new ge6(27, applicationContext, s07Var);
                        list.getClass();
                        s07Var.b = new nn6(new nn6(new gq3(new dz4(new t69(i, ge6Var)), kv2.m(new v83(list, (jf3) null, 11)), r26Var, cf3VarA)));
                    }
                    nn6Var = (nn6) s07Var.b;
                    nn6Var.getClass();
                } catch (Throwable th) {
                    throw th;
                }
            }
            nn6Var2 = nn6Var;
        }
        this.c = nn6Var2;
    }

    public final void a(Function1 function1) {
    }

    public final Object b(u69 u69Var, Long l) {
        u69Var.getClass();
        return xye.g(ym4.a, new ib3(this, u69Var, l, (jf3) null));
    }
}
