package defpackage;

import android.net.Uri;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class cdf {
    public static final nj8 a = new nj8(25);
    public static final h33 b = new h33(2);

    public static final void a(ita itaVar, z23 z23Var, Composer composer, int i) {
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-614342087);
        int i2 = (qc5Var.i(itaVar) ? 4 : 2) | i;
        int i3 = 0;
        if (qc5Var.V(i2 & 1, (i2 & 19) != 18)) {
            qc5Var.e0(-1009319487);
            jf3 jf3Var = null;
            int i4 = 3;
            upf.b(cof.d(onf.d(new wx9(itaVar, jf3Var, i4)), itaVar.g, new fa(itaVar, jf3Var, 10), null, new psa(itaVar, i4)), z23Var, qc5Var, 48);
            qc5Var.q(false);
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new cx2(itaVar, z23Var, i, i3);
        }
    }

    public static final void b(l3c l3cVar, z23 z23Var, Composer composer, int i) {
        int i2;
        Modifier modifierD;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(1533506138);
        int i3 = 2;
        if ((i & 6) == 0) {
            i2 = (qc5Var.i(l3cVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= qc5Var.i(z23Var) ? 32 : 16;
        }
        int i4 = 0;
        if (qc5Var.V(i2 & 1, (i2 & 19) != 18)) {
            qc5Var.e0(-885604480);
            if (l3cVar.i()) {
                jf3 jf3Var = null;
                modifierD = cof.d(onf.d(new g3c(l3cVar, jf3Var, i4)), l3cVar.y, new fa(l3cVar, jf3Var, 12), new h3c(l3cVar, jf3Var, i4), new wg3(l3cVar, i3));
            } else {
                modifierD = r08.b;
            }
            upf.b(modifierD, z23Var, qc5Var, i2 & 112);
            qc5Var.q(false);
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new dx2(l3cVar, z23Var, i, i4);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0033, code lost:
    
        if (r11 >= r2) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x003a, code lost:
    
        if (r10 <= r7) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0041, code lost:
    
        if (r9 >= r6) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0048, code lost:
    
        if (r8 <= r5) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x004a, code lost:
    
        if (r21 != 3) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x004d, code lost:
    
        if (r21 != 4) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x004f, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0050, code lost:
    
        if (r21 != 3) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0052, code lost:
    
        r1 = r11 - r19.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0057, code lost:
    
        if (r21 != 4) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0059, code lost:
    
        r1 = r19.a - r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x005d, code lost:
    
        if (r21 != 5) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x005f, code lost:
    
        r1 = r9 - r19.d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0064, code lost:
    
        if (r21 != 6) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0066, code lost:
    
        r1 = r19.b - r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x006d, code lost:
    
        if (r1 >= 0.0f) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x006f, code lost:
    
        r1 = 0.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0071, code lost:
    
        if (r21 != 3) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0073, code lost:
    
        r11 = r11 - r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0075, code lost:
    
        if (r21 != 4) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0077, code lost:
    
        r11 = r2 - r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x007a, code lost:
    
        if (r21 != 5) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x007c, code lost:
    
        r11 = r9 - r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x007f, code lost:
    
        if (r21 != 6) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0081, code lost:
    
        r11 = r6 - r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0087, code lost:
    
        if (r11 >= 1.0f) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0089, code lost:
    
        r11 = 1.0f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x008c, code lost:
    
        if (r1 >= r11) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x008e, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x008f, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0090, code lost:
    
        defpackage.oq3.j("This function should only be used for 2-D focus search");
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0093, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0094, code lost:
    
        defpackage.oq3.j("This function should only be used for 2-D focus search");
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0097, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0098, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean c(defpackage.fn9 r18, defpackage.fn9 r19, defpackage.fn9 r20, int r21) {
        /*
            r0 = r18
            r1 = r19
            r2 = r20
            r3 = r21
            boolean r4 = d(r3, r2, r0)
            float r5 = r2.b
            float r6 = r2.d
            float r7 = r2.a
            float r2 = r2.c
            float r8 = r0.d
            float r9 = r0.b
            float r10 = r0.c
            float r11 = r0.a
            r12 = 0
            if (r4 != 0) goto L9c
            boolean r0 = d(r3, r1, r0)
            if (r0 != 0) goto L27
            goto L9c
        L27:
            java.lang.String r4 = "This function should only be used for 2-D focus search"
            r13 = 6
            r14 = 5
            r15 = 4
            r18 = 1
            r0 = 3
            if (r3 != r0) goto L36
            int r16 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r16 < 0) goto L98
            goto L4a
        L36:
            if (r3 != r15) goto L3d
            int r16 = (r10 > r7 ? 1 : (r10 == r7 ? 0 : -1))
            if (r16 > 0) goto L98
            goto L4a
        L3d:
            if (r3 != r14) goto L44
            int r16 = (r9 > r6 ? 1 : (r9 == r6 ? 0 : -1))
            if (r16 < 0) goto L98
            goto L4a
        L44:
            if (r3 != r13) goto L99
            int r16 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
            if (r16 > 0) goto L98
        L4a:
            if (r3 != r0) goto L4d
            goto L4f
        L4d:
            if (r3 != r15) goto L50
        L4f:
            return r18
        L50:
            if (r3 != r0) goto L57
            float r1 = r1.c
            float r1 = r11 - r1
            goto L69
        L57:
            if (r3 != r15) goto L5d
            float r1 = r1.a
            float r1 = r1 - r10
            goto L69
        L5d:
            if (r3 != r14) goto L64
            float r1 = r1.d
            float r1 = r9 - r1
            goto L69
        L64:
            if (r3 != r13) goto L94
            float r1 = r1.b
            float r1 = r1 - r8
        L69:
            r16 = 0
            int r17 = (r1 > r16 ? 1 : (r1 == r16 ? 0 : -1))
            if (r17 >= 0) goto L71
            r1 = r16
        L71:
            if (r3 != r0) goto L75
            float r11 = r11 - r7
            goto L83
        L75:
            if (r3 != r15) goto L7a
            float r11 = r2 - r10
            goto L83
        L7a:
            if (r3 != r14) goto L7f
            float r11 = r9 - r5
            goto L83
        L7f:
            if (r3 != r13) goto L90
            float r11 = r6 - r8
        L83:
            r0 = 1065353216(0x3f800000, float:1.0)
            int r2 = (r11 > r0 ? 1 : (r11 == r0 ? 0 : -1))
            if (r2 >= 0) goto L8a
            r11 = r0
        L8a:
            int r0 = (r1 > r11 ? 1 : (r1 == r11 ? 0 : -1))
            if (r0 >= 0) goto L8f
            return r18
        L8f:
            return r12
        L90:
            defpackage.oq3.j(r4)
            return r12
        L94:
            defpackage.oq3.j(r4)
            return r12
        L98:
            return r18
        L99:
            defpackage.oq3.j(r4)
        L9c:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cdf.c(fn9, fn9, fn9, int):boolean");
    }

    public static final boolean d(int i, fn9 fn9Var, fn9 fn9Var2) {
        if (i == 3 || i == 4) {
            return fn9Var.d > fn9Var2.b && fn9Var.b < fn9Var2.d;
        }
        if (i == 5 || i == 6) {
            return fn9Var.c > fn9Var2.a && fn9Var.a < fn9Var2.c;
        }
        oq3.j("This function should only be used for 2-D focus search");
        return false;
    }

    public static final void e(l55 l55Var, d78 d78Var) {
        if (!l55Var.a.B1) {
            o86.b("visitChildren called on an unattached node");
        }
        d78 d78Var2 = new d78(new t08[16]);
        t08 t08Var = l55Var.a;
        t08 t08Var2 = t08Var.f;
        if (t08Var2 == null) {
            anf.c(d78Var2, t08Var);
        } else {
            d78Var2.b(t08Var2);
        }
        while (true) {
            int i = d78Var2.c;
            if (i == 0) {
                return;
            }
            t08 t08VarF = (t08) d78Var2.l(i - 1);
            if ((t08VarF.d & 1024) == 0) {
                anf.c(d78Var2, t08VarF);
            } else {
                while (t08VarF != null) {
                    if ((t08VarF.c & 1024) != 0) {
                        d78 d78Var3 = null;
                        while (t08VarF != null) {
                            if (t08VarF instanceof l55) {
                                l55 l55Var2 = (l55) t08VarF;
                                if (l55Var2.B1 && !anf.j(l55Var2).e2) {
                                    if (l55Var2.c1().a) {
                                        d78Var.b(l55Var2);
                                    } else {
                                        e(l55Var2, d78Var);
                                    }
                                }
                            } else if ((t08VarF.c & 1024) != 0 && (t08VarF instanceof u14)) {
                                int i2 = 0;
                                for (t08 t08Var3 = ((u14) t08VarF).D1; t08Var3 != null; t08Var3 = t08Var3.f) {
                                    if ((t08Var3.c & 1024) != 0) {
                                        i2++;
                                        if (i2 == 1) {
                                            t08VarF = t08Var3;
                                        } else {
                                            if (d78Var3 == null) {
                                                d78Var3 = new d78(new t08[16]);
                                            }
                                            if (t08VarF != null) {
                                                d78Var3.b(t08VarF);
                                                t08VarF = null;
                                            }
                                            d78Var3.b(t08Var3);
                                        }
                                    }
                                }
                                if (i2 == 1) {
                                }
                            }
                            t08VarF = anf.f(d78Var3);
                        }
                        break;
                    }
                    t08VarF = t08VarF.f;
                }
            }
        }
    }

    public static final l55 f(d78 d78Var, fn9 fn9Var, int i) {
        fn9 fn9VarJ;
        l55 l55Var = null;
        if (i == 3) {
            fn9VarJ = fn9Var.j((fn9Var.c - fn9Var.a) + 1.0f, 0.0f);
        } else if (i == 4) {
            fn9VarJ = fn9Var.j(-((fn9Var.c - fn9Var.a) + 1.0f), 0.0f);
        } else if (i == 5) {
            fn9VarJ = fn9Var.j(0.0f, (fn9Var.d - fn9Var.b) + 1.0f);
        } else {
            if (i != 6) {
                oq3.j("This function should only be used for 2-D focus search");
                return null;
            }
            fn9VarJ = fn9Var.j(0.0f, -((fn9Var.d - fn9Var.b) + 1.0f));
        }
        Object[] objArr = d78Var.a;
        int i2 = d78Var.c;
        for (int i3 = 0; i3 < i2; i3++) {
            l55 l55Var2 = (l55) objArr[i3];
            if (nf5.f(l55Var2)) {
                fn9 fn9VarD = nf5.d(l55Var2);
                if (i(fn9VarD, fn9VarJ, fn9Var, i)) {
                    l55Var = l55Var2;
                    fn9VarJ = fn9VarD;
                }
            }
        }
        return l55Var;
    }

    public static final boolean g(l55 l55Var, int i, Function1 function1) {
        fn9 fn9Var;
        d78 d78Var = new d78(new l55[16]);
        e(l55Var, d78Var);
        int i2 = d78Var.c;
        if (i2 <= 1) {
            l55 l55Var2 = (l55) (i2 == 0 ? null : d78Var.a[0]);
            if (l55Var2 != null) {
                return ((Boolean) function1.invoke(l55Var2)).booleanValue();
            }
        } else {
            if (i == 7) {
                i = 4;
            }
            if (i == 4 || i == 6) {
                fn9 fn9VarD = nf5.d(l55Var);
                float f = fn9VarD.a;
                float f2 = fn9VarD.b;
                fn9Var = new fn9(f, f2, f, f2);
            } else {
                if (i != 3 && i != 5) {
                    oq3.j("This function should only be used for 2-D focus search");
                    return false;
                }
                fn9 fn9VarD2 = nf5.d(l55Var);
                float f3 = fn9VarD2.c;
                float f4 = fn9VarD2.d;
                fn9Var = new fn9(f3, f4, f3, f4);
            }
            l55 l55VarF = f(d78Var, fn9Var, i);
            if (l55VarF != null) {
                return ((Boolean) function1.invoke(l55VarF)).booleanValue();
            }
        }
        return false;
    }

    public static final boolean h(int i, gr grVar, l55 l55Var, fn9 fn9Var) {
        if (m(i, grVar, l55Var, fn9Var)) {
            return true;
        }
        Boolean bool = (Boolean) jve.d(l55Var, i, new ok8(((z45) ((zk) anf.k(l55Var)).getFocusOwner()).h(), l55Var, fn9Var, i, grVar, 1));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final boolean i(fn9 fn9Var, fn9 fn9Var2, fn9 fn9Var3, int i) {
        if (!j(i, fn9Var, fn9Var3)) {
            return false;
        }
        if (j(i, fn9Var2, fn9Var3) && !c(fn9Var3, fn9Var, fn9Var2, i)) {
            return !c(fn9Var3, fn9Var2, fn9Var, i) && k(i, fn9Var3, fn9Var) < k(i, fn9Var3, fn9Var2);
        }
        return true;
    }

    public static final boolean j(int i, fn9 fn9Var, fn9 fn9Var2) {
        if (i == 3) {
            float f = fn9Var2.c;
            float f2 = fn9Var2.a;
            float f3 = fn9Var.c;
            return (f > f3 || f2 >= f3) && f2 > fn9Var.a;
        }
        if (i == 4) {
            float f4 = fn9Var2.a;
            float f5 = fn9Var2.c;
            float f6 = fn9Var.a;
            return (f4 < f6 || f5 <= f6) && f5 < fn9Var.c;
        }
        if (i == 5) {
            float f7 = fn9Var2.d;
            float f8 = fn9Var2.b;
            float f9 = fn9Var.d;
            return (f7 > f9 || f8 >= f9) && f8 > fn9Var.b;
        }
        if (i != 6) {
            oq3.j("This function should only be used for 2-D focus search");
            return false;
        }
        float f10 = fn9Var2.b;
        float f11 = fn9Var2.d;
        float f12 = fn9Var.b;
        return (f10 < f12 || f11 <= f12) && f11 < fn9Var.d;
    }

    public static final long k(int i, fn9 fn9Var, fn9 fn9Var2) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        if (i == 3) {
            f = fn9Var.a;
            f2 = fn9Var2.c;
        } else if (i == 4) {
            f = fn9Var2.a;
            f2 = fn9Var.c;
        } else if (i == 5) {
            f = fn9Var.b;
            f2 = fn9Var2.d;
        } else {
            if (i != 6) {
                oq3.j("This function should only be used for 2-D focus search");
                return 0L;
            }
            f = fn9Var2.b;
            f2 = fn9Var.d;
        }
        float f6 = f - f2;
        if (f6 < 0.0f) {
            f6 = 0.0f;
        }
        long j = (long) f6;
        if (i == 3 || i == 4) {
            float f7 = fn9Var.b;
            f3 = ((fn9Var.d - f7) / 2.0f) + f7;
            f4 = fn9Var2.b;
            f5 = fn9Var2.d;
        } else {
            if (i != 5 && i != 6) {
                oq3.j("This function should only be used for 2-D focus search");
                return 0L;
            }
            float f8 = fn9Var.a;
            f3 = ((fn9Var.c - f8) / 2.0f) + f8;
            f4 = fn9Var2.a;
            f5 = fn9Var2.c;
        }
        long j2 = (long) (f3 - (((f5 - f4) / 2.0f) + f4));
        return (j2 * j2) + (13 * j * j);
    }

    public static boolean l(Uri uri) {
        return uri != null && "content".equals(uri.getScheme()) && "media".equals(uri.getAuthority());
    }

    public static final boolean m(int i, gr grVar, l55 l55Var, fn9 fn9Var) {
        l55 l55VarF;
        d78 d78Var = new d78(new l55[16]);
        if (!l55Var.a.B1) {
            o86.b("visitChildren called on an unattached node");
        }
        d78 d78Var2 = new d78(new t08[16]);
        t08 t08Var = l55Var.a;
        t08 t08Var2 = t08Var.f;
        if (t08Var2 == null) {
            anf.c(d78Var2, t08Var);
        } else {
            d78Var2.b(t08Var2);
        }
        while (true) {
            int i2 = d78Var2.c;
            if (i2 == 0) {
                break;
            }
            t08 t08VarF = (t08) d78Var2.l(i2 - 1);
            if ((t08VarF.d & 1024) == 0) {
                anf.c(d78Var2, t08VarF);
            } else {
                while (t08VarF != null) {
                    if ((t08VarF.c & 1024) != 0) {
                        d78 d78Var3 = null;
                        while (t08VarF != null) {
                            if (t08VarF instanceof l55) {
                                l55 l55Var2 = (l55) t08VarF;
                                if (l55Var2.B1) {
                                    d78Var.b(l55Var2);
                                }
                            } else if ((t08VarF.c & 1024) != 0 && (t08VarF instanceof u14)) {
                                int i3 = 0;
                                for (t08 t08Var3 = ((u14) t08VarF).D1; t08Var3 != null; t08Var3 = t08Var3.f) {
                                    if ((t08Var3.c & 1024) != 0) {
                                        i3++;
                                        if (i3 == 1) {
                                            t08VarF = t08Var3;
                                        } else {
                                            if (d78Var3 == null) {
                                                d78Var3 = new d78(new t08[16]);
                                            }
                                            if (t08VarF != null) {
                                                d78Var3.b(t08VarF);
                                                t08VarF = null;
                                            }
                                            d78Var3.b(t08Var3);
                                        }
                                    }
                                }
                                if (i3 == 1) {
                                }
                            }
                            t08VarF = anf.f(d78Var3);
                        }
                        break;
                    }
                    t08VarF = t08VarF.f;
                }
            }
        }
        while (d78Var.c != 0 && (l55VarF = f(d78Var, fn9Var, i)) != null) {
            if (l55VarF.c1().a) {
                return ((Boolean) grVar.invoke(l55VarF)).booleanValue();
            }
            if (h(i, grVar, l55VarF, fn9Var)) {
                return true;
            }
            d78Var.k(l55VarF);
        }
        return false;
    }

    public static final Boolean n(int i, gr grVar, l55 l55Var, fn9 fn9Var) {
        int iOrdinal = l55Var.f1().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                l55 l55VarE = nf5.e(l55Var);
                if (l55VarE == null) {
                    oq3.j("ActiveParent must have a focusedChild");
                    return null;
                }
                int iOrdinal2 = l55VarE.f1().ordinal();
                if (iOrdinal2 != 0) {
                    if (iOrdinal2 == 1) {
                        Boolean boolN = n(i, grVar, l55VarE, fn9Var);
                        if (!rg6.d(boolN, Boolean.FALSE)) {
                            return boolN;
                        }
                        if (fn9Var == null) {
                            if (l55VarE.f1() != h55.b) {
                                oq3.j("Searching for active node in inactive hierarchy");
                                return null;
                            }
                            l55 l55VarC = nf5.c(l55VarE);
                            if (l55VarC == null) {
                                oq3.j("ActiveParent must have a focusedChild");
                                return null;
                            }
                            fn9Var = nf5.d(l55VarC);
                        }
                        return Boolean.valueOf(h(i, grVar, l55Var, fn9Var));
                    }
                    if (iOrdinal2 != 2) {
                        if (iOrdinal2 != 3) {
                            x21.d();
                            return null;
                        }
                        oq3.j("ActiveParent must have a focusedChild");
                        return null;
                    }
                }
                if (fn9Var == null) {
                    fn9Var = nf5.d(l55VarE);
                }
                return Boolean.valueOf(h(i, grVar, l55Var, fn9Var));
            }
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    x21.d();
                    return null;
                }
                if (l55Var.c1().a) {
                    return (Boolean) grVar.invoke(l55Var);
                }
                return fn9Var == null ? Boolean.valueOf(g(l55Var, i, grVar)) : Boolean.valueOf(m(i, grVar, l55Var, fn9Var));
            }
        }
        return Boolean.valueOf(g(l55Var, i, grVar));
    }
}
