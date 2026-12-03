package defpackage;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class a8d extends l7d {
    public final TaskCompletionSource b;
    public final /* synthetic */ int c;
    public final Object d;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a8d(p67 p67Var, TaskCompletionSource taskCompletionSource) {
        this(4, taskCompletionSource);
        this.c = 1;
        this.d = p67Var;
    }

    @Override // defpackage.e8d
    public final void a(Status status) {
        this.b.trySetException(new ApiException(status));
    }

    @Override // defpackage.e8d
    public final void b(Exception exc) {
        this.b.trySetException(exc);
    }

    @Override // defpackage.e8d
    public final /* bridge */ /* synthetic */ void c(u5c u5cVar, boolean z) {
        int i = this.c;
    }

    @Override // defpackage.e8d
    public final void d(g7d g7dVar) throws DeadObjectException {
        try {
            k(g7dVar);
        } catch (DeadObjectException e) {
            a(e8d.e(e));
            throw e;
        } catch (RemoteException e2) {
            a(e8d.e(e2));
        } catch (RuntimeException e3) {
            this.b.trySetException(e3);
        }
    }

    @Override // defpackage.l7d
    public final Feature[] f(g7d g7dVar) {
        switch (this.c) {
            default:
            case 0:
                return null;
        }
    }

    @Override // defpackage.l7d
    public final boolean g(g7d g7dVar) {
        int i = this.c;
        Object obj = this.d;
        switch (i) {
            case 0:
                return ((q7d) obj).a.c;
            default:
                q7d q7dVar = (q7d) g7dVar.f.get((p67) obj);
                return q7dVar != null && q7dVar.a.c;
        }
    }

    @Override // defpackage.l7d
    public final int h(g7d g7dVar) {
        int i = this.c;
        Object obj = this.d;
        switch (i) {
            case 0:
                return ((q7d) obj).a.b;
            default:
                q7d q7dVar = (q7d) g7dVar.f.get((p67) obj);
                if (q7dVar != null) {
                    return q7dVar.a.b;
                }
                return -1;
        }
    }

    public final void k(g7d g7dVar) {
        switch (this.c) {
            case 0:
                q7d q7dVar = (q7d) this.d;
                j jVar = q7dVar.a;
                ((u5c) ((yd8) jVar.e).c).accept(g7dVar.b, this.b);
                p67 p67Var = (p67) ((dp4) jVar.d).a;
                if (p67Var != null) {
                    g7dVar.f.put(p67Var, q7dVar);
                }
                break;
            default:
                q7d q7dVar2 = (q7d) g7dVar.f.remove((p67) this.d);
                if (q7dVar2 == null) {
                    this.b.trySetResult(Boolean.FALSE);
                } else {
                    ((s7b) ((yd8) q7dVar2.b.b).d).accept(g7dVar.b, this.b);
                    ((dp4) q7dVar2.a.d).a = null;
                }
                break;
        }
    }

    public a8d(int i, TaskCompletionSource taskCompletionSource) {
        super(i);
        this.b = taskCompletionSource;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a8d(q7d q7dVar, TaskCompletionSource taskCompletionSource) {
        this(3, taskCompletionSource);
        this.c = 0;
        this.d = q7dVar;
    }

    private final /* bridge */ /* synthetic */ void i(u5c u5cVar, boolean z) {
    }

    private final /* bridge */ /* synthetic */ void j(u5c u5cVar, boolean z) {
    }
}
