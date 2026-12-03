package defpackage;

import androidx.media3.common.b;
import androidx.media3.decoder.DecoderInputBuffer$InsufficientCapacityException;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class gr3 extends a21 {
    public ByteBuffer X;
    public final int Y;
    public b c;
    public final ik3 d = new ik3();
    public ByteBuffer e;
    public boolean f;
    public long g;

    static {
        yt7.a("media3.decoder");
    }

    public gr3(int i) {
        this.Y = i;
    }

    public void m() {
        this.b = 0;
        ByteBuffer byteBuffer = this.e;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
        ByteBuffer byteBuffer2 = this.X;
        if (byteBuffer2 != null) {
            byteBuffer2.clear();
        }
        this.f = false;
    }

    public final ByteBuffer n(int i) {
        int i2 = this.Y;
        if (i2 == 1) {
            return ByteBuffer.allocate(i);
        }
        if (i2 == 2) {
            return ByteBuffer.allocateDirect(i);
        }
        ByteBuffer byteBuffer = this.e;
        throw new DecoderInputBuffer$InsufficientCapacityException(ksb.o("Buffer too small (", byteBuffer == null ? 0 : byteBuffer.capacity(), " < ", i, ")"));
    }

    public final void o(int i) {
        ByteBuffer byteBuffer = this.e;
        if (byteBuffer == null) {
            this.e = n(i);
            return;
        }
        int iCapacity = byteBuffer.capacity();
        int iPosition = byteBuffer.position();
        int i2 = i + iPosition;
        if (iCapacity >= i2) {
            this.e = byteBuffer;
            return;
        }
        ByteBuffer byteBufferN = n(i2);
        byteBufferN.order(byteBuffer.order());
        if (iPosition > 0) {
            byteBuffer.flip();
            byteBufferN.put(byteBuffer);
        }
        this.e = byteBufferN;
    }

    public final void p() {
        ByteBuffer byteBuffer = this.e;
        if (byteBuffer != null) {
            byteBuffer.flip();
        }
        ByteBuffer byteBuffer2 = this.X;
        if (byteBuffer2 != null) {
            byteBuffer2.flip();
        }
    }
}
