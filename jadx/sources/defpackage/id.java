package defpackage;

import androidx.media3.common.b;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class id implements mk4 {
    public static final byte[] x = {73, 68, 51};
    public final boolean a;
    public final String d;
    public final int e;
    public final String f;
    public String g;
    public ibc h;
    public ibc i;
    public boolean m;
    public boolean n;
    public int q;
    public boolean r;
    public int t;
    public ibc v;
    public long w;
    public final rn1 b = new rn1(new byte[7], 7);
    public final os8 c = new os8(Arrays.copyOf(x, 10));
    public int o = -1;
    public int p = -1;
    public long s = -9223372036854775807L;
    public long u = -9223372036854775807L;
    public int j = 0;
    public int k = 0;
    public int l = 256;

    public id(int i, String str, String str2, boolean z) {
        this.a = z;
        this.d = str;
        this.e = i;
        this.f = str2;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x0205  */
    /* JADX WARN: Multi-variable type inference failed */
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
    @Override // defpackage.mk4
    public final void a(os8 os8Var) {
        byte b;
        int i;
        int i2;
        char c;
        int i3;
        char c2;
        int i4;
        int i5;
        int i6;
        this.h.getClass();
        String str = mmc.a;
        while (os8Var.a() > 0) {
            int i7 = this.j;
            byte b2 = -1;
            os8 os8Var2 = this.c;
            int i8 = 3;
            rn1 rn1Var = this.b;
            int i9 = 0;
            int i10 = 4;
            int i11 = 1;
            if (i7 == 0) {
                byte[] bArr = os8Var.a;
                int i12 = os8Var.b;
                int i13 = os8Var.c;
                while (true) {
                    if (i12 < i13) {
                        int i14 = i12 + 1;
                        int i15 = i8;
                        byte b3 = bArr[i12];
                        int i16 = b3 & 255;
                        if (this.l == 512 && ((65280 | (((byte) i16) & 255 ? 1 : 0) ? 1 : 0) & 65526) == 65520) {
                            if (!this.n) {
                                int i17 = i12 - 1;
                                os8Var.M(i12);
                                byte[] bArr2 = rn1Var.b;
                                if (os8Var.a() < i11) {
                                    b = -1;
                                } else {
                                    os8Var.k(bArr2, i9, i11);
                                    rn1Var.m(i10);
                                    int iG = rn1Var.g(i11);
                                    int i18 = this.o;
                                    if (i18 == -1 || iG == i18) {
                                        if (this.p != -1) {
                                            byte[] bArr3 = rn1Var.b;
                                            if (os8Var.a() >= i11) {
                                                os8Var.k(bArr3, i9, i11);
                                                rn1Var.m(2);
                                                i4 = 4;
                                                if (rn1Var.g(4) != this.p) {
                                                    b = -1;
                                                } else {
                                                    os8Var.M(i14);
                                                }
                                            }
                                        } else {
                                            i4 = 4;
                                        }
                                        byte[] bArr4 = rn1Var.b;
                                        if (os8Var.a() >= i4) {
                                            os8Var.k(bArr4, i9, i4);
                                            rn1Var.m(14);
                                            int iG2 = rn1Var.g(13);
                                            if (iG2 < 7) {
                                                b = -1;
                                            } else {
                                                byte[] bArr5 = os8Var.a;
                                                int i19 = os8Var.c;
                                                int i20 = i17 + iG2;
                                                if (i20 < i19) {
                                                    byte b4 = bArr5[i20];
                                                    b = -1;
                                                    if (b4 == -1) {
                                                        int i21 = i20 + 1;
                                                        if (i21 != i19) {
                                                            byte b5 = bArr5[i21];
                                                            if (((65280 | (b5 & 255 ? 1 : 0) ? 1 : 0) & 65526) == 65520 && ((b5 & 8) >> 3) == iG) {
                                                            }
                                                        }
                                                    } else if (b4 == 73 && ((i5 = i20 + 1) == i19 || (bArr5[i5] == 68 && ((i6 = i20 + 2) == i19 || bArr5[i6] == 51)))) {
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        b = -1;
                                    }
                                }
                                i = 1;
                            }
                            this.q = (b3 & 8) >> 3;
                            this.m = (b3 & 1) == 0;
                            if (this.n) {
                                this.j = i15;
                                this.k = 0;
                            } else {
                                this.j = 1;
                                this.k = 0;
                            }
                            os8Var.M(i14);
                        } else {
                            b = b2;
                            i = i11;
                        }
                        int i22 = this.l;
                        int i23 = i16 | i22;
                        if (i23 == 329) {
                            i2 = 3;
                            c = 256;
                            i3 = 0;
                            c2 = 2;
                            this.l = 768;
                        } else if (i23 == 511) {
                            i2 = 3;
                            c = 256;
                            i3 = 0;
                            c2 = 2;
                            this.l = 512;
                        } else if (i23 == 836) {
                            i2 = 3;
                            c = 256;
                            i3 = 0;
                            c2 = 2;
                            this.l = 1024;
                        } else if (i23 != 1075) {
                            c = 256;
                            if (i22 != 256) {
                                this.l = 256;
                                i2 = 3;
                                i3 = 0;
                                c2 = 2;
                            } else {
                                i2 = 3;
                                i3 = 0;
                                c2 = 2;
                            }
                            i11 = i;
                            b2 = b;
                            i10 = 4;
                            i9 = i3;
                            i8 = i2;
                        } else {
                            this.j = 2;
                            this.k = 3;
                            this.t = 0;
                            os8Var2.M(0);
                            os8Var.M(i14);
                        }
                        i12 = i14;
                        i11 = i;
                        b2 = b;
                        i10 = 4;
                        i9 = i3;
                        i8 = i2;
                    } else {
                        os8Var.M(i12);
                    }
                }
            } else if (i7 != 1) {
                if (i7 == 2) {
                    byte[] bArr6 = os8Var2.a;
                    int iMin = Math.min(os8Var.a(), 10 - this.k);
                    os8Var.k(bArr6, this.k, iMin);
                    int i24 = this.k + iMin;
                    this.k = i24;
                    if (i24 == 10) {
                        this.i.e(10, os8Var2);
                        os8Var2.M(6);
                        ibc ibcVar = this.i;
                        int iY = os8Var2.y() + 10;
                        this.j = 4;
                        this.k = 10;
                        this.v = ibcVar;
                        this.w = 0L;
                        this.t = iY;
                    }
                } else if (i7 == 3) {
                    int i25 = this.m ? 7 : 5;
                    byte[] bArr7 = rn1Var.b;
                    int iMin2 = Math.min(os8Var.a(), i25 - this.k);
                    os8Var.k(bArr7, this.k, iMin2);
                    int i26 = this.k + iMin2;
                    this.k = i26;
                    if (i26 == i25) {
                        rn1Var.m(0);
                        if (this.r) {
                            rn1Var.o(10);
                        } else {
                            int iG3 = rn1Var.g(2) + 1;
                            if (iG3 != 2) {
                                q8f.B("AdtsReader", "Detected audio object type: " + iG3 + ", but assuming AAC LC.");
                                iG3 = 2;
                            }
                            rn1Var.o(5);
                            int iG4 = rn1Var.g(3);
                            int i27 = this.p;
                            byte[] bArr8 = {(byte) (((iG3 << 3) & 248) | ((i27 >> 1) & 7)), (byte) (((iG4 << 3) & 120) | ((i27 << 7) & 128))};
                            z0 z0VarG = ol.g(new rn1(bArr8, 2), false);
                            e75 e75Var = new e75();
                            e75Var.a = this.g;
                            e75Var.n = vy7.l(this.f);
                            e75Var.o = vy7.l("audio/mp4a-latm");
                            e75Var.k = z0VarG.c;
                            e75Var.I = z0VarG.b;
                            e75Var.K = z0VarG.a;
                            e75Var.r = Collections.singletonList(bArr8);
                            e75Var.d = this.d;
                            e75Var.f = this.e;
                            b bVar = new b(e75Var);
                            this.s = 1024000000 / ((long) bVar.L);
                            this.h.g(bVar);
                            this.r = true;
                        }
                        rn1Var.o(4);
                        int iG5 = rn1Var.g(13);
                        int i28 = iG5 - 7;
                        if (this.m) {
                            i28 = iG5 - 9;
                        }
                        ibc ibcVar2 = this.h;
                        long j = this.s;
                        this.j = 4;
                        this.k = 0;
                        this.v = ibcVar2;
                        this.w = j;
                        this.t = i28;
                    }
                } else {
                    if (i7 != 4) {
                        g8a.p();
                        return;
                    }
                    int iMin3 = Math.min(os8Var.a(), this.t - this.k);
                    this.v.e(iMin3, os8Var);
                    int i29 = this.k + iMin3;
                    this.k = i29;
                    if (i29 == this.t) {
                        crf.q(this.u != -9223372036854775807L);
                        this.v.a(this.u, 1, this.t, 0, null);
                        this.u += this.w;
                        this.j = 0;
                        this.k = 0;
                        this.l = 256;
                    }
                }
            } else if (os8Var.a() != 0) {
                rn1Var.b[0] = os8Var.a[os8Var.b];
                rn1Var.m(2);
                int iG6 = rn1Var.g(4);
                int i30 = this.p;
                if (i30 == -1 || iG6 == i30) {
                    if (!this.n) {
                        this.n = true;
                        this.o = this.q;
                        this.p = iG6;
                    }
                    this.j = 3;
                    this.k = 0;
                } else {
                    this.n = false;
                    this.j = 0;
                    this.k = 0;
                    this.l = 256;
                }
            }
        }
    }

    @Override // defpackage.mk4
    public final void b() {
        this.u = -9223372036854775807L;
        this.n = false;
        this.j = 0;
        this.k = 0;
        this.l = 256;
    }

    @Override // defpackage.mk4
    public final void c(kw4 kw4Var, i3a i3aVar) {
        i3aVar.a();
        i3aVar.b();
        this.g = (String) i3aVar.e;
        i3aVar.b();
        ibc ibcVarV = kw4Var.v(i3aVar.c, 1);
        this.h = ibcVarV;
        this.v = ibcVarV;
        if (!this.a) {
            this.i = new v74();
            return;
        }
        i3aVar.a();
        i3aVar.b();
        ibc ibcVarV2 = kw4Var.v(i3aVar.c, 5);
        this.i = ibcVarV2;
        e75 e75Var = new e75();
        i3aVar.b();
        e75Var.a = (String) i3aVar.e;
        e75Var.n = vy7.l(this.f);
        e75Var.o = vy7.l("application/id3");
        ibcVarV2.g(new b(e75Var));
    }

    @Override // defpackage.mk4
    public final void f(int i, long j) {
        this.u = j;
    }
}
