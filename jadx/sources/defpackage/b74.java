package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class b74 implements z64 {
    public final /* synthetic */ int a;
    public final z64 b;
    public final int c;

    public b74(m0 m0Var, int i) {
        this.a = 2;
        if (m0Var == null) {
            s16.u("digest == null");
            throw null;
        }
        this.b = d74.a(m0Var);
        this.c = i;
    }

    @Override // defpackage.z64
    public int a(byte[] bArr, int i) {
        int i2 = this.a;
        int i3 = this.c;
        z64 z64Var = this.b;
        switch (i2) {
            case 0:
                byte[] bArr2 = new byte[z64Var.f()];
                z64Var.a(bArr2, 0);
                System.arraycopy(bArr2, 0, bArr, i, i3);
                break;
            default:
                byte[] bArr3 = new byte[z64Var.f()];
                z64Var.a(bArr3, 0);
                System.arraycopy(bArr3, 0, bArr, i, i3);
                break;
        }
        return i3;
    }

    public byte[] b(byte[] bArr, byte[] bArr2) {
        String str;
        if (bArr.length != this.c) {
            str = "wrong key length";
        } else {
            if (bArr2.length == 32) {
                return d(3, bArr, bArr2);
            }
            str = "wrong address length";
        }
        oq3.n(str);
        return null;
    }

    @Override // defpackage.z64
    public void c(byte b) {
        int i = this.a;
        z64 z64Var = this.b;
        switch (i) {
            case 0:
                z64Var.c(b);
                break;
            default:
                z64Var.c(b);
                break;
        }
    }

    public byte[] d(int i, byte[] bArr, byte[] bArr2) {
        long j = i;
        int i2 = this.c;
        byte[] bArrP = mmf.p(i2, j);
        int length = bArrP.length;
        z64 z64Var = this.b;
        z64Var.update(bArrP, 0, length);
        z64Var.update(bArr, 0, bArr.length);
        z64Var.update(bArr2, 0, bArr2.length);
        byte[] bArr3 = new byte[i2];
        if (z64Var instanceof j4a) {
            ((j4a) z64Var).n(bArr3, 0, i2);
            return bArr3;
        }
        if (i2 >= z64Var.f()) {
            z64Var.a(bArr3, 0);
            return bArr3;
        }
        byte[] bArr4 = new byte[z64Var.f()];
        z64Var.a(bArr4, 0);
        System.arraycopy(bArr4, 0, bArr3, 0, i2);
        return bArr3;
    }

    @Override // defpackage.z64
    public int f() {
        switch (this.a) {
            case 0:
                break;
        }
        return this.c;
    }

    @Override // defpackage.z64
    public String getAlgorithmName() {
        int i = this.a;
        int i2 = this.c;
        z64 z64Var = this.b;
        switch (i) {
            case 0:
                return z64Var.getAlgorithmName() + "/" + (i2 * 8);
            default:
                return z64Var.getAlgorithmName() + "/" + (i2 * 8);
        }
    }

    @Override // defpackage.z64
    public void reset() {
        int i = this.a;
        z64 z64Var = this.b;
        switch (i) {
            case 0:
                z64Var.reset();
                break;
            default:
                z64Var.reset();
                break;
        }
    }

    @Override // defpackage.z64
    public void update(byte[] bArr, int i, int i2) {
        int i3 = this.a;
        z64 z64Var = this.b;
        switch (i3) {
            case 0:
                z64Var.update(bArr, i, i2);
                break;
            default:
                z64Var.update(bArr, i, i2);
                break;
        }
    }

    public /* synthetic */ b74(int i, int i2, z64 z64Var) {
        this.a = i2;
        this.b = z64Var;
        this.c = i;
    }
}
