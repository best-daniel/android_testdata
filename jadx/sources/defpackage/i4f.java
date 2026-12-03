package defpackage;

import android.os.SystemClock;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class i4f implements Continuation {
    public final /* synthetic */ int a;
    public final /* synthetic */ b8f b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;
    public final /* synthetic */ p56 e;

    public /* synthetic */ i4f(b8f b8fVar, long j, int i, p56 p56Var, int i2) {
        this.a = i2;
        this.b = b8fVar;
        this.c = j;
        this.d = i;
        this.e = p56Var;
    }

    @Override // com.google.android.gms.tasks.Continuation
    public final Object then(Task task) {
        int i = this.a;
        p56 p56Var = this.e;
        int i2 = this.d;
        long j = this.c;
        b8f b8fVar = this.b;
        b8fVar.getClass();
        switch (i) {
            case 0:
                if (!task.isCanceled()) {
                    kff kffVar = b8fVar.d;
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    dle dleVar = (dle) p56Var.a;
                    exe exeVar = (exe) kffVar;
                    exeVar.getClass();
                    boolean zIsSuccessful = task.isSuccessful();
                    okd okdVarP = pkd.p();
                    okdVarP.i();
                    ((pkd) okdVarP.b).q(1);
                    okdVarP.i();
                    ((pkd) okdVarP.b).r(zIsSuccessful ? 1 : 0);
                    pkd pkdVar = (pkd) okdVarP.d();
                    vkd vkdVarP = wkd.p();
                    vkdVarP.m(8);
                    vkdVarP.i();
                    ((wkd) vkdVarP.b).r(pkdVar);
                    vkdVarP.n(exe.a(task));
                    vkdVarP.k((int) (jElapsedRealtime - j));
                    exeVar.c((wkd) vkdVarP.d(), i2, dleVar);
                }
                break;
            case 1:
                if (!task.isCanceled()) {
                    kff kffVar2 = b8fVar.d;
                    long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                    dle dleVar2 = (dle) p56Var.a;
                    exe exeVar2 = (exe) kffVar2;
                    exeVar2.getClass();
                    vkd vkdVarP2 = wkd.p();
                    vkdVarP2.m(15);
                    vkdVarP2.n(exe.a(task));
                    vkdVarP2.k((int) (jElapsedRealtime2 - j));
                    exeVar2.c((wkd) vkdVarP2.d(), i2, dleVar2);
                }
                break;
            default:
                if (!task.isCanceled()) {
                    kff kffVar3 = b8fVar.d;
                    long jElapsedRealtime3 = SystemClock.elapsedRealtime();
                    dle dleVar3 = (dle) p56Var.a;
                    exe exeVar3 = (exe) kffVar3;
                    exeVar3.getClass();
                    int size = task.isSuccessful() ? ((gye) task.getResult()).a.size() : 0;
                    lkd lkdVarP = mkd.p();
                    lkdVarP.i();
                    ((mkd) lkdVarP.b).q(size);
                    mkd mkdVar = (mkd) lkdVarP.d();
                    vkd vkdVarP3 = wkd.p();
                    vkdVarP3.m(6);
                    vkdVarP3.i();
                    ((wkd) vkdVarP3.b).s(mkdVar);
                    vkdVarP3.n(exe.a(task));
                    vkdVarP3.k((int) (jElapsedRealtime3 - j));
                    exeVar3.c((wkd) vkdVarP3.d(), i2, dleVar3);
                }
                break;
        }
        return task;
    }
}
