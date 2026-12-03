package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class c4d extends w4a implements hn4 {
    public final u3d c;
    public final int d;
    public final byte[] e;
    public final byte[] f;

    /* JADX WARN: Illegal instructions before constructor call */
    public c4d(pvc pvcVar) {
        u3d u3dVar = (u3d) pvcVar.d;
        g4d g4dVar = u3dVar.b;
        super(false, g4dVar.f);
        this.c = u3dVar;
        int i = g4dVar.g;
        byte[] bArr = (byte[]) pvcVar.e;
        if (bArr != null) {
            if (bArr.length == i + i) {
                this.d = 0;
                this.e = mmf.h(bArr, 0, i);
                this.f = mmf.h(bArr, i, i);
                return;
            }
            int i2 = i + 4;
            if (bArr.length != i2 + i) {
                oq3.n("public key has wrong size");
                throw null;
            }
            this.d = eof.a(bArr, 0);
            this.e = mmf.h(bArr, 4, i);
            this.f = mmf.h(bArr, i2, i);
            return;
        }
        nx3 nx3Var = u3dVar.a;
        if (nx3Var != null) {
            this.d = nx3Var.a;
        } else {
            this.d = 0;
        }
        byte[] bArr2 = (byte[]) pvcVar.b;
        if (bArr2 == null) {
            this.e = new byte[i];
        } else {
            if (bArr2.length != i) {
                oq3.n("length of root must be equal to length of digest");
                throw null;
            }
            this.e = bArr2;
        }
        byte[] bArr3 = (byte[]) pvcVar.c;
        if (bArr3 == null) {
            this.f = new byte[i];
        } else if (bArr3.length == i) {
            this.f = bArr3;
        } else {
            oq3.n("length of publicSeed must be equal to length of digest");
            throw null;
        }
    }

    @Override // defpackage.hn4
    public final byte[] getEncoded() {
        byte[] bArr;
        int i = this.c.b.g;
        int i2 = 0;
        int i3 = this.d;
        if (i3 != 0) {
            bArr = new byte[i + 4 + i];
            eof.b(bArr, i3, 0);
            i2 = 4;
        } else {
            bArr = new byte[i + i];
        }
        mmf.f(i2, bArr, this.e);
        mmf.f(i2 + i, bArr, this.f);
        return bArr;
    }
}
