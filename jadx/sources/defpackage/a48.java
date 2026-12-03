package defpackage;

import androidx.media3.common.b;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class a48 implements mk4 {
    public final os8 a;
    public final b48 b;
    public final String c;
    public final int d;
    public final String e;
    public ibc f;
    public String g;
    public int h = 0;
    public int i;
    public boolean j;
    public boolean k;
    public long l;
    public int m;
    public long n;

    public a48(String str, int i, String str2) {
        os8 os8Var = new os8(4);
        this.a = os8Var;
        os8Var.a[0] = -1;
        this.b = new b48();
        this.n = -9223372036854775807L;
        this.c = str;
        this.d = i;
        this.e = str2;
    }

    @Override // defpackage.mk4
    public final void a(os8 os8Var) {
        this.f.getClass();
        while (os8Var.a() > 0) {
            int i = this.h;
            os8 os8Var2 = this.a;
            if (i == 0) {
                byte[] bArr = os8Var.a;
                int i2 = os8Var.b;
                int i3 = os8Var.c;
                while (true) {
                    if (i2 >= i3) {
                        os8Var.M(i3);
                        break;
                    }
                    byte b = bArr[i2];
                    boolean z = (b & 255) == 255;
                    boolean z2 = this.k && (b & 224) == 224;
                    this.k = z;
                    if (z2) {
                        os8Var.M(i2 + 1);
                        this.k = false;
                        os8Var2.a[1] = bArr[i2];
                        this.i = 2;
                        this.h = 1;
                        break;
                    }
                    i2++;
                }
            } else if (i == 1) {
                int iMin = Math.min(os8Var.a(), 4 - this.i);
                os8Var.k(os8Var2.a, this.i, iMin);
                int i4 = this.i + iMin;
                this.i = i4;
                if (i4 >= 4) {
                    os8Var2.M(0);
                    int iM = os8Var2.m();
                    b48 b48Var = this.b;
                    if (b48Var.a(iM)) {
                        this.m = b48Var.b;
                        if (!this.j) {
                            this.l = (((long) b48Var.f) * 1000000) / ((long) b48Var.c);
                            e75 e75Var = new e75();
                            e75Var.a = this.g;
                            e75Var.n = vy7.l(this.e);
                            e75Var.o = vy7.l((String) b48Var.g);
                            e75Var.p = 4096;
                            e75Var.I = b48Var.d;
                            e75Var.K = b48Var.c;
                            e75Var.d = this.c;
                            e75Var.f = this.d;
                            this.f.g(new b(e75Var));
                            this.j = true;
                        }
                        os8Var2.M(0);
                        this.f.e(4, os8Var2);
                        this.h = 2;
                    } else {
                        this.i = 0;
                        this.h = 1;
                    }
                }
            } else {
                if (i != 2) {
                    g8a.p();
                    return;
                }
                int iMin2 = Math.min(os8Var.a(), this.m - this.i);
                this.f.e(iMin2, os8Var);
                int i5 = this.i + iMin2;
                this.i = i5;
                if (i5 >= this.m) {
                    crf.q(this.n != -9223372036854775807L);
                    this.f.a(this.n, 1, this.m, 0, null);
                    this.n += this.l;
                    this.i = 0;
                    this.h = 0;
                }
            }
        }
    }

    @Override // defpackage.mk4
    public final void b() {
        this.h = 0;
        this.i = 0;
        this.k = false;
        this.n = -9223372036854775807L;
    }

    @Override // defpackage.mk4
    public final void c(kw4 kw4Var, i3a i3aVar) {
        i3aVar.a();
        i3aVar.b();
        this.g = (String) i3aVar.e;
        i3aVar.b();
        this.f = kw4Var.v(i3aVar.c, 1);
    }

    @Override // defpackage.mk4
    public final void f(int i, long j) {
        this.n = j;
    }
}
