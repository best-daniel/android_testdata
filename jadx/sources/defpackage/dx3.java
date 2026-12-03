package defpackage;

import androidx.media3.common.VideoFrameProcessingException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class dx3 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ ix3 b;
    public final /* synthetic */ InterruptedException c;

    public /* synthetic */ dx3(ix3 ix3Var, InterruptedException interruptedException, int i) {
        this.a = i;
        this.b = ix3Var;
        this.c = interruptedException;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        InterruptedException interruptedException = this.c;
        ix3 ix3Var = this.b;
        switch (i) {
            case 0:
                ix3Var.h.a(VideoFrameProcessingException.a(-9223372036854775807L, interruptedException));
                break;
            default:
                ix3Var.h.a(new VideoFrameProcessingException(interruptedException));
                break;
        }
    }
}
