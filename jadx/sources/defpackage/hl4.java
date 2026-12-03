package defpackage;

import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hl4 extends tpf {
    public final /* synthetic */ tpf d;
    public final /* synthetic */ ThreadPoolExecutor e;

    public hl4(tpf tpfVar, ThreadPoolExecutor threadPoolExecutor) {
        this.d = tpfVar;
        this.e = threadPoolExecutor;
    }

    @Override // defpackage.tpf
    public final void b(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.e;
        try {
            this.d.b(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // defpackage.tpf
    public final void c(ny7 ny7Var) {
        ThreadPoolExecutor threadPoolExecutor = this.e;
        try {
            this.d.c(ny7Var);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
