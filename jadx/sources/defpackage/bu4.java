package defpackage;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bu4 implements Executor {
    public final /* synthetic */ int a;
    public final /* synthetic */ hxb b;

    public /* synthetic */ bu4(hxb hxbVar, int i) {
        this.a = i;
        this.b = hxbVar;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        int i = this.a;
        this.b.f(runnable);
    }
}
