package defpackage;

import java.util.concurrent.CountDownLatch;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ex3 implements cqc {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ex3(Object obj, int i) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.cqc
    public final void run() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                ((CountDownLatch) obj).countDown();
                break;
            case 1:
                ((rbc) obj).k();
                break;
            case 2:
                rbc rbcVar = ((b1c) obj).d;
                rbcVar.getClass();
                rbcVar.T();
                mq3.a();
                break;
            default:
                ((g1) obj).i();
                break;
        }
    }
}
