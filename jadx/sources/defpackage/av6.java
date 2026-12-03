package defpackage;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.WeakHashMap;
import javax.security.auth.Destroyable;

/* JADX INFO: loaded from: classes2.dex */
public final class av6 extends wu6 implements Destroyable {
    public static final yu6[] A1;
    public static final yu6 z1;
    public final int X;
    public int Y;
    public volatile boolean Z;
    public final byte[] b;
    public final gv6 c;
    public final su6 d;
    public final int e;
    public final byte[] f;
    public final WeakHashMap g;
    public cv6 y1;

    static {
        yu6 yu6Var = new yu6(1);
        z1 = yu6Var;
        yu6[] yu6VarArr = new yu6[64];
        A1 = yu6VarArr;
        yu6VarArr[1] = yu6Var;
        int i = 2;
        while (true) {
            yu6[] yu6VarArr2 = A1;
            if (i >= yu6VarArr2.length) {
                return;
            }
            yu6VarArr2[i] = new yu6(i);
            i++;
        }
    }

    public av6(gv6 gv6Var, su6 su6Var, int i, byte[] bArr, int i2, byte[] bArr2) {
        super(true);
        int i3 = gv6Var.c;
        int i4 = gv6Var.b;
        if (bArr == null || bArr.length != 16) {
            oq3.n("LMS key identifier I must be 16 bytes");
            throw null;
        }
        if (bArr2.length < i4) {
            oq3.n(oe9.j(i4, "master secret is less than "));
            throw null;
        }
        int i5 = 1 << i3;
        if (i < 0 || i2 < 0 || i2 > i5 || i > i2) {
            x21.h(i5, ch0.n("LMS private key q/maxQ out of range: q=", i, " maxQ=", i2, " 2^h="));
            throw null;
        }
        this.c = gv6Var;
        this.d = su6Var;
        this.Y = i;
        this.b = hrd.e(bArr);
        this.e = i2;
        this.f = hrd.e(bArr2);
        this.X = 1 << (i3 + 1);
        this.g = new WeakHashMap();
    }

    public static av6 j(Object obj) throws Throwable {
        if (obj instanceof av6) {
            return (av6) obj;
        }
        if (obj instanceof DataInputStream) {
            DataInputStream dataInputStream = (DataInputStream) obj;
            av6 av6VarL = l(dataInputStream);
            if (dataInputStream.available() > 0) {
                m(dataInputStream, av6VarL);
            }
            return av6VarL;
        }
        DataInputStream dataInputStream2 = null;
        if (!(obj instanceof byte[])) {
            if (obj instanceof InputStream) {
                return j(v3f.g((InputStream) obj));
            }
            oq3.n(ih1.h(obj, "cannot parse "));
            return null;
        }
        try {
            DataInputStream dataInputStream3 = new DataInputStream(new ByteArrayInputStream((byte[]) obj));
            try {
                av6 av6VarJ = j(dataInputStream3);
                dataInputStream3.close();
                return av6VarJ;
            } catch (Throwable th) {
                th = th;
                dataInputStream2 = dataInputStream3;
                if (dataInputStream2 != null) {
                    dataInputStream2.close();
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static av6 l(DataInputStream dataInputStream) throws IOException {
        if (dataInputStream.readInt() != 0) {
            ms4.o("expected version 0 lms private key");
            return null;
        }
        int i = dataInputStream.readInt();
        gv6 gv6Var = (gv6) gv6.e.get(Integer.valueOf(i));
        if (gv6Var == null) {
            ms4.o(oe9.j(i, "unknown LMS type code: "));
            return null;
        }
        int i2 = gv6Var.b;
        int i3 = dataInputStream.readInt();
        su6 su6Var = (su6) su6.g.get(Integer.valueOf(i3));
        if (su6Var == null) {
            ms4.o(oe9.j(i3, "unknown LM-OTS type code: "));
            return null;
        }
        byte[] bArr = new byte[16];
        dataInputStream.readFully(bArr);
        int i4 = dataInputStream.readInt();
        int i5 = dataInputStream.readInt();
        int i6 = 1 << gv6Var.c;
        if (i4 < 0 || i5 < 0 || i5 > i6 || i4 > i5) {
            StringBuilder sbN = ch0.n("LMS private key q/maxQ out of range: q=", i4, " maxQ=", i5, " 2^h=");
            sbN.append(i6);
            throw new IOException(sbN.toString());
        }
        int i7 = dataInputStream.readInt();
        if (i7 < i2) {
            ms4.o(qq6.h("secret length less than ", i2, i7, ": "));
            return null;
        }
        if (i7 > dataInputStream.available()) {
            ms4.a(dataInputStream.available(), "secret length exceeded ");
            return null;
        }
        byte[] bArr2 = new byte[i7];
        dataInputStream.readFully(bArr2);
        return new av6(gv6Var, su6Var, i4, bArr, i5, bArr2);
    }

    public static void m(DataInputStream dataInputStream, av6 av6Var) throws IOException {
        int i = dataInputStream.readInt();
        if (i < 0 || i >= 64) {
            ms4.o(oe9.j(i, "tree cache node count out of range: "));
            return;
        }
        if (i != 0 && (i < 3 || ((i + 1) & i) != 0)) {
            ms4.o(oe9.j(i, "tree cache node count is not a complete top of tree: "));
            return;
        }
        int i2 = av6Var.c.b;
        if (((long) i) * ((long) i2) > dataInputStream.available()) {
            ms4.a(dataInputStream.available(), "tree cache length exceeded ");
            return;
        }
        int i3 = i + 1;
        byte[][] bArr = new byte[i3][];
        for (int i4 = 1; i4 <= i; i4++) {
            byte[] bArr2 = new byte[i2];
            bArr[i4] = bArr2;
            dataInputStream.readFully(bArr2);
        }
        gv6 gv6Var = av6Var.c;
        int i5 = 1 << gv6Var.c;
        z64 z64VarA = cof.a(gv6Var.d, gv6Var.b);
        for (int i6 = 1; i6 < i5; i6++) {
            int i7 = i6 * 2;
            int i8 = i7 + 1;
            if (i8 > i) {
                break;
            }
            byte[] bArr3 = av6Var.b;
            byte[] bArr4 = bArr[i7];
            byte[] bArr5 = bArr[i8];
            z64VarA.update(bArr3, 0, bArr3.length);
            y8f.h(i6, z64VarA);
            z64VarA.c((byte) -125);
            z64VarA.c((byte) -125);
            z64VarA.update(bArr4, 0, bArr4.length);
            z64VarA.update(bArr5, 0, bArr5.length);
            byte[] bArr6 = new byte[z64VarA.f()];
            z64VarA.a(bArr6, 0);
            if (!Arrays.equals(bArr6, bArr[i6])) {
                ms4.o(oe9.j(i6, "LMS private key tree cache inconsistent at node "));
                return;
            }
        }
        synchronized (av6Var.g) {
            for (int i9 = 1; i9 < i3; i9++) {
                try {
                    byte[] bArr7 = bArr[i9];
                    if (bArr7 != null) {
                        av6Var.g.put(A1[i9], bArr7);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final byte[] d(int i) {
        byte[] bArr;
        gv6 gv6Var = this.c;
        z64 z64VarA = cof.a(gv6Var.d, gv6Var.b);
        int i2 = 1 << gv6Var.c;
        byte[] bArr2 = this.b;
        if (i < i2) {
            int i3 = i * 2;
            byte[] bArrG = g(i3);
            byte[] bArrG2 = g(i3 + 1);
            z64VarA.update(bArr2, 0, bArr2.length);
            y8f.h(i, z64VarA);
            z64VarA.c((byte) -125);
            z64VarA.c((byte) -125);
            z64VarA.update(bArrG, 0, bArrG.length);
            z64VarA.update(bArrG2, 0, bArrG2.length);
            byte[] bArr3 = new byte[z64VarA.f()];
            z64VarA.a(bArr3, 0);
            return bArr3;
        }
        e();
        su6 su6Var = this.d;
        int i4 = su6Var.b;
        m0 m0Var = su6Var.f;
        int i5 = i - i2;
        z64 z64VarA2 = cof.a(m0Var, i4);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(bArr2);
            byte b = (byte) (i5 >>> 24);
            byteArrayOutputStream.write(b);
            byte b2 = (byte) (i5 >>> 16);
            byteArrayOutputStream.write(b2);
            byte b3 = (byte) (i5 >>> 8);
            byteArrayOutputStream.write(b3);
            bArr = null;
            byte b4 = (byte) i5;
            byteArrayOutputStream.write(b4);
            byteArrayOutputStream.write(-128);
            byteArrayOutputStream.write(-128);
            while (byteArrayOutputStream.size() < 22) {
                byteArrayOutputStream.write(0);
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            z64VarA2.update(byteArray, 0, byteArray.length);
            z64 z64VarA3 = cof.a(m0Var, i4);
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            try {
                byteArrayOutputStream2.write(bArr2);
                byteArrayOutputStream2.write(b);
                byteArrayOutputStream2.write(b2);
                byteArrayOutputStream2.write(b3);
                byteArrayOutputStream2.write(b4);
                int iF = z64VarA3.f() + 23;
                while (byteArrayOutputStream2.size() < iF) {
                    byteArrayOutputStream2.write(0);
                }
                byte[] byteArray2 = byteArrayOutputStream2.toByteArray();
                eqa eqaVar = new eqa(bArr2, this.f, cof.a(m0Var, i4), 1);
                eqaVar.e = i5;
                eqaVar.f = 0;
                int i6 = su6Var.d;
                int i7 = (1 << su6Var.c) - 1;
                int i8 = 0;
                while (i8 < i6) {
                    eqaVar.a(23, i8 < i6 + (-1), byteArray2);
                    eof.k((short) i8, byteArray2, 20);
                    for (int i9 = 0; i9 < i7; i9++) {
                        byteArray2[22] = (byte) i9;
                        z64VarA3.update(byteArray2, 0, byteArray2.length);
                        z64VarA3.a(byteArray2, 23);
                    }
                    z64VarA2.update(byteArray2, 23, i4);
                    i8++;
                }
                int iF2 = z64VarA2.f();
                byte[] bArr4 = new byte[iF2];
                z64VarA2.a(bArr4, 0);
                z64VarA.update(bArr2, 0, bArr2.length);
                y8f.h(i, z64VarA);
                z64VarA.c((byte) -126);
                z64VarA.c((byte) -126);
                z64VarA.update(bArr4, 0, iF2);
                byte[] bArr5 = new byte[z64VarA.f()];
                z64VarA.a(bArr5, 0);
                return bArr5;
            } catch (Exception e) {
                e = e;
                lb8.p(e.getMessage(), e);
                return bArr;
            }
        } catch (Exception e2) {
            e = e2;
            bArr = null;
        }
    }

    @Override // javax.security.auth.Destroyable
    public final synchronized void destroy() {
        if (!this.Z) {
            this.Z = true;
            hrd.d(this.f);
        }
    }

    public final void e() {
        if (this.Z) {
            oq3.j("key destroyed");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || av6.class != obj.getClass()) {
            return false;
        }
        av6 av6Var = (av6) obj;
        return !this.Z && !av6Var.Z && i() == av6Var.i() && this.e == av6Var.e && Arrays.equals(this.b, av6Var.b) && kmf.b(this.c, av6Var.c) && kmf.b(this.d, av6Var.d) && hrd.k(this.f, av6Var.f);
    }

    public final byte[] g(int i) {
        if (i < this.X) {
            return h(i < 64 ? A1[i] : new yu6(i));
        }
        return d(i);
    }

    @Override // defpackage.hn4
    public final byte[] getEncoded() {
        e();
        int i = i();
        int iMin = Math.min(64, this.X);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        wu6.c(0, byteArrayOutputStream);
        wu6.c(this.c.a, byteArrayOutputStream);
        wu6.c(this.d.a, byteArrayOutputStream);
        wu6.b(this.b, byteArrayOutputStream);
        wu6.c(i, byteArrayOutputStream);
        wu6.c(this.e, byteArrayOutputStream);
        byte[] bArr = this.f;
        wu6.c(bArr.length, byteArrayOutputStream);
        byteArrayOutputStream.write(bArr, 0, bArr.length);
        wu6.c(iMin - 1, byteArrayOutputStream);
        for (int i2 = 1; i2 < iMin; i2++) {
            byte[] bArrG = g(i2);
            byteArrayOutputStream.write(bArrG, 0, bArrG.length);
        }
        return byteArrayOutputStream.toByteArray();
    }

    public final byte[] h(yu6 yu6Var) {
        synchronized (this.g) {
            try {
                byte[] bArr = (byte[]) this.g.get(yu6Var);
                if (bArr != null) {
                    return bArr;
                }
                byte[] bArrD = d(yu6Var.a);
                this.g.put(yu6Var, bArrD);
                return bArrD;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final int hashCode() {
        return hrd.n(this.b) + ((((this.d.hashCode() + (this.c.hashCode() * 31)) * 31) + this.e) * 31);
    }

    public final synchronized int i() {
        return this.Y;
    }

    @Override // javax.security.auth.Destroyable
    public final boolean isDestroyed() {
        return this.Z;
    }

    public final cv6 k() {
        cv6 cv6Var;
        synchronized (this) {
            try {
                cv6Var = this.y1;
                if (cv6Var == null) {
                    cv6Var = new cv6(this.c, this.d, h(z1), this.b);
                    this.y1 = cv6Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return cv6Var;
    }

    public final synchronized av6 n(int i) {
        int i2;
        i2 = 1 << this.c.c;
        if (i < 0 || i > i2) {
            throw new IllegalArgumentException("LMS private key q out of range: q=" + i + " 2^h=" + i2);
        }
        return new av6(this, i, i2, this.X);
    }

    public av6(av6 av6Var, int i, int i2, int i3) {
        super(true);
        this.c = av6Var.c;
        this.d = av6Var.d;
        this.Y = i;
        this.b = av6Var.b;
        this.e = i2;
        this.f = av6Var.f;
        this.X = i3;
        this.g = av6Var.g;
        this.y1 = av6Var.y1;
    }
}
