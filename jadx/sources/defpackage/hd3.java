package defpackage;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class hd3 extends InputStream {
    public final w0 a;
    public boolean b = true;
    public InputStream c;

    public hd3(w0 w0Var) {
        this.a = w0Var;
    }

    public final o0 a() throws IOException {
        w0 w0Var = this.a;
        int i = ((p37) w0Var.d).read();
        a0 a0VarV = i < 0 ? null : w0Var.v(i);
        if (a0VarV == null) {
            return null;
        }
        if (a0VarV instanceof o0) {
            return (o0) a0VarV;
        }
        ms4.p(a0VarV.getClass(), "unknown object encountered: ");
        return null;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        o0 o0VarA;
        int i3 = 0;
        if (this.c == null) {
            if (!this.b || (o0VarA = a()) == null) {
                return -1;
            }
            this.b = false;
            this.c = o0VarA.a();
        }
        while (true) {
            int i4 = this.c.read(bArr, i + i3, i2 - i3);
            if (i4 >= 0) {
                i3 += i4;
                if (i3 == i2) {
                    return i3;
                }
            } else {
                o0 o0VarA2 = a();
                if (o0VarA2 == null) {
                    this.c = null;
                    if (i3 < 1) {
                        return -1;
                    }
                    return i3;
                }
                this.c = o0VarA2.a();
            }
        }
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        o0 o0VarA;
        if (this.c == null) {
            if (!this.b || (o0VarA = a()) == null) {
                return -1;
            }
            this.b = false;
            this.c = o0VarA.a();
        }
        while (true) {
            int i = this.c.read();
            if (i >= 0) {
                return i;
            }
            o0 o0VarA2 = a();
            if (o0VarA2 == null) {
                this.c = null;
                return -1;
            }
            this.c = o0VarA2.a();
        }
    }
}
