package defpackage;

import livekit.org.webrtc.c;
import livekit.org.webrtc.d;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class fa1 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ c b;
    public final /* synthetic */ byte[] c;

    public /* synthetic */ fa1(c cVar, byte[] bArr, int i) {
        this.a = i;
        this.b = cVar;
        this.c = bArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        byte[] bArr = this.c;
        c cVar = this.b;
        switch (i) {
            case 0:
                d dVar = cVar.a;
                if (dVar.j == 1) {
                    dVar.f.addCallbackBuffer(bArr);
                }
                break;
            default:
                cVar.a.a.post(new fa1(cVar, bArr, 0));
                break;
        }
    }
}
