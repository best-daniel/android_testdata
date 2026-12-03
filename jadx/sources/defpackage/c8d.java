package defpackage;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class c8d extends l7d {
    public final j b;
    public final TaskCompletionSource c;
    public final j48 d;

    public c8d(int i, j jVar, TaskCompletionSource taskCompletionSource, j48 j48Var) {
        super(i);
        this.c = taskCompletionSource;
        this.b = jVar;
        this.d = j48Var;
        if (i == 2 && jVar.c) {
            oq3.n("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
            throw null;
        }
    }

    @Override // defpackage.e8d
    public final void a(Status status) {
        this.d.getClass();
        this.c.trySetException(qkd.a(status));
    }

    @Override // defpackage.e8d
    public final void b(Exception exc) {
        this.c.trySetException(exc);
    }

    @Override // defpackage.e8d
    public final void c(u5c u5cVar, boolean z) {
        Boolean boolValueOf = Boolean.valueOf(z);
        Map map = (Map) u5cVar.c;
        TaskCompletionSource taskCompletionSource = this.c;
        map.put(taskCompletionSource, boolValueOf);
        taskCompletionSource.getTask().addOnCompleteListener(new u5c(u5cVar, taskCompletionSource));
    }

    @Override // defpackage.e8d
    public final void d(g7d g7dVar) throws DeadObjectException {
        TaskCompletionSource taskCompletionSource = this.c;
        try {
            j jVar = this.b;
            ((oq9) ((j) jVar.e).d).accept(g7dVar.b, taskCompletionSource);
        } catch (DeadObjectException e) {
            throw e;
        } catch (RemoteException e2) {
            a(e8d.e(e2));
        } catch (RuntimeException e3) {
            taskCompletionSource.trySetException(e3);
        }
    }

    @Override // defpackage.l7d
    public final Feature[] f(g7d g7dVar) {
        return (Feature[]) this.b.d;
    }

    @Override // defpackage.l7d
    public final boolean g(g7d g7dVar) {
        return this.b.c;
    }

    @Override // defpackage.l7d
    public final int h(g7d g7dVar) {
        return this.b.b;
    }
}
