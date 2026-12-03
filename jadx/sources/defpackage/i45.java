package defpackage;

import androidx.media3.common.ParserException;
import androidx.media3.common.b;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class i45 implements iw4 {
    public final os8 a = new os8(4);
    public final os8 b = new os8(9);
    public final os8 c = new os8(11);
    public final os8 d = new os8();
    public final wha e;
    public kw4 f;
    public int g;
    public boolean h;
    public long i;
    public int j;
    public int k;
    public int l;
    public long m;
    public boolean n;
    public sf0 o;
    public nrc p;

    public i45() {
        wha whaVar = new wha(new v74());
        whaVar.b = -9223372036854775807L;
        whaVar.c = new long[0];
        whaVar.d = new long[0];
        this.e = whaVar;
        this.g = 1;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:144:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:145:0x03c5  */
    /* JADX WARN: Code duplicated, block: B:184:0x03d1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:194:0x0009 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x017f  */
    /* JADX WARN: Code duplicated, block: B:58:0x0187  */
    /* JADX WARN: Code duplicated, block: B:94:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:99:0x02c6  */
    @Override // defpackage.iw4
    public final int a(jw4 jw4Var, q15 q15Var) throws ParserException {
        long j;
        long j2;
        int i;
        boolean z;
        boolean z2;
        long j3;
        int i2;
        this.f.getClass();
        while (true) {
            int i3 = this.g;
            boolean z3 = true;
            if (i3 == 1) {
                os8 os8Var = this.b;
                if (!jw4Var.e(os8Var.a, 0, 9, true)) {
                    return -1;
                }
                os8Var.M(0);
                os8Var.N(4);
                int iZ = os8Var.z();
                boolean z4 = (iZ & 4) != 0;
                boolean z5 = (iZ & 1) != 0;
                if (z4 && this.o == null) {
                    this.o = new sf0(this.f.v(8, 1));
                }
                if (z5 && this.p == null) {
                    i2 = 2;
                    this.p = new nrc(this.f.v(9, 2));
                } else {
                    i2 = 2;
                }
                this.f.n();
                this.j = os8Var.m() - 5;
                this.g = i2;
            } else if (i3 == 2) {
                jw4Var.u(this.j);
                this.j = 0;
                this.g = 3;
            } else if (i3 == 3) {
                os8 os8Var2 = this.c;
                if (!jw4Var.e(os8Var2.a, 0, 11, true)) {
                    return -1;
                }
                os8Var2.M(0);
                this.k = os8Var2.z();
                this.l = os8Var2.C();
                this.m = os8Var2.C();
                this.m = (((long) (os8Var2.z() << 24)) | this.m) * 1000;
                os8Var2.N(3);
                this.g = 4;
            } else {
                if (i3 != 4) {
                    g8a.p();
                    return 0;
                }
                boolean z6 = this.h;
                wha whaVar = this.e;
                if (z6) {
                    j = this.i + this.m;
                } else {
                    if (whaVar.b == -9223372036854775807L) {
                        j2 = 0;
                    } else {
                        j = this.m;
                    }
                    i = this.k;
                    if (i == 8 || this.o == null) {
                        int i4 = 4;
                        if (i != 9 && this.p != null) {
                            if (!this.n) {
                                this.f.y(new cl0(-9223372036854775807L));
                                this.n = true;
                            }
                            nrc nrcVar = this.p;
                            os8 os8VarF = f(jw4Var);
                            nrcVar.getClass();
                            int iZ2 = os8VarF.z();
                            int i5 = (iZ2 >> 4) & 15;
                            int i6 = iZ2 & 15;
                            if (i6 != 7) {
                                final String strJ = oe9.j(i6, "Video format not supported: ");
                                throw new ParserException(strJ) { // from class: androidx.media3.extractor.flv.TagPayloadReader$UnsupportedFormatException
                                };
                            }
                            nrcVar.g = i5;
                            if (i5 != 5) {
                                os8 os8Var3 = nrcVar.b;
                                ibc ibcVar = (ibc) nrcVar.a;
                                os8 os8Var4 = nrcVar.c;
                                int iZ3 = os8VarF.z();
                                os8VarF.f(3);
                                byte[] bArr = os8VarF.a;
                                int i7 = os8VarF.b;
                                int i8 = i7 + 1;
                                os8VarF.b = i8;
                                int i9 = ((bArr[i7] & 255) << 24) >> 8;
                                int i10 = i7 + 2;
                                os8VarF.b = i10;
                                int i11 = ((bArr[i8] & 255) << 8) | i9;
                                os8VarF.b = i7 + 3;
                                long j4 = (((long) (i11 | (bArr[i10] & 255))) * 1000) + j2;
                                if (iZ3 != 0 || nrcVar.e) {
                                    if (iZ3 == 1 && nrcVar.e) {
                                        int i12 = nrcVar.g == 1 ? 1 : 0;
                                        if (nrcVar.f || i12 != 0) {
                                            byte[] bArr2 = os8Var4.a;
                                            bArr2[0] = 0;
                                            bArr2[1] = 0;
                                            bArr2[2] = 0;
                                            int i13 = 4 - nrcVar.d;
                                            int i14 = 0;
                                            while (os8VarF.a() > 0) {
                                                os8VarF.k(os8Var4.a, i13, nrcVar.d);
                                                os8Var4.M(0);
                                                int iD = os8Var4.D();
                                                os8Var3.M(0);
                                                ibcVar.e(i4, os8Var3);
                                                ibcVar.e(iD, os8VarF);
                                                i14 = i14 + 4 + iD;
                                                i4 = 4;
                                            }
                                            ((ibc) nrcVar.a).a(j4, i12, i14, 0, null);
                                            nrcVar.f = true;
                                            z2 = true;
                                        }
                                    }
                                    z = z2;
                                    z3 = true;
                                } else {
                                    byte[] bArr3 = new byte[os8VarF.a()];
                                    os8 os8Var5 = new os8(bArr3);
                                    os8VarF.k(bArr3, 0, os8VarF.a());
                                    zk0 zk0VarA = zk0.a(os8Var5);
                                    nrcVar.d = zk0VarA.b;
                                    e75 e75Var = new e75();
                                    e75Var.n = vy7.l("video/x-flv");
                                    e75Var.o = vy7.l("video/avc");
                                    e75Var.k = zk0VarA.l;
                                    e75Var.v = zk0VarA.c;
                                    e75Var.w = zk0VarA.d;
                                    e75Var.D = zk0VarA.k;
                                    e75Var.r = zk0VarA.a;
                                    ibcVar.g(new b(e75Var));
                                    nrcVar.e = true;
                                }
                                z2 = false;
                                if (z2) {
                                }
                                z3 = true;
                            }
                        } else if (i == 18 || this.n) {
                            jw4Var.u(this.l);
                            z = false;
                            z3 = false;
                        } else {
                            os8 os8VarF2 = f(jw4Var);
                            if (os8VarF2.z() == 2 && "onMetaData".equals(wha.C0(os8VarF2)) && os8VarF2.a() != 0 && os8VarF2.z() == 8) {
                                HashMap mapB0 = wha.B0(os8VarF2);
                                Object obj = mapB0.get("duration");
                                if (obj instanceof Double) {
                                    double dDoubleValue = ((Double) obj).doubleValue();
                                    if (dDoubleValue > 0.0d) {
                                        whaVar.b = (long) (dDoubleValue * 1000000.0d);
                                    }
                                }
                                Object obj2 = mapB0.get("keyframes");
                                if (obj2 instanceof Map) {
                                    Map map = (Map) obj2;
                                    Object obj3 = map.get("filepositions");
                                    Object obj4 = map.get("times");
                                    if ((obj3 instanceof List) && (obj4 instanceof List)) {
                                        List list = (List) obj3;
                                        List list2 = (List) obj4;
                                        int size = list2.size();
                                        whaVar.c = new long[size];
                                        whaVar.d = new long[size];
                                        for (int i15 = 0; i15 < size; i15++) {
                                            Object obj5 = list.get(i15);
                                            Object obj6 = list2.get(i15);
                                            if (!(obj6 instanceof Double) || !(obj5 instanceof Double)) {
                                                whaVar.c = new long[0];
                                                whaVar.d = new long[0];
                                                break;
                                            }
                                            whaVar.c[i15] = (long) (((Double) obj6).doubleValue() * 1000000.0d);
                                            whaVar.d[i15] = ((Double) obj5).longValue();
                                        }
                                    }
                                }
                            }
                            long j5 = whaVar.b;
                            if (j5 != -9223372036854775807L) {
                                this.f.y(new h76(j5, whaVar.d, whaVar.c));
                                this.n = true;
                            }
                        }
                        z3 = true;
                    } else {
                        if (!this.n) {
                            this.f.y(new cl0(-9223372036854775807L));
                            this.n = true;
                        }
                        sf0 sf0Var = this.o;
                        os8 os8VarF3 = f(jw4Var);
                        ibc ibcVar2 = (ibc) sf0Var.a;
                        if (sf0Var.b) {
                            os8VarF3.N(1);
                        } else {
                            int iZ4 = os8VarF3.z();
                            int i16 = (iZ4 >> 4) & 15;
                            sf0Var.d = i16;
                            if (i16 == 2) {
                                int i17 = sf0.e[(iZ4 >> 2) & 3];
                                e75 e75Var2 = new e75();
                                e75Var2.n = vy7.l("video/x-flv");
                                e75Var2.o = vy7.l("audio/mpeg");
                                e75Var2.I = 1;
                                e75Var2.K = i17;
                                ibcVar2.g(new b(e75Var2));
                                sf0Var.c = true;
                            } else if (i16 == 7 || i16 == 8) {
                                String str = i16 == 7 ? "audio/g711-alaw" : "audio/g711-mlaw";
                                e75 e75Var3 = new e75();
                                e75Var3.n = vy7.l("video/x-flv");
                                e75Var3.o = vy7.l(str);
                                e75Var3.I = 1;
                                e75Var3.K = 8000;
                                ibcVar2.g(new b(e75Var3));
                                sf0Var.c = true;
                            } else if (i16 != 10) {
                                final String str2 = "Audio format not supported: " + sf0Var.d;
                                throw new ParserException(str2) { // from class: androidx.media3.extractor.flv.TagPayloadReader$UnsupportedFormatException
                                };
                            }
                            sf0Var.b = true;
                        }
                        ibc ibcVar3 = (ibc) sf0Var.a;
                        if (sf0Var.d == 2) {
                            int iA = os8VarF3.a();
                            ibcVar3.e(iA, os8VarF3);
                            ((ibc) sf0Var.a).a(j2, 1, iA, 0, null);
                        } else {
                            int iZ5 = os8VarF3.z();
                            if (iZ5 == 0 && !sf0Var.c) {
                                int iA2 = os8VarF3.a();
                                byte[] bArr4 = new byte[iA2];
                                os8VarF3.k(bArr4, 0, iA2);
                                z0 z0VarG = ol.g(new rn1(bArr4, iA2), false);
                                e75 e75Var4 = new e75();
                                e75Var4.n = vy7.l("video/x-flv");
                                e75Var4.o = vy7.l("audio/mp4a-latm");
                                e75Var4.k = z0VarG.c;
                                e75Var4.I = z0VarG.b;
                                e75Var4.K = z0VarG.a;
                                e75Var4.r = Collections.singletonList(bArr4);
                                ibcVar3.g(new b(e75Var4));
                                sf0Var.c = true;
                            } else if (sf0Var.d != 10 || iZ5 == 1) {
                                int iA3 = os8VarF3.a();
                                ibcVar3.e(iA3, os8VarF3);
                                ((ibc) sf0Var.a).a(j2, 1, iA3, 0, null);
                            }
                            z = false;
                        }
                        z = true;
                    }
                    if (!this.h && z) {
                        this.h = true;
                        if (whaVar.b == -9223372036854775807L) {
                            j3 = -this.m;
                        } else {
                            j3 = 0;
                        }
                        this.i = j3;
                    }
                    this.j = 4;
                    this.g = 2;
                    if (z3) {
                        return 0;
                    }
                }
                j2 = j;
                i = this.k;
                if (i == 8) {
                    int i18 = 4;
                    if (i != 9) {
                        if (i == 18) {
                        }
                        jw4Var.u(this.l);
                        z = false;
                        z3 = false;
                    } else {
                        if (i == 18) {
                        }
                        jw4Var.u(this.l);
                        z = false;
                        z3 = false;
                    }
                } else {
                    int i19 = 4;
                    if (i != 9) {
                        if (i == 18) {
                        }
                        jw4Var.u(this.l);
                        z = false;
                        z3 = false;
                    } else {
                        if (i == 18) {
                        }
                        jw4Var.u(this.l);
                        z = false;
                        z3 = false;
                    }
                }
                if (!this.h) {
                    this.h = true;
                    if (whaVar.b == -9223372036854775807L) {
                        j3 = -this.m;
                    } else {
                        j3 = 0;
                    }
                    this.i = j3;
                }
                this.j = 4;
                this.g = 2;
                if (z3) {
                    return 0;
                }
            }
        }
    }

    @Override // defpackage.iw4
    public final boolean b(jw4 jw4Var) {
        os8 os8Var = this.a;
        et3 et3Var = (et3) jw4Var;
        et3Var.i(os8Var.a, 0, 3, false);
        os8Var.M(0);
        if (os8Var.C() == 4607062) {
            et3Var.i(os8Var.a, 0, 2, false);
            os8Var.M(0);
            if ((os8Var.G() & 250) == 0) {
                et3Var.i(os8Var.a, 0, 4, false);
                os8Var.M(0);
                int iM = os8Var.m();
                et3Var.f = 0;
                et3Var.x(iM, false);
                et3Var.i(os8Var.a, 0, 4, false);
                os8Var.M(0);
                if (os8Var.m() == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // defpackage.iw4
    public final void c(long j, long j2) {
        if (j == 0) {
            this.g = 1;
            this.h = false;
        } else {
            this.g = 3;
        }
        this.j = 0;
    }

    @Override // defpackage.iw4
    public final void e(kw4 kw4Var) {
        this.f = kw4Var;
    }

    public final os8 f(jw4 jw4Var) {
        int i = this.l;
        os8 os8Var = this.d;
        byte[] bArr = os8Var.a;
        if (i > bArr.length) {
            os8Var.K(new byte[Math.max(bArr.length * 2, i)], 0);
        } else {
            os8Var.M(0);
        }
        os8Var.L(this.l);
        jw4Var.readFully(os8Var.a, 0, this.l);
        return os8Var;
    }

    @Override // defpackage.iw4
    public final void release() {
    }
}
