package defpackage;

import androidx.media3.common.audio.AudioProcessor$UnhandledAudioFormatException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class iec extends pp0 {
    public int i;
    public int j;
    public boolean k;
    public int l;
    public byte[] m;
    public int n;
    public long o;

    @Override // defpackage.pp0
    public final qe0 a(qe0 qe0Var) throws AudioProcessor$UnhandledAudioFormatException {
        if (!mmc.D(qe0Var.c)) {
            throw new AudioProcessor$UnhandledAudioFormatException(qe0Var);
        }
        this.k = true;
        return (this.i == 0 && this.j == 0) ? qe0.e : qe0Var;
    }

    @Override // defpackage.pp0, defpackage.te0
    public final boolean b() {
        return super.b() && this.n == 0;
    }

    @Override // defpackage.pp0, defpackage.te0
    public final ByteBuffer c() {
        int i;
        if (super.b() && (i = this.n) > 0) {
            l(i).put(this.m, 0, this.n).flip();
            this.n = 0;
        }
        return super.c();
    }

    @Override // defpackage.te0
    public final void e(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int i = iLimit - iPosition;
        if (i == 0) {
            return;
        }
        int iMin = Math.min(i, this.l);
        this.o += (long) (iMin / this.b.d);
        this.l -= iMin;
        byteBuffer.position(iPosition + iMin);
        if (this.l > 0) {
            return;
        }
        int i2 = i - iMin;
        int length = (this.n + i2) - this.m.length;
        ByteBuffer byteBufferL = l(length);
        int iG = mmc.g(length, 0, this.n);
        byteBufferL.put(this.m, 0, iG);
        int iG2 = mmc.g(length - iG, 0, i2);
        byteBuffer.limit(byteBuffer.position() + iG2);
        byteBufferL.put(byteBuffer);
        byteBuffer.limit(iLimit);
        int i3 = i2 - iG2;
        int i4 = this.n - iG;
        this.n = i4;
        byte[] bArr = this.m;
        System.arraycopy(bArr, iG, bArr, 0, i4);
        byteBuffer.get(this.m, this.n, i3);
        this.n += i3;
        byteBufferL.flip();
    }

    @Override // defpackage.te0
    public final long h(long j) {
        return Math.max(0L, j - mmc.N(this.b.a, this.j + this.i));
    }

    @Override // defpackage.pp0
    public final void i() {
        if (this.k) {
            this.k = false;
            int i = this.j;
            int i2 = this.b.d;
            this.m = new byte[i * i2];
            this.l = this.i * i2;
        }
        this.n = 0;
    }

    @Override // defpackage.pp0
    public final void j() {
        if (this.k) {
            int i = this.n;
            if (i > 0) {
                this.o += (long) (i / this.b.d);
            }
            this.n = 0;
        }
    }

    @Override // defpackage.pp0
    public final void k() {
        this.m = mmc.b;
    }
}
