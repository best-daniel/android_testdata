package defpackage;

import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class de5 implements llb {
    public final TaskCompletionSource a;

    public de5(TaskCompletionSource taskCompletionSource) {
        this.a = taskCompletionSource;
    }

    @Override // defpackage.llb
    public final boolean a(Exception exc) {
        return false;
    }

    @Override // defpackage.llb
    public final boolean b(kj0 kj0Var) {
        int i = kj0Var.b;
        if (i != 3 && i != 4 && i != 5) {
            return false;
        }
        this.a.trySetResult(kj0Var.a);
        return true;
    }
}
