package defpackage;

import java.util.Hashtable;

/* JADX INFO: loaded from: classes2.dex */
public final class ik5 {
    public z64 a;
    public int b;
    public int c;
    public hv7 d;
    public hv7 e;
    public byte[] f;
    public byte[] g;

    static {
        Hashtable hashtable = new Hashtable();
        hashtable.put("GOST3411", 32);
        hashtable.put("MD2", 16);
        hashtable.put("MD4", 64);
        hashtable.put("MD5", 64);
        hashtable.put("RIPEMD128", 64);
        hashtable.put("RIPEMD160", 64);
        hashtable.put("SHA-1", 64);
        hashtable.put("SHA-224", 64);
        hashtable.put("SHA-256", 64);
        hashtable.put("SHA-384", 128);
        hashtable.put("SHA-512", 128);
        hashtable.put("Tiger", 64);
        hashtable.put("Whirlpool", 64);
    }

    public final int a(byte[] bArr) {
        z64 z64Var = this.a;
        byte[] bArr2 = this.g;
        int i = this.c;
        z64Var.a(bArr2, i);
        hv7 hv7Var = this.e;
        if (hv7Var != null) {
            ((hv7) z64Var).d(hv7Var);
            z64Var.update(bArr2, i, z64Var.f());
        } else {
            z64Var.update(bArr2, 0, bArr2.length);
        }
        int iA = z64Var.a(bArr, 0);
        while (i < bArr2.length) {
            bArr2[i] = 0;
            i++;
        }
        hv7 hv7Var2 = this.d;
        if (hv7Var2 != null) {
            ((hv7) z64Var).d(hv7Var2);
            return iA;
        }
        byte[] bArr3 = this.f;
        z64Var.update(bArr3, 0, bArr3.length);
        return iA;
    }

    public final void b(kr6 kr6Var) {
        byte[] bArr = this.g;
        byte[] bArr2 = this.f;
        z64 z64Var = this.a;
        z64Var.reset();
        byte[] bArr3 = kr6Var.a;
        int length = bArr3.length;
        int i = this.c;
        if (length > i) {
            z64Var.update(bArr3, 0, length);
            z64Var.a(bArr2, 0);
            length = this.b;
        } else {
            System.arraycopy(bArr3, 0, bArr2, 0, length);
        }
        while (length < bArr2.length) {
            bArr2[length] = 0;
            length++;
        }
        System.arraycopy(bArr2, 0, bArr, 0, i);
        for (int i2 = 0; i2 < i; i2++) {
            bArr2[i2] = (byte) (bArr2[i2] ^ 54);
        }
        for (int i3 = 0; i3 < i; i3++) {
            bArr[i3] = (byte) (bArr[i3] ^ 92);
        }
        hv7 hv7VarB = ((hv7) z64Var).b();
        this.e = hv7VarB;
        ((z64) hv7VarB).update(bArr, 0, i);
        z64Var.update(bArr2, 0, bArr2.length);
        this.d = ((hv7) z64Var).b();
    }

    public final void c(byte[] bArr, int i, int i2) {
        this.a.update(bArr, i, i2);
    }
}
