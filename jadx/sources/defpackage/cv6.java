package defpackage;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class cv6 extends wu6 {
    public final gv6 b;
    public final su6 c;
    public final byte[] d;
    public final byte[] e;

    public cv6(gv6 gv6Var, su6 su6Var, byte[] bArr, byte[] bArr2) {
        super(false);
        this.b = gv6Var;
        this.c = su6Var;
        this.d = hrd.e(bArr2);
        this.e = hrd.e(bArr);
    }

    public static cv6 d(Object obj) throws Throwable {
        if (obj instanceof cv6) {
            return (cv6) obj;
        }
        DataInputStream dataInputStream = null;
        if (obj instanceof DataInputStream) {
            DataInputStream dataInputStream2 = (DataInputStream) obj;
            int i = dataInputStream2.readInt();
            gv6 gv6Var = (gv6) gv6.e.get(Integer.valueOf(i));
            if (gv6Var == null) {
                ms4.o(oe9.j(i, "unknown LMS type code: "));
                return null;
            }
            int i2 = dataInputStream2.readInt();
            su6 su6Var = (su6) su6.g.get(Integer.valueOf(i2));
            if (su6Var == null) {
                ms4.o(oe9.j(i2, "unknown LM-OTS type code: "));
                return null;
            }
            byte[] bArr = new byte[16];
            dataInputStream2.readFully(bArr);
            byte[] bArr2 = new byte[gv6Var.b];
            dataInputStream2.readFully(bArr2);
            return new cv6(gv6Var, su6Var, bArr2, bArr);
        }
        if (!(obj instanceof byte[])) {
            if (obj instanceof InputStream) {
                return d(v3f.g((InputStream) obj));
            }
            oq3.n(ih1.h(obj, "cannot parse "));
            return null;
        }
        try {
            DataInputStream dataInputStream3 = new DataInputStream(new ByteArrayInputStream((byte[]) obj));
            try {
                cv6 cv6VarD = d(dataInputStream3);
                if (dataInputStream3.available() != 0) {
                    throw new IOException("unexpected data found after LMS public key");
                }
                dataInputStream3.close();
                return cv6VarD;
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

    public final byte[] e() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        wu6.c(this.b.a, byteArrayOutputStream);
        wu6.c(this.c.a, byteArrayOutputStream);
        wu6.b(this.d, byteArrayOutputStream);
        wu6.b(this.e, byteArrayOutputStream);
        return byteArrayOutputStream.toByteArray();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && cv6.class == obj.getClass()) {
            cv6 cv6Var = (cv6) obj;
            if (this.b == cv6Var.b && this.c == cv6Var.c && Arrays.equals(this.d, cv6Var.d)) {
                return Arrays.equals(this.e, cv6Var.e);
            }
        }
        return false;
    }

    @Override // defpackage.hn4
    public final byte[] getEncoded() {
        return e();
    }

    public final int hashCode() {
        return hrd.n(this.e) + ((hrd.n(this.d) + ((this.c.hashCode() + (this.b.hashCode() * 31)) * 31)) * 31);
    }
}
