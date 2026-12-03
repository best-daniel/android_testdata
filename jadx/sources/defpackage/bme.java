package defpackage;

import com.google.android.gms.internal.mlkit_vision_barcode_bundled.a;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.b;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class bme extends eme {
    public final byte[] c;

    public bme(byte[] bArr) {
        bArr.getClass();
        this.c = bArr;
    }

    @Override // defpackage.eme
    public byte a(int i) {
        return this.c[i];
    }

    @Override // defpackage.eme
    public byte c(int i) {
        return this.c[i];
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if ((obj instanceof eme) && h() == ((eme) obj).h()) {
            if (h() == 0) {
                return true;
            }
            if (!(obj instanceof bme)) {
                return obj.equals(this);
            }
            bme bmeVar = (bme) obj;
            int i = this.a;
            int i2 = bmeVar.a;
            if (i == 0 || i2 == 0 || i == i2) {
                return z(bmeVar, 0, h());
            }
        }
        return false;
    }

    @Override // defpackage.eme
    public int h() {
        return this.c.length;
    }

    @Override // defpackage.eme
    public void i(byte[] bArr, int i, int i2, int i3) {
        System.arraycopy(this.c, i, bArr, i2, i3);
    }

    @Override // defpackage.eme
    public final int j() {
        return 0;
    }

    @Override // defpackage.eme
    public final boolean l() {
        return true;
    }

    @Override // defpackage.eme
    public final int n(int i, int i2, int i3) {
        int iY = y() + i2;
        Charset charset = bqe.a;
        for (int i4 = iY; i4 < iY + i3; i4++) {
            i = (i * 31) + this.c[i4];
        }
        return i;
    }

    @Override // defpackage.eme
    public final int o(int i, int i2, int i3) {
        int iY = y() + i2;
        b.a.getClass();
        return tm6.l(i, this.c, iY, i3 + iY);
    }

    @Override // defpackage.eme
    public final eme p(int i, int i2) {
        int iT = eme.t(i, i2, h());
        if (iT == 0) {
            return eme.b;
        }
        return new mle(this.c, y() + i, iT);
    }

    @Override // defpackage.eme
    public final String q(Charset charset) {
        return new String(this.c, y(), h(), charset);
    }

    @Override // defpackage.eme
    public final void r(a aVar) {
        aVar.d(this.c, y(), h());
    }

    @Override // defpackage.eme
    public final boolean s() {
        int iY = y();
        int iH = h() + iY;
        b.a.getClass();
        return tm6.l(0, this.c, iY, iH) == 0;
    }

    public int y() {
        return 0;
    }

    public final boolean z(bme bmeVar, int i, int i2) {
        if (i2 > bmeVar.h()) {
            omc.e(i2, h());
            return false;
        }
        if (i + i2 > bmeVar.h()) {
            x21.h(bmeVar.h(), ch0.n("Ran off end of other: ", i, ", ", i2, ", "));
            return false;
        }
        byte[] bArr = bmeVar.c;
        int iY = y() + i2;
        int iY2 = y();
        int iY3 = bmeVar.y() + i;
        while (iY2 < iY) {
            if (this.c[iY2] != bArr[iY3]) {
                return false;
            }
            iY2++;
            iY3++;
        }
        return true;
    }
}
