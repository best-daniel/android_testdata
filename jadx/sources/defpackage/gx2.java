package defpackage;

import android.os.Handler;
import android.view.Choreographer;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class gx2 implements Executor {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ gx2(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        int i = this.a;
        int i2 = 3;
        Object obj = this.b;
        switch (i) {
            case 0:
                ((ix2) obj).b.post(runnable);
                break;
            case 1:
                wye.e(((q77) obj).c, null, null, new n77(runnable, null, 0), 3);
                break;
            case 2:
                ((Choreographer) obj).postFrameCallback(new zk5(runnable, i2));
                break;
            case 3:
                ((Handler) ((u5c) obj).b).post(runnable);
                break;
            default:
                plc plcVar = (plc) obj;
                plcVar.b.execute(new p6c(4, plcVar, runnable));
                break;
        }
    }
}
