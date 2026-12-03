package defpackage;

import android.util.Pair;
import android.util.SparseArray;
import androidx.media3.common.DrmInitData;
import androidx.media3.common.ParserException;
import androidx.media3.common.b;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import java.util.PriorityQueue;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class e95 implements iw4 {
    public static final byte[] N = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
    public static final b O;
    public d95 A;
    public int B;
    public int C;
    public int D;
    public boolean E;
    public boolean F;
    public kw4 G;
    public ibc[] H;
    public ibc[] I;
    public boolean J;
    public boolean K;
    public long L;
    public long M;
    public final qrb a;
    public final int b;
    public final List c;
    public final SparseArray d;
    public final os8 e;
    public final os8 f;
    public final os8 g;
    public final byte[] h;
    public final os8 i;
    public final hs3 j;
    public final os8 k;
    public final ArrayDeque l;
    public final ArrayDeque m;
    public final qc n;
    public final e31 o;
    public up9 p;
    public int q;
    public int r;
    public long s;
    public int t;
    public os8 u;
    public long v;
    public int w;
    public long x;
    public long y;
    public long z;

    static {
        e75 e75Var = new e75();
        e75Var.o = vy7.l("application/x-emsg");
        O = new b(e75Var);
    }

    public e95(qrb qrbVar, int i) {
        f45 f45Var = b66.b;
        up9 up9Var = up9.e;
        this.a = qrbVar;
        this.b = i;
        this.c = Collections.unmodifiableList(up9Var);
        this.j = new hs3(24);
        this.k = new os8(16);
        this.e = new os8(u9f.a);
        this.f = new os8(6);
        this.g = new os8();
        byte[] bArr = new byte[16];
        this.h = bArr;
        this.i = new os8(bArr);
        this.l = new ArrayDeque();
        this.m = new ArrayDeque();
        this.d = new SparseArray();
        this.p = up9Var;
        this.y = -9223372036854775807L;
        this.x = -9223372036854775807L;
        this.z = -9223372036854775807L;
        this.G = kw4.z;
        this.H = new ibc[0];
        this.I = new ibc[0];
        this.n = new qc(new gh3(this, 28));
        this.o = new e31(1);
        this.L = -1L;
        this.M = -1L;
    }

    public static DrmInitData g(ArrayList arrayList) {
        UUID[] uuidArr;
        o26 o26Var;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        ArrayList arrayList2 = null;
        while (i2 < size) {
            q38 q38Var = (q38) arrayList.get(i2);
            if (q38Var.b == 1886614376) {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                byte[] bArr = q38Var.c.a;
                os8 os8Var = new os8(bArr);
                if (os8Var.c < 32) {
                    o26Var = null;
                } else {
                    os8Var.M(i);
                    int iA = os8Var.a();
                    int iM = os8Var.m();
                    if (iM != iA) {
                        q8f.B("PsshAtomUtil", "Advertised atom size (" + iM + ") does not match buffer size: " + iA);
                    } else {
                        int iM2 = os8Var.m();
                        if (iM2 != 1886614376) {
                            hh3.w(iM2, "Atom type is not pssh: ", "PsshAtomUtil");
                        } else {
                            int iE = vy0.e(os8Var.m());
                            if (iE > 1) {
                                hh3.w(iE, "Unsupported pssh version: ", "PsshAtomUtil");
                            } else {
                                UUID uuid = new UUID(os8Var.t(), os8Var.t());
                                if (iE == 1) {
                                    int iD = os8Var.D();
                                    uuidArr = new UUID[iD];
                                    int i3 = i;
                                    while (i3 < iD) {
                                        UUID[] uuidArr2 = uuidArr;
                                        int i4 = i3;
                                        uuidArr2[i4] = new UUID(os8Var.t(), os8Var.t());
                                        i3 = i4 + 1;
                                        uuidArr = uuidArr2;
                                    }
                                } else {
                                    uuidArr = null;
                                }
                                int iD2 = os8Var.D();
                                int iA2 = os8Var.a();
                                if (iD2 != iA2) {
                                    q8f.B("PsshAtomUtil", "Atom data size (" + iD2 + ") does not match the bytes left: " + iA2);
                                } else {
                                    byte[] bArr2 = new byte[iD2];
                                    os8Var.k(bArr2, 0, iD2);
                                    o26Var = new o26(uuid, iE, bArr2, uuidArr);
                                }
                            }
                        }
                    }
                    o26Var = null;
                }
                UUID uuid2 = o26Var == null ? null : (UUID) o26Var.b;
                if (uuid2 == null) {
                    q8f.B("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList2.add(new DrmInitData.SchemeData(uuid2, null, "video/mp4", bArr));
                }
            }
            i2++;
            i = 0;
        }
        if (arrayList2 == null) {
            return null;
        }
        return new DrmInitData(null, false, (DrmInitData.SchemeData[]) arrayList2.toArray(new DrmInitData.SchemeData[0]));
    }

    public static void i(os8 os8Var, int i, ebc ebcVar) throws ParserException {
        os8Var.M(i + 8);
        int iM = os8Var.m();
        byte[] bArr = vy0.a;
        if ((iM & 1) != 0) {
            throw ParserException.b("Overriding TrackEncryptionBox parameters is unsupported.");
        }
        boolean z = (iM & 2) != 0;
        int iD = os8Var.D();
        if (iD == 0) {
            Arrays.fill(ebcVar.l, 0, ebcVar.e, false);
            return;
        }
        int i2 = ebcVar.e;
        os8 os8Var2 = ebcVar.n;
        if (iD != i2) {
            StringBuilder sbM = px3.m(iD, "Senc sample count ", " is different from fragment sample count");
            sbM.append(ebcVar.e);
            throw ParserException.a(null, sbM.toString());
        }
        Arrays.fill(ebcVar.l, 0, iD, z);
        os8Var2.J(os8Var.a());
        ebcVar.k = true;
        ebcVar.o = true;
        os8Var.k(os8Var2.a, 0, os8Var2.c);
        os8Var2.M(0);
        ebcVar.o = false;
    }

    public static Pair j(long j, os8 os8Var) throws ParserException {
        long jF;
        long jF2;
        os8 os8Var2 = os8Var;
        os8Var2.M(8);
        int iE = vy0.e(os8Var2.m());
        os8Var2.N(4);
        long jB = os8Var2.B();
        if (iE == 0) {
            jF = os8Var2.B();
            jF2 = os8Var2.B();
        } else {
            jF = os8Var2.F();
            jF2 = os8Var2.F();
        }
        long j2 = jF2 + j;
        String str = mmc.a;
        long jP = mmc.P(jF, 1000000L, jB, RoundingMode.DOWN);
        os8Var2.N(2);
        int iG = os8Var2.G();
        int[] iArr = new int[iG];
        long[] jArr = new long[iG];
        long[] jArr2 = new long[iG];
        long[] jArr3 = new long[iG];
        long j3 = j2;
        long j4 = jP;
        int i = 0;
        while (i < iG) {
            int iM = os8Var2.m();
            if ((Integer.MIN_VALUE & iM) != 0) {
                throw ParserException.a(null, "Unhandled indirect reference");
            }
            long jB2 = os8Var2.B();
            iArr[i] = iM & Integer.MAX_VALUE;
            jArr[i] = j3;
            jArr3[i] = j4;
            jF += jB2;
            long[] jArr4 = jArr2;
            long[] jArr5 = jArr3;
            long jP2 = mmc.P(jF, 1000000L, jB, RoundingMode.DOWN);
            jArr4[i] = jP2 - jArr5[i];
            os8Var2.N(4);
            j3 += (long) iArr[i];
            i++;
            iG = iG;
            os8Var2 = os8Var;
            j4 = jP2;
            jArr2 = jArr4;
            jArr3 = jArr5;
        }
        return Pair.create(Long.valueOf(jP), new ur2(iArr, jArr, jArr2, jArr3));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:110:0x0213  */
    /* JADX WARN: Code duplicated, block: B:121:0x0253  */
    /* JADX WARN: Code duplicated, block: B:144:0x029c  */
    /* JADX WARN: Code duplicated, block: B:145:0x029e  */
    /* JADX WARN: Code duplicated, block: B:419:0x08e7  */
    /* JADX WARN: Code duplicated, block: B:426:0x08ff  */
    /* JADX WARN: Code duplicated, block: B:429:0x0907  */
    /* JADX WARN: Code duplicated, block: B:431:0x090e  */
    /* JADX WARN: Code duplicated, block: B:432:0x0938  */
    /* JADX WARN: Code duplicated, block: B:434:0x0944  */
    /* JADX WARN: Code duplicated, block: B:441:0x0964  */
    /* JADX WARN: Code duplicated, block: B:449:0x0991  */
    /* JADX WARN: Code duplicated, block: B:451:0x0998 A[LOOP:2: B:450:0x0996->B:451:0x0998, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:454:0x09ae  */
    /* JADX WARN: Code duplicated, block: B:455:0x09bb  */
    /* JADX WARN: Code duplicated, block: B:457:0x09c3  */
    /* JADX WARN: Code duplicated, block: B:551:0x0acd  */
    /* JADX WARN: Code duplicated, block: B:553:0x0add  */
    /* JADX WARN: Code duplicated, block: B:558:0x0b0a  */
    /* JADX WARN: Code duplicated, block: B:559:0x0b0e  */
    /* JADX WARN: Code duplicated, block: B:564:0x0b19  */
    /* JADX WARN: Code duplicated, block: B:573:0x05bb A[SYNTHETIC] */
    @Override // defpackage.iw4
    public final int a(jw4 jw4Var, q15 q15Var) throws ParserException {
        ArrayDeque arrayDeque;
        qc qcVar;
        e31 e31Var;
        int i;
        os8 os8Var;
        ArrayDeque arrayDeque2;
        String strU;
        long jB;
        String str;
        long j;
        long j2;
        long j3;
        int i2;
        char c;
        d95 d95Var;
        boolean z;
        int iC;
        int i3;
        boolean z2;
        String strM;
        byte b;
        int i4;
        int iD;
        int i5;
        int i6;
        long j4;
        long j5;
        long j6;
        long j7;
        long j8;
        long position;
        int i7;
        int i8;
        long j9;
        long j10;
        int size;
        int i9;
        jw4 jw4Var2 = jw4Var;
        loop0: while (true) {
            q15 q15Var2 = q15Var;
            while (true) {
                int i10 = this.q;
                arrayDeque = this.l;
                qcVar = this.n;
                e31Var = this.o;
                i = this.b;
                SparseArray sparseArray = this.d;
                os8Var = this.i;
                boolean z3 = true;
                if (i10 != 0) {
                    arrayDeque2 = this.m;
                    if (i10 != 1) {
                        if (i10 != 2) {
                            int i11 = 2;
                            c = 6;
                            if (i10 == 5) {
                                os8Var.J(16);
                                if (jw4Var2.e(os8Var.a, 0, 16, true)) {
                                    os8Var.M(0);
                                    int iM = os8Var.m();
                                    int iM2 = os8Var.m();
                                    if (iM == 16 && iM2 == 1835430511) {
                                        os8Var.N(4);
                                        long jB2 = os8Var.B();
                                        long length = jw4Var2.getLength() - jB2;
                                        if (jB2 <= 0 || jB2 > 2147483647L || length < 0 || length < this.M) {
                                            h(new cl0(this.y, this.M), q15Var2);
                                        } else {
                                            q15Var2.a = length;
                                            this.q = 6;
                                        }
                                    } else {
                                        h(new cl0(this.y, this.M), q15Var2);
                                    }
                                } else {
                                    h(new cl0(this.y, this.M), q15Var2);
                                }
                                int i12 = this.q;
                                if (i12 == 6 || i12 == 0) {
                                    return 1;
                                }
                            } else if (i10 != 6) {
                                d95Var = this.A;
                                if (d95Var != null) {
                                    z = true;
                                    break loop0;
                                }
                                int size2 = sparseArray.size();
                                int i13 = 0;
                                d95 d95Var2 = null;
                                long j11 = Long.MAX_VALUE;
                                while (i13 < size2) {
                                    d95 d95Var3 = (d95) sparseArray.valueAt(i13);
                                    boolean z4 = z3;
                                    boolean z5 = d95Var3.n;
                                    ebc ebcVar = d95Var3.b;
                                    if (z5) {
                                        i5 = size2;
                                    } else {
                                        i5 = size2;
                                        if (d95Var3.f != d95Var3.d.b) {
                                        }
                                        i13++;
                                        size2 = i5;
                                        z3 = z4;
                                    }
                                    if (!z5 || d95Var3.h != ebcVar.d) {
                                        long j12 = !z5 ? d95Var3.d.c[d95Var3.f] : ebcVar.f[d95Var3.h];
                                        if (j12 < j11) {
                                            d95Var2 = d95Var3;
                                            j11 = j12;
                                        }
                                    }
                                    i13++;
                                    size2 = i5;
                                    z3 = z4;
                                }
                                z = z3;
                                if (d95Var2 != null) {
                                    int position2 = (int) ((!d95Var2.n ? d95Var2.d.c[d95Var2.f] : d95Var2.b.f[d95Var2.h]) - jw4Var2.getPosition());
                                    if (position2 < 0) {
                                        q8f.B("FragmentedMp4Extractor", "Ignoring negative offset to sample data.");
                                        position2 = 0;
                                    }
                                    jw4Var2.u(position2);
                                    this.A = d95Var2;
                                    d95Var = d95Var2;
                                    break loop0;
                                }
                                int position3 = (int) (this.v - jw4Var2.getPosition());
                                if (position3 < 0) {
                                    throw ParserException.a(null, "Offset to end of mdat was negative.");
                                }
                                jw4Var2.u(position3);
                                f();
                            } else {
                                long length2 = jw4Var2.getLength() - jw4Var2.getPosition();
                                os8Var.J(8);
                                if (jw4Var2.i(os8Var.a, 0, 8, true)) {
                                    os8Var.M(0);
                                    int iM3 = os8Var.m();
                                    if (os8Var.m() != 1835430497) {
                                        h(new cl0(this.y, this.M), q15Var2);
                                    } else {
                                        int i14 = (int) length2;
                                        os8 os8Var2 = new os8(i14);
                                        jw4Var2.readFully(os8Var2.a, 0, i14);
                                        os8Var2.M(iM3 == 1 ? 16 : 8);
                                        SparseArray sparseArray2 = new SparseArray();
                                        SparseArray sparseArray3 = new SparseArray();
                                        while (os8Var2.a() >= 8) {
                                            int i15 = os8Var2.b;
                                            long jB3 = os8Var2.B();
                                            int iM4 = os8Var2.m();
                                            if (jB3 == 1) {
                                                if (os8Var2.a() < 8) {
                                                    break;
                                                }
                                                jB3 = os8Var2.t();
                                            } else if (jB3 == 0) {
                                                jB3 = ((long) os8Var2.c) - ((long) i15);
                                            }
                                            int i16 = jB3 == 1 ? 16 : 8;
                                            if (jB3 < i16) {
                                                break;
                                            }
                                            long j13 = i15;
                                            if (jB3 > ((long) os8Var2.c) - j13) {
                                                break;
                                            }
                                            if (iM4 != 1952871009) {
                                                j4 = jB3;
                                                j5 = j13;
                                            } else if (jB3 < i16 + 16) {
                                                os8Var2.M((int) (j13 + jB3));
                                            } else {
                                                int iE = vy0.e(os8Var2.m());
                                                int iM5 = os8Var2.m();
                                                d95 d95Var4 = (d95) sparseArray.get(iM5);
                                                if (d95Var4 == null) {
                                                    os8Var2.M((int) (j13 + jB3));
                                                } else {
                                                    long j14 = d95Var4.d.a.c;
                                                    int iM6 = os8Var2.m();
                                                    int i17 = (iM6 >> 4) & 3;
                                                    int i18 = (iM6 >> 2) & 3;
                                                    int i19 = iM6 & 3;
                                                    j4 = jB3;
                                                    long jB4 = os8Var2.B();
                                                    int i20 = i17 + 1;
                                                    int i21 = i18 + 1;
                                                    j5 = j13;
                                                    int i22 = i19 + 1;
                                                    if (((iE == 1 ? 16L : 8L) + ((long) i20) + ((long) i21) + ((long) i22)) * jB4 > os8Var2.a()) {
                                                        os8Var2.M((int) (j5 + j4));
                                                    } else {
                                                        int i23 = (int) jB4;
                                                        long[] jArr = new long[i23];
                                                        long[] jArr2 = new long[i23];
                                                        int i24 = 0;
                                                        while (i24 < i23) {
                                                            int i25 = i23;
                                                            long jF = iE == 1 ? os8Var2.F() : os8Var2.B();
                                                            long jF2 = iE == 1 ? os8Var2.F() : os8Var2.B();
                                                            os8Var2.N(i20 + i21 + i22);
                                                            if (j14 != -9223372036854775807L) {
                                                                jF = mmc.P(jF, 1000000L, j14, RoundingMode.DOWN);
                                                            }
                                                            jArr[i24] = jF;
                                                            jArr2[i24] = jF2;
                                                            i24++;
                                                            i23 = i25;
                                                        }
                                                        sparseArray2.put(iM5, jArr);
                                                        sparseArray3.put(iM5, jArr2);
                                                    }
                                                }
                                            }
                                            os8Var2.M((int) (j5 + j4));
                                        }
                                        if (sparseArray2.size() == 0) {
                                            h(new cl0(this.y, this.M), q15Var2);
                                        } else {
                                            int iKeyAt = -1;
                                            int i26 = -1;
                                            int i27 = 0;
                                            while (i27 < sparseArray2.size()) {
                                                int iKeyAt2 = sparseArray2.keyAt(i27);
                                                d95 d95Var5 = (d95) sparseArray.get(iKeyAt2);
                                                if (d95Var5 != null) {
                                                    int i28 = d95Var5.d.a.b;
                                                    if (iKeyAt == -1 && i28 == i11) {
                                                        iKeyAt = iKeyAt2;
                                                    } else if (i26 == -1 && i28 == 1) {
                                                        i26 = iKeyAt2;
                                                    }
                                                }
                                                i27++;
                                                i11 = 2;
                                            }
                                            if (iKeyAt != -1) {
                                                i6 = iKeyAt;
                                            } else if (i26 != -1) {
                                                i6 = i26;
                                            } else {
                                                iKeyAt = sparseArray2.keyAt(0);
                                                i6 = iKeyAt;
                                            }
                                            h(new c95(sparseArray2, sparseArray3, this.y, this.M, i6), q15Var2);
                                        }
                                    }
                                } else {
                                    h(new cl0(this.y, this.M), q15Var2);
                                }
                                if (this.q == 0) {
                                    return 1;
                                }
                            }
                        } else {
                            int size3 = sparseArray.size();
                            d95 d95Var6 = null;
                            long j15 = Long.MAX_VALUE;
                            for (int i29 = 0; i29 < size3; i29++) {
                                ebc ebcVar2 = ((d95) sparseArray.valueAt(i29)).b;
                                if (ebcVar2.o) {
                                    long j16 = ebcVar2.c;
                                    if (j16 < j15) {
                                        d95Var6 = (d95) sparseArray.valueAt(i29);
                                        j15 = j16;
                                    }
                                }
                            }
                            if (d95Var6 == null) {
                                this.q = 3;
                            } else {
                                int position4 = (int) (j15 - jw4Var2.getPosition());
                                if (position4 < 0) {
                                    throw ParserException.a(null, "Offset to encryption data was negative.");
                                }
                                jw4Var2.u(position4);
                                ebc ebcVar3 = d95Var6.b;
                                os8 os8Var3 = ebcVar3.n;
                                jw4Var2.readFully(os8Var3.a, 0, os8Var3.c);
                                os8Var3.M(0);
                                ebcVar3.o = false;
                            }
                        }
                    }
                } else {
                    int i30 = this.t;
                    os8 os8Var4 = this.k;
                    if (i30 == 0) {
                        if (!jw4Var2.e(os8Var4.a, 0, 8, true)) {
                            long j17 = this.L;
                            if (j17 == -1) {
                                qcVar.v(0);
                                return -1;
                            }
                            q15Var.a = j17;
                            this.L = -1L;
                            this.G.y(e31Var.d());
                            this.K = true;
                            return 1;
                        }
                        this.t = 8;
                        os8Var4.M(0);
                        this.s = os8Var4.B();
                        this.r = os8Var4.m();
                    }
                    long j18 = this.s;
                    if (j18 == 1) {
                        jw4Var2.readFully(os8Var4.a, 8, 8);
                        this.t += 8;
                        this.s = os8Var4.F();
                    } else {
                        if (j18 == 0) {
                            long length3 = jw4Var2.getLength();
                            if (length3 == -1 && !arrayDeque.isEmpty()) {
                                length3 = ((p38) arrayDeque.peek()).c;
                            }
                            if (length3 != -1) {
                                this.s = (length3 - jw4Var2.getPosition()) + ((long) this.t);
                            }
                        }
                        j6 = this.s;
                        int i31 = this.t;
                        j7 = i31;
                        if (j6 >= j7) {
                            j8 = j7;
                        } else {
                            if (this.r == 1718773093 || i31 != 8) {
                                throw ParserException.b("Atom size less than header length (unsupported).");
                            }
                            this.s = j7;
                            j6 = j7;
                            j8 = j6;
                        }
                        if (this.L != r3) {
                            if (this.r == 1936286840) {
                                os8Var.J((int) j6);
                                System.arraycopy(os8Var4.a, 0, os8Var.a, 0, 8);
                                jw4Var2.readFully(os8Var.a, 8, (int) (this.s - ((long) this.t)));
                                e31Var.a((ur2) j(jw4Var2.j(), os8Var).second);
                            } else {
                                jw4Var2.h((int) (j6 - j8), true);
                            }
                            f();
                        } else {
                            position = jw4Var2.getPosition() - ((long) this.t);
                            i7 = this.r;
                            if ((i7 == 1836019558 && i7 != 1835295092) || this.J) {
                                if (this.r == 1836019558) {
                                    size = sparseArray.size();
                                    for (i9 = 0; i9 < size; i9++) {
                                        ebc ebcVar4 = ((d95) sparseArray.valueAt(i9)).b;
                                        ebcVar4.getClass();
                                        ebcVar4.c = position;
                                        ebcVar4.b = position;
                                    }
                                }
                                i8 = this.r;
                                if (i8 == 1835295092) {
                                    this.A = null;
                                    this.v = position + this.s;
                                    this.q = 2;
                                } else if (i8 != 1836019574) {
                                    long position5 = jw4Var2.getPosition();
                                    j9 = this.s;
                                    j10 = (position5 + j9) - 8;
                                    if (j9 != this.t) {
                                        os8Var.J(8);
                                        jw4Var2.B(os8Var.a, 0, 8);
                                        vy0.a(os8Var);
                                        jw4Var2.u(os8Var.b);
                                        jw4Var2.t();
                                    }
                                    arrayDeque.push(new p38(this.r, j10));
                                    if (this.s == this.t) {
                                        k(j10);
                                    } else {
                                        f();
                                    }
                                } else {
                                    long position6 = jw4Var2.getPosition();
                                    j9 = this.s;
                                    j10 = (position6 + j9) - 8;
                                    if (j9 != this.t) {
                                        os8Var.J(8);
                                        jw4Var2.B(os8Var.a, 0, 8);
                                        vy0.a(os8Var);
                                        jw4Var2.u(os8Var.b);
                                        jw4Var2.t();
                                    }
                                    arrayDeque.push(new p38(this.r, j10));
                                    if (this.s == this.t) {
                                        k(j10);
                                    } else {
                                        f();
                                    }
                                }
                            } else if (jw4Var2.getLength() == r3 && this.M == -1 && (i & 512) != 0) {
                                this.M = position;
                                q15Var.a = jw4Var2.getLength() - 16;
                                this.q = 5;
                            } else {
                                this.G.y(new cl0(this.y, position));
                                this.J = true;
                                if (this.r == 1836019558) {
                                    size = sparseArray.size();
                                    while (i9 < size) {
                                        ebc ebcVar5 = ((d95) sparseArray.valueAt(i9)).b;
                                        ebcVar5.getClass();
                                        ebcVar5.c = position;
                                        ebcVar5.b = position;
                                    }
                                }
                                i8 = this.r;
                                if (i8 == 1835295092) {
                                    this.A = null;
                                    this.v = position + this.s;
                                    this.q = 2;
                                } else if (i8 != 1836019574 || i8 == 1953653099 || i8 == 1835297121 || i8 == 1835626086 || i8 == 1937007212 || i8 == 1836019558 || i8 == 1953653094 || i8 == 1836475768 || i8 == 1701082227 || i8 == 1835365473) {
                                    long position7 = jw4Var2.getPosition();
                                    j9 = this.s;
                                    j10 = (position7 + j9) - 8;
                                    if (j9 != this.t && this.r == 1835365473) {
                                        os8Var.J(8);
                                        jw4Var2.B(os8Var.a, 0, 8);
                                        vy0.a(os8Var);
                                        jw4Var2.u(os8Var.b);
                                        jw4Var2.t();
                                    }
                                    arrayDeque.push(new p38(this.r, j10));
                                    if (this.s == this.t) {
                                        k(j10);
                                    } else {
                                        f();
                                    }
                                } else if (i8 == 1751411826 || i8 == 1835296868 || i8 == 1836476516 || i8 == 1936286840 || i8 == 1937011556 || i8 == 1937011827 || i8 == 1668576371 || i8 == 1937011555 || i8 == 1937011578 || i8 == 1937013298 || i8 == 1937007471 || i8 == 1668232756 || i8 == 1937011571 || i8 == 1952867444 || i8 == 1952868452 || i8 == 1953196132 || i8 == 1953654136 || i8 == 1953658222 || i8 == 1886614376 || i8 == 1935763834 || i8 == 1935763823 || i8 == 1936027235 || i8 == 1970628964 || i8 == 1935828848 || i8 == 1936158820 || i8 == 1701606260 || i8 == 1835362404 || i8 == 1701671783 || i8 == 1969517665 || i8 == 1801812339 || i8 == 1768715124) {
                                    if (this.t != 8) {
                                        throw ParserException.b("Leaf atom defines extended atom size (unsupported).");
                                    }
                                    if (this.s > 2147483647L) {
                                        throw ParserException.b("Leaf atom with length > 2147483647 (unsupported).");
                                    }
                                    os8 os8Var5 = new os8((int) this.s);
                                    System.arraycopy(os8Var4.a, 0, os8Var5.a, 0, 8);
                                    this.u = os8Var5;
                                    this.q = 1;
                                } else {
                                    if (this.s > 2147483647L) {
                                        throw ParserException.b("Skipping atom with length > 2147483647 (unsupported).");
                                    }
                                    this.u = null;
                                    this.q = 1;
                                }
                            }
                        }
                        if (this.q == 5) {
                            return 1;
                        }
                        q15Var2 = q15Var;
                    }
                    j6 = this.s;
                    int i32 = this.t;
                    j7 = i32;
                    if (j6 >= j7) {
                        if (this.r == 1718773093) {
                        }
                        throw ParserException.b("Atom size less than header length (unsupported).");
                    }
                    j8 = j7;
                    if (this.L != r3) {
                        if (this.r == 1936286840) {
                            os8Var.J((int) j6);
                            System.arraycopy(os8Var4.a, 0, os8Var.a, 0, 8);
                            jw4Var2.readFully(os8Var.a, 8, (int) (this.s - ((long) this.t)));
                            e31Var.a((ur2) j(jw4Var2.j(), os8Var).second);
                        } else {
                            jw4Var2.h((int) (j6 - j8), true);
                        }
                        f();
                    } else {
                        position = jw4Var2.getPosition() - ((long) this.t);
                        i7 = this.r;
                        if (i7 == 1836019558) {
                            if (jw4Var2.getLength() == r3) {
                            }
                            this.G.y(new cl0(this.y, position));
                            this.J = true;
                            if (this.r == 1836019558) {
                                size = sparseArray.size();
                                while (i9 < size) {
                                    ebc ebcVar6 = ((d95) sparseArray.valueAt(i9)).b;
                                    ebcVar6.getClass();
                                    ebcVar6.c = position;
                                    ebcVar6.b = position;
                                }
                            }
                            i8 = this.r;
                            if (i8 == 1835295092) {
                                this.A = null;
                                this.v = position + this.s;
                                this.q = 2;
                            } else if (i8 != 1836019574) {
                                long position8 = jw4Var2.getPosition();
                                j9 = this.s;
                                j10 = (position8 + j9) - 8;
                                if (j9 != this.t) {
                                    os8Var.J(8);
                                    jw4Var2.B(os8Var.a, 0, 8);
                                    vy0.a(os8Var);
                                    jw4Var2.u(os8Var.b);
                                    jw4Var2.t();
                                }
                                arrayDeque.push(new p38(this.r, j10));
                                if (this.s == this.t) {
                                    k(j10);
                                } else {
                                    f();
                                }
                            } else {
                                long position9 = jw4Var2.getPosition();
                                j9 = this.s;
                                j10 = (position9 + j9) - 8;
                                if (j9 != this.t) {
                                    os8Var.J(8);
                                    jw4Var2.B(os8Var.a, 0, 8);
                                    vy0.a(os8Var);
                                    jw4Var2.u(os8Var.b);
                                    jw4Var2.t();
                                }
                                arrayDeque.push(new p38(this.r, j10));
                                if (this.s == this.t) {
                                    k(j10);
                                } else {
                                    f();
                                }
                            }
                        } else {
                            if (jw4Var2.getLength() == r3) {
                            }
                            this.G.y(new cl0(this.y, position));
                            this.J = true;
                            if (this.r == 1836019558) {
                                size = sparseArray.size();
                                while (i9 < size) {
                                    ebc ebcVar7 = ((d95) sparseArray.valueAt(i9)).b;
                                    ebcVar7.getClass();
                                    ebcVar7.c = position;
                                    ebcVar7.b = position;
                                }
                            }
                            i8 = this.r;
                            if (i8 == 1835295092) {
                                this.A = null;
                                this.v = position + this.s;
                                this.q = 2;
                            } else if (i8 != 1836019574) {
                                long position10 = jw4Var2.getPosition();
                                j9 = this.s;
                                j10 = (position10 + j9) - 8;
                                if (j9 != this.t) {
                                    os8Var.J(8);
                                    jw4Var2.B(os8Var.a, 0, 8);
                                    vy0.a(os8Var);
                                    jw4Var2.u(os8Var.b);
                                    jw4Var2.t();
                                }
                                arrayDeque.push(new p38(this.r, j10));
                                if (this.s == this.t) {
                                    k(j10);
                                } else {
                                    f();
                                }
                            } else {
                                long position11 = jw4Var2.getPosition();
                                j9 = this.s;
                                j10 = (position11 + j9) - 8;
                                if (j9 != this.t) {
                                    os8Var.J(8);
                                    jw4Var2.B(os8Var.a, 0, 8);
                                    vy0.a(os8Var);
                                    jw4Var2.u(os8Var.b);
                                    jw4Var2.t();
                                }
                                arrayDeque.push(new p38(this.r, j10));
                                if (this.s == this.t) {
                                    k(j10);
                                } else {
                                    f();
                                }
                            }
                        }
                    }
                    if (this.q == 5) {
                        return 1;
                    }
                    q15Var2 = q15Var;
                }
            }
            int i33 = (int) (this.s - ((long) this.t));
            os8 os8Var6 = this.u;
            if (os8Var6 != null) {
                jw4Var2.readFully(os8Var6.a, 8, i33);
                int i34 = this.r;
                q38 q38Var = new q38(i34, os8Var6);
                if (!arrayDeque.isEmpty()) {
                    ((p38) arrayDeque.peek()).d.add(q38Var);
                } else if (i34 == 1936286840) {
                    Pair pairJ = j(jw4Var2.getPosition(), os8Var6);
                    e31Var.a((ur2) pairJ.second);
                    LinkedHashMap linkedHashMap = e31Var.a;
                    this.z = ((Long) pairJ.first).longValue();
                    if (this.K) {
                        i2 = 1;
                    } else {
                        i2 = 1;
                        this.G.y(linkedHashMap.size() == 1 ? (jqa) pairJ.second : e31Var.d());
                        this.J = true;
                    }
                    if ((i & 256) != 0 && !this.K && linkedHashMap.size() > i2) {
                        this.L = jw4Var2.getPosition();
                    }
                } else if (i34 == 1701671783 && this.H.length != 0) {
                    os8Var6.M(8);
                    int iE2 = vy0.e(os8Var6.m());
                    if (iE2 == 0) {
                        strU = os8Var6.u();
                        strU.getClass();
                        String strU2 = os8Var6.u();
                        strU2.getClass();
                        long jB5 = os8Var6.B();
                        long jB6 = os8Var6.B();
                        RoundingMode roundingMode = RoundingMode.DOWN;
                        long jP = mmc.P(jB6, 1000000L, jB5, roundingMode);
                        long j19 = this.z;
                        long j20 = j19 != -9223372036854775807L ? j19 + jP : -9223372036854775807L;
                        long jP2 = mmc.P(os8Var6.B(), 1000L, jB5, roundingMode);
                        jB = os8Var6.B();
                        str = strU2;
                        j = j20;
                        j2 = jP2;
                        j3 = jP;
                    } else if (iE2 != 1) {
                        hh3.w(iE2, "Skipping unsupported emsg version: ", "FragmentedMp4Extractor");
                    } else {
                        long jB7 = os8Var6.B();
                        long jF3 = os8Var6.F();
                        RoundingMode roundingMode2 = RoundingMode.DOWN;
                        long jP3 = mmc.P(jF3, 1000000L, jB7, roundingMode2);
                        long jP4 = mmc.P(os8Var6.B(), 1000L, jB7, roundingMode2);
                        long jB8 = os8Var6.B();
                        strU = os8Var6.u();
                        strU.getClass();
                        String strU3 = os8Var6.u();
                        strU3.getClass();
                        jB = jB8;
                        str = strU3;
                        j2 = jP4;
                        j3 = -9223372036854775807L;
                        j = jP3;
                    }
                    byte[] bArr = new byte[os8Var6.a()];
                    os8Var6.k(bArr, 0, os8Var6.a());
                    hs3 hs3Var = this.j;
                    DataOutputStream dataOutputStream = (DataOutputStream) hs3Var.c;
                    ByteArrayOutputStream byteArrayOutputStream = (ByteArrayOutputStream) hs3Var.b;
                    byteArrayOutputStream.reset();
                    try {
                        dataOutputStream.writeBytes(strU);
                        dataOutputStream.writeByte(0);
                        dataOutputStream.writeBytes(str);
                        dataOutputStream.writeByte(0);
                        dataOutputStream.writeLong(j2);
                        dataOutputStream.writeLong(jB);
                        dataOutputStream.write(bArr);
                        dataOutputStream.flush();
                        os8 os8Var7 = new os8(byteArrayOutputStream.toByteArray());
                        int iA = os8Var7.a();
                        for (ibc ibcVar : this.H) {
                            os8Var7.M(0);
                            ibcVar.e(iA, os8Var7);
                        }
                        if (j == -9223372036854775807L) {
                            arrayDeque2.addLast(new b95(iA, j3, true));
                            this.w += iA;
                        } else if (arrayDeque2.isEmpty()) {
                            for (ibc ibcVar2 : this.H) {
                                ibcVar2.a(j, 1, iA, 0, null);
                            }
                        } else {
                            arrayDeque2.addLast(new b95(iA, j, false));
                            this.w += iA;
                        }
                    } catch (IOException e) {
                        ms4.l(e);
                        return 0;
                    }
                }
                jw4Var2 = jw4Var;
            } else {
                jw4Var2.u(i33);
            }
            k(jw4Var2.getPosition());
        }
        ibc ibcVar3 = d95Var.a;
        ebc ebcVar8 = d95Var.b;
        String str2 = "video/hevc";
        if (this.q == 3) {
            this.B = !d95Var.n ? d95Var.d.d[d95Var.f] : ebcVar8.h[d95Var.f];
            b bVar = d95Var.d.a.g;
            this.E = !((!Objects.equals(bVar.p, "video/avc") ? !(!Objects.equals(bVar.p, "video/hevc") || (i & 128) == 0) : (i & 64) != 0) ? false : z);
            if (d95Var.f < d95Var.i) {
                jw4Var2.u(this.B);
                zac zacVarB = d95Var.b();
                if (zacVarB != null) {
                    os8 os8Var8 = ebcVar8.n;
                    int i35 = zacVarB.d;
                    if (i35 != 0) {
                        os8Var8.N(i35);
                    }
                    int i36 = d95Var.f;
                    if (ebcVar8.k && ebcVar8.l[i36]) {
                        os8Var8.N(os8Var8.G() * 6);
                    }
                }
                if (!d95Var.c()) {
                    this.A = null;
                }
                this.q = 3;
                return 0;
            }
            if (d95Var.d.a.h == z) {
                this.B -= 8;
                jw4Var2.u(8);
            }
            boolean zEquals = "audio/ac4".equals(d95Var.d.a.g.p);
            int i37 = this.B;
            if (zEquals) {
                this.C = d95Var.d(i37, 7);
                fy0.f(this.B, os8Var);
                ibcVar3.e(7, os8Var);
                iD = this.C + 7;
                this.C = iD;
                i4 = 0;
            } else {
                i4 = 0;
                iD = d95Var.d(i37, 0);
                this.C = iD;
            }
            this.B += iD;
            this.q = 4;
            this.D = i4;
        }
        mbc mbcVar = d95Var.d;
        wac wacVar = mbcVar.a;
        long j21 = !d95Var.n ? mbcVar.f[d95Var.f] : ebcVar8.i[d95Var.f];
        int i38 = wacVar.k;
        b bVar2 = wacVar.g;
        if (i38 == 0) {
            b bVar3 = d95Var.l;
            if (bVar3 != null && gze.g(bVar2.p)) {
                b bVarK = gze.k(jw4Var2, this.B, d95Var.m);
                d95Var.m = bVarK;
                e75 e75VarA = bVarK.a();
                e75VarA.s = bVar3.t;
                ibcVar3.g(new b(e75VarA));
                d95Var.l = null;
            }
            while (true) {
                int i39 = this.C;
                int i40 = this.B;
                if (i39 >= i40) {
                    break;
                }
                this.C += ibcVar3.c(jw4Var2, i40 - i39, false);
            }
        } else {
            os8 os8Var9 = this.f;
            byte[] bArr2 = os8Var9.a;
            bArr2[0] = 0;
            bArr2[1] = 0;
            bArr2[2] = 0;
            int i41 = 4 - i38;
            while (true) {
                i38 = i38;
                if (this.C < this.B) {
                    int i42 = this.D;
                    if (i42 == 0) {
                        if (this.I.length > 0 || !this.E) {
                            int iO = u9f.o(bVar2);
                            if (i38 + iO <= this.B - this.C) {
                                i3 = iO;
                            } else {
                                i3 = 0;
                            }
                        } else {
                            i3 = 0;
                        }
                        jw4Var2.readFully(bArr2, i41, i38 + i3);
                        os8Var9.M(0);
                        int iM7 = os8Var9.m();
                        if (iM7 < 0) {
                            throw ParserException.a(null, "Invalid NAL length");
                        }
                        this.D = iM7 - i3;
                        os8 os8Var10 = this.e;
                        int i43 = i41;
                        os8Var10.M(0);
                        ibcVar3.e(4, os8Var10);
                        this.C += 4;
                        this.B += i43;
                        if (this.I.length > 0 && i3 > 0 && (strM = u9f.m(bVar2)) != null) {
                            switch (strM.hashCode()) {
                                case -1662541442:
                                    if (strM.equals(str2)) {
                                        b = 0;
                                    } else {
                                        b = -1;
                                    }
                                    break;
                                case 1331836730:
                                    if (strM.equals("video/avc")) {
                                        b = 1;
                                    } else {
                                        b = -1;
                                    }
                                    break;
                                case 1331856911:
                                    if (strM.equals("video/vvc")) {
                                        b = 2;
                                    } else {
                                        b = -1;
                                    }
                                    break;
                                default:
                                    b = -1;
                                    break;
                            }
                            switch (b) {
                                case 0:
                                    if (((bArr2[4] & 126) >> 1) == 39) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    break;
                                case 1:
                                    if ((bArr2[4] & 31) == c) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    break;
                                case 2:
                                    if (((bArr2[5] & 248) >> 3) == 23) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    break;
                                default:
                                    z2 = false;
                                    break;
                            }
                        } else {
                            z2 = false;
                        }
                        this.F = z2;
                        ibcVar3.e(i3, os8Var9);
                        this.C += i3;
                        if (i3 > 0 && !this.E && u9f.n(bArr2, i3, bVar2)) {
                            this.E = true;
                        }
                        i41 = i43;
                    } else {
                        int i44 = i41;
                        if (this.F) {
                            os8 os8Var11 = this.g;
                            os8Var11.J(i42);
                            jw4Var2.readFully(os8Var11.a, 0, this.D);
                            ibcVar3.e(this.D, os8Var11);
                            int i45 = this.D;
                            int iW = u9f.w(os8Var11.a, os8Var11.c);
                            os8Var11.M(0);
                            os8Var11.L(iW);
                            int i46 = bVar2.r;
                            if (i46 == -1) {
                                if (qcVar.b != 0) {
                                    qcVar.I(0);
                                }
                            } else if (qcVar.b != i46) {
                                qcVar.I(i46);
                            }
                            qcVar.a(j21, os8Var11);
                            if ((d95Var.a() & 4) != 0) {
                                qcVar.v(0);
                            }
                            iC = i45;
                        } else {
                            iC = ibcVar3.c(jw4Var2, i42, false);
                        }
                        this.C += iC;
                        this.D -= iC;
                        i41 = i44;
                        str2 = str2;
                    }
                    c = 6;
                }
            }
        }
        int iA2 = d95Var.a();
        if (!this.E) {
            iA2 |= 67108864;
        }
        int i47 = iA2;
        zac zacVarB2 = d95Var.b();
        long j22 = j21;
        ibcVar3.a(j22, i47, this.B, 0, zacVarB2 != null ? zacVarB2.c : null);
        while (!arrayDeque2.isEmpty()) {
            b95 b95Var = (b95) arrayDeque2.removeFirst();
            this.w -= b95Var.c;
            long j23 = b95Var.a;
            if (b95Var.b) {
                j23 += j22;
            }
            long j24 = j23;
            for (ibc ibcVar4 : this.H) {
                ibcVar4.a(j24, 1, b95Var.c, this.w, null);
            }
        }
        if (!d95Var.c()) {
            this.A = null;
        }
        this.q = 3;
        return 0;
    }

    @Override // defpackage.iw4
    public final boolean b(jw4 jw4Var) {
        up9 up9VarU;
        dcb dcbVarI = wmf.i(jw4Var, true);
        if (dcbVarI != null) {
            up9VarU = b66.u(dcbVarI);
        } else {
            f45 f45Var = b66.b;
            up9VarU = up9.e;
        }
        this.p = up9VarU;
        return dcbVarI == null;
    }

    @Override // defpackage.iw4
    public final void c(long j, long j2) {
        SparseArray sparseArray = this.d;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            ((d95) sparseArray.valueAt(i)).e();
        }
        this.m.clear();
        this.w = 0;
        ((PriorityQueue) this.n.f).clear();
        this.x = j2;
        this.l.clear();
        this.M = -1L;
        f();
    }

    @Override // defpackage.iw4
    public final List d() {
        return this.p;
    }

    @Override // defpackage.iw4
    public final void e(kw4 kw4Var) {
        int i;
        int i2 = this.b;
        if ((i2 & 32) == 0) {
            kw4Var = new m30(kw4Var, this.a);
        }
        this.G = kw4Var;
        f();
        ibc[] ibcVarArr = new ibc[2];
        this.H = ibcVarArr;
        int i3 = 100;
        int i4 = 0;
        if ((i2 & 4) != 0) {
            ibcVarArr[0] = this.G.v(100, 5);
            i = 1;
            i3 = 101;
        } else {
            i = 0;
        }
        ibc[] ibcVarArr2 = (ibc[]) mmc.K(i, this.H);
        this.H = ibcVarArr2;
        for (ibc ibcVar : ibcVarArr2) {
            ibcVar.g(O);
        }
        List list = this.c;
        this.I = new ibc[list.size()];
        while (i4 < this.I.length) {
            ibc ibcVarV = this.G.v(i3, 3);
            ibcVarV.g((b) list.get(i4));
            this.I[i4] = ibcVarV;
            i4++;
            i3++;
        }
    }

    public final void f() {
        this.q = 0;
        this.t = 0;
    }

    public final void h(jqa jqaVar, q15 q15Var) {
        this.G.y(jqaVar);
        this.J = true;
        q15Var.a = this.M;
        f();
    }

    /* JADX WARN: Code duplicated, block: B:299:0x06ac  */
    public final void k(long j) throws ParserException {
        zx7 zx7Var;
        long j2;
        dv3 dv3Var;
        int i;
        dv3 dv3Var2;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        int i2;
        int i3;
        byte[] bArr;
        int i4;
        boolean z;
        ArrayList arrayList4;
        int i5;
        boolean z2;
        int i6;
        while (true) {
            ArrayDeque arrayDeque = this.l;
            if (arrayDeque.isEmpty() || ((p38) arrayDeque.peek()).c != j) {
                break;
            }
            p38 p38Var = (p38) arrayDeque.pop();
            int i7 = p38Var.b;
            ArrayList arrayList5 = p38Var.e;
            ArrayList arrayList6 = p38Var.d;
            int i8 = 12;
            SparseArray sparseArray = this.d;
            int i9 = this.b;
            if (i7 == 1836019574) {
                DrmInitData drmInitDataG = g(arrayList6);
                p38 p38VarM = p38Var.m(1836475768);
                p38VarM.getClass();
                SparseArray sparseArray2 = new SparseArray();
                ArrayList arrayList7 = p38VarM.d;
                int size = arrayList7.size();
                int i10 = 0;
                long jB = -9223372036854775807L;
                while (i10 < size) {
                    q38 q38Var = (q38) arrayList7.get(i10);
                    int i11 = q38Var.b;
                    os8 os8Var = q38Var.c;
                    if (i11 == 1953654136) {
                        os8Var.M(i8);
                        arrayList = arrayList7;
                        Pair pairCreate = Pair.create(Integer.valueOf(os8Var.m()), new dv3(os8Var.m() - 1, os8Var.m(), os8Var.m(), os8Var.m()));
                        sparseArray2.put(((Integer) pairCreate.first).intValue(), (dv3) pairCreate.second);
                    } else {
                        arrayList = arrayList7;
                        if (i11 == 1835362404) {
                            os8Var.M(8);
                            jB = vy0.e(os8Var.m()) == 0 ? os8Var.B() : os8Var.F();
                        }
                    }
                    i10++;
                    arrayList7 = arrayList;
                    i8 = 12;
                }
                p38 p38VarM2 = p38Var.m(1835365473);
                zx7 zx7VarF = p38VarM2 != null ? vy0.f(p38VarM2) : null;
                xc5 xc5Var = new xc5();
                q38 q38VarN = p38Var.n(1969517665);
                if (q38VarN != null) {
                    zx7 zx7VarK = vy0.k(q38VarN, (i9 & 1024) != 0);
                    xc5Var.b(zx7VarK);
                    zx7Var = zx7VarK;
                } else {
                    zx7Var = null;
                }
                q38 q38VarN2 = p38Var.n(1836476516);
                q38VarN2.getClass();
                zx7 zx7Var2 = new zx7(vy0.g(q38VarN2.c));
                ArrayList arrayListJ = vy0.j(p38Var, xc5Var, jB, drmInitDataG, (i9 & 16) != 0, false, new a95(this, 0), false);
                int size2 = arrayListJ.size();
                if (sparseArray.size() == 0) {
                    String strB = oif.b(arrayListJ);
                    int i12 = 0;
                    while (i12 < size2) {
                        mbc mbcVar = (mbc) arrayListJ.get(i12);
                        wac wacVar = mbcVar.a;
                        boolean z3 = wacVar.m;
                        int i13 = wacVar.a;
                        b bVar = wacVar.g;
                        int i14 = size2;
                        String str = strB;
                        long j3 = wacVar.e;
                        int i15 = wacVar.b;
                        if (z3) {
                            ibc ibcVarV = this.G.v(i12, i15);
                            ibcVarV.d(j3);
                            e75 e75VarA = bVar.a();
                            e75VarA.n = vy7.l(str);
                            if (i15 == 1) {
                                int i16 = xc5Var.a;
                                j2 = j3;
                                if (i16 != -1 && (i = xc5Var.b) != -1) {
                                    e75VarA.M = i16;
                                    e75VarA.N = i;
                                }
                            } else {
                                j2 = j3;
                            }
                            iff.g(i15, zx7VarF, e75VarA, bVar.m, zx7Var, zx7Var2);
                            if (sparseArray2.size() == 1) {
                                dv3Var = (dv3) sparseArray2.valueAt(0);
                            } else {
                                dv3Var = (dv3) sparseArray2.get(i13);
                                dv3Var.getClass();
                            }
                            sparseArray.put(i13, new d95(ibcVarV, mbcVar, dv3Var, new b(e75VarA)));
                            this.y = Math.max(this.y, j2);
                        }
                        i12++;
                        size2 = i14;
                        strB = str;
                        arrayListJ = arrayListJ;
                    }
                    this.G.n();
                } else {
                    ArrayList arrayList8 = arrayListJ;
                    int i17 = 0;
                    int i18 = 0;
                    while (i17 < size2) {
                        ArrayList arrayList9 = arrayList8;
                        if (((mbc) arrayList9.get(i17)).a.m) {
                            i18++;
                        }
                        i17++;
                        arrayList8 = arrayList9;
                    }
                    ArrayList arrayList10 = arrayList8;
                    crf.q(sparseArray.size() == i18);
                    for (int i19 = 0; i19 < size2; i19++) {
                        mbc mbcVar2 = (mbc) arrayList10.get(i19);
                        wac wacVar2 = mbcVar2.a;
                        boolean z4 = wacVar2.m;
                        int i20 = wacVar2.a;
                        if (z4) {
                            d95 d95Var = (d95) sparseArray.get(i20);
                            if (sparseArray2.size() == 1) {
                                dv3Var2 = (dv3) sparseArray2.valueAt(0);
                            } else {
                                dv3Var2 = (dv3) sparseArray2.get(i20);
                                dv3Var2.getClass();
                            }
                            d95Var.d = mbcVar2;
                            d95Var.e = dv3Var2;
                            if (d95Var.l == null) {
                                d95Var.a.g(d95Var.m);
                            }
                            d95Var.e();
                        }
                    }
                }
            } else if (i7 == 1836019558) {
                int size3 = arrayList5.size();
                int i21 = 0;
                while (i21 < size3) {
                    p38 p38Var2 = (p38) arrayList5.get(i21);
                    if (p38Var2.b == 1953653094) {
                        q38 q38VarN3 = p38Var2.n(1952868452);
                        ArrayList arrayList11 = p38Var2.d;
                        q38VarN3.getClass();
                        os8 os8Var2 = q38VarN3.c;
                        os8Var2.M(8);
                        int iM = os8Var2.m();
                        byte[] bArr2 = vy0.a;
                        d95 d95Var2 = (d95) sparseArray.get(os8Var2.m());
                        if (d95Var2 == null) {
                            size3 = size3;
                            d95Var2 = null;
                        } else {
                            ebc ebcVar = d95Var2.b;
                            if ((iM & 1) != 0) {
                                long jF = os8Var2.F();
                                ebcVar.b = jF;
                                ebcVar.c = jF;
                            }
                            dv3 dv3Var3 = d95Var2.e;
                            ebcVar.a = new dv3((iM & 2) != 0 ? os8Var2.m() - 1 : dv3Var3.a, (iM & 8) != 0 ? os8Var2.m() : dv3Var3.b, (iM & 16) != 0 ? os8Var2.m() : dv3Var3.c, (iM & 32) != 0 ? os8Var2.m() : dv3Var3.d);
                        }
                        if (d95Var2 != null) {
                            ebc ebcVar2 = d95Var2.b;
                            long j4 = ebcVar2.p;
                            boolean z5 = ebcVar2.q;
                            d95Var2.e();
                            d95Var2.n = true;
                            q38 q38VarN4 = p38Var2.n(1952867444);
                            if (q38VarN4 == null || (i9 & 2) != 0) {
                                ebcVar2.p = j4;
                                ebcVar2.q = z5;
                            } else {
                                os8 os8Var3 = q38VarN4.c;
                                os8Var3.M(8);
                                ebcVar2.p = vy0.e(os8Var3.m()) == 1 ? os8Var3.F() : os8Var3.B();
                                ebcVar2.q = true;
                            }
                            int size4 = arrayList11.size();
                            int i22 = 0;
                            int i23 = 0;
                            int i24 = 0;
                            while (true) {
                                i3 = 1953658222;
                                if (i22 >= size4) {
                                    break;
                                }
                                q38 q38Var2 = (q38) arrayList11.get(i22);
                                ArrayList arrayList12 = arrayList5;
                                if (q38Var2.b == 1953658222) {
                                    os8 os8Var4 = q38Var2.c;
                                    os8Var4.M(12);
                                    int iD = os8Var4.D();
                                    if (iD > 0) {
                                        i24 += iD;
                                        i23++;
                                    }
                                }
                                i22++;
                                arrayList5 = arrayList12;
                            }
                            arrayList2 = arrayList5;
                            d95Var2.h = 0;
                            d95Var2.g = 0;
                            d95Var2.f = 0;
                            ebcVar2.d = i23;
                            ebcVar2.e = i24;
                            if (ebcVar2.g.length < i23) {
                                ebcVar2.f = new long[i23];
                                ebcVar2.g = new int[i23];
                            }
                            if (ebcVar2.h.length < i24) {
                                int i25 = (i24 * 125) / 100;
                                ebcVar2.h = new int[i25];
                                ebcVar2.i = new long[i25];
                                ebcVar2.j = new boolean[i25];
                                ebcVar2.l = new boolean[i25];
                            }
                            int i26 = 0;
                            int i27 = 0;
                            int i28 = 0;
                            while (true) {
                                long jA = 0;
                                if (i26 >= size4) {
                                    arrayList3 = arrayList6;
                                    ArrayList arrayList13 = arrayList11;
                                    i2 = i21;
                                    wac wacVar3 = d95Var2.d.a;
                                    dv3 dv3Var4 = ebcVar2.a;
                                    dv3Var4.getClass();
                                    int i29 = dv3Var4.a;
                                    zac[] zacVarArr = wacVar3.n;
                                    zac zacVar = zacVarArr == null ? null : zacVarArr[i29];
                                    q38 q38VarN5 = p38Var2.n(1935763834);
                                    if (q38VarN5 != null) {
                                        zacVar.getClass();
                                        os8 os8Var5 = q38VarN5.c;
                                        int i30 = zacVar.d;
                                        os8Var5.M(8);
                                        int iM2 = os8Var5.m();
                                        byte[] bArr3 = vy0.a;
                                        if ((iM2 & 1) == 1) {
                                            os8Var5.N(8);
                                        }
                                        int iZ = os8Var5.z();
                                        int iD2 = os8Var5.D();
                                        if (iD2 > ebcVar2.e) {
                                            StringBuilder sbM = px3.m(iD2, "Saiz sample count ", " is greater than fragment sample count");
                                            sbM.append(ebcVar2.e);
                                            throw ParserException.a(null, sbM.toString());
                                        }
                                        if (iZ == 0) {
                                            boolean[] zArr = ebcVar2.l;
                                            i4 = 0;
                                            for (int i31 = 0; i31 < iD2; i31++) {
                                                int iZ2 = os8Var5.z();
                                                i4 += iZ2;
                                                zArr[i31] = iZ2 > i30;
                                            }
                                            z = false;
                                        } else {
                                            boolean z6 = iZ > i30;
                                            i4 = iZ * iD2;
                                            z = false;
                                            Arrays.fill(ebcVar2.l, 0, iD2, z6);
                                        }
                                        Arrays.fill(ebcVar2.l, iD2, ebcVar2.e, z);
                                        if (i4 > 0) {
                                            ebcVar2.n.J(i4);
                                            ebcVar2.k = true;
                                            ebcVar2.o = true;
                                        }
                                    }
                                    q38 q38VarN6 = p38Var2.n(1935763823);
                                    if (q38VarN6 != null) {
                                        os8 os8Var6 = q38VarN6.c;
                                        os8Var6.M(8);
                                        int iM3 = os8Var6.m();
                                        byte[] bArr4 = vy0.a;
                                        if ((iM3 & 1) == 1) {
                                            os8Var6.N(8);
                                        }
                                        int iD3 = os8Var6.D();
                                        if (iD3 != 1) {
                                            throw ParserException.a(null, "Unexpected saio entry count: " + iD3);
                                        }
                                        ebcVar2.c += vy0.e(iM3) == 0 ? os8Var6.B() : os8Var6.F();
                                    }
                                    q38 q38VarN7 = p38Var2.n(1936027235);
                                    if (q38VarN7 != null) {
                                        i(q38VarN7.c, 0, ebcVar2);
                                    }
                                    String str2 = zacVar != null ? zacVar.b : null;
                                    os8 os8Var7 = null;
                                    os8 os8Var8 = null;
                                    int i32 = 0;
                                    while (i32 < arrayList13.size()) {
                                        ArrayList arrayList14 = arrayList13;
                                        q38 q38Var3 = (q38) arrayList14.get(i32);
                                        os8 os8Var9 = q38Var3.c;
                                        int i33 = q38Var3.b;
                                        if (i33 == 1935828848) {
                                            os8Var9.M(12);
                                            if (os8Var9.m() == 1936025959) {
                                                os8Var8 = os8Var9;
                                            }
                                        } else if (i33 == 1936158820) {
                                            os8Var9.M(12);
                                            if (os8Var9.m() == 1936025959) {
                                                os8Var7 = os8Var9;
                                            }
                                        }
                                        i32++;
                                        arrayList13 = arrayList14;
                                    }
                                    ArrayList arrayList15 = arrayList13;
                                    if (os8Var8 != null && os8Var7 != null) {
                                        os8Var8.M(8);
                                        int iE = vy0.e(os8Var8.m());
                                        os8Var8.N(4);
                                        if (iE == 1) {
                                            os8Var8.N(4);
                                        }
                                        if (os8Var8.m() != 1) {
                                            throw ParserException.b("Entry count in sbgp != 1 (unsupported).");
                                        }
                                        os8Var7.M(8);
                                        int iE2 = vy0.e(os8Var7.m());
                                        os8Var7.N(4);
                                        long jB2 = iE2 >= 1 ? os8Var7.B() : 0L;
                                        if (iE2 >= 2) {
                                            os8Var7.N(4);
                                        }
                                        if (os8Var7.B() != 1) {
                                            throw ParserException.b("Entry count in sgpd != 1 (unsupported).");
                                        }
                                        if (iE2 >= 1 && jB2 == 0) {
                                            os8Var7.N(4);
                                        }
                                        os8Var7.N(1);
                                        int iZ3 = os8Var7.z();
                                        int i34 = (iZ3 & 240) >> 4;
                                        int i35 = iZ3 & 15;
                                        boolean z7 = os8Var7.z() == 1;
                                        if (z7) {
                                            int iZ4 = os8Var7.z();
                                            byte[] bArr5 = new byte[16];
                                            os8Var7.k(bArr5, 0, 16);
                                            if (iZ4 == 0) {
                                                int iZ5 = os8Var7.z();
                                                byte[] bArr6 = new byte[iZ5];
                                                os8Var7.k(bArr6, 0, iZ5);
                                                bArr = bArr6;
                                            } else {
                                                bArr = null;
                                            }
                                            ebcVar2.k = true;
                                            ebcVar2.m = new zac(z7, str2, iZ4, bArr5, i34, i35, bArr);
                                        }
                                    }
                                    int size5 = arrayList15.size();
                                    for (int i36 = 0; i36 < size5; i36++) {
                                        q38 q38Var4 = (q38) arrayList15.get(i36);
                                        if (q38Var4.b == 1970628964) {
                                            os8 os8Var10 = q38Var4.c;
                                            os8Var10.M(8);
                                            byte[] bArr7 = this.h;
                                            os8Var10.k(bArr7, 0, 16);
                                            if (Arrays.equals(bArr7, N)) {
                                                i(os8Var10, 16, ebcVar2);
                                            }
                                        }
                                    }
                                    break;
                                }
                                q38 q38Var5 = (q38) arrayList11.get(i26);
                                if (q38Var5.b == i3) {
                                    int i37 = i27 + 1;
                                    os8 os8Var11 = q38Var5.c;
                                    os8Var11.M(8);
                                    int iM4 = os8Var11.m();
                                    byte[] bArr8 = vy0.a;
                                    wac wacVar4 = d95Var2.d.a;
                                    dv3 dv3Var5 = ebcVar2.a;
                                    String str3 = mmc.a;
                                    ebcVar2.g[i27] = os8Var11.D();
                                    long[] jArr = ebcVar2.f;
                                    int i38 = i28;
                                    long j5 = ebcVar2.b;
                                    jArr[i27] = j5;
                                    if ((iM4 & 1) != 0) {
                                        jArr[i27] = j5 + ((long) os8Var11.m());
                                    }
                                    boolean z8 = (iM4 & 4) != 0;
                                    int iM5 = dv3Var5.d;
                                    if (z8) {
                                        iM5 = os8Var11.m();
                                    }
                                    boolean z9 = (iM4 & 256) != 0;
                                    boolean z10 = z8;
                                    boolean z11 = (iM4 & 512) != 0;
                                    boolean z12 = (iM4 & 1024) != 0;
                                    boolean z13 = (iM4 & 2048) != 0;
                                    boolean z14 = z12;
                                    c66 c66Var = wacVar4.i;
                                    int i39 = i27;
                                    c66 c66Var2 = wacVar4.j;
                                    if (c66Var != null) {
                                        i5 = iM5;
                                        z2 = z9;
                                        if (c66Var.b != 1 || c66Var2 == null) {
                                            arrayList4 = arrayList11;
                                        } else {
                                            if (c66Var.a(0) == 0) {
                                                arrayList4 = arrayList11;
                                            } else {
                                                long jA2 = c66Var.a(0);
                                                long j6 = wacVar4.d;
                                                RoundingMode roundingMode = RoundingMode.DOWN;
                                                long jP = mmc.P(jA2, 1000000L, j6, roundingMode);
                                                arrayList4 = arrayList11;
                                                i6 = jP + mmc.P(c66Var2.a(0), 1000000L, wacVar4.c, roundingMode) >= wacVar4.e ? 0 : 0;
                                            }
                                            jA = c66Var2.a(i6);
                                        }
                                    } else {
                                        arrayList4 = arrayList11;
                                        i5 = iM5;
                                        z2 = z9;
                                    }
                                    int[] iArr = ebcVar2.h;
                                    long[] jArr2 = ebcVar2.i;
                                    boolean[] zArr2 = ebcVar2.j;
                                    boolean z15 = wacVar4.b == 2 && (i9 & 1) != 0;
                                    i28 = i38 + ebcVar2.g[i39];
                                    long j7 = wacVar4.c;
                                    long j8 = ebcVar2.p;
                                    int i40 = i38;
                                    while (i40 < i28) {
                                        int iM6 = z2 ? os8Var11.m() : dv3Var5.b;
                                        boolean[] zArr3 = zArr2;
                                        if (iM6 < 0) {
                                            throw ParserException.a(null, "Unexpected negative value: " + iM6);
                                        }
                                        int iM7 = z11 ? os8Var11.m() : dv3Var5.c;
                                        if (iM7 < 0) {
                                            throw ParserException.a(null, "Unexpected negative value: " + iM7);
                                        }
                                        int iM8 = z14 ? os8Var11.m() : (i40 == 0 && z10) ? i5 : dv3Var5.d;
                                        long jP2 = mmc.P((((long) (z13 ? os8Var11.m() : 0)) + j8) - jA, 1000000L, j7, RoundingMode.DOWN);
                                        jArr2[i40] = jP2;
                                        if (!ebcVar2.q) {
                                            jArr2[i40] = jP2 + d95Var2.d.i;
                                        }
                                        iArr[i40] = iM7;
                                        zArr3[i40] = ((iM8 >> 16) & 1) == 0 && (!z15 || i40 == 0);
                                        j8 += (long) iM6;
                                        i40++;
                                        i28 = i28;
                                        zArr2 = zArr3;
                                        z15 = z15;
                                        dv3Var5 = dv3Var5;
                                        os8Var11 = os8Var11;
                                    }
                                    ebcVar2.p = j8;
                                    i27 = i37;
                                } else {
                                    arrayList4 = arrayList11;
                                }
                                i26++;
                                size4 = size4;
                                arrayList6 = arrayList6;
                                i21 = i21;
                                arrayList11 = arrayList4;
                                i3 = 1953658222;
                            }
                        } else {
                            arrayList2 = arrayList5;
                            arrayList3 = arrayList6;
                            i2 = i21;
                        }
                    } else {
                        size3 = size3;
                        arrayList2 = arrayList5;
                        arrayList3 = arrayList6;
                        i2 = i21;
                    }
                    i21 = i2 + 1;
                    size3 = size3;
                    arrayList5 = arrayList2;
                    arrayList6 = arrayList3;
                }
                DrmInitData drmInitDataG2 = g(arrayList6);
                if (drmInitDataG2 != null) {
                    int size6 = sparseArray.size();
                    for (int i41 = 0; i41 < size6; i41++) {
                        d95 d95Var3 = (d95) sparseArray.valueAt(i41);
                        wac wacVar5 = d95Var3.d.a;
                        dv3 dv3Var6 = d95Var3.b.a;
                        String str4 = mmc.a;
                        int i42 = dv3Var6.a;
                        zac[] zacVarArr2 = wacVar5.n;
                        zac zacVar2 = zacVarArr2 == null ? null : zacVarArr2[i42];
                        DrmInitData drmInitDataA = drmInitDataG2.a(zacVar2 != null ? zacVar2.b : null);
                        e75 e75VarA2 = d95Var3.m.a();
                        e75VarA2.s = drmInitDataA;
                        b bVar2 = new b(e75VarA2);
                        if (d95Var3.l != null) {
                            d95Var3.l = bVar2;
                        } else {
                            d95Var3.a.g(bVar2);
                        }
                    }
                }
                if (this.x != -9223372036854775807L) {
                    int size7 = sparseArray.size();
                    for (int i43 = 0; i43 < size7; i43++) {
                        d95 d95Var4 = (d95) sparseArray.valueAt(i43);
                        long j9 = this.x;
                        int i44 = d95Var4.f;
                        while (true) {
                            ebc ebcVar3 = d95Var4.b;
                            if (i44 >= ebcVar3.e || ebcVar3.i[i44] > j9) {
                                break;
                            }
                            if (ebcVar3.j[i44]) {
                                d95Var4.i = i44;
                            }
                            i44++;
                        }
                    }
                    this.x = -9223372036854775807L;
                }
            } else if (!arrayDeque.isEmpty()) {
                ((p38) arrayDeque.peek()).e.add(p38Var);
            }
        }
        f();
    }

    @Override // defpackage.iw4
    public final void release() {
    }
}
