package defpackage;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class gd3 extends InputStream {
    public final w0 a;
    public boolean b = true;
    public int c = 0;
    public y d;
    public InputStream e;

    public gd3(w0 w0Var) {
        this.a = w0Var;
    }

    public final y a() throws IOException {
        w0 w0Var = this.a;
        int i = ((p37) w0Var.d).read();
        a0 a0VarV = i < 0 ? null : w0Var.v(i);
        if (a0VarV == null) {
            return null;
        }
        if (!(a0VarV instanceof y)) {
            ms4.p(a0VarV.getClass(), "unknown object encountered: ");
            return null;
        }
        if (this.c == 0) {
            return (y) a0VarV;
        }
        ms4.o("only the last nested bitstring can have padding");
        return null;
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i, int i2) throws IOException {
        int i3 = 0;
        if (this.e == null) {
            if (!this.b) {
                return -1;
            }
            y yVarA = a();
            this.d = yVarA;
            if (yVarA == null) {
                return -1;
            }
            this.b = false;
            this.e = yVarA.f();
        }
        while (true) {
            int i4 = this.e.read(bArr, i + i3, i2 - i3);
            if (i4 >= 0) {
                i3 += i4;
                if (i3 == i2) {
                    return i3;
                }
            } else {
                this.c = this.d.h();
                y yVarA2 = a();
                this.d = yVarA2;
                if (yVarA2 == null) {
                    this.e = null;
                    if (i3 < 1) {
                        return -1;
                    }
                    return i3;
                }
                this.e = yVarA2.f();
            }
        }
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        if (this.e == null) {
            if (this.b) {
                y yVarA = a();
                this.d = yVarA;
                if (yVarA != null) {
                    this.b = false;
                    this.e = yVarA.f();
                }
            }
            return -1;
        }
        while (true) {
            int i = this.e.read();
            if (i >= 0) {
                return i;
            }
            this.c = this.d.h();
            y yVarA2 = a();
            this.d = yVarA2;
            if (yVarA2 == null) {
                this.e = null;
                return -1;
            }
            this.e = yVarA2.f();
        }
    }
}
