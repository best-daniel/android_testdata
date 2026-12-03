package defpackage;

import java.io.IOException;
import java.security.Key;
import java.security.PublicKey;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class bn0 implements PublicKey, Key {
    public transient wgc a;
    public transient String b;
    public transient byte[] c;

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof bn0) {
            return Arrays.equals(hrd.e(this.a.c), hrd.e(((bn0) obj).a.c));
        }
        return false;
    }

    @Override // java.security.Key
    public final String getAlgorithm() {
        return this.b;
    }

    @Override // java.security.Key
    public final byte[] getEncoded() {
        byte[] encoded = this.c;
        if (encoded == null) {
            try {
                encoded = v5f.d(this.a).getEncoded();
                this.c = encoded;
            } catch (IOException unused) {
                return null;
            }
        }
        return hrd.e(encoded);
    }

    @Override // java.security.Key
    public final String getFormat() {
        return "X.509";
    }

    public final int hashCode() {
        return hrd.n(hrd.e(this.a.c));
    }

    public final String toString() {
        byte[] bArrE = hrd.e(this.a.c);
        int iMin = Math.min(16, bArrE.length);
        StringBuilder sb = new StringBuilder();
        String str = pob.a;
        sb.append(this.b);
        sb.append(" Public Key [");
        j4a j4aVar = new j4a(256);
        j4aVar.update(bArrE, 0, bArrE.length);
        byte[] bArr = new byte[20];
        j4aVar.n(bArr, 0, 20);
        StringBuilder sb2 = new StringBuilder();
        for (int i = 0; i != 20; i++) {
            if (i > 0) {
                sb2.append(":");
            }
            int i2 = (bArr[i] >>> 4) & 15;
            char[] cArr = i1f.a;
            sb2.append(cArr[i2]);
            sb2.append(cArr[bArr[i] & 15]);
        }
        sb.append(sb2.toString());
        sb.append("] (");
        sb.append(bArrE.length);
        sb.append(" bytes)");
        sb.append(str);
        sb.append("    public data: ");
        sb.append(pob.a(xm5.b(bArrE, iMin)));
        if (bArrE.length > iMin) {
            sb.append("...");
        }
        sb.append(str);
        return sb.toString();
    }
}
