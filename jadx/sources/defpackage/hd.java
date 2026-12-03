package defpackage;

import androidx.media3.common.ParserException;
import java.io.EOFException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hd implements iw4 {
    public final int a;
    public final os8 d;
    public final rn1 e;
    public kw4 f;
    public long g;
    public boolean j;
    public boolean k;
    public boolean l;
    public final id b = new id(0, null, "audio/mp4a-latm", true);
    public final os8 c = new os8(2048);
    public int i = -1;
    public long h = -1;

    public hd(int i) {
        this.a = i;
        os8 os8Var = new os8(10);
        this.d = os8Var;
        byte[] bArr = os8Var.a;
        this.e = new rn1(bArr, bArr.length);
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:63:0x00fa  */
    @Override // defpackage.iw4
    public final int a(jw4 jw4Var, q15 q15Var) throws ParserException {
        id idVar;
        this.f.getClass();
        long length = jw4Var.getLength();
        int i = this.a;
        int i2 = -1;
        if ((i & 1) != 0 && length != -1) {
            rn1 rn1Var = this.e;
            os8 os8Var = this.d;
            if (!this.j) {
                this.i = -1;
                jw4Var.t();
                long j = 0;
                if (jw4Var.getPosition() == 0) {
                    f(jw4Var);
                }
                int i3 = 0;
                for (int i4 = 0; jw4Var.i(os8Var.a, i4, 2, true); i4 = 0) {
                    try {
                        os8Var.M(i4);
                        if (((os8Var.G() & 65526) == 65520 ? 1 : i4) == 0) {
                            i3 = i4;
                            break;
                        }
                        if (!jw4Var.i(os8Var.a, i4, 4, true)) {
                            break;
                        }
                        rn1Var.m(14);
                        int iG = rn1Var.g(13);
                        if (iG <= 6) {
                            this.j = true;
                            throw ParserException.a(null, "Malformed ADTS stream");
                        }
                        j += (long) iG;
                        i3++;
                        if (i3 == 1000 || !jw4Var.x(iG - 6, true)) {
                            break;
                            break;
                        }
                    } catch (EOFException unused) {
                    }
                }
                jw4Var.t();
                if (i3 > 0) {
                    this.i = (int) (j / ((long) i3));
                } else {
                    this.i = -1;
                }
                this.j = true;
            }
        }
        os8 os8Var2 = this.c;
        int i5 = jw4Var.read(os8Var2.a, 0, 2048);
        boolean z = i5 == -1;
        boolean z2 = this.l;
        id idVar2 = this.b;
        if (z2) {
            i2 = -1;
            idVar = idVar2;
        } else {
            boolean z3 = (i & 1) != 0 && this.i > 0;
            if (z3 && idVar2.s == -9223372036854775807L && !z) {
                i2 = -1;
                idVar = idVar2;
            } else {
                if (z3) {
                    long j2 = idVar2.s;
                    if (j2 != -9223372036854775807L) {
                        kw4 kw4Var = this.f;
                        int i6 = this.i;
                        idVar = idVar2;
                        kw4Var.y(new ic3(length, this.h, (int) ((((long) i6) * 8000000) / j2), i6, false, true));
                    } else {
                        idVar = idVar2;
                        this.f.y(new cl0(-9223372036854775807L));
                    }
                } else {
                    idVar = idVar2;
                    this.f.y(new cl0(-9223372036854775807L));
                }
                this.l = true;
            }
        }
        if (z) {
            return i2;
        }
        os8Var2.M(0);
        os8Var2.L(i5);
        if (!this.k) {
            idVar.u = this.g;
            this.k = true;
        }
        idVar.a(os8Var2);
        return 0;
    }

    @Override // defpackage.iw4
    public final boolean b(jw4 jw4Var) {
        int iF = f(jw4Var);
        int i = iF;
        int i2 = 0;
        int i3 = 0;
        do {
            os8 os8Var = this.d;
            et3 et3Var = (et3) jw4Var;
            et3Var.i(os8Var.a, 0, 2, false);
            os8Var.M(0);
            if ((os8Var.G() & 65526) == 65520) {
                i2++;
                if (i2 >= 4 && i3 > 188) {
                    return true;
                }
                et3Var.i(os8Var.a, 0, 4, false);
                rn1 rn1Var = this.e;
                rn1Var.m(14);
                int iG = rn1Var.g(13);
                if (iG <= 6) {
                    i++;
                    et3Var.f = 0;
                    et3Var.x(i, false);
                } else {
                    et3Var.x(iG - 6, false);
                    i3 += iG;
                }
            } else {
                i++;
                et3Var.f = 0;
                et3Var.x(i, false);
            }
            i2 = 0;
            i3 = 0;
        } while (i - iF < 8192);
        return false;
    }

    @Override // defpackage.iw4
    public final void c(long j, long j2) {
        this.k = false;
        this.b.b();
        this.g = j2;
    }

    @Override // defpackage.iw4
    public final void e(kw4 kw4Var) {
        this.f = kw4Var;
        this.b.c(kw4Var, new i3a(0, 1));
        kw4Var.n();
    }

    public final int f(jw4 jw4Var) {
        int i = 0;
        while (true) {
            os8 os8Var = this.d;
            jw4Var.B(os8Var.a, 0, 10);
            os8Var.M(0);
            if (os8Var.C() != 4801587) {
                break;
            }
            os8Var.N(3);
            int iY = os8Var.y();
            i += iY + 10;
            jw4Var.k(iY);
        }
        jw4Var.t();
        jw4Var.k(i);
        if (this.h == -1) {
            this.h = i;
        }
        return i;
    }

    @Override // defpackage.iw4
    public final void release() {
    }
}
