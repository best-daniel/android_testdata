package defpackage;

import android.graphics.Matrix;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.UUID;
import livekit.org.webrtc.Logging;
import livekit.org.webrtc.VideoFrame;
import livekit.org.webrtc.VideoSink;
import livekit.org.webrtc.h;
import livekit.org.webrtc.i;
import livekit.org.webrtc.u;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class bk4 implements VideoSink {
    public static final UUID R1 = new UUID(0, 0);
    public ze5 A1;
    public final Matrix B1;
    public final Object C1;
    public VideoFrame D1;
    public final Object E1;
    public float F1;
    public boolean G1;
    public final Object H1;
    public int I1;
    public int J1;
    public int K1;
    public long L1;
    public long M1;
    public long N1;
    public final ef5 O1;
    public final zj4 P1;
    public final ak4 Q1;
    public final Object X;
    public long Y;
    public long Z;
    public final String a;
    public final UUID b;
    public final Object c;
    public i d;
    public final zj4 e;
    public final ArrayList f;
    public final ArrayList g;
    public h y1;
    public final u z1;

    public bk4(String str) {
        u uVar = new u();
        this.b = R1;
        this.c = new Object();
        this.e = new zj4(this, 0);
        this.f = new ArrayList();
        this.g = new ArrayList();
        this.X = new Object();
        this.B1 = new Matrix();
        this.C1 = new Object();
        this.E1 = new Object();
        this.H1 = new Object();
        this.O1 = new ef5();
        this.P1 = new zj4(this, 1);
        this.Q1 = new ak4(this);
        this.a = str;
        this.z1 = uVar;
    }

    public static String a(int i, long j) {
        if (i <= 0) {
            return "NA";
        }
        return ((j / ((long) i)) / 1000) + " us";
    }

    public final void b(Object obj) {
        ak4 ak4Var = this.Q1;
        synchronized (ak4Var) {
            ak4Var.a = obj;
        }
        ak4 ak4Var2 = this.Q1;
        synchronized (this.c) {
            try {
                i iVar = this.d;
                if (iVar != null) {
                    iVar.b.post(ak4Var2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c(String str) {
        Logging.b(2, "EglRenderer", this.a + str);
    }

    public final void d(boolean z) {
        ArrayList arrayList = this.f;
        if (arrayList.isEmpty()) {
            return;
        }
        Matrix matrix = this.B1;
        matrix.reset();
        matrix.preTranslate(0.5f, 0.5f);
        matrix.preScale(this.G1 ? -1.0f : 1.0f, 1.0f);
        matrix.preScale(1.0f, -1.0f);
        matrix.preTranslate(-0.5f, -0.5f);
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            if (it.next() != null) {
                lb8.a();
            } else {
                if (!z) {
                    throw null;
                }
                it.remove();
                throw null;
            }
        }
    }

    public final void e(Runnable runnable) {
        ak4 ak4Var = this.Q1;
        synchronized (ak4Var) {
            ak4Var.a = null;
        }
        synchronized (this.c) {
            try {
                i iVar = this.d;
                if (iVar == null) {
                    runnable.run();
                } else {
                    iVar.b.removeCallbacks(this.Q1);
                    this.d.b.postAtFrontOfQueue(new uv3(10, this, runnable));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void f(long j) {
        synchronized (this.H1) {
            this.L1 = j;
            this.I1 = 0;
            this.J1 = 0;
            this.K1 = 0;
            this.M1 = 0L;
            this.N1 = 0L;
        }
    }

    public final void g(VideoFrame videoFrame, long j) {
        synchronized (this.c) {
            try {
                if (this.d == null) {
                    return;
                }
                yj4 yj4Var = new yj4(this, videoFrame, j);
                boolean zEquals = this.b.equals(R1);
                i iVar = this.d;
                if (zEquals) {
                    iVar.getClass();
                    yj4Var.a();
                } else {
                    iVar.getClass();
                    yj4Var.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // livekit.org.webrtc.VideoSink
    public void onFrame(VideoFrame videoFrame) {
        boolean z;
        synchronized (this.H1) {
            this.I1++;
        }
        synchronized (this.c) {
            try {
                if (this.d == null) {
                    c("Dropping frame - Not initialized or already released.");
                    return;
                }
                synchronized (this.C1) {
                    try {
                        VideoFrame videoFrame2 = this.D1;
                        z = videoFrame2 != null;
                        if (z) {
                            videoFrame2.release();
                        }
                        this.D1 = videoFrame;
                        videoFrame.retain();
                        this.d.b.post(new hw3(this, 8));
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (z) {
                    synchronized (this.H1) {
                        this.J1++;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
