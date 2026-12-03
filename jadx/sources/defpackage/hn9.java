package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hn9 {
    public final zk a;
    public final jn b;
    public final vd7 c;
    public final g68 d;
    public boolean e;
    public boolean f;
    public boolean g;
    public kk h;
    public long i;
    public final sk9 j;
    public final p68 k;

    public hn9(zk zkVar) {
        this.a = zkVar;
        jn jnVar = new jn((char) 0, 15);
        jnVar.c = new long[192];
        jnVar.d = new long[192];
        this.b = jnVar;
        this.c = new vd7();
        this.d = new g68();
        this.i = -1L;
        this.j = new sk9(this, 1);
        this.k = new p68();
    }

    public static boolean c(we8 we8Var) {
        lp8 lp8Var = we8Var.Z1;
        return (lp8Var == null || mcf.d(((ri5) lp8Var).b())) ? false : true;
    }

    public static long e(lw6 lw6Var) {
        i9 i9Var = lw6Var.T1;
        we8 we8Var = (we8) i9Var.e;
        long jE = 0;
        for (we8 we8Var2 = (v86) i9Var.d; we8Var2 != null && we8Var2 != we8Var; we8Var2 = we8Var2.E1) {
            if (c(we8Var2)) {
                return 9223372034707292159L;
            }
            jE = pa6.e(jE, we8Var2.N1);
        }
        return jE;
    }

    public static void h(lw6 lw6Var) {
        if (!lw6Var.c || c((we8) lw6Var.T1.e)) {
            return;
        }
        lw6Var.c = false;
        if (lw6Var.e) {
            lw6Var.d = e(lw6Var);
            lw6Var.e = false;
        }
        if (pa6.c(lw6Var.d, 9223372034707292159L)) {
            return;
        }
        d78 d78VarA = lw6Var.A();
        Object[] objArr = d78VarA.a;
        int i = d78VarA.c;
        for (int i2 = 0; i2 < i; i2++) {
            h((lw6) objArr[i2]);
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0252  */
    /* JADX WARN: Code duplicated, block: B:103:0x025b A[LOOP:11: B:102:0x0259->B:103:0x025b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:106:0x0264 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:107:0x0266 A[LOOP:9: B:95:0x0235->B:107:0x0266, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:110:0x026f A[ADDED_TO_REGION, LOOP:12: B:110:0x026f->B:111:0x0271, LOOP_START, PHI: r1
      0x026f: PHI (r1v9 g7c) = (r1v8 g7c), (r1v10 g7c) binds: [B:109:0x026d, B:111:0x0271] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:111:0x0271 A[LOOP:12: B:110:0x026f->B:111:0x0271, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:115:0x027c  */
    /* JADX WARN: Code duplicated, block: B:135:0x0215 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:0x0269 A[EDGE_INSN: B:136:0x0269->B:108:0x0269 BREAK  A[LOOP:9: B:95:0x0235->B:107:0x0266], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:137:0x0269 A[EDGE_INSN: B:137:0x0269->B:108:0x0269 BREAK  A[LOOP:9: B:95:0x0235->B:107:0x0266], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:139:0x025e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:142:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x0188  */
    /* JADX WARN: Code duplicated, block: B:73:0x0197 A[ADDED_TO_REGION, LOOP:7: B:73:0x0197->B:74:0x0199, LOOP_START, PHI: r3
      0x0197: PHI (r3v8 g7c) = (r3v7 g7c), (r3v9 g7c) binds: [B:72:0x0195, B:74:0x0199] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:74:0x0199 A[LOOP:7: B:73:0x0197->B:74:0x0199, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:77:0x01da  */
    /* JADX WARN: Code duplicated, block: B:85:0x0201  */
    /* JADX WARN: Code duplicated, block: B:88:0x021f  */
    /* JADX WARN: Code duplicated, block: B:92:0x0227  */
    /* JADX WARN: Code duplicated, block: B:94:0x0234  */
    /* JADX WARN: Code duplicated, block: B:97:0x0241  */
    /* JADX WARN: Code duplicated, block: B:99:0x024c  */
    public final void a() {
        boolean z;
        long j;
        int i;
        long j2;
        long j3;
        int i2;
        long j4;
        Object[] objArr;
        long[] jArr;
        int length;
        g7c g7cVar;
        int i3;
        long j5;
        int i4;
        long j6;
        int i5;
        g7c g7cVar2;
        long[] jArr2;
        long[] jArr3;
        int i6;
        int i7;
        int i8;
        long j7;
        long j8;
        float[] fArr;
        g7c g7cVar3;
        long[] jArr4;
        long j9;
        long j10;
        kk kkVar = this.h;
        if (kkVar != null) {
            this.a.removeCallbacks(kkVar);
            this.h = null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z2 = this.e;
        boolean z3 = z2 || this.f;
        jn jnVar = this.b;
        boolean z4 = true;
        vd7 vd7Var = this.c;
        if (z2) {
            this.e = false;
            g68 g68Var = this.d;
            Object[] objArr2 = g68Var.a;
            int i9 = g68Var.b;
            for (int i10 = 0; i10 < i9; i10++) {
                ((ma5) objArr2[i10]).invoke();
            }
            long[] jArr5 = (long[]) jnVar.c;
            int i11 = jnVar.b;
            int i12 = 0;
            while (i12 < jArr5.length - 2 && i12 < i11) {
                long j11 = jArr5[i12 + 2];
                boolean z5 = z4;
                int i13 = i11;
                if ((((int) (j11 >> 60)) & 1) != 0) {
                    long j12 = jArr5[i12];
                    long j13 = jArr5[i12 + 1];
                    g7c g7cVar4 = (g7c) ((o58) vd7Var.e).b(((int) j11) & 33554431);
                    while (g7cVar4 != null) {
                        g7c g7cVar5 = g7cVar4.d;
                        boolean z6 = z3;
                        long j14 = g7cVar4.g;
                        boolean z7 = (jCurrentTimeMillis - j14 >= 0 || j14 == Long.MIN_VALUE) ? z5 : false;
                        g7cVar4.e = j12;
                        g7cVar4.f = j13;
                        if (z7) {
                            g7cVar4.g = jCurrentTimeMillis;
                            j9 = j12;
                            j10 = j13;
                            g7cVar4.a(j9, j10, vd7Var.b, vd7Var.c, (float[]) vd7Var.g);
                        } else {
                            j9 = j12;
                            j10 = j13;
                        }
                        g7cVar4 = g7cVar5;
                        j12 = j9;
                        j13 = j10;
                        z3 = z6;
                    }
                }
                i12 += 3;
                z4 = z5;
                i11 = i13;
                z3 = z3;
            }
            z = z3;
            j = 0;
            long[] jArr6 = (long[]) jnVar.c;
            int i14 = jnVar.b;
            for (int i15 = 0; i15 < jArr6.length - 2 && i15 < i14; i15 += 3) {
                int i16 = i15 + 2;
                jArr6[i16] = jArr6[i16] & (-1152921504606846977L);
            }
        } else {
            z = z3;
            j = 0;
        }
        if (this.f) {
            this.f = false;
            long j15 = vd7Var.b;
            long j16 = vd7Var.c;
            float[] fArr2 = (float[]) vd7Var.g;
            o58 o58Var = (o58) vd7Var.e;
            j2 = 128;
            Object[] objArr3 = o58Var.c;
            long[] jArr7 = o58Var.a;
            int length2 = jArr7.length - 2;
            if (length2 >= 0) {
                int i17 = 0;
                int i18 = 8;
                j3 = 255;
                while (true) {
                    long j17 = j15;
                    long j18 = jArr7[i17];
                    int i19 = i18;
                    jnVar = jnVar;
                    if ((((~j18) << 7) & j18 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i20 = 8 - ((~(i17 - length2)) >>> 31);
                        long j19 = j18;
                        int i21 = 0;
                        while (i21 < i20) {
                            if ((j19 & 255) < 128) {
                                g7c g7cVar6 = (g7c) objArr3[(i17 << 3) + i21];
                                while (g7cVar6 != null) {
                                    vd7Var.a(g7cVar6, j17, j16, fArr2, jCurrentTimeMillis);
                                    g7cVar6 = g7cVar6.d;
                                    i19 = i19;
                                    jArr7 = jArr7;
                                }
                            }
                            long[] jArr8 = jArr7;
                            int i22 = i19;
                            j19 >>= i22;
                            i21++;
                            j17 = j17;
                            i19 = i22;
                            jArr7 = jArr8;
                        }
                        jArr4 = jArr7;
                        i = i19;
                        j15 = j17;
                        if (i20 != i) {
                            break;
                        }
                    } else {
                        jArr4 = jArr7;
                        i = i19;
                        j15 = j17;
                    }
                    if (i17 == length2) {
                        break;
                    }
                    i17++;
                    i18 = i;
                    jnVar = jnVar;
                    jArr7 = jArr4;
                }
            } else {
                i = 8;
            }
            if (z) {
                j7 = vd7Var.b;
                j8 = vd7Var.c;
                fArr = (float[]) vd7Var.g;
                g7cVar3 = (g7c) vd7Var.f;
                if (g7cVar3 != null) {
                    while (g7cVar3 != null) {
                        lw6 lw6VarJ = anf.j(g7cVar3.b);
                        long jB = ((zk) ow6.a(lw6VarJ)).getRectManager().b(lw6VarJ);
                        g7cVar3.e = jB;
                        is7 is7Var = lw6VarJ.U1.p;
                        g7cVar3.f = (((long) (is7Var.a + ((int) (jB >> 32)))) << 32) | (((long) (is7Var.b + ((int) (jB & 4294967295L)))) & 4294967295L);
                        vd7Var.a(g7cVar3, j7, j8, fArr, jCurrentTimeMillis);
                        g7cVar3 = g7cVar3.d;
                    }
                }
            }
            if (this.g) {
                i2 = 0;
                this.g = false;
                jn jnVar2 = jnVar;
                jArr2 = (long[]) jnVar2.c;
                int i23 = jnVar2.b;
                jArr3 = (long[]) jnVar2.d;
                i7 = 0;
                for (i6 = 0; i6 < jArr2.length - 2 && i7 < jArr3.length - 2 && i6 < i23; i6 += 3) {
                    i8 = i6 + 2;
                    if (jArr2[i8] != gn9.a) {
                        jArr3[i7] = jArr2[i6];
                        jArr3[i7 + 1] = jArr2[i6 + 1];
                        jArr3[i7 + 2] = jArr2[i8];
                        i7 += 3;
                    }
                }
                jnVar2.b = i7;
                jnVar2.c = jArr3;
                jnVar2.d = jArr2;
            } else {
                i2 = 0;
            }
            j4 = vd7Var.a;
            if (j4 <= jCurrentTimeMillis) {
                o58 o58Var2 = (o58) vd7Var.e;
                objArr = o58Var2.c;
                jArr = o58Var2.a;
                length = jArr.length - 2;
                if (length >= 0) {
                    i3 = i2;
                    while (true) {
                        j5 = jArr[i3];
                        if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                            if (i3 != length) {
                                break;
                                break;
                            }
                            i3++;
                        } else {
                            i4 = 8 - ((~(i3 - length)) >>> 31);
                            j6 = j5;
                            for (i5 = i2; i5 < i4; i5++) {
                                if ((j6 & j3) < j2) {
                                    for (g7cVar2 = (g7c) objArr[(i3 << 3) + i5]; g7cVar2 != null; g7cVar2 = g7cVar2.d) {
                                    }
                                }
                                j6 >>= i;
                            }
                            if (i4 == i) {
                                break;
                            } else if (i3 != length) {
                                break;
                            } else {
                                i3++;
                            }
                        }
                    }
                }
                g7cVar = (g7c) vd7Var.f;
                if (g7cVar != null) {
                    while (g7cVar != null) {
                        g7cVar = g7cVar.d;
                    }
                }
                j4 = -1;
                vd7Var.a = -1L;
            }
            if (j4 > j) {
                i();
            }
        }
        i = 8;
        j2 = 128;
        j3 = 255;
        if (z) {
            j7 = vd7Var.b;
            j8 = vd7Var.c;
            fArr = (float[]) vd7Var.g;
            g7cVar3 = (g7c) vd7Var.f;
            if (g7cVar3 != null) {
                while (g7cVar3 != null) {
                    lw6 lw6VarJ2 = anf.j(g7cVar3.b);
                    long jB2 = ((zk) ow6.a(lw6VarJ2)).getRectManager().b(lw6VarJ2);
                    g7cVar3.e = jB2;
                    is7 is7Var2 = lw6VarJ2.U1.p;
                    g7cVar3.f = (((long) (is7Var2.a + ((int) (jB2 >> 32)))) << 32) | (((long) (is7Var2.b + ((int) (jB2 & 4294967295L)))) & 4294967295L);
                    vd7Var.a(g7cVar3, j7, j8, fArr, jCurrentTimeMillis);
                    g7cVar3 = g7cVar3.d;
                }
            }
        }
        if (this.g) {
            i2 = 0;
            this.g = false;
            jn jnVar3 = jnVar;
            jArr2 = (long[]) jnVar3.c;
            int i24 = jnVar3.b;
            jArr3 = (long[]) jnVar3.d;
            i7 = 0;
            while (i6 < jArr2.length - 2) {
                i8 = i6 + 2;
                if (jArr2[i8] != gn9.a) {
                    jArr3[i7] = jArr2[i6];
                    jArr3[i7 + 1] = jArr2[i6 + 1];
                    jArr3[i7 + 2] = jArr2[i8];
                    i7 += 3;
                }
            }
            jnVar3.b = i7;
            jnVar3.c = jArr3;
            jnVar3.d = jArr2;
        } else {
            i2 = 0;
        }
        j4 = vd7Var.a;
        if (j4 <= jCurrentTimeMillis) {
            o58 o58Var3 = (o58) vd7Var.e;
            objArr = o58Var3.c;
            jArr = o58Var3.a;
            length = jArr.length - 2;
            if (length >= 0) {
                i3 = i2;
                while (true) {
                    j5 = jArr[i3];
                    if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                        if (i3 != length) {
                            break;
                            break;
                        }
                        i3++;
                    } else {
                        i4 = 8 - ((~(i3 - length)) >>> 31);
                        j6 = j5;
                        while (i5 < i4) {
                            if ((j6 & j3) < j2) {
                                while (g7cVar2 != null) {
                                }
                            }
                            j6 >>= i;
                        }
                        if (i4 == i) {
                            break;
                            break;
                        } else {
                            if (i3 != length) {
                                break;
                                break;
                            }
                            i3++;
                        }
                    }
                }
            }
            g7cVar = (g7c) vd7Var.f;
            if (g7cVar != null) {
                while (g7cVar != null) {
                    g7cVar = g7cVar.d;
                }
            }
            j4 = -1;
            vd7Var.a = -1L;
        }
        if (j4 > j) {
            i();
        }
    }

    public final long b(lw6 lw6Var) {
        long j;
        int i = lw6Var.b & 33554431;
        jn jnVar = this.b;
        long[] jArr = (long[]) jnVar.c;
        int i2 = jnVar.b;
        int i3 = 0;
        while (true) {
            if (i3 >= jArr.length - 2 || i3 >= i2) {
                j = Long.MAX_VALUE;
                break;
            }
            if ((((int) jArr[i3 + 2]) & 33554431) == i) {
                j = jArr[i3];
                break;
            }
            i3 += 3;
        }
        if (j == Long.MAX_VALUE) {
            return 9223372034707292159L;
        }
        return (((long) ((int) j)) & 4294967295L) | (((long) ((int) (j >> 32))) << 32);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0102  */
    /* JADX WARN: Code duplicated, block: B:33:0x0106  */
    public final void d(lw6 lw6Var) {
        boolean z;
        lw6 lw6VarW;
        int i;
        boolean z2 = true;
        lw6Var.c = true;
        i9 i9Var = lw6Var.T1;
        is7 is7Var = lw6Var.U1.p;
        int iY = is7Var.Y();
        float fU = is7Var.U();
        p68 p68Var = this.k;
        p68Var.b = 0.0f;
        p68Var.c = 0.0f;
        p68Var.d = iY;
        p68Var.e = fU;
        for (we8 we8Var = (we8) i9Var.e; we8Var != null; we8Var = we8Var.E1) {
            lw6 lw6Var2 = we8Var.C1;
            if (we8Var == ((we8) lw6Var2.T1.e) && !lw6Var2.c) {
                long jB = b(lw6Var2);
                if (!pa6.c(jB, 9223372034707292159L)) {
                    p68Var.e((((long) Float.floatToRawIntBits((int) (jB >> 32))) << 32) | (((long) Float.floatToRawIntBits((int) (jB & 4294967295L))) & 4294967295L));
                    break;
                }
            }
            lp8 lp8Var = we8Var.Z1;
            if (lp8Var != null) {
                float[] fArrB = ((ri5) lp8Var).b();
                if (!mcf.d(fArrB)) {
                    rr7.c(fArrB, p68Var);
                }
            }
            long j = we8Var.N1;
            p68Var.e((4294967295L & ((long) Float.floatToRawIntBits((int) (j & 4294967295L)))) | (Float.floatToRawIntBits((int) (j >> 32)) << 32));
        }
        int i2 = (int) p68Var.b;
        int i3 = (int) p68Var.c;
        int i4 = (int) p68Var.d;
        int i5 = (int) p68Var.e;
        int i6 = lw6Var.b;
        boolean z3 = lw6Var.g;
        lw6Var.g = true;
        jn jnVar = this.b;
        if (z3) {
            int i7 = i6 & 33554431;
            long[] jArr = (long[]) jnVar.c;
            int i8 = jnVar.b;
            int i9 = 0;
            while (true) {
                if (i9 >= jArr.length - 2 || i9 >= i8) {
                    z = z2;
                    lw6VarW = lw6Var.w();
                    if (lw6VarW != null) {
                        i = lw6VarW.b;
                    } else {
                        i = -1;
                    }
                    jnVar.q(i6, i2, i3, i4, i5, (512 & 32) != 0 ? -1 : i, i9Var.f(1024), i9Var.f(16), ((o58) this.c.e).a(i6), -1);
                } else {
                    int i10 = i9 + 2;
                    long j2 = jArr[i10];
                    z = z2;
                    if ((((int) j2) & 33554431) == i7) {
                        jArr[i9] = (((long) i2) << 32) | (((long) i3) & 4294967295L);
                        jArr[i9 + 1] = (((long) i4) << 32) | (((long) i5) & 4294967295L);
                        jArr[i10] = (((j2 >> 63) & 1) << 60) | j2;
                    } else {
                        i9 += 3;
                        z2 = z;
                    }
                }
            }
        } else {
            z = z2;
            lw6VarW = lw6Var.w();
            if (lw6VarW != null) {
                i = lw6VarW.b;
            } else {
                i = -1;
            }
            jnVar.q(i6, i2, i3, i4, i5, (512 & 32) != 0 ? -1 : i, i9Var.f(1024), i9Var.f(16), ((o58) this.c.e).a(i6), -1);
        }
        lw6Var.f = false;
        this.e = z;
        d78 d78VarA = lw6Var.A();
        Object[] objArr = d78VarA.a;
        int i11 = d78VarA.c;
        for (int i12 = 0; i12 < i11; i12++) {
            lw6 lw6Var3 = (lw6) objArr[i12];
            if (lw6Var3.J()) {
                d(lw6Var3);
            }
        }
    }

    public final void f(lw6 lw6Var) {
        long j;
        boolean zJ = lw6Var.J();
        i9 i9Var = lw6Var.T1;
        if (zJ && lw6Var.f) {
            lw6 lw6VarW = lw6Var.w();
            if (lw6VarW == null || lw6VarW.c) {
                j = lw6VarW == null ? 0L : 9223372034707292159L;
            } else {
                if (lw6VarW.e) {
                    lw6VarW.e = false;
                    lw6VarW.d = e(lw6VarW);
                }
                j = lw6VarW.d;
            }
            we8 we8Var = (we8) i9Var.e;
            if (pa6.c(j, 9223372034707292159L) || c(we8Var)) {
                d(lw6Var);
            } else if (lw6Var.c) {
                d(lw6Var);
                h(lw6Var);
            } else {
                long jE = pa6.e(j, we8Var.N1);
                is7 is7Var = lw6Var.U1.p;
                int iY = is7Var.Y();
                int iU = is7Var.U();
                int i = lw6Var.b;
                boolean z = lw6Var.g;
                jn jnVar = this.b;
                long j2 = 4294967295L;
                if (!z) {
                    lw6Var.g = true;
                    boolean zF = i9Var.f(1024);
                    boolean zF2 = i9Var.f(16);
                    boolean zA = ((o58) this.c.e).a(i);
                    if (lw6VarW != null) {
                        int i2 = lw6VarW.b;
                        int i3 = (int) (jE >> 32);
                        int i4 = (int) (jE & 4294967295L);
                        int i5 = i & 33554431;
                        long[] jArr = (long[]) jnVar.c;
                        for (int i6 = jnVar.b - 3; i6 >= 0; i6 -= 3) {
                            if ((((int) jArr[i6 + 2]) & 33554431) == i2) {
                                long j3 = jArr[i6];
                                int i7 = ((int) (j3 >> 32)) + i3;
                                int i8 = ((int) j3) + i4;
                                jnVar.q(i5, i7, i8, i7 + iY, i8 + iU, i2, zF, zF2, zA, i6);
                                break;
                            }
                        }
                    } else {
                        int i9 = (int) (jE >> 32);
                        int i10 = (int) (jE & 4294967295L);
                        jnVar.q(i, i9, i10, i9 + iY, i10 + iU, (512 & 32) != 0 ? -1 : 0, zF, zF2, zA, -1);
                    }
                } else if (lw6VarW != null) {
                    int i11 = lw6VarW.b;
                    int i12 = (int) (jE >> 32);
                    int i13 = (int) (jE & 4294967295L);
                    int i14 = i & 33554431;
                    long[] jArr2 = (long[]) jnVar.c;
                    int i15 = jnVar.b;
                    int i16 = 0;
                    loop0: while (i16 < jArr2.length - 2 && i16 < i15) {
                        long j4 = j2;
                        if ((((int) jArr2[i16 + 2]) & 33554431) == i11) {
                            long j5 = jArr2[i16];
                            int i17 = ((int) (j5 >> 32)) + i12;
                            int i18 = ((int) j5) + i13;
                            int i19 = i17 + iY;
                            int i20 = i18 + iU;
                            i16 += 3;
                            while (i16 < jArr2.length - 2 && i16 < i15) {
                                int i21 = i16 + 2;
                                int i22 = i11;
                                int i23 = i12;
                                long j6 = jArr2[i21];
                                int i24 = i13;
                                if ((((int) j6) & 33554431) == i14) {
                                    long j7 = jArr2[i16];
                                    long[] jArr3 = jArr2;
                                    int i25 = i17 - ((int) (j7 >> 32));
                                    int i26 = i18 - ((int) j7);
                                    jArr3[i16] = (((long) i18) & j4) | (((long) i17) << 32);
                                    jArr3[i16 + 1] = (((long) i19) << 32) | (((long) i20) & j4);
                                    jArr3[i21] = j6 | (((j6 >> 63) & 1) << 60);
                                    if (i25 != 0 || i26 != 0) {
                                        int i27 = gn9.b;
                                        jnVar.J(i25, (j6 & (-1125899873288193L)) | (((long) ((i16 + 3) & 33554431)) << 25), i26);
                                        break loop0;
                                    }
                                    break loop0;
                                }
                                i16 += 3;
                                i11 = i22;
                                i12 = i23;
                                i13 = i24;
                            }
                        }
                        i16 += 3;
                        jArr2 = jArr2;
                        j2 = j4;
                        i11 = i11;
                        i12 = i12;
                        i13 = i13;
                    }
                } else {
                    int i28 = (int) (jE >> 32);
                    int i29 = (int) (jE & 4294967295L);
                    int i30 = iY + i28;
                    int i31 = i29 + iU;
                    int i32 = i & 33554431;
                    long[] jArr4 = (long[]) jnVar.c;
                    int i33 = jnVar.b;
                    for (int i34 = 0; i34 < jArr4.length - 2 && i34 < i33; i34 += 3) {
                        int i35 = i34 + 2;
                        long j8 = jArr4[i35];
                        if ((((int) j8) & 33554431) == i32) {
                            long j9 = jArr4[i34];
                            int i36 = i34;
                            jArr4[i36] = (((long) i28) << 32) | (((long) i29) & 4294967295L);
                            jArr4[i36 + 1] = (((long) i30) << 32) | (((long) i31) & 4294967295L);
                            jArr4[i35] = (((j8 >> 63) & 1) << 60) | j8;
                            int i37 = i28 - ((int) (j9 >> 32));
                            int i38 = i29 - ((int) j9);
                            if (!(i37 != 0) && !(i38 != 0)) {
                                break;
                            }
                            int i39 = gn9.b;
                            jnVar.J(i37, (j8 & (-1125899873288193L)) | (((long) ((i36 + 3) & 33554431)) << 25), i38);
                            break;
                        }
                    }
                }
            }
            lw6Var.f = false;
            this.e = true;
            i();
        }
    }

    public final void g(lw6 lw6Var) {
        if (lw6Var.g) {
            int i = lw6Var.b & 33554431;
            jn jnVar = this.b;
            long[] jArr = (long[]) jnVar.c;
            int i2 = jnVar.b;
            for (int i3 = 0; i3 < jArr.length - 2 && i3 < i2; i3 += 3) {
                int i4 = i3 + 2;
                if ((((int) jArr[i4]) & 33554431) == i) {
                    jArr[i3] = -1;
                    jArr[i3 + 1] = -1;
                    jArr[i4] = gn9.a;
                    break;
                }
            }
            lw6Var.g = false;
            lw6Var.f = true;
            this.e = true;
            this.g = true;
        }
    }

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
    public final void i() {
        kk kkVar = this.h;
        boolean z = kkVar != null;
        long j = this.c.a;
        if (j >= 0 || !z) {
            if (this.i == j && z) {
                return;
            }
            zk zkVar = this.a;
            if (kkVar != null) {
                zkVar.removeCallbacks(kkVar);
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jMax = Math.max(j, 16 + jCurrentTimeMillis);
            this.i = jMax;
            kk kkVar2 = new kk(0, this.j);
            zkVar.postDelayed(kkVar2, jMax - jCurrentTimeMillis);
            this.h = kkVar2;
        }
    }
}
