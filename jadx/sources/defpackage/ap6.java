package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ap6 extends pp6 {
    public static final String[] A1 = new String[128];
    public final p21 Z;
    public String y1 = ":";
    public String z1;

    static {
        for (int i = 0; i <= 31; i++) {
            A1[i] = String.format("\\u%04x", Integer.valueOf(i));
        }
        String[] strArr = A1;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
    }

    public ap6(p21 p21Var) {
        if (p21Var == null) {
            s16.u("sink == null");
            throw null;
        }
        this.Z = p21Var;
        u(6);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x002b  */
    public static void n0(p21 p21Var, String str) {
        String str2;
        p21Var.writeByte(34);
        int length = str.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt < 128) {
                str2 = A1[cCharAt];
                if (str2 != null) {
                    if (i < i2) {
                        p21Var.V(i, i2, str);
                    }
                    p21Var.L(str2);
                    i = i2 + 1;
                }
            } else {
                if (cCharAt == 8232) {
                    str2 = "\\u2028";
                } else if (cCharAt == 8233) {
                    str2 = "\\u2029";
                }
                if (i < i2) {
                    p21Var.V(i, i2, str);
                }
                p21Var.L(str2);
                i = i2 + 1;
            }
        }
        if (i < length) {
            p21Var.V(i, length, str);
        }
        p21Var.writeByte(34);
    }

    @Override // defpackage.pp6
    public final pp6 B(double d) {
        if (!this.f && (Double.isNaN(d) || Double.isInfinite(d))) {
            throw new IllegalArgumentException("Numeric values must be finite, but was " + d);
        }
        if (this.X) {
            this.X = false;
            p(Double.toString(d));
            return this;
        }
        r0();
        N();
        this.Z.L(Double.toString(d));
        int[] iArr = this.d;
        int i = this.a - 1;
        iArr[i] = iArr[i] + 1;
        return this;
    }

    @Override // defpackage.pp6
    public final pp6 C(long j) {
        if (this.X) {
            this.X = false;
            p(Long.toString(j));
            return this;
        }
        r0();
        N();
        this.Z.L(Long.toString(j));
        int[] iArr = this.d;
        int i = this.a - 1;
        iArr[i] = iArr[i] + 1;
        return this;
    }

    @Override // defpackage.pp6
    public final pp6 D(Float f) {
        String string = f.toString();
        if (!this.f && (string.equals("-Infinity") || string.equals("Infinity") || string.equals("NaN"))) {
            ms4.m(f, "Numeric values must be finite, but was ");
            return null;
        }
        if (this.X) {
            this.X = false;
            p(string);
            return this;
        }
        r0();
        N();
        this.Z.L(string);
        int[] iArr = this.d;
        int i = this.a - 1;
        iArr[i] = iArr[i] + 1;
        return this;
    }

    @Override // defpackage.pp6
    public final pp6 J(String str) {
        if (str == null) {
            s();
            return this;
        }
        if (this.X) {
            this.X = false;
            p(str);
            return this;
        }
        r0();
        N();
        n0(this.Z, str);
        int[] iArr = this.d;
        int i = this.a - 1;
        iArr[i] = iArr[i] + 1;
        return this;
    }

    @Override // defpackage.pp6
    public final pp6 K(boolean z) {
        if (this.X) {
            oq3.j("Boolean cannot be used as a map key in JSON at path ".concat(l()));
            return null;
        }
        r0();
        N();
        this.Z.L(z ? "true" : "false");
        int[] iArr = this.d;
        int i = this.a - 1;
        iArr[i] = iArr[i] + 1;
        return this;
    }

    public final void N() {
        int iT = t();
        int i = 2;
        if (iT != 1) {
            p21 p21Var = this.Z;
            if (iT == 2) {
                p21Var.writeByte(44);
                f0();
            } else if (iT == 4) {
                p21Var.L(this.y1);
                i = 5;
            } else {
                if (iT == 9) {
                    oq3.j("Sink from valueSink() was not closed");
                    return;
                }
                if (iT != 6) {
                    if (iT != 7) {
                        oq3.j("Nesting problem.");
                        return;
                    } else if (!this.f) {
                        oq3.j("JSON must have only one top-level value.");
                        return;
                    }
                }
                i = 7;
            }
        } else {
            f0();
        }
        this.b[this.a - 1] = i;
    }

    @Override // defpackage.pp6
    public final pp6 a() {
        if (this.X) {
            oq3.j("Array cannot be used as a map key in JSON at path ".concat(l()));
            return null;
        }
        r0();
        g0(1, 2, '[');
        return this;
    }

    @Override // defpackage.pp6
    public final pp6 c() {
        if (this.X) {
            oq3.j("Object cannot be used as a map key in JSON at path ".concat(l()));
            return null;
        }
        r0();
        g0(3, 5, '{');
        return this;
    }

    public final void c0(int i, int i2, char c) {
        int iT = t();
        if (iT != i2 && iT != i) {
            oq3.j("Nesting problem.");
            return;
        }
        if (this.z1 != null) {
            lb8.v(this.z1, "Dangling name: ");
            return;
        }
        int i3 = this.a;
        int i4 = ~this.Y;
        if (i3 == i4) {
            this.Y = i4;
            return;
        }
        int i5 = i3 - 1;
        this.a = i5;
        this.c[i5] = null;
        int[] iArr = this.d;
        int i6 = i3 - 2;
        iArr[i6] = iArr[i6] + 1;
        if (iT == i2) {
            f0();
        }
        this.Z.writeByte(c);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.Z.close();
        int i = this.a;
        if (i > 1 || (i == 1 && this.b[i - 1] != 7)) {
            ms4.o("Incomplete document");
        } else {
            this.a = 0;
        }
    }

    public final void f0() {
        if (this.e == null) {
            return;
        }
        p21 p21Var = this.Z;
        p21Var.writeByte(10);
        int i = this.a;
        for (int i2 = 1; i2 < i; i2++) {
            p21Var.L(this.e);
        }
    }

    @Override // java.io.Flushable
    public final void flush() {
        if (this.a != 0) {
            this.Z.flush();
        } else {
            oq3.j("JsonWriter is closed.");
        }
    }

    public final void g0(int i, int i2, char c) {
        int i3;
        int i4 = this.a;
        int i5 = this.Y;
        if (i4 == i5 && ((i3 = this.b[i4 - 1]) == i || i3 == i2)) {
            this.Y = ~i5;
            return;
        }
        N();
        f();
        u(i);
        this.d[this.a - 1] = 0;
        this.Z.writeByte(c);
    }

    @Override // defpackage.pp6
    public final pp6 h() {
        c0(1, 2, ']');
        return this;
    }

    @Override // defpackage.pp6
    public final pp6 i() {
        this.X = false;
        c0(3, 5, '}');
        return this;
    }

    @Override // defpackage.pp6
    public final pp6 p(String str) {
        if (str == null) {
            s16.u("name == null");
            return null;
        }
        if (this.a == 0) {
            oq3.j("JsonWriter is closed.");
            return null;
        }
        int iT = t();
        if ((iT != 3 && iT != 5) || this.z1 != null || this.X) {
            oq3.j("Nesting problem.");
            return null;
        }
        this.z1 = str;
        this.c[this.a - 1] = str;
        return this;
    }

    public final void r0() {
        if (this.z1 != null) {
            int iT = t();
            p21 p21Var = this.Z;
            if (iT == 5) {
                p21Var.writeByte(44);
            } else if (iT != 3) {
                oq3.j("Nesting problem.");
                return;
            }
            f0();
            this.b[this.a - 1] = 4;
            n0(p21Var, this.z1);
            this.z1 = null;
        }
    }

    @Override // defpackage.pp6
    public final pp6 s() {
        if (this.X) {
            oq3.j("null cannot be used as a map key in JSON at path ".concat(l()));
            return null;
        }
        if (this.z1 != null) {
            if (!this.g) {
                this.z1 = null;
                return this;
            }
            r0();
        }
        N();
        this.Z.L("null");
        int[] iArr = this.d;
        int i = this.a - 1;
        iArr[i] = iArr[i] + 1;
        return this;
    }

    @Override // defpackage.pp6
    public final void z(String str) {
        super.z(str);
        this.y1 = !str.isEmpty() ? ": " : ":";
    }
}
