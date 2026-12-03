package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigInteger;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class f0 extends p0 {
    public final byte[] a;

    public f0(long j) {
        this.a = BigInteger.valueOf(j).toByteArray();
    }

    @Override // defpackage.p0
    public final boolean c(p0 p0Var) {
        if (p0Var instanceof f0) {
            return rqd.a(this.a, ((f0) p0Var).a);
        }
        return false;
    }

    @Override // defpackage.p0
    public final void f(uf5 uf5Var) throws IOException {
        uf5Var.w(2);
        byte[] bArr = this.a;
        uf5Var.x(bArr.length);
        ((ByteArrayOutputStream) uf5Var.a).write(bArr);
    }

    @Override // defpackage.p0
    public final int h() {
        byte[] bArr = this.a;
        return aob.a(bArr.length) + 1 + bArr.length;
    }

    @Override // defpackage.p0, defpackage.h0
    public final int hashCode() {
        int i = 0;
        int i2 = 0;
        while (true) {
            byte[] bArr = this.a;
            if (i == bArr.length) {
                return i2;
            }
            i2 ^= (bArr[i] & 255) << (i % 4);
            i++;
        }
    }

    public final String toString() {
        return new BigInteger(this.a).toString();
    }

    public f0(BigInteger bigInteger) {
        this.a = bigInteger.toByteArray();
    }
}
