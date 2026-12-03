package defpackage;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class ev6 implements hn4 {
    public final int a;
    public final uu6 b;
    public final gv6 c;
    public final byte[][] d;

    public ev6(int i, uu6 uu6Var, gv6 gv6Var, byte[][] bArr) {
        this.a = i;
        this.b = uu6Var;
        this.c = gv6Var;
        this.d = bArr;
    }

    public static ev6 a(Object obj) throws Throwable {
        if (obj instanceof ev6) {
            return (ev6) obj;
        }
        DataInputStream dataInputStream = null;
        if (obj instanceof DataInputStream) {
            DataInputStream dataInputStream2 = (DataInputStream) obj;
            int i = dataInputStream2.readInt();
            uu6 uu6VarA = uu6.a(obj);
            int i2 = dataInputStream2.readInt();
            gv6 gv6Var = (gv6) gv6.e.get(Integer.valueOf(i2));
            if (gv6Var == null) {
                ms4.o(oe9.j(i2, "unknown LMS type code: "));
                return null;
            }
            int i3 = gv6Var.c;
            byte[][] bArr = new byte[i3][];
            for (int i4 = 0; i4 < i3; i4++) {
                byte[] bArr2 = new byte[gv6Var.b];
                bArr[i4] = bArr2;
                dataInputStream2.readFully(bArr2);
            }
            return new ev6(i, uu6VarA, gv6Var, bArr);
        }
        if (!(obj instanceof byte[])) {
            if (obj instanceof InputStream) {
                return a(v3f.g((InputStream) obj));
            }
            oq3.n(ih1.h(obj, "cannot parse "));
            return null;
        }
        try {
            DataInputStream dataInputStream3 = new DataInputStream(new ByteArrayInputStream((byte[]) obj));
            try {
                ev6 ev6VarA = a(dataInputStream3);
                if (dataInputStream3.available() != 0) {
                    throw new IOException("unexpected data found after LMS signature");
                }
                dataInputStream3.close();
                return ev6VarA;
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

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ev6.class == obj.getClass()) {
            ev6 ev6Var = (ev6) obj;
            if (this.a == ev6Var.a) {
                uu6 uu6Var = ev6Var.b;
                uu6 uu6Var2 = this.b;
                if (uu6Var2 == null ? uu6Var == null : uu6Var2.equals(uu6Var)) {
                    if (this.c != ev6Var.c) {
                        return false;
                    }
                    return Arrays.deepEquals(this.d, ev6Var.d);
                }
            }
        }
        return false;
    }

    @Override // defpackage.hn4
    public final byte[] getEncoded() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i = this.a;
        byteArrayOutputStream.write((byte) (i >>> 24));
        byteArrayOutputStream.write((byte) (i >>> 16));
        byteArrayOutputStream.write((byte) (i >>> 8));
        byteArrayOutputStream.write((byte) i);
        try {
            byteArrayOutputStream.write(this.b.getEncoded());
            int i2 = this.c.a;
            byteArrayOutputStream.write((byte) (i2 >>> 24));
            byteArrayOutputStream.write((byte) (i2 >>> 16));
            byteArrayOutputStream.write((byte) (i2 >>> 8));
            byteArrayOutputStream.write((byte) i2);
            try {
                for (byte[] bArr : this.d) {
                    byteArrayOutputStream.write(bArr);
                }
                return byteArrayOutputStream.toByteArray();
            } catch (Exception e) {
                lb8.p(e.getMessage(), e);
                return null;
            }
        } catch (Exception e2) {
            lb8.p(e2.getMessage(), e2);
            return null;
        }
    }

    public final int hashCode() {
        int i = this.a * 31;
        uu6 uu6Var = this.b;
        return Arrays.deepHashCode(this.d) + ((this.c.hashCode() + ((i + (uu6Var != null ? uu6Var.hashCode() : 0)) * 31)) * 31);
    }
}
