package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import androidx.media3.common.VideoFrameProcessingException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class hc1 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ hc1(Object obj, Object obj2, long j, int i) {
        this.a = i;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        long j = this.b;
        Object obj = this.d;
        Object obj2 = this.c;
        switch (i) {
            case 0:
                ((rh1) obj2).a.onCaptureSequenceCompleted((CameraCaptureSession) obj, -1, j);
                break;
            case 1:
                ((ss9) obj2).i((mt9) obj, j);
                break;
            case 2:
                ((pq3) obj2).g.a(VideoFrameProcessingException.a(j, (Exception) obj));
                break;
            case 3:
                ((a05) obj2).j.a(VideoFrameProcessingException.a(j, (Exception) obj));
                break;
            default:
                yt4 yt4Var = ((ze0) obj2).b;
                String str = mmc.a;
                cu4 cu4Var = yt4Var.a;
                ur3 ur3Var = cu4Var.G1;
                mi miVarM = ur3Var.M();
                ur3Var.N(miVarM, 26, new r13(miVarM, obj, j));
                if (cu4Var.g2 == obj) {
                    cu4Var.A1.h(26, new ms4(5));
                }
                break;
        }
    }
}
