package defpackage;

import com.google.crypto.tink.shaded.protobuf.InvalidProtocolBufferException;
import com.google.crypto.tink.shaded.protobuf.a;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class bu6 implements qd {
    public static final byte[] c = new byte[0];
    public final qr6 a;
    public final gf b;

    public bu6(qr6 qr6Var, gf gfVar) {
        this.a = qr6Var;
        this.b = gfVar;
    }

    @Override // defpackage.qd
    public final byte[] a(byte[] bArr, byte[] bArr2) {
        a aVarA;
        qr6 qr6Var = this.a;
        AtomicReference atomicReference = qp9.a;
        synchronized (qp9.class) {
            try {
                b85 b85VarB = ((hr6) qp9.a.get()).a(qr6Var.z()).b();
                if (!((Boolean) qp9.c.get(qr6Var.z())).booleanValue()) {
                    throw new GeneralSecurityException("newKey-operation not permitted for key type " + qr6Var.z());
                }
                c51 c51VarA = qr6Var.A();
                try {
                    y0 y0VarU = ((g1) b85VarB.b).u();
                    a aVarG = y0VarU.g(c51VarA);
                    y0VarU.h(aVarG);
                    aVarA = y0VarU.a(aVarG);
                } catch (InvalidProtocolBufferException e) {
                    throw new GeneralSecurityException("Failures parsing proto of type ".concat(((g1) b85VarB.b).u().b.getName()), e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        byte[] bArrE = aVarA.e();
        byte[] bArrA = this.b.a(bArrE, c);
        byte[] bArrA2 = ((qd) qp9.c(this.a.z(), c51.f(bArrE, 0, bArrE.length), qd.class)).a(bArr, bArr2);
        return ByteBuffer.allocate(bArrA.length + 4 + bArrA2.length).putInt(bArrA.length).put(bArrA).put(bArrA2).array();
    }

    @Override // defpackage.qd
    public final byte[] b(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        try {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            int i = byteBufferWrap.getInt();
            if (i <= 0 || i > bArr.length - 4) {
                throw new GeneralSecurityException("invalid ciphertext");
            }
            byte[] bArr3 = new byte[i];
            byteBufferWrap.get(bArr3, 0, i);
            byte[] bArr4 = new byte[byteBufferWrap.remaining()];
            byteBufferWrap.get(bArr4, 0, byteBufferWrap.remaining());
            byte[] bArrB = this.b.b(bArr3, c);
            String strZ = this.a.z();
            AtomicReference atomicReference = qp9.a;
            z41 z41Var = c51.b;
            return ((qd) qp9.c(strZ, c51.f(bArrB, 0, bArrB.length), qd.class)).b(bArr4, bArr2);
        } catch (IndexOutOfBoundsException | NegativeArraySizeException | BufferUnderflowException e) {
            throw new GeneralSecurityException("invalid ciphertext", e);
        }
    }
}
