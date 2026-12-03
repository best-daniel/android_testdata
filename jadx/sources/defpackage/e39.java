package defpackage;

import androidx.media3.common.VideoFrameProcessingException;
import androidx.media3.exoplayer.video.VideoSink$VideoSinkException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class e39 implements grc {
    public final /* synthetic */ j39 b;

    public e39(j39 j39Var) {
        this.b = j39Var;
    }

    @Override // defpackage.grc
    public final void a(jrc jrcVar) {
        for (g39 g39Var : this.b.h) {
            g39Var.i.execute(new dn7(12, g39Var.h, jrcVar));
        }
    }

    @Override // defpackage.grc
    public final void b() {
        for (g39 g39Var : this.b.h) {
            g39Var.i.execute(new f39(g39Var.h, 2));
        }
    }

    @Override // defpackage.grc
    public final void c(VideoSink$VideoSinkException videoSink$VideoSinkException) {
        for (g39 g39Var : this.b.h) {
            VideoFrameProcessingException videoFrameProcessingExceptionA = VideoFrameProcessingException.a(-9223372036854775807L, videoSink$VideoSinkException);
            g39Var.i.execute(new l1(21, g39Var, g39Var.h, videoFrameProcessingExceptionA));
        }
    }

    @Override // defpackage.grc
    public final void d() {
        for (g39 g39Var : this.b.h) {
            g39Var.i.execute(new f39(g39Var.h, 1));
        }
    }
}
