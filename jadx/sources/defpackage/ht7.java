package defpackage;

import android.os.Handler;
import android.os.SystemClock;
import android.view.Surface;
import androidx.media3.common.b;
import androidx.media3.exoplayer.video.VideoSink$VideoSinkException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ht7 implements grc {
    public final /* synthetic */ lt7 b;

    public ht7(lt7 lt7Var) {
        this.b = lt7Var;
    }

    @Override // defpackage.grc
    public final void b() {
        lt7 lt7Var = this.b;
        Surface surface = lt7Var.q3;
        if (surface != null) {
            ze0 ze0Var = lt7Var.X2;
            Handler handler = ze0Var.a;
            if (handler != null) {
                handler.post(new hc1(ze0Var, surface, SystemClock.elapsedRealtime(), 4));
            }
            lt7Var.t3 = true;
        }
    }

    @Override // defpackage.grc
    public final void c(VideoSink$VideoSinkException videoSink$VideoSinkException) {
        b bVar = videoSink$VideoSinkException.a;
        lt7 lt7Var = this.b;
        lt7Var.I2 = lt7Var.b(videoSink$VideoSinkException, bVar, false, 7001);
    }

    @Override // defpackage.grc
    public final void d() {
        lt7 lt7Var = this.b;
        if (lt7Var.q3 != null) {
            lt7Var.U0(0, 1);
        }
    }

    @Override // defpackage.grc
    public final void e() {
        fu4 fu4Var = this.b.V1;
        if (fu4Var != null) {
            fu4Var.a();
        }
    }

    @Override // defpackage.grc
    public final void a(jrc jrcVar) {
    }
}
