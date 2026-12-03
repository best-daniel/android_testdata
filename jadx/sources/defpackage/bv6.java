package defpackage;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class bv6 extends vu6 {
    public final fv6 b;
    public final ru6 c;
    public final byte[] d;
    public final byte[] e;

    public bv6(fv6 fv6Var, ru6 ru6Var, byte[] bArr, byte[] bArr2) {
        super(false);
        this.b = fv6Var;
        this.c = ru6Var;
        this.d = hrd.e(bArr2);
        this.e = hrd.e(bArr);
    }

    public static bv6 b(Object obj) throws Throwable {
        if (obj instanceof bv6) {
            return (bv6) obj;
        }
        DataInputStream dataInputStream = null;
        if (obj instanceof DataInputStream) {
            DataInputStream dataInputStream2 = (DataInputStream) obj;
            int i = dataInputStream2.readInt();
            fv6 fv6Var = (fv6) fv6.e.get(Integer.valueOf(i));
            if (fv6Var == null) {
                ms4.o(oe9.j(i, "unknown LMS type code: "));
                return null;
            }
            int i2 = dataInputStream2.readInt();
            ru6 ru6Var = (ru6) ru6.g.get(Integer.valueOf(i2));
            if (ru6Var == null) {
                ms4.o(oe9.j(i2, "unknown LM-OTS type code: "));
                return null;
            }
            byte[] bArr = new byte[16];
            dataInputStream2.readFully(bArr);
            byte[] bArr2 = new byte[fv6Var.b];
            dataInputStream2.readFully(bArr2);
            return new bv6(fv6Var, ru6Var, bArr2, bArr);
        }
        if (!(obj instanceof byte[])) {
            if (obj instanceof InputStream) {
                return b(v3f.g((InputStream) obj));
            }
            oq3.n(ih1.h(obj, "cannot parse "));
            return null;
        }
        try {
            DataInputStream dataInputStream3 = new DataInputStream(new ByteArrayInputStream((byte[]) obj));
            try {
                bv6 bv6VarB = b(dataInputStream3);
                if (dataInputStream3.available() != 0) {
                    throw new IOException("unexpected data found after LMS public key");
                }
                dataInputStream3.close();
                return bv6VarB;
            } catch (Throwable th) {
                th = th;
                dataInputStream = dataInputStream3;
                if (dataInputStream != null) {
                    dataInputStream.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final byte[] c() {
        pm7 pm7Var = new pm7(16);
        pm7Var.Z(this.b.a);
        pm7Var.Z(this.c.a);
        pm7Var.I(this.d);
        pm7Var.I(this.e);
        return ((ByteArrayOutputStream) pm7Var.a).toByteArray();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && bv6.class == obj.getClass()) {
            bv6 bv6Var = (bv6) obj;
            if (this.b == bv6Var.b && this.c == bv6Var.c && Arrays.equals(this.d, bv6Var.d)) {
                return Arrays.equals(this.e, bv6Var.e);
            }
        }
        return false;
    }

    @Override // defpackage.hn4
    public final byte[] getEncoded() {
        return c();
    }

    public final int hashCode() {
        return hrd.n(this.e) + ((hrd.n(this.d) + ((this.c.hashCode() + (this.b.hashCode() * 31)) * 31)) * 31);
    }
}
