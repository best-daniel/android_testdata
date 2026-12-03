package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ebb implements Iterable, yp6 {
    public static final ebb e = new ebb(0, 0, 0, null);
    public final long a;
    public final long b;
    public final long c;
    public final long[] d;

    public ebb(long j, long j2, long j3, long[] jArr) {
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = jArr;
    }

    public final ebb a(ebb ebbVar) {
        long[] jArr;
        ebb ebbVarC = this;
        ebb ebbVar2 = e;
        if (ebbVar == ebbVar2) {
            return ebbVarC;
        }
        if (ebbVarC == ebbVar2) {
            return ebbVar2;
        }
        long j = ebbVar.c;
        long j2 = ebbVar.c;
        long[] jArr2 = ebbVar.d;
        long j3 = ebbVar.b;
        long j4 = ebbVar.a;
        long j5 = ebbVarC.c;
        if (j == j5 && jArr2 == (jArr = ebbVarC.d)) {
            return new ebb(ebbVarC.a & (~j4), ebbVarC.b & (~j3), j5, jArr);
        }
        if (jArr2 != null) {
            for (long j6 : jArr2) {
                ebbVarC = ebbVarC.c(j6);
            }
        }
        if (j3 != 0) {
            for (int i = 0; i < 64; i++) {
                if (((1 << i) & j3) != 0) {
                    ebbVarC = ebbVarC.c(((long) i) + j2);
                }
            }
        }
        if (j4 != 0) {
            for (int i2 = 0; i2 < 64; i2++) {
                if (((1 << i2) & j4) != 0) {
                    ebbVarC = ebbVarC.c(((long) i2) + j2 + 64);
                }
            }
        }
        return ebbVarC;
    }

    public final ebb c(long j) {
        long[] jArr;
        int iC;
        long[] jArr2;
        long j2 = j - this.c;
        if (rg6.f(j2, 0L) >= 0 && rg6.f(j2, 64L) < 0) {
            long j3 = 1 << ((int) j2);
            long j4 = this.b;
            if ((j4 & j3) != 0) {
                return new ebb(this.a, j4 & (~j3), this.c, this.d);
            }
        } else if (rg6.f(j2, 64L) >= 0 && rg6.f(j2, 128L) < 0) {
            long j5 = 1 << (((int) j2) - 64);
            long j6 = this.a;
            if ((j6 & j5) != 0) {
                return new ebb(j6 & (~j5), this.b, this.c, this.d);
            }
        } else if (rg6.f(j2, 0L) < 0 && (jArr = this.d) != null && (iC = e0f.c(jArr, j)) >= 0) {
            int length = jArr.length;
            int i = length - 1;
            if (i == 0) {
                jArr2 = null;
            } else {
                long[] jArr3 = new long[i];
                if (iC > 0) {
                    x40.m(0, 0, iC, jArr, jArr3);
                }
                if (iC < i) {
                    x40.m(iC, iC + 1, length, jArr, jArr3);
                }
                jArr2 = jArr3;
            }
            return new ebb(this.a, this.b, this.c, jArr2);
        }
        return this;
    }

    public final boolean f(long j) {
        long[] jArr;
        long j2 = j - this.c;
        if (rg6.f(j2, 0L) >= 0 && rg6.f(j2, 64L) < 0) {
            return ((1 << ((int) j2)) & this.b) != 0;
        }
        if (rg6.f(j2, 64L) < 0 || rg6.f(j2, 128L) >= 0) {
            return rg6.f(j2, 0L) <= 0 && (jArr = this.d) != null && e0f.c(jArr, j) >= 0;
        }
        return ((1 << (((int) j2) + (-64))) & this.a) != 0;
    }

    public final ebb h(ebb ebbVar) {
        ebb ebbVarI;
        long[] jArr;
        ebb ebbVarI2 = this;
        ebb ebbVar2 = e;
        if (ebbVar == ebbVar2) {
            return ebbVarI2;
        }
        if (ebbVarI2 == ebbVar2) {
            return ebbVar;
        }
        long j = ebbVar.c;
        long j2 = ebbVar.c;
        long[] jArr2 = ebbVar.d;
        long j3 = ebbVar.b;
        long j4 = ebbVar.a;
        long j5 = ebbVarI2.c;
        long j6 = ebbVarI2.b;
        long j7 = ebbVarI2.a;
        if (j == j5 && jArr2 == (jArr = ebbVarI2.d)) {
            return new ebb(j7 | j4, j6 | j3, j5, jArr);
        }
        int i = 0;
        long[] jArr3 = ebbVarI2.d;
        if (jArr3 != null) {
            if (jArr2 != null) {
                for (long j8 : jArr2) {
                    ebbVarI2 = ebbVarI2.i(j8);
                }
            }
            if (j3 != 0) {
                for (int i2 = 0; i2 < 64; i2++) {
                    if (((1 << i2) & j3) != 0) {
                        ebbVarI2 = ebbVarI2.i(((long) i2) + j2);
                    }
                }
            }
            if (j4 != 0) {
                while (i < 64) {
                    if (((1 << i) & j4) != 0) {
                        ebbVarI2 = ebbVarI2.i(((long) i) + j2 + 64);
                    }
                    i++;
                }
            }
            return ebbVarI2;
        }
        if (jArr3 != null) {
            ebbVarI = ebbVar;
            for (long j9 : jArr3) {
                ebbVarI = ebbVarI.i(j9);
            }
        } else {
            ebbVarI = ebbVar;
        }
        long j10 = ebbVarI2.c;
        if (j6 != 0) {
            for (int i3 = 0; i3 < 64; i3++) {
                if (((1 << i3) & j6) != 0) {
                    ebbVarI = ebbVarI.i(((long) i3) + j10);
                }
            }
        }
        if (j7 != 0) {
            while (i < 64) {
                if (((1 << i) & j7) != 0) {
                    ebbVarI = ebbVarI.i(((long) i) + j10 + 64);
                }
                i++;
            }
        }
        return ebbVarI;
    }

    /* JADX WARN: Code duplicated, block: B:75:0x0150  */
    public final ebb i(long j) {
        long[] jArr;
        long j2;
        long j3;
        long[] jArr2;
        long[] jArr3;
        int i;
        v58 v58Var;
        long j4 = this.c;
        long j5 = j - j4;
        long j6 = 0;
        int iF = rg6.f(j5, 0L);
        long j7 = this.b;
        if (iF < 0 || rg6.f(j5, 64L) >= 0) {
            int iF2 = rg6.f(j5, 64L);
            long j8 = this.a;
            int i2 = 64;
            if (iF2 < 0 || rg6.f(j5, 128L) >= 0) {
                int iF3 = rg6.f(j5, 128L);
                long[] jArr4 = this.d;
                if (iF3 < 0) {
                    if (jArr4 == null) {
                        return new ebb(this.a, this.b, this.c, new long[]{j});
                    }
                    int iC = e0f.c(jArr4, j);
                    if (iC < 0) {
                        int i3 = -(iC + 1);
                        int length = jArr4.length;
                        long[] jArr5 = new long[length + 1];
                        x40.m(0, 0, i3, jArr4, jArr5);
                        x40.m(i3 + 1, i3, length, jArr4, jArr5);
                        jArr5[i3] = j;
                        return new ebb(this.a, this.b, this.c, jArr5);
                    }
                } else if (!f(j)) {
                    long j9 = ((j + 1) / 64) * 64;
                    if (rg6.f(j9, 0L) < 0) {
                        j9 = 9223372036854775680L;
                    }
                    long j10 = j8;
                    nn6 nn6Var = null;
                    while (true) {
                        if (rg6.f(j4, j9) >= 0) {
                            jArr = null;
                            j2 = j4;
                            j3 = j7;
                            break;
                        }
                        if (j7 != j6) {
                            if (nn6Var == null) {
                                nn6Var = new nn6();
                                if (jArr4 != null) {
                                    long[] jArrCopyOf = Arrays.copyOf(jArr4, jArr4.length);
                                    jArr = null;
                                    v58Var = new v58(jArrCopyOf.length);
                                    int i4 = v58Var.b;
                                    if (i4 < 0) {
                                        rr3.g("");
                                        throw null;
                                    }
                                    j3 = j6;
                                    if (jArrCopyOf.length != 0) {
                                        int length2 = jArrCopyOf.length + i4;
                                        long[] jArrCopyOf2 = v58Var.a;
                                        if (jArrCopyOf2.length < length2) {
                                            jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, Math.max(length2, (jArrCopyOf2.length * 3) / 2));
                                            v58Var.a = jArrCopyOf2;
                                        }
                                        int i5 = v58Var.b;
                                        if (i4 != i5) {
                                            x40.m(jArrCopyOf.length + i4, i4, i5, jArrCopyOf2, jArrCopyOf2);
                                        }
                                        x40.m(i4, 0, jArrCopyOf.length, jArrCopyOf, jArrCopyOf2);
                                        v58Var.b += jArrCopyOf.length;
                                    }
                                } else {
                                    j3 = j6;
                                    jArr = null;
                                    v58Var = new v58();
                                }
                                nn6Var.a = v58Var;
                            } else {
                                j3 = j6;
                                jArr = null;
                            }
                            i = i2;
                            for (int i6 = 0; i6 < i; i6++) {
                                if (((1 << i6) & j7) != j3) {
                                    ((v58) nn6Var.a).a(((long) i6) + j4);
                                }
                            }
                        } else {
                            j3 = j6;
                            i = i2;
                            jArr = null;
                        }
                        if (j10 == j3) {
                            j2 = j9;
                            break;
                        }
                        j4 += 64;
                        i2 = i;
                        j7 = j10;
                        j6 = j3;
                        j10 = j6;
                    }
                    if (nn6Var == null) {
                        jArr2 = jArr4;
                    } else {
                        v58 v58Var2 = (v58) nn6Var.a;
                        int i7 = v58Var2.b;
                        if (i7 == 0) {
                            jArr3 = jArr;
                        } else {
                            long[] jArr6 = new long[i7];
                            long[] jArr7 = v58Var2.a;
                            for (int i8 = 0; i8 < i7; i8++) {
                                jArr6[i8] = jArr7[i8];
                            }
                            jArr3 = jArr6;
                        }
                        if (jArr3 == null) {
                            jArr2 = jArr4;
                        } else {
                            jArr2 = jArr3;
                        }
                    }
                    return new ebb(j10, j3, j2, jArr2).i(j);
                }
            } else {
                long j11 = 1 << (((int) j5) - 64);
                if ((j8 & j11) == 0) {
                    return new ebb(j8 | j11, this.b, this.c, this.d);
                }
            }
        } else {
            long j12 = 1 << ((int) j5);
            if ((j7 & j12) == 0) {
                return new ebb(this.a, j7 | j12, this.c, this.d);
            }
        }
        return this;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return ava.c(new dbb(this, null));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(" [");
        ArrayList arrayList = new ArrayList(kv2.d(this, 10));
        Iterator it = iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(((Number) it.next()).longValue()));
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append((CharSequence) "");
        int size = arrayList.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = arrayList.get(i2);
            i++;
            if (i > 1) {
                sb2.append((CharSequence) ", ");
            }
            if (obj != null ? obj instanceof CharSequence : true) {
                sb2.append((CharSequence) obj);
            } else if (obj instanceof Character) {
                sb2.append(((Character) obj).charValue());
            } else {
                sb2.append((CharSequence) obj.toString());
            }
        }
        sb2.append((CharSequence) "");
        sb.append(sb2.toString());
        sb.append(']');
        return sb.toString();
    }
}
