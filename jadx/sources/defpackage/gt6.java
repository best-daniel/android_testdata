package defpackage;

import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes2.dex */
public final class gt6 {
    public static final byte[][] c = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, 4, 64);
    public final z64 a;
    public final int b;

    static {
        int i = 0;
        while (true) {
            byte[][] bArr = c;
            if (i == bArr.length) {
                return;
            }
            bArr[i][63] = (byte) i;
            i++;
        }
    }

    public gt6(m0 m0Var, int i) {
        this.a = c74.a(m0Var);
        this.b = i;
    }

    public final void a(int i, int i2, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        byte[] bArr4 = c[i];
        int i3 = this.b;
        z64 z64Var = this.a;
        z64Var.update(bArr4, 64 - i3, i3);
        z64Var.update(bArr, 0, bArr.length);
        z64Var.update(bArr2, 0, bArr2.length);
        if (z64Var instanceof j4a) {
            ((j4a) z64Var).n(bArr3, i2, i3);
        } else {
            if (i3 >= z64Var.f()) {
                z64Var.a(bArr3, i2);
                return;
            }
            byte[] bArr5 = new byte[z64Var.f()];
            z64Var.a(bArr5, 0);
            System.arraycopy(bArr5, 0, bArr3, i2, i3);
        }
    }
}
