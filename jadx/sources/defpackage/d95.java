package defpackage;

import androidx.media3.common.b;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class d95 {
    public final ibc a;
    public mbc d;
    public dv3 e;
    public int f;
    public int g;
    public int h;
    public int i;
    public b l;
    public b m;
    public boolean n;
    public final ebc b = new ebc();
    public final os8 c = new os8();
    public final os8 j = new os8(1);
    public final os8 k = new os8();

    public d95(ibc ibcVar, mbc mbcVar, dv3 dv3Var, b bVar) {
        this.a = ibcVar;
        this.d = mbcVar;
        this.e = dv3Var;
        this.m = bVar;
        if (gze.g(bVar.p)) {
            this.l = bVar;
        }
        this.d = mbcVar;
        this.e = dv3Var;
        if (this.l == null) {
            ibcVar.g(this.m);
        }
        e();
    }

    public final int a() {
        int i;
        if (this.n) {
            i = this.b.j[this.f] ? 1 : 0;
        } else {
            i = this.d.g[this.f];
        }
        return b() != null ? 1073741824 | i : i;
    }

    public final zac b() {
        if (this.n) {
            ebc ebcVar = this.b;
            dv3 dv3Var = ebcVar.a;
            String str = mmc.a;
            int i = dv3Var.a;
            zac zacVar = ebcVar.m;
            if (zacVar == null) {
                zac[] zacVarArr = this.d.a.n;
                zacVar = zacVarArr == null ? null : zacVarArr[i];
            }
            if (zacVar != null && zacVar.a) {
                return zacVar;
            }
        }
        return null;
    }

    public final boolean c() {
        this.f++;
        if (!this.n) {
            return false;
        }
        int i = this.g + 1;
        this.g = i;
        int[] iArr = this.b.g;
        int i2 = this.h;
        if (i != iArr[i2]) {
            return true;
        }
        this.h = i2 + 1;
        this.g = 0;
        return false;
    }

    public final int d(int i, int i2) {
        os8 os8Var;
        zac zacVarB = b();
        if (zacVarB == null) {
            return 0;
        }
        int length = zacVarB.d;
        ebc ebcVar = this.b;
        if (length != 0) {
            os8Var = ebcVar.n;
        } else {
            byte[] bArr = zacVarB.e;
            String str = mmc.a;
            int length2 = bArr.length;
            os8 os8Var2 = this.k;
            os8Var2.K(bArr, length2);
            length = bArr.length;
            os8Var = os8Var2;
        }
        boolean z = ebcVar.k && ebcVar.l[this.f];
        boolean z2 = z || i2 != 0;
        os8 os8Var3 = this.j;
        os8Var3.a[0] = (byte) ((z2 ? 128 : 0) | length);
        os8Var3.M(0);
        ibc ibcVar = this.a;
        ibcVar.b(os8Var3, 1, 1);
        ibcVar.b(os8Var, length, 1);
        if (!z2) {
            return length + 1;
        }
        os8 os8Var4 = this.c;
        if (!z) {
            os8Var4.J(8);
            byte[] bArr2 = os8Var4.a;
            bArr2[0] = 0;
            bArr2[1] = 1;
            bArr2[2] = 0;
            bArr2[3] = (byte) (i2 & 255);
            bArr2[4] = (byte) ((i >> 24) & 255);
            bArr2[5] = (byte) ((i >> 16) & 255);
            bArr2[6] = (byte) ((i >> 8) & 255);
            bArr2[7] = (byte) (i & 255);
            ibcVar.b(os8Var4, 8, 1);
            return length + 9;
        }
        os8 os8Var5 = ebcVar.n;
        int iG = os8Var5.G();
        os8Var5.N(-2);
        int i3 = (iG * 6) + 2;
        if (i2 != 0) {
            os8Var4.J(i3);
            byte[] bArr3 = os8Var4.a;
            os8Var5.k(bArr3, 0, i3);
            int i4 = (((bArr3[2] & 255) << 8) | (bArr3[3] & 255)) + i2;
            bArr3[2] = (byte) ((i4 >> 8) & 255);
            bArr3[3] = (byte) (i4 & 255);
        } else {
            os8Var4 = os8Var5;
        }
        ibcVar.b(os8Var4, i3, 1);
        return length + 1 + i3;
    }

    public final void e() {
        ebc ebcVar = this.b;
        ebcVar.d = 0;
        ebcVar.p = 0L;
        ebcVar.q = false;
        ebcVar.k = false;
        ebcVar.o = false;
        ebcVar.m = null;
        this.f = 0;
        this.h = 0;
        this.g = 0;
        this.i = 0;
        this.n = false;
    }
}
