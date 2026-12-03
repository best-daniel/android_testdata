package defpackage;

import androidx.media3.common.b;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class if1 extends dq0 {
    public final gr3 H1;
    public final os8 I1;
    public hf1 J1;
    public long K1;

    public if1() {
        super(6);
        this.H1 = new gr3(1);
        this.I1 = new os8();
    }

    @Override // defpackage.dq0
    public final int D(b bVar) {
        return "application/x-camera-motion".equals(bVar.p) ? dq0.a(4, 0, 0, 0) : dq0.a(0, 0, 0, 0);
    }

    @Override // defpackage.dq0, defpackage.i49
    public final void d(int i, Object obj) {
        if (i == 8) {
            this.J1 = (hf1) obj;
        }
    }

    @Override // defpackage.dq0
    public final String h() {
        return "CameraMotionRenderer";
    }

    @Override // defpackage.dq0
    public final boolean j() {
        return i();
    }

    @Override // defpackage.dq0
    public final boolean m() {
        return true;
    }

    @Override // defpackage.dq0
    public final void n() {
        hf1 hf1Var = this.J1;
        if (hf1Var != null) {
            hf1Var.b();
        }
    }

    @Override // defpackage.dq0
    public final void q(long j, boolean z, boolean z2) {
        this.K1 = Long.MIN_VALUE;
        hf1 hf1Var = this.J1;
        if (hf1Var != null) {
            hf1Var.b();
        }
    }

    @Override // defpackage.dq0
    public final void z(long j, long j2) {
        float[] fArr;
        while (!i() && this.K1 < 100000 + j) {
            gr3 gr3Var = this.H1;
            gr3Var.m();
            hs3 hs3Var = this.c;
            hs3Var.t();
            if (y(hs3Var, gr3Var, 0) != -4 || gr3Var.g(4)) {
                return;
            }
            long j3 = gr3Var.g;
            this.K1 = j3;
            boolean z = j3 < this.z1;
            if (this.J1 != null && !z) {
                gr3Var.p();
                ByteBuffer byteBuffer = gr3Var.e;
                String str = mmc.a;
                if (byteBuffer.remaining() != 16) {
                    fArr = null;
                } else {
                    byte[] bArrArray = byteBuffer.array();
                    int iLimit = byteBuffer.limit();
                    os8 os8Var = this.I1;
                    os8Var.K(bArrArray, iLimit);
                    os8Var.M(byteBuffer.arrayOffset() + 4);
                    float[] fArr2 = new float[3];
                    for (int i = 0; i < 3; i++) {
                        fArr2[i] = Float.intBitsToFloat(os8Var.o());
                    }
                    fArr = fArr2;
                }
                if (fArr != null) {
                    this.J1.a(this.K1 - this.y1, fArr);
                }
            }
        }
    }
}
