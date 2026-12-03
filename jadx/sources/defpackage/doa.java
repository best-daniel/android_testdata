package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class doa implements rec {
    public final coa a;
    public final os8 b = new os8(32);
    public int c;
    public int d;
    public boolean e;
    public boolean f;

    public doa(coa coaVar) {
        this.a = coaVar;
    }

    @Override // defpackage.rec
    public final void a(int i, os8 os8Var) {
        int iZ;
        boolean z = (i & 1) != 0;
        if (z) {
            iZ = os8Var.b + os8Var.z();
        } else {
            iZ = -1;
        }
        if (this.f) {
            if (!z) {
                return;
            }
            this.f = false;
            os8Var.M(iZ);
            this.d = 0;
        }
        while (os8Var.a() > 0) {
            int i2 = this.d;
            os8 os8Var2 = this.b;
            if (i2 < 3) {
                if (i2 == 0) {
                    int iZ2 = os8Var.z();
                    os8Var.M(os8Var.b - 1);
                    if (iZ2 == 255) {
                        this.f = true;
                        return;
                    }
                }
                int iMin = Math.min(os8Var.a(), 3 - this.d);
                os8Var.k(os8Var2.a, this.d, iMin);
                int i3 = this.d + iMin;
                this.d = i3;
                if (i3 == 3) {
                    os8Var2.M(0);
                    os8Var2.L(3);
                    os8Var2.N(1);
                    int iZ3 = os8Var2.z();
                    int iZ4 = os8Var2.z();
                    this.e = (iZ3 & 128) != 0;
                    int i4 = (((iZ3 & 15) << 8) | iZ4) + 3;
                    this.c = i4;
                    byte[] bArr = os8Var2.a;
                    if (bArr.length < i4) {
                        os8Var2.c(Math.min(4098, Math.max(i4, bArr.length * 2)));
                    }
                }
            } else {
                int iMin2 = Math.min(os8Var.a(), this.c - this.d);
                os8Var.k(os8Var2.a, this.d, iMin2);
                int i5 = this.d + iMin2;
                this.d = i5;
                int i6 = this.c;
                if (i5 != i6) {
                    continue;
                } else {
                    if (!this.e) {
                        os8Var2.L(i6);
                    } else {
                        if (mmc.j(0, os8Var2.a, i6, -1) != 0) {
                            this.f = true;
                            return;
                        }
                        os8Var2.L(this.c - 4);
                    }
                    os8Var2.M(0);
                    this.a.a(os8Var2);
                    this.d = 0;
                }
            }
        }
    }

    @Override // defpackage.rec
    public final void b() {
        this.f = true;
    }

    @Override // defpackage.rec
    public final void c(l8c l8cVar, kw4 kw4Var, i3a i3aVar) {
        this.a.c(l8cVar, kw4Var, i3aVar);
        this.f = true;
    }
}
