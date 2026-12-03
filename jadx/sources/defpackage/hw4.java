package defpackage;

import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.view.Surface;
import androidx.media3.common.VideoFrameProcessingException;
import androidx.media3.common.b;
import androidx.media3.common.util.GlUtil$GlException;
import java.util.LinkedHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hw4 extends g1 {
    public static final int[] K1 = {2, 3, 6, 7, 8, 9, 11, 14};
    public static final int[] L1 = {1920, 1088};
    public static final long M1;
    public int A1;
    public int B1;
    public boolean C1;
    public n95 D1;
    public n95 E1;
    public boolean F1;
    public ScheduledFuture G1;
    public CountDownLatch H1;
    public volatile boolean I1;
    public volatile RuntimeException J1;
    public final SurfaceTexture X;
    public final float[] Y;
    public final ConcurrentLinkedQueue Z;
    public final we5 d;
    public lv3 e;
    public final int f;
    public final Surface g;
    public final ScheduledExecutorService y1;
    public final boolean z1;

    static {
        M1 = mmc.F() ? 20000L : 500L;
    }

    public hw4(we5 we5Var, final dqc dqcVar, boolean z, boolean z2) throws VideoFrameProcessingException {
        super(dqcVar);
        this.d = we5Var;
        this.F1 = z;
        this.z1 = z2;
        try {
            int[] iArr = new int[1];
            GLES20.glGenTextures(1, iArr, 0);
            u2f.g();
            int i = iArr[0];
            u2f.e(36197, i, 9729);
            this.f = i;
            SurfaceTexture surfaceTexture = new SurfaceTexture(i);
            this.X = surfaceTexture;
            this.Y = new float[16];
            this.Z = new ConcurrentLinkedQueue();
            this.y1 = Executors.newSingleThreadScheduledExecutor(new m63("ExtTexMgr:Timer", 2));
            surfaceTexture.setOnFrameAvailableListener(new SurfaceTexture.OnFrameAvailableListener() { // from class: gw4
                @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
                public final void onFrameAvailable(SurfaceTexture surfaceTexture2) {
                    dqcVar.f(new fw4(this.a, 2), false);
                }
            });
            this.g = new Surface(surfaceTexture);
        } catch (GlUtil$GlException e) {
            throw new VideoFrameProcessingException(e);
        }
    }

    public static float I(int i, float f) {
        int i2 = i;
        for (int i3 = 2; i3 <= 256; i3 *= 2) {
            int i4 = (((i + i3) - 1) / i3) * i3;
            if (L(i4, f, i) < L(i2, f, i)) {
                i2 = i4;
            }
        }
        for (int i5 = 0; i5 < 2; i5++) {
            int i6 = L1[i5];
            if (i6 >= i && L(i6, f, i) < L(i2, f, i)) {
                i2 = i6;
            }
        }
        return L(i2, f, i) > 1.0E-9f ? f : i / i2;
    }

    public static float L(int i, float f, int i2) {
        float fAbs = 1.0f;
        for (int i3 = 0; i3 <= 2; i3++) {
            float f2 = ((i2 - i3) / i) - f;
            if (Math.abs(f2) < fAbs) {
                fAbs = Math.abs(f2);
            }
        }
        return fAbs;
    }

    @Override // defpackage.g1
    public final void A(n95 n95Var) {
        this.E1 = n95Var;
        if (!this.F1) {
            this.Z.add(n95Var);
        }
        ((dqc) this.b).f(new fw4(this, 5), true);
    }

    @Override // defpackage.g1
    public final void B() {
        this.X.release();
        this.g.release();
        this.y1.shutdownNow();
    }

    @Override // defpackage.g1
    public final void C() {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        this.H1 = countDownLatch;
        ((dqc) this.b).f(new fw4(this, 0), true);
        try {
            if (!countDownLatch.await(M1, TimeUnit.MILLISECONDS)) {
                q8f.B("ExtTexMgr", "Timeout reached while waiting for latch to be unblocked.");
            }
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            q8f.B("ExtTexMgr", "Interrupted when waiting for MediaCodec frames to arrive.");
        }
        this.H1 = null;
        if (this.J1 != null) {
            throw this.J1;
        }
    }

    @Override // defpackage.g1
    public final void D(n95 n95Var, boolean z) {
        this.F1 = z;
        if (z) {
            this.E1 = n95Var;
            b bVar = n95Var.a;
            this.X.setDefaultBufferSize(bVar.w, bVar.x);
        }
    }

    @Override // defpackage.g1
    public final void F(lv3 lv3Var) {
        this.A1 = 0;
        this.e = lv3Var;
    }

    @Override // defpackage.g1
    public final void G() {
        ((dqc) this.b).f(new fw4(this, 4), true);
    }

    public final void J() {
        if (this.A1 == 0 || this.B1 == 0 || this.D1 != null) {
            return;
        }
        this.X.updateTexImage();
        int i = 1;
        this.B1--;
        n95 n95Var = (n95) this.Z.element();
        this.D1 = n95Var;
        this.A1--;
        this.X.getTransformMatrix(this.Y);
        long timestamp = (this.X.getTimestamp() / 1000) + n95Var.b;
        if (this.z1) {
            float[] fArr = this.Y;
            b bVar = n95Var.a;
            int i2 = bVar.w;
            int i3 = bVar.x;
            int i4 = 0;
            int i5 = fArr.length != 16 ? 1 : 0;
            int[] iArr = K1;
            for (int i6 = 0; i6 < 8; i6++) {
                i5 |= Math.abs(fArr[iArr[i6]]) > 1.0E-9f ? 1 : 0;
            }
            int i7 = i5 | (Math.abs(fArr[10] - 1.0f) > 1.0E-9f ? 1 : 0) | (Math.abs(fArr[15] - 1.0f) > 1.0E-9f ? 1 : 0);
            byte b = 13;
            byte b2 = 12;
            byte b3 = 4;
            if (Math.abs(fArr[0]) > 1.0E-9f && Math.abs(fArr[5]) > 1.0E-9f) {
                i = (Math.abs(fArr[4]) <= 1.0E-9f ? 0 : 1) | i7 | (Math.abs(fArr[1]) > 1.0E-9f ? 1 : 0);
                b2 = 13;
                b = 12;
                b3 = 5;
            } else if (Math.abs(fArr[1]) <= 1.0E-9f || Math.abs(fArr[4]) <= 1.0E-9f) {
                i4 = -1;
                b = -1;
                b2 = -1;
                b3 = -1;
            } else {
                i4 = 1;
                i = i7 | (Math.abs(fArr[0]) > 1.0E-9f ? 1 : 0) | (Math.abs(fArr[5]) > 1.0E-9f ? 1 : 0);
            }
            if (i != 0) {
                LinkedHashMap linkedHashMap = mq3.a;
                synchronized (mq3.class) {
                }
            } else {
                float f = fArr[i4];
                float f2 = fArr[b];
                if (Math.abs(f) + 1.0E-9f < 1.0f) {
                    float fCopySign = Math.copySign(I(i2, Math.abs(f)), f);
                    float fC = hh3.c(f, fCopySign, 0.5f, f2);
                    LinkedHashMap linkedHashMap2 = mq3.a;
                    synchronized (mq3.class) {
                    }
                    fArr[i4] = fCopySign;
                    fArr[b] = fC;
                }
                float f3 = fArr[b3];
                float f4 = fArr[b2];
                if (Math.abs(f3) + 1.0E-9f < 1.0f) {
                    float fCopySign2 = Math.copySign(I(i3, Math.abs(f3)), f3);
                    float fC2 = hh3.c(f3, fCopySign2, 0.5f, f4);
                    LinkedHashMap linkedHashMap3 = mq3.a;
                    synchronized (mq3.class) {
                    }
                    fArr[b3] = fCopySign2;
                    fArr[b2] = fC2;
                }
            }
        }
        lv3 lv3Var = this.e;
        lv3Var.getClass();
        lv3Var.h.C("uTexTransformationMatrix", this.Y);
        lv3 lv3Var2 = this.e;
        lv3Var2.getClass();
        we5 we5Var = this.d;
        int i8 = this.f;
        b bVar2 = n95Var.a;
        lv3Var2.c(we5Var, new ff5(i8, -1, bVar2.w, bVar2.x), timestamp);
        ((n95) this.Z.remove()).getClass();
        mq3.a();
    }

    public final void K() {
        ConcurrentLinkedQueue concurrentLinkedQueue;
        while (true) {
            int i = this.B1;
            concurrentLinkedQueue = this.Z;
            if (i <= 0) {
                break;
            }
            this.B1 = i - 1;
            this.X.updateTexImage();
            concurrentLinkedQueue.remove();
        }
        if (this.H1 == null || !concurrentLinkedQueue.isEmpty()) {
            return;
        }
        this.H1.countDown();
    }

    @Override // defpackage.g1
    public final void b() {
        this.I1 = true;
    }

    @Override // defpackage.g1
    public final void i() {
        this.A1 = 0;
        this.D1 = null;
        this.Z.clear();
        this.E1 = null;
        super.i();
    }

    @Override // defpackage.bf5
    public final void k() {
        ((dqc) this.b).f(new no1(2, this, this.e), true);
    }

    @Override // defpackage.bf5
    public final void m(ff5 ff5Var) {
        ((dqc) this.b).f(new fw4(this, 1), true);
    }

    @Override // defpackage.g1
    public final Surface q() {
        return this.g;
    }

    @Override // defpackage.g1
    public final int s() {
        return this.Z.size();
    }
}
