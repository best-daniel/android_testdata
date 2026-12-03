package defpackage;

import android.content.Context;
import com.google.mlkit.common.internal.MlKitComponentDiscoveryService;
import java.util.ArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gz7 {
    public static final Object b = new Object();
    public static gz7 c;
    public x23 a;

    public static gz7 c() {
        gz7 gz7Var;
        synchronized (b) {
            brf.j("MlKitContext has not been initialized", c != null);
            gz7Var = c;
            brf.h(gz7Var);
        }
        return gz7Var;
    }

    public static gz7 d(Context context, Executor executor) {
        gz7 gz7Var;
        synchronized (b) {
            brf.j("MlKitContext is already initialized", c == null);
            gz7 gz7Var2 = new gz7();
            c = gz7Var2;
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            ArrayList arrayListC = new pz0(16, context, new vz9(MlKitComponentDiscoveryService.class, 14)).c();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            x21 x21Var = r23.q;
            arrayList.addAll(arrayListC);
            arrayList2.add(t13.c(context, Context.class, new Class[0]));
            arrayList2.add(t13.c(gz7Var2, gz7.class, new Class[0]));
            x23 x23Var = new x23(executor, arrayList, arrayList2, x21Var);
            gz7Var2.a = x23Var;
            x23Var.v(true);
            gz7Var = c;
        }
        return gz7Var;
    }

    public final Object a(Class cls) {
        brf.j("MlKitContext has been deleted", c == this);
        brf.h(this.a);
        return this.a.a(cls);
    }

    public final Context b() {
        return (Context) a(Context.class);
    }
}
