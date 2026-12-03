package defpackage;

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.view.Surface;
import livekit.org.webrtc.h;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ak4 implements Runnable {
    public Object a;
    public final /* synthetic */ bk4 b;

    public ak4(bk4 bk4Var) {
        this.b = bk4Var;
    }

    @Override // java.lang.Runnable
    public final synchronized void run() {
        h hVar;
        try {
            if (this.a != null && (hVar = this.b.y1) != null && !hVar.k()) {
                Object obj = this.a;
                if (obj instanceof Surface) {
                    this.b.y1.c((Surface) obj);
                } else {
                    if (!(obj instanceof SurfaceTexture)) {
                        throw new IllegalStateException("Invalid surface: ".concat(String.valueOf(obj)));
                    }
                    this.b.y1.f((SurfaceTexture) obj);
                }
                this.b.y1.g();
                GLES20.glPixelStorei(3317, 1);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
