package defpackage;

import androidx.media3.common.ParserException;
import androidx.media3.common.b;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class dl0 implements iw4 {
    public final os8 a;
    public final r4 b;
    public final boolean c;
    public final mm5 d;
    public int e;
    public kw4 f;
    public el0 g;
    public long h;
    public vr2[] i;
    public long j;
    public vr2 k;
    public int l;
    public long m;
    public long n;
    public int o;
    public boolean p;

    public dl0(int i, mm5 mm5Var) {
        this.d = mm5Var;
        this.c = (i & 1) == 0;
        this.a = new os8(12);
        this.b = new r4();
        this.f = new um6(4);
        this.i = new vr2[0];
        this.m = -1L;
        this.n = -1L;
        this.l = -1;
        this.h = -9223372036854775807L;
    }

    /* JADX WARN: Code duplicated, block: B:183:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:68:0x0111  */
    /* JADX WARN: Code duplicated, block: B:70:0x011a  */
    @Override // defpackage.iw4
    public final int a(jw4 jw4Var, q15 q15Var) throws ParserException {
        boolean z;
        int i;
        vr2 vr2Var;
        long j;
        int i2;
        vr2 vr2Var2;
        int i3 = 0;
        if (this.j != -1) {
            long position = jw4Var.getPosition();
            long j2 = this.j;
            if (j2 < position || j2 > 262144 + position) {
                q15Var.a = j2;
                z = true;
            } else {
                jw4Var.u((int) (j2 - position));
                z = false;
            }
        } else {
            z = false;
        }
        this.j = -1L;
        if (z) {
            return 1;
        }
        int i4 = this.e;
        int i5 = 4;
        vr2 vr2Var3 = null;
        r4 r4Var = this.b;
        int i6 = 2;
        os8 os8Var = this.a;
        switch (i4) {
            case 0:
                if (!b(jw4Var)) {
                    throw ParserException.a(null, "AVI Header List not found");
                }
                jw4Var.u(12);
                this.e = 1;
                return 0;
            case 1:
                jw4Var.readFully(os8Var.a, 0, 12);
                os8Var.M(0);
                r4Var.a = os8Var.o();
                r4Var.b = os8Var.o();
                r4Var.c = 0;
                if (r4Var.a != 1414744396) {
                    throw ParserException.a(null, "LIST expected, found: " + r4Var.a);
                }
                int iO = os8Var.o();
                r4Var.c = iO;
                if (iO == 1819436136) {
                    this.l = r4Var.b;
                    this.e = 2;
                    return 0;
                }
                throw ParserException.a(null, "hdrl expected, found: " + r4Var.c);
            case 2:
                int i7 = this.l - 4;
                os8 os8Var2 = new os8(i7);
                jw4Var.readFully(os8Var2.a, 0, i7);
                n57 n57VarB = n57.b(1819436136, os8Var2);
                int i8 = n57VarB.b;
                if (i8 != 1819436136) {
                    throw ParserException.a(null, "Unexpected header list type " + i8);
                }
                el0 el0Var = (el0) n57VarB.a(el0.class);
                if (el0Var == null) {
                    throw ParserException.a(null, "AviHeader not found");
                }
                this.g = el0Var;
                this.h = ((long) el0Var.c) * ((long) el0Var.a);
                ArrayList arrayList = new ArrayList();
                f45 f45VarListIterator = n57VarB.a.listIterator(0);
                int i9 = 0;
                while (f45VarListIterator.hasNext()) {
                    bl0 bl0Var = (bl0) f45VarListIterator.next();
                    if (bl0Var.getType() == 1819440243) {
                        n57 n57Var = (n57) bl0Var;
                        int i10 = i9 + 1;
                        fl0 fl0Var = (fl0) n57Var.a(fl0.class);
                        fnb fnbVar = (fnb) n57Var.a(fnb.class);
                        if (fl0Var == null) {
                            q8f.B("AviExtractor", "Missing Stream Header");
                        } else {
                            if (fnbVar == null) {
                                q8f.B("AviExtractor", "Missing Stream Format");
                            } else {
                                long j3 = fl0Var.d;
                                long j4 = ((long) fl0Var.b) * 1000000;
                                i = i10;
                                long j5 = fl0Var.c;
                                String str = mmc.a;
                                long jP = mmc.P(j3, j4, j5, RoundingMode.DOWN);
                                b bVar = fnbVar.a;
                                e75 e75VarA = bVar.a();
                                e75VarA.a = Integer.toString(i9);
                                int i11 = fl0Var.e;
                                if (i11 != 0) {
                                    e75VarA.p = i11;
                                }
                                rnb rnbVar = (rnb) n57Var.a(rnb.class);
                                if (rnbVar != null) {
                                    e75VarA.b = rnbVar.a;
                                }
                                int iG = vy7.g(bVar.p);
                                if (iG == 1 || iG == i6) {
                                    ibc ibcVarV = this.f.v(i9, iG);
                                    b bVar2 = new b(e75VarA);
                                    ibcVarV.g(bVar2);
                                    ibcVarV.d(jP);
                                    this.h = Math.max(this.h, jP);
                                    vr2Var = new vr2(i9, fl0Var, ibcVarV, vy7.a(bVar2.p, bVar2.l));
                                } else {
                                    vr2Var = null;
                                }
                            }
                            if (vr2Var != null) {
                                arrayList.add(vr2Var);
                            }
                            i9 = i;
                        }
                        i = i10;
                        vr2Var = null;
                        if (vr2Var != null) {
                            arrayList.add(vr2Var);
                        }
                        i9 = i;
                    }
                    i3 = 0;
                    i6 = 2;
                }
                int i12 = i3;
                this.i = (vr2[]) arrayList.toArray(new vr2[i12]);
                this.f.n();
                this.e = 3;
                return i12;
            case 3:
                if (this.m != -1) {
                    long position2 = jw4Var.getPosition();
                    long j6 = this.m;
                    if (position2 != j6) {
                        this.j = j6;
                        return 0;
                    }
                }
                jw4Var.B(os8Var.a, 0, 12);
                jw4Var.t();
                os8Var.M(0);
                r4Var.a = os8Var.o();
                r4Var.b = os8Var.o();
                r4Var.c = 0;
                int iO2 = os8Var.o();
                int i13 = r4Var.a;
                if (i13 == 1179011410) {
                    jw4Var.u(12);
                    return 0;
                }
                if (i13 != 1414744396 || iO2 != 1769369453) {
                    this.j = jw4Var.getPosition() + ((long) r4Var.b) + 8;
                    return 0;
                }
                long position3 = jw4Var.getPosition();
                this.m = position3;
                this.n = position3 + ((long) r4Var.b) + 8;
                if (!this.p) {
                    el0 el0Var2 = this.g;
                    el0Var2.getClass();
                    if ((el0Var2.b & 16) == 16) {
                        this.e = 4;
                        this.j = this.n;
                        return 0;
                    }
                    this.f.y(new cl0(this.h));
                    this.p = true;
                }
                this.j = jw4Var.getPosition() + 12;
                this.e = 6;
                return 0;
            case 4:
                jw4Var.readFully(os8Var.a, 0, 8);
                os8Var.M(0);
                int iO3 = os8Var.o();
                int iO4 = os8Var.o();
                if (iO3 != 829973609) {
                    this.j = jw4Var.getPosition() + ((long) iO4);
                    return 0;
                }
                this.e = 5;
                this.o = iO4;
                return 0;
            case 5:
                os8 os8Var3 = new os8(this.o);
                jw4Var.readFully(os8Var3.a, 0, this.o);
                if (os8Var3.a() < 16) {
                    j = 0;
                } else {
                    int i14 = os8Var3.b;
                    os8Var3.N(8);
                    long jO = os8Var3.o();
                    long j7 = this.m;
                    j = jO > j7 ? 0L : j7 + 8;
                    os8Var3.M(i14);
                }
                while (os8Var3.a() >= 16) {
                    int iO5 = os8Var3.o();
                    int iO6 = os8Var3.o();
                    long jO2 = ((long) os8Var3.o()) + j;
                    os8Var3.N(i5);
                    vr2[] vr2VarArr = this.i;
                    int length = vr2VarArr.length;
                    int i15 = 0;
                    while (true) {
                        if (i15 < length) {
                            vr2Var2 = vr2VarArr[i15];
                            if (vr2Var2.c != iO5 && vr2Var2.d != iO5) {
                                i15++;
                            }
                        } else {
                            vr2Var2 = null;
                        }
                    }
                    if (vr2Var2 != null) {
                        boolean z2 = (iO6 & 16) == 16;
                        if (vr2Var2.m == -1) {
                            vr2Var2.m = jO2;
                        }
                        if (z2 || vr2Var2.f) {
                            int i16 = vr2Var2.l;
                            int[] iArrCopyOf = vr2Var2.o;
                            if (i16 == iArrCopyOf.length) {
                                long[] jArr = vr2Var2.n;
                                vr2Var2.n = Arrays.copyOf(jArr, (jArr.length * 3) / 2);
                                int[] iArr = vr2Var2.o;
                                iArrCopyOf = Arrays.copyOf(iArr, (iArr.length * 3) / 2);
                                vr2Var2.o = iArrCopyOf;
                            }
                            long[] jArr2 = vr2Var2.n;
                            int i17 = vr2Var2.l;
                            jArr2[i17] = jO2;
                            iArrCopyOf[i17] = vr2Var2.k;
                            vr2Var2.l = i17 + 1;
                        }
                        vr2Var2.k++;
                    }
                    i5 = 4;
                }
                for (vr2 vr2Var4 : this.i) {
                    vr2Var4.n = Arrays.copyOf(vr2Var4.n, vr2Var4.l);
                    vr2Var4.o = Arrays.copyOf(vr2Var4.o, vr2Var4.l);
                    if (vr2Var4.f && vr2Var4.a.f != 0 && (i2 = vr2Var4.l) > 0) {
                        vr2Var4.g = i2;
                    }
                }
                this.p = true;
                int length2 = this.i.length;
                kw4 kw4Var = this.f;
                long j8 = this.h;
                if (length2 == 0) {
                    kw4Var.y(new cl0(j8));
                } else {
                    kw4Var.y(new cl0(this, j8, 0));
                }
                this.e = 6;
                this.j = this.m;
                return 0;
            case 6:
                if (jw4Var.getPosition() >= this.n) {
                    return -1;
                }
                vr2 vr2Var5 = this.k;
                if (vr2Var5 != null) {
                    ibc ibcVar = vr2Var5.b;
                    int i18 = vr2Var5.i;
                    int iC = i18 - ibcVar.c(jw4Var, i18, false);
                    vr2Var5.i = iC;
                    boolean z3 = iC == 0;
                    if (z3) {
                        if (vr2Var5.h > 0) {
                            int i19 = vr2Var5.j;
                            ibcVar.a((vr2Var5.e * ((long) i19)) / ((long) vr2Var5.g), (vr2Var5.f || Arrays.binarySearch(vr2Var5.o, i19) >= 0) ? 1 : 0, vr2Var5.h, 0, null);
                        }
                        vr2Var5.j++;
                    }
                    if (z3) {
                        this.k = null;
                    }
                    return 0;
                }
                if ((jw4Var.getPosition() & 1) == 1) {
                    jw4Var.u(1);
                }
                jw4Var.B(os8Var.a, 0, 12);
                os8Var.M(0);
                int iO7 = os8Var.o();
                if (iO7 == 1414744396) {
                    os8Var.M(8);
                    jw4Var.u(os8Var.o() == 1769369453 ? 12 : 8);
                    jw4Var.t();
                    return 0;
                }
                int iO8 = os8Var.o();
                if (iO7 == 1263424842) {
                    this.j = jw4Var.getPosition() + ((long) iO8) + 8;
                    return 0;
                }
                jw4Var.u(8);
                jw4Var.t();
                for (vr2 vr2Var6 : this.i) {
                    if (vr2Var6.c == iO7 || vr2Var6.d == iO7) {
                        vr2Var3 = vr2Var6;
                        if (vr2Var3 == null) {
                            this.j = jw4Var.getPosition() + ((long) iO8);
                            return 0;
                        }
                        vr2Var3.h = iO8;
                        vr2Var3.i = iO8;
                        this.k = vr2Var3;
                        return 0;
                    }
                }
                if (vr2Var3 == null) {
                    this.j = jw4Var.getPosition() + ((long) iO8);
                    return 0;
                }
                vr2Var3.h = iO8;
                vr2Var3.i = iO8;
                this.k = vr2Var3;
                return 0;
            default:
                lb8.q();
                return 0;
        }
    }

    @Override // defpackage.iw4
    public final boolean b(jw4 jw4Var) {
        os8 os8Var = this.a;
        jw4Var.B(os8Var.a, 0, 12);
        os8Var.M(0);
        if (os8Var.o() == 1179011410) {
            os8Var.N(4);
            if (os8Var.o() == 541677121) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.iw4
    public final void c(long j, long j2) {
        this.j = -1L;
        this.k = null;
        for (vr2 vr2Var : this.i) {
            if (vr2Var.l == 0) {
                vr2Var.j = 0;
            } else {
                vr2Var.j = vr2Var.o[mmc.d(vr2Var.n, j, true)];
            }
        }
        if (j != 0) {
            this.e = 6;
        } else if (this.i.length == 0) {
            this.e = 0;
        } else {
            this.e = 3;
        }
    }

    @Override // defpackage.iw4
    public final void e(kw4 kw4Var) {
        this.e = 0;
        if (this.c) {
            kw4Var = new m30(kw4Var, this.d);
        }
        this.f = kw4Var;
        this.j = -1L;
    }

    @Override // defpackage.iw4
    public final void release() {
    }
}
