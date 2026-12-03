package defpackage;

import livekit.org.webrtc.p;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f58 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ f58(Object obj, int i, int i2, int i3) {
        this.a = i3;
        this.d = obj;
        this.b = i;
        this.c = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        int i = this.a;
        int i2 = this.c;
        int i3 = this.b;
        Object obj = this.d;
        switch (i) {
            case 0:
                ((i58) ((o26) obj).b).d.b(i3, i2);
                break;
            case 1:
                ((g7b) ((zq) obj).c).d.b(i3, i2);
                break;
            case 2:
                xsb xsbVar = (xsb) obj;
                boolean z2 = true;
                if (xsbVar.i != i3) {
                    xsbVar.i = i3;
                    z = true;
                } else {
                    z = false;
                }
                if (xsbVar.h != i2) {
                    xsbVar.h = i2;
                } else {
                    z2 = z;
                }
                if (z2) {
                    xsbVar.e();
                }
                break;
            case 3:
                p pVar = (p) obj;
                pVar.l = i3;
                pVar.m = i2;
                pVar.f();
                break;
            default:
                s6c s6cVar = (s6c) obj;
                s6cVar.d = i3;
                s6cVar.e = i2;
                s6cVar.b();
                s6cVar.requestLayout();
                break;
        }
    }
}
