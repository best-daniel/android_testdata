package defpackage;

import androidx.compose.runtime.Composer;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class er0 {
    public static final nf4 a = new nf4(1, new t6(25));
    public static Boolean b;

    public static final void a(su suVar, i6c i6cVar, v55 v55Var, List list, Composer composer) {
        qc5 qc5Var = (qc5) composer;
        Executor executor = (Executor) qc5Var.k(a);
        if (executor == null || !b(suVar.b.length())) {
            qc5Var.e0(-517090505);
            qc5Var.q(false);
        } else {
            qc5Var.e0(-518737659);
            try {
                executor.execute(new cr0(i6cVar, (vv6) qc5Var.k(h63.n), list, suVar, (p24) qc5Var.k(h63.h), v55Var, 0));
            } catch (RejectedExecutionException unused) {
            }
            qc5Var.q(false);
        }
    }

    public static final boolean b(int i) {
        if (i >= 8 && i < 1000) {
            Boolean boolValueOf = b;
            if (boolValueOf == null) {
                boolValueOf = Boolean.valueOf(Runtime.getRuntime().availableProcessors() >= 4);
                b = boolValueOf;
            }
            if (boolValueOf.booleanValue()) {
                return true;
            }
        }
        return false;
    }
}
