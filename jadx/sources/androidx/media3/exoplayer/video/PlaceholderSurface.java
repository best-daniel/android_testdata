package androidx.media3.exoplayer.video;

import android.graphics.SurfaceTexture;
import android.view.Surface;
import androidx.media3.common.util.GlUtil$GlException;
import defpackage.q8f;
import defpackage.u2f;
import defpackage.v09;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class PlaceholderSurface extends Surface {
    public static int d;
    public static boolean e;
    public final boolean a;
    public final v09 b;
    public boolean c;

    public PlaceholderSurface(v09 v09Var, SurfaceTexture surfaceTexture, boolean z) {
        super(surfaceTexture);
        this.b = v09Var;
        this.a = z;
    }

    public static synchronized boolean a() {
        int i;
        try {
            if (!e) {
                try {
                    if (u2f.w("EGL_EXT_protected_content")) {
                        i = u2f.w("EGL_KHR_surfaceless_context") ? 1 : 2;
                    } else {
                        i = 0;
                    }
                } catch (GlUtil$GlException e2) {
                    q8f.p("PlaceholderSurface", "Failed to determine secure mode due to GL error: " + e2.getMessage());
                }
                d = i;
                e = true;
            }
        } catch (Throwable th) {
            throw th;
        }
        return d != 0;
    }

    @Override // android.view.Surface
    public final void release() {
        super.release();
        synchronized (this.b) {
            try {
                if (!this.c) {
                    v09 v09Var = this.b;
                    v09Var.b.getClass();
                    v09Var.b.sendEmptyMessage(2);
                    this.c = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
