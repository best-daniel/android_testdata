package defpackage;

import android.graphics.RectF;
import android.opengl.Matrix;
import android.util.Log;
import android.util.Size;
import android.view.Surface;
import androidx.concurrent.futures.b;
import java.io.Closeable;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ftb implements Closeable {
    public Executor X;
    public final Surface b;
    public final int c;
    public final Size d;
    public final float[] e;
    public final float[] f;
    public nd3 g;
    public final q91 y1;
    public final b z1;
    public final Object a = new Object();
    public boolean Y = false;
    public boolean Z = false;

    public ftb(Surface surface, int i, Size size, xj0 xj0Var, xj0 xj0Var2) {
        float[] fArr = new float[16];
        this.e = fArr;
        float[] fArr2 = new float[16];
        this.f = fArr2;
        this.b = surface;
        this.c = i;
        this.d = size;
        a(fArr, new float[16], xj0Var);
        a(fArr2, new float[16], xj0Var2);
        b bVar = new b();
        bVar.c = new zt9();
        q91 q91Var = new q91(bVar);
        bVar.b = q91Var;
        try {
            this.z1 = bVar;
            bVar.a = "SurfaceOutputImpl close future complete";
        } catch (Exception e) {
            q91Var.c(e);
        }
        this.y1 = q91Var;
    }

    public static void a(float[] fArr, float[] fArr2, xj0 xj0Var) {
        Matrix.setIdentityM(fArr, 0);
        if (xj0Var == null) {
            return;
        }
        Size size = xj0Var.a;
        boolean z = xj0Var.e;
        int i = xj0Var.d;
        kcf.c(fArr);
        kcf.b(fArr, i);
        if (z) {
            Matrix.translateM(fArr, 0, 1.0f, 0.0f, 0.0f);
            Matrix.scaleM(fArr, 0, -1.0f, 1.0f, 1.0f);
        }
        Size sizeG = kcc.g(i, size);
        android.graphics.Matrix matrixA = kcc.a(kcc.h(size), kcc.h(sizeG), i, z);
        RectF rectF = new RectF(xj0Var.b);
        matrixA.mapRect(rectF);
        float width = rectF.left / sizeG.getWidth();
        float height = ((sizeG.getHeight() - rectF.height()) - rectF.top) / sizeG.getHeight();
        float fWidth = rectF.width() / sizeG.getWidth();
        float fHeight = rectF.height() / sizeG.getHeight();
        Matrix.translateM(fArr, 0, width, height, 0.0f);
        Matrix.scaleM(fArr, 0, fWidth, fHeight, 1.0f);
        af1 af1Var = xj0Var.c;
        Matrix.setIdentityM(fArr2, 0);
        kcf.c(fArr2);
        if (af1Var != null) {
            frf.e("Camera has no transform.", af1Var.o());
            kcf.b(fArr2, af1Var.a().d());
            if (af1Var.e()) {
                Matrix.translateM(fArr2, 0, 1.0f, 0.0f, 0.0f);
                Matrix.scaleM(fArr2, 0, -1.0f, 1.0f, 1.0f);
            }
        }
        Matrix.invertM(fArr2, 0, fArr2, 0);
        Matrix.multiplyMM(fArr, 0, fArr2, 0, fArr, 0);
    }

    public final Surface c(dl5 dl5Var, nd3 nd3Var) {
        boolean z;
        synchronized (this.a) {
            this.X = dl5Var;
            this.g = nd3Var;
            z = this.Y;
        }
        if (z) {
            f();
        }
        return this.b;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        synchronized (this.a) {
            try {
                if (!this.Z) {
                    this.Z = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.z1.a(null);
    }

    public final void f() {
        Executor executor;
        nd3 nd3Var;
        AtomicReference atomicReference = new AtomicReference();
        synchronized (this.a) {
            try {
                if (this.X == null || (nd3Var = this.g) == null) {
                    this.Y = true;
                } else if (!this.Z) {
                    atomicReference.set(nd3Var);
                    executor = this.X;
                    this.Y = false;
                }
                executor = null;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (executor != null) {
            try {
                executor.execute(new dn7(27, this, atomicReference));
            } catch (RejectedExecutionException e) {
                if (s9f.n(3, "SurfaceOutputImpl")) {
                    Log.d("SurfaceOutputImpl", "Processor executor closed. Close request not posted.", e);
                }
            }
        }
    }
}
