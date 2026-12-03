package defpackage;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class dv6 implements hn4 {
    public final int a;
    public final tu6 b;
    public final fv6 c;
    public final byte[][] d;

    public dv6(int i, tu6 tu6Var, fv6 fv6Var, byte[][] bArr) {
        this.a = i;
        this.b = tu6Var;
        this.c = fv6Var;
        this.d = bArr;
    }

    public static dv6 a(Object obj) throws Throwable {
        if (obj instanceof dv6) {
            return (dv6) obj;
        }
        DataInputStream dataInputStream = null;
        if (obj instanceof DataInputStream) {
            DataInputStream dataInputStream2 = (DataInputStream) obj;
            int i = dataInputStream2.readInt();
            tu6 tu6VarA = tu6.a(obj);
            int i2 = dataInputStream2.readInt();
            fv6 fv6Var = (fv6) fv6.e.get(Integer.valueOf(i2));
            if (fv6Var == null) {
                ms4.o(oe9.j(i2, "unknown LMS type code: "));
                return null;
            }
            int i3 = fv6Var.c;
            byte[][] bArr = new byte[i3][];
            for (int i4 = 0; i4 < i3; i4++) {
                byte[] bArr2 = new byte[fv6Var.b];
                bArr[i4] = bArr2;
                dataInputStream2.readFully(bArr2);
            }
            return new dv6(i, tu6VarA, fv6Var, bArr);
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
                dv6 dv6VarA = a(dataInputStream3);
                if (dataInputStream3.available() != 0) {
                    throw new IOException("unexpected data found after LMS signature");
                }
                dataInputStream3.close();
                return dv6VarA;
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
        if (obj != null && dv6.class == obj.getClass()) {
            dv6 dv6Var = (dv6) obj;
            if (this.a == dv6Var.a) {
                tu6 tu6Var = dv6Var.b;
                tu6 tu6Var2 = this.b;
                if (tu6Var2 == null ? tu6Var == null : tu6Var2.equals(tu6Var)) {
                    if (this.c != dv6Var.c) {
                        return false;
                    }
                    return Arrays.deepEquals(this.d, dv6Var.d);
                }
            }
        }
        return false;
    }

    @Override // defpackage.hn4
    public final byte[] getEncoded() {
        pm7 pm7Var = new pm7(16);
        ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream) pm7Var.a;
        pm7Var.Z(this.a);
        pm7Var.I(this.b.getEncoded());
        pm7Var.Z(this.c.a);
        try {
            for (byte[] bArr : this.d) {
                byteArrayOutputStream.write(bArr);
            }
            return byteArrayOutputStream.toByteArray();
        } catch (Exception e) {
            lb8.p(e.getMessage(), e);
            return null;
        }
    }

    public final int hashCode() {
        int i = this.a * 31;
        tu6 tu6Var = this.b;
        return Arrays.deepHashCode(this.d) + ((this.c.hashCode() + ((i + (tu6Var != null ? tu6Var.hashCode() : 0)) * 31)) * 31);
    }
}
