package defpackage;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class cl9 {
    public static final ExecutorService a;
    public static final ks4 b;

    static {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new de1(4));
        a = executorServiceNewSingleThreadExecutor;
        executorServiceNewSingleThreadExecutor.getClass();
        b = new ks4(executorServiceNewSingleThreadExecutor);
    }

    public static final void a(al9 al9Var, ma5 ma5Var) {
        al9Var.getClass();
        if (al9Var.a()) {
            return;
        }
        String name = Thread.currentThread().getName();
        name.getClass();
        if (zob.t(name, "LK_RTC_THREAD", false)) {
            ma5Var.invoke();
        } else {
            a.submit(new dn7(20, al9Var, ma5Var));
        }
    }

    public static final Object b(al9 al9Var, bb5 bb5Var, kf3 kf3Var) {
        return qkf.d(new bl9(al9Var, bb5Var, null, 1), kf3Var);
    }
}
