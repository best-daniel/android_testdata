package defpackage;

import android.util.SparseArray;
import androidx.media3.common.b;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ak5 implements mk4 {
    public final ura a;
    public final boolean b;
    public final boolean c;
    public long g;
    public String i;
    public ibc j;
    public zj5 k;
    public boolean l;
    public boolean n;
    public final boolean[] h = new boolean[3];
    public final hu4 d = new hu4(7);
    public final hu4 e = new hu4(8);
    public final hu4 f = new hu4(6);
    public long m = -9223372036854775807L;
    public final os8 o = new os8();

    public ak5(ura uraVar, boolean z, boolean z2) {
        this.a = uraVar;
        this.b = z;
        this.c = z2;
    }

    @Override // defpackage.mk4
    public final void a(os8 os8Var) {
        int i;
        this.j.getClass();
        String str = mmc.a;
        int i2 = os8Var.b;
        int i3 = os8Var.c;
        byte[] bArr = os8Var.a;
        this.g += (long) os8Var.a();
        this.j.e(os8Var.a(), os8Var);
        while (true) {
            int iK = u9f.k(bArr, i2, i3, this.h);
            if (iK == i3) {
                h(bArr, i2, i3);
                return;
            }
            int i4 = bArr[iK + 3] & 31;
            if (iK <= 0 || bArr[iK - 1] != 0) {
                i = 3;
            } else {
                iK--;
                i = 4;
            }
            int i5 = iK;
            int i6 = i;
            int i7 = i5 - i2;
            if (i7 > 0) {
                h(bArr, i2, i5);
            }
            int i8 = i3 - i5;
            long j = this.g - ((long) i8);
            g(i8, i7 < 0 ? -i7 : 0, j, this.m);
            i(j, i4, this.m);
            i2 = i5 + i6;
        }
    }

    @Override // defpackage.mk4
    public final void b() {
        this.g = 0L;
        this.n = false;
        this.m = -9223372036854775807L;
        u9f.h(this.h);
        this.d.f();
        this.e.f();
        this.f.f();
        this.a.d.v(0);
        zj5 zj5Var = this.k;
        if (zj5Var != null) {
            zj5Var.k = false;
            zj5Var.o = false;
            yj5 yj5Var = zj5Var.n;
            yj5Var.b = false;
            yj5Var.a = false;
        }
    }

    @Override // defpackage.mk4
    public final void c(kw4 kw4Var, i3a i3aVar) {
        i3aVar.a();
        i3aVar.b();
        this.i = (String) i3aVar.e;
        i3aVar.b();
        ibc ibcVarV = kw4Var.v(i3aVar.c, 2);
        this.j = ibcVarV;
        this.k = new zj5(ibcVarV, this.b, this.c);
        this.a.b(kw4Var, i3aVar);
    }

    @Override // defpackage.mk4
    public final void e() {
        this.j.getClass();
        String str = mmc.a;
        this.a.d.v(0);
        g(0, 0, this.g, this.m);
        i(this.g, 9, this.m);
        g(0, 0, this.g, this.m);
    }

    @Override // defpackage.mk4
    public final void f(int i, long j) {
        this.m = j;
        this.n = ((i & 2) != 0) | this.n;
    }

    /* JADX WARN: Code duplicated, block: B:65:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:66:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:70:0x020e  */
    /* JADX WARN: Code duplicated, block: B:73:0x0215  */
    /* JADX WARN: Code duplicated, block: B:92:0x0252  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void g(int i, int i2, long j, long j2) {
        long j3;
        int i3;
        long j4;
        long j5;
        boolean z;
        boolean z2;
        int i4;
        int i5;
        int i6;
        int i7;
        boolean z3;
        qc qcVar = this.a.d;
        if (!this.l || this.k.c) {
            hu4 hu4Var = this.d;
            hu4Var.d(i2);
            hu4 hu4Var2 = this.e;
            hu4Var2.d(i2);
            boolean z4 = this.l;
            boolean z5 = hu4Var.e;
            if (z4) {
                if (z5) {
                    s88 s88VarU = u9f.u((byte[]) hu4Var.f, 3, hu4Var.c);
                    qcVar.I(s88VarU.s);
                    this.k.d.append(s88VarU.d, s88VarU);
                    hu4Var.f();
                } else if (hu4Var2.e) {
                    ps8 ps8Var = new ps8((byte[]) hu4Var2.f, 4, hu4Var2.c);
                    int iH = ps8Var.h();
                    int iH2 = ps8Var.h();
                    ps8Var.k();
                    this.k.e.append(iH, new r88(iH, iH2, ps8Var.f()));
                    hu4Var2.f();
                }
            } else if (z5 && hu4Var2.e) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(Arrays.copyOf((byte[]) hu4Var.f, hu4Var.c));
                arrayList.add(Arrays.copyOf((byte[]) hu4Var2.f, hu4Var2.c));
                s88 s88VarU2 = u9f.u((byte[]) hu4Var.f, 3, hu4Var.c);
                int i8 = s88VarU2.s;
                ps8 ps8Var2 = new ps8((byte[]) hu4Var2.f, 4, hu4Var2.c);
                int iH3 = ps8Var2.h();
                int iH4 = ps8Var2.h();
                ps8Var2.k();
                r88 r88Var = new r88(iH3, iH4, ps8Var2.f());
                int i9 = s88VarU2.a;
                int i10 = s88VarU2.b;
                int i11 = s88VarU2.c;
                byte[] bArr = bu2.a;
                String str = String.format("avc1.%02X%02X%02X", Integer.valueOf(i9), Integer.valueOf(i10), Integer.valueOf(i11));
                ibc ibcVar = this.j;
                e75 e75Var = new e75();
                e75Var.a = this.i;
                e75Var.n = vy7.l("video/mp2t");
                e75Var.o = vy7.l("video/avc");
                e75Var.k = str;
                e75Var.v = s88VarU2.e;
                e75Var.w = s88VarU2.f;
                e75Var.G = new tv2(s88VarU2.p, s88VarU2.q, s88VarU2.r, null, s88VarU2.h + 8, s88VarU2.i + 8);
                e75Var.D = s88VarU2.g;
                e75Var.r = arrayList;
                e75Var.q = i8;
                ibcVar.g(new b(e75Var));
                this.l = true;
                qcVar.I(i8);
                this.k.d.append(s88VarU2.d, s88VarU2);
                this.k.e.append(iH3, r88Var);
                hu4Var.f();
                hu4Var2.f();
            }
        }
        hu4 hu4Var3 = this.f;
        if (hu4Var3.d(i2)) {
            int iW = u9f.w((byte[]) hu4Var3.f, hu4Var3.c);
            byte[] bArr2 = (byte[]) hu4Var3.f;
            os8 os8Var = this.o;
            os8Var.K(bArr2, iW);
            os8Var.M(4);
            qcVar.a(j2, os8Var);
        }
        zj5 zj5Var = this.k;
        boolean z6 = this.l;
        if (zj5Var.i == 9) {
            if (z6 && zj5Var.o) {
                j3 = zj5Var.j;
                i3 = i + ((int) (j - j3));
                j4 = zj5Var.q;
                if (j4 != -9223372036854775807L) {
                    j5 = zj5Var.p;
                    if (j3 != j5) {
                        zj5Var.a.a(j4, zj5Var.r ? 1 : 0, (int) (j3 - j5), i3, null);
                    }
                }
            }
            zj5Var.p = zj5Var.j;
            zj5Var.q = zj5Var.l;
            zj5Var.r = false;
            zj5Var.o = true;
        } else if (zj5Var.c) {
            yj5 yj5Var = zj5Var.n;
            yj5 yj5Var2 = zj5Var.m;
            if (yj5Var.a) {
                if (yj5Var2.a) {
                    s88 s88Var = yj5Var.c;
                    s88Var.getClass();
                    s88 s88Var2 = yj5Var2.c;
                    s88Var2.getClass();
                    int i12 = s88Var2.m;
                    if (yj5Var.f != yj5Var2.f || yj5Var.g != yj5Var2.g || yj5Var.h != yj5Var2.h || ((yj5Var.i && yj5Var2.i && yj5Var.j != yj5Var2.j) || (((i5 = yj5Var.d) != (i6 = yj5Var2.d) && (i5 == 0 || i6 == 0)) || (((i7 = s88Var.m) == 0 && i12 == 0 && (yj5Var.m != yj5Var2.m || yj5Var.n != yj5Var2.n)) || ((i7 == 1 && i12 == 1 && (yj5Var.o != yj5Var2.o || yj5Var.p != yj5Var2.p)) || (z3 = yj5Var.k) != yj5Var2.k || (z3 && yj5Var.l != yj5Var2.l)))))) {
                        if (z6) {
                            j3 = zj5Var.j;
                            i3 = i + ((int) (j - j3));
                            j4 = zj5Var.q;
                            if (j4 != -9223372036854775807L) {
                                j5 = zj5Var.p;
                                if (j3 != j5) {
                                    zj5Var.a.a(j4, zj5Var.r ? 1 : 0, (int) (j3 - j5), i3, null);
                                }
                            }
                        }
                        zj5Var.p = zj5Var.j;
                        zj5Var.q = zj5Var.l;
                        zj5Var.r = false;
                        zj5Var.o = true;
                    }
                } else {
                    if (z6) {
                        j3 = zj5Var.j;
                        i3 = i + ((int) (j - j3));
                        j4 = zj5Var.q;
                        if (j4 != -9223372036854775807L) {
                            j5 = zj5Var.p;
                            if (j3 != j5) {
                                zj5Var.a.a(j4, zj5Var.r ? 1 : 0, (int) (j3 - j5), i3, null);
                            }
                        }
                    }
                    zj5Var.p = zj5Var.j;
                    zj5Var.q = zj5Var.l;
                    zj5Var.r = false;
                    zj5Var.o = true;
                }
            }
        }
        if (zj5Var.b) {
            yj5 yj5Var3 = zj5Var.n;
            z = yj5Var3.b && ((i4 = yj5Var3.e) == 7 || i4 == 2);
        } else {
            z = zj5Var.s;
        }
        boolean z7 = zj5Var.r;
        int i13 = zj5Var.i;
        if (i13 == 5) {
            z2 = true;
        } else if (z) {
            z2 = true;
            if (i13 != 1) {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        boolean z8 = z7 | z2;
        zj5Var.r = z8;
        zj5Var.i = 24;
        if (z8) {
            this.n = false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:108:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x0102  */
    /* JADX WARN: Code duplicated, block: B:59:0x0104  */
    /* JADX WARN: Code duplicated, block: B:61:0x0107  */
    /* JADX WARN: Code duplicated, block: B:64:0x010e  */
    /* JADX WARN: Code duplicated, block: B:65:0x0113  */
    /* JADX WARN: Code duplicated, block: B:68:0x0118  */
    /* JADX WARN: Code duplicated, block: B:71:0x011f  */
    /* JADX WARN: Code duplicated, block: B:81:0x0139  */
    public final void h(byte[] bArr, int i, int i2) {
        boolean zF;
        boolean zF2;
        boolean z;
        boolean z2;
        int iH;
        int i3;
        int iG;
        int i4;
        int i5;
        int i6;
        if (!this.l || this.k.c) {
            this.d.a(bArr, i, i2);
            this.e.a(bArr, i, i2);
        }
        this.f.a(bArr, i, i2);
        zj5 zj5Var = this.k;
        SparseArray sparseArray = zj5Var.e;
        ps8 ps8Var = zj5Var.f;
        if (zj5Var.k) {
            int i7 = i2 - i;
            byte[] bArrCopyOf = zj5Var.g;
            int length = bArrCopyOf.length;
            int i8 = zj5Var.h + i7;
            if (length < i8) {
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, i8 * 2);
                zj5Var.g = bArrCopyOf;
            }
            System.arraycopy(bArr, i, bArrCopyOf, zj5Var.h, i7);
            int i9 = zj5Var.h + i7;
            zj5Var.h = i9;
            ps8Var.d = zj5Var.g;
            ps8Var.c = 0;
            ps8Var.e = 0;
            ps8Var.b = i9;
            ps8Var.f = 0;
            ps8Var.a();
            if (ps8Var.b(8)) {
                ps8Var.k();
                int iG2 = ps8Var.g(2);
                ps8Var.l(5);
                if (ps8Var.c()) {
                    ps8Var.h();
                    if (ps8Var.c()) {
                        int iH2 = ps8Var.h();
                        if (!zj5Var.c) {
                            zj5Var.k = false;
                            yj5 yj5Var = zj5Var.n;
                            yj5Var.e = iH2;
                            yj5Var.b = true;
                            return;
                        }
                        if (ps8Var.c()) {
                            int iH3 = ps8Var.h();
                            if (sparseArray.indexOfKey(iH3) < 0) {
                                zj5Var.k = false;
                                return;
                            }
                            r88 r88Var = (r88) sparseArray.get(iH3);
                            SparseArray sparseArray2 = zj5Var.d;
                            int i10 = r88Var.a;
                            boolean z3 = r88Var.b;
                            s88 s88Var = (s88) sparseArray2.get(i10);
                            boolean z4 = s88Var.j;
                            int i11 = s88Var.n;
                            int i12 = s88Var.l;
                            if (z4) {
                                if (!ps8Var.b(2)) {
                                    return;
                                } else {
                                    ps8Var.l(2);
                                }
                            }
                            if (ps8Var.b(i12)) {
                                int iG3 = ps8Var.g(i12);
                                if (!s88Var.k) {
                                    if (ps8Var.b(1)) {
                                        zF = ps8Var.f();
                                        if (!zF) {
                                            zF2 = false;
                                        } else {
                                            if (!ps8Var.b(1)) {
                                                return;
                                            }
                                            zF2 = ps8Var.f();
                                            z = true;
                                        }
                                        if (zj5Var.i == 5) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        if (z2) {
                                            iH = 0;
                                        } else if (!ps8Var.c()) {
                                            return;
                                        } else {
                                            iH = ps8Var.h();
                                        }
                                        i3 = s88Var.m;
                                        if (i3 != 0) {
                                            if (ps8Var.b(i11)) {
                                                iG = ps8Var.g(i11);
                                                if (!z3 && !zF) {
                                                    if (!ps8Var.c()) {
                                                        return;
                                                    }
                                                    i6 = ps8Var.i();
                                                    i4 = 0;
                                                }
                                                i5 = 0;
                                                yj5 yj5Var2 = zj5Var.n;
                                                yj5Var2.c = s88Var;
                                                yj5Var2.d = iG2;
                                                yj5Var2.e = iH2;
                                                yj5Var2.f = iG3;
                                                yj5Var2.g = iH3;
                                                yj5Var2.h = zF;
                                                yj5Var2.i = z;
                                                yj5Var2.j = zF2;
                                                yj5Var2.k = z2;
                                                yj5Var2.l = iH;
                                                yj5Var2.m = iG;
                                                yj5Var2.n = i6;
                                                yj5Var2.o = i4;
                                                yj5Var2.p = i5;
                                                yj5Var2.a = true;
                                                yj5Var2.b = true;
                                                zj5Var.k = false;
                                            }
                                            return;
                                        }
                                        if (i3 == 1 || s88Var.o) {
                                            iG = 0;
                                        } else {
                                            if (!ps8Var.c()) {
                                                return;
                                            }
                                            int i13 = ps8Var.i();
                                            if (!z3 || zF) {
                                                i4 = i13;
                                                iG = 0;
                                                i6 = 0;
                                                i5 = 0;
                                            } else {
                                                if (!ps8Var.c()) {
                                                    return;
                                                }
                                                i5 = ps8Var.i();
                                                i6 = 0;
                                                i4 = i13;
                                                iG = 0;
                                            }
                                        }
                                        yj5 yj5Var3 = zj5Var.n;
                                        yj5Var3.c = s88Var;
                                        yj5Var3.d = iG2;
                                        yj5Var3.e = iH2;
                                        yj5Var3.f = iG3;
                                        yj5Var3.g = iH3;
                                        yj5Var3.h = zF;
                                        yj5Var3.i = z;
                                        yj5Var3.j = zF2;
                                        yj5Var3.k = z2;
                                        yj5Var3.l = iH;
                                        yj5Var3.m = iG;
                                        yj5Var3.n = i6;
                                        yj5Var3.o = i4;
                                        yj5Var3.p = i5;
                                        yj5Var3.a = true;
                                        yj5Var3.b = true;
                                        zj5Var.k = false;
                                        i4 = 0;
                                        i6 = 0;
                                        i5 = 0;
                                        yj5 yj5Var4 = zj5Var.n;
                                        yj5Var4.c = s88Var;
                                        yj5Var4.d = iG2;
                                        yj5Var4.e = iH2;
                                        yj5Var4.f = iG3;
                                        yj5Var4.g = iH3;
                                        yj5Var4.h = zF;
                                        yj5Var4.i = z;
                                        yj5Var4.j = zF2;
                                        yj5Var4.k = z2;
                                        yj5Var4.l = iH;
                                        yj5Var4.m = iG;
                                        yj5Var4.n = i6;
                                        yj5Var4.o = i4;
                                        yj5Var4.p = i5;
                                        yj5Var4.a = true;
                                        yj5Var4.b = true;
                                        zj5Var.k = false;
                                    }
                                    return;
                                }
                                zF = false;
                                zF2 = false;
                                z = zF2;
                                if (zj5Var.i == 5) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (z2) {
                                    iH = 0;
                                } else if (!ps8Var.c()) {
                                    return;
                                } else {
                                    iH = ps8Var.h();
                                }
                                i3 = s88Var.m;
                                if (i3 != 0) {
                                    if (i3 == 1) {
                                    }
                                    iG = 0;
                                } else {
                                    if (ps8Var.b(i11)) {
                                        return;
                                    }
                                    iG = ps8Var.g(i11);
                                    if (!z3) {
                                    }
                                }
                                i4 = 0;
                                i6 = 0;
                                i5 = 0;
                                yj5 yj5Var5 = zj5Var.n;
                                yj5Var5.c = s88Var;
                                yj5Var5.d = iG2;
                                yj5Var5.e = iH2;
                                yj5Var5.f = iG3;
                                yj5Var5.g = iH3;
                                yj5Var5.h = zF;
                                yj5Var5.i = z;
                                yj5Var5.j = zF2;
                                yj5Var5.k = z2;
                                yj5Var5.l = iH;
                                yj5Var5.m = iG;
                                yj5Var5.n = i6;
                                yj5Var5.o = i4;
                                yj5Var5.p = i5;
                                yj5Var5.a = true;
                                yj5Var5.b = true;
                                zj5Var.k = false;
                            }
                        }
                    }
                }
            }
        }
    }

    public final void i(long j, int i, long j2) {
        if (!this.l || this.k.c) {
            this.d.g(i);
            this.e.g(i);
        }
        this.f.g(i);
        zj5 zj5Var = this.k;
        boolean z = this.n;
        zj5Var.i = i;
        zj5Var.l = j2;
        zj5Var.j = j;
        zj5Var.s = z;
        if (!zj5Var.b || i != 1) {
            if (!zj5Var.c) {
                return;
            }
            if (i != 5 && i != 1 && i != 2) {
                return;
            }
        }
        yj5 yj5Var = zj5Var.m;
        zj5Var.m = zj5Var.n;
        zj5Var.n = yj5Var;
        yj5Var.b = false;
        yj5Var.a = false;
        zj5Var.h = 0;
        zj5Var.k = true;
    }
}
