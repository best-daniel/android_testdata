package androidx.media3.container;

import defpackage.crf;
import defpackage.kh8;
import defpackage.lh8;
import defpackage.rn1;
import java.nio.ByteBuffer;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class a {
    public final boolean a;

    public a(lh8 lh8Var, kh8 kh8Var) throws ObuParser$NotYetImplementedException {
        int i = kh8Var.a;
        ByteBuffer byteBuffer = kh8Var.b;
        crf.f(i == 6 || i == 3);
        int iMin = Math.min(4, byteBuffer.remaining());
        byte[] bArr = new byte[iMin];
        byteBuffer.asReadOnlyBuffer().get(bArr);
        rn1 rn1Var = new rn1(bArr, iMin);
        if (lh8Var.a) {
            throw new ObuParser$NotYetImplementedException();
        }
        if (rn1Var.f()) {
            this.a = false;
            return;
        }
        int iG = rn1Var.g(2);
        boolean zF = rn1Var.f();
        if (lh8Var.b) {
            throw new ObuParser$NotYetImplementedException();
        }
        if (!zF) {
            this.a = true;
            return;
        }
        boolean zF2 = (iG == 3 || iG == 0) ? true : rn1Var.f();
        rn1Var.n();
        if (!lh8Var.d) {
            throw new ObuParser$NotYetImplementedException();
        }
        if (rn1Var.f()) {
            if (!lh8Var.e) {
                throw new ObuParser$NotYetImplementedException();
            }
            rn1Var.n();
        }
        if (lh8Var.c) {
            throw new ObuParser$NotYetImplementedException();
        }
        if (iG != 3) {
            rn1Var.n();
        }
        rn1Var.o(lh8Var.f);
        if (iG != 2 && iG != 0 && !zF2) {
            rn1Var.o(3);
        }
        this.a = ((iG == 3 || iG == 0) ? 255 : rn1Var.g(8)) != 0;
    }
}
