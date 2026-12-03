package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class a18 implements Executor {
    public final /* synthetic */ int a;
    public Object b;
    public final Object c;

    public a18(lde ldeVar) {
        this.a = 3;
        crf.l(ldeVar, "executorPool");
        this.c = ldeVar;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        Executor executor;
        switch (this.a) {
            case 0:
                try {
                    ((Executor) this.b).execute(runnable);
                    return;
                } catch (RejectedExecutionException e) {
                    ((m4) this.c).n(e);
                    return;
                }
            case 1:
                ((Executor) this.b).execute(runnable);
                return;
            case 2:
                ((cva) this.c).execute(new ub5(20, (iqd) this.b, runnable));
                return;
            default:
                synchronized (this) {
                    try {
                        executor = (Executor) this.b;
                        if (executor == null) {
                            executor = (Executor) ((lde) this.c).zza();
                            Executor executor2 = (Executor) this.b;
                            if (executor == null) {
                                throw new NullPointerException(l5f.c("%s.getObject()", executor2));
                            }
                            this.b = executor;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                executor.execute(runnable);
                return;
        }
    }

    public /* synthetic */ a18(int i, Object obj, Object obj2) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }
}
