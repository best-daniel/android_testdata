package defpackage;

import com.google.android.gms.common.api.internal.BasePendingResult;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class i7d {
    public static final Set b = Collections.newSetFromMap(new WeakHashMap());
    public final xg5 a;

    public i7d(xg5 xg5Var) {
        this.a = xg5Var;
    }

    public final d9d a(d9d d9dVar) {
        boolean z = true;
        if (!d9dVar.i && !((Boolean) BasePendingResult.j.get()).booleanValue()) {
            z = false;
        }
        d9dVar.i = z;
        xg5 xg5Var = this.a;
        ch5 ch5Var = xg5Var.k;
        ch5Var.getClass();
        p7d p7dVar = new p7d(new v7d(d9dVar), ch5Var.Y.get(), xg5Var);
        q08 q08Var = ch5Var.B1;
        q08Var.sendMessage(q08Var.obtainMessage(4, p7dVar));
        return d9dVar;
    }
}
