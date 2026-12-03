package defpackage;

import java.nio.charset.StandardCharsets;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class b90 implements dcb {
    public final /* synthetic */ int a = 1;
    public int b;
    public long c;
    public int d;

    public b90(int i, long j, int i2) {
        this.b = i;
        this.c = j;
        this.d = i2;
    }

    public String toString() {
        switch (this.a) {
            case 0:
                StringBuilder sb = new StringBuilder("AtomSizeTooSmall{type=");
                int i = this.b;
                String str = mmc.a;
                sb.append(new String(new byte[]{(byte) (i >> 24), (byte) (i >> 16), (byte) (i >> 8), (byte) i}, StandardCharsets.US_ASCII));
                sb.append(", size=");
                sb.append(this.c);
                sb.append(", minHeaderSize=");
                return ch0.h(this.d, "}", sb);
            default:
                return super.toString();
        }
    }

    public /* synthetic */ b90() {
    }

    public b90(long j, int i, int i2) {
        this.c = j;
        this.b = i;
        this.d = i2;
    }
}
