package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.c;
import androidx.compose.ui.Modifier;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class cnf {
    public static final ir6 a = new ir6(11);
    public static final Object b = new Object();

    public static s24 a(float f) {
        return new s24(f, 1.0f);
    }

    public static final void b(rqb rqbVar, Modifier modifier, bb5 bb5Var, Composer composer, int i) {
        int i2;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-511989831);
        if ((i & 6) == 0) {
            i2 = (qc5Var.i(rqbVar) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= qc5Var.g(modifier) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= qc5Var.i(bb5Var) ? 256 : 128;
        }
        if (qc5Var.V(i2 & 1, (i2 & 147) != 146)) {
            int iHashCode = Long.hashCode(qc5Var.T);
            c cVarH = cjf.h(qc5Var);
            Modifier modifierF = gjf.f(qc5Var, modifier);
            gx8 gx8VarM = qc5Var.m();
            f63 f63Var = f63.R1;
            qc5Var.i0();
            if (qc5Var.S) {
                qc5Var.l(f63Var);
            } else {
                qc5Var.r0();
            }
            bjf.j(rqbVar.c, qc5Var, rqbVar);
            bjf.j(rqbVar.d, qc5Var, cVarH);
            bjf.j(rqbVar.e, qc5Var, bb5Var);
            m43.r.getClass();
            bjf.j(l43.e, qc5Var, gx8VarM);
            bjf.i(qc5Var, l43.h);
            bjf.j(l43.d, qc5Var, modifierF);
            bjf.j(l43.g, qc5Var, Integer.valueOf(iHashCode));
            qc5Var.q(true);
            if (qc5Var.G()) {
                qc5Var.e0(-1259187287);
                qc5Var.q(false);
            } else {
                qc5Var.e0(-1259245908);
                boolean zI = qc5Var.i(rqbVar);
                Object objS = qc5Var.S();
                if (zI || objS == s43.a) {
                    objS = new sk9(rqbVar, 3);
                    qc5Var.o0(objS);
                }
                xze.j((ma5) objS, qc5Var);
                qc5Var.q(false);
            }
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new lp(rqbVar, modifier, bb5Var, i, 3);
        }
    }

    public static final void c(Modifier modifier, bb5 bb5Var, Composer composer, int i) {
        int i2;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-1298353104);
        if ((i & 6) == 0) {
            i2 = (qc5Var.g(modifier) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= qc5Var.i(bb5Var) ? 32 : 16;
        }
        int i3 = 3;
        if (qc5Var.V(i2 & 1, (i2 & 19) != 18)) {
            Object objS = qc5Var.S();
            if (objS == s43.a) {
                objS = new rqb(ike.Y);
                qc5Var.o0(objS);
            }
            b((rqb) objS, modifier, bb5Var, qc5Var, (i2 << 3) & 1008);
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new kp(modifier, bb5Var, i, i3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0076 A[RETURN] */
    public static final boolean d(l55 l55Var, gr grVar) {
        int iOrdinal = l55Var.f1().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                l55 l55VarE = nf5.e(l55Var);
                if (l55VarE == null) {
                    oq3.j("ActiveParent must have a focusedChild");
                    return false;
                }
                int iOrdinal2 = l55VarE.f1().ordinal();
                if (iOrdinal2 != 0) {
                    if (iOrdinal2 == 1) {
                        if (d(l55VarE, grVar) || f(l55Var, l55VarE, 2, grVar) || (l55VarE.c1().a && ((Boolean) grVar.invoke(l55VarE)).booleanValue())) {
                            return true;
                        }
                        return false;
                    }
                    if (iOrdinal2 != 2) {
                        if (iOrdinal2 != 3) {
                            x21.d();
                            return false;
                        }
                        oq3.j("ActiveParent must have a focusedChild");
                        return false;
                    }
                }
                return f(l55Var, l55VarE, 2, grVar);
            }
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    x21.d();
                    return false;
                }
                if (!g(l55Var, grVar)) {
                    if (!(l55Var.c1().a ? ((Boolean) grVar.invoke(l55Var)).booleanValue() : false)) {
                        return false;
                    }
                }
                return true;
            }
        }
        return g(l55Var, grVar);
    }

    public static final boolean e(l55 l55Var, gr grVar) {
        int iOrdinal = l55Var.f1().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                l55 l55VarE = nf5.e(l55Var);
                if (l55VarE != null) {
                    return e(l55VarE, grVar) || f(l55Var, l55VarE, 1, grVar);
                }
                oq3.j("ActiveParent must have a focusedChild");
                return false;
            }
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    return l55Var.c1().a ? ((Boolean) grVar.invoke(l55Var)).booleanValue() : h(l55Var, grVar);
                }
                x21.d();
                return false;
            }
        }
        return h(l55Var, grVar);
    }

    public static final boolean f(l55 l55Var, l55 l55Var2, int i, gr grVar) {
        if (i(l55Var, l55Var2, i, grVar)) {
            return true;
        }
        Boolean bool = (Boolean) jve.d(l55Var, i, new ok8(((z45) ((zk) anf.k(l55Var)).getFocusOwner()).h(), l55Var, l55Var2, i, grVar, 0));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static final boolean g(l55 l55Var, gr grVar) {
        Object[] objArr = new l55[16];
        if (!l55Var.a.B1) {
            o86.b("visitChildren called on an unattached node");
        }
        d78 d78Var = new d78(new t08[16]);
        t08 t08Var = l55Var.a;
        t08 t08Var2 = t08Var.f;
        if (t08Var2 == null) {
            anf.c(d78Var, t08Var);
        } else {
            d78Var.b(t08Var2);
        }
        int i = 0;
        while (true) {
            int i2 = d78Var.c;
            if (i2 == 0) {
                break;
            }
            t08 t08VarF = (t08) d78Var.l(i2 - 1);
            if ((t08VarF.d & 1024) == 0) {
                anf.c(d78Var, t08VarF);
            } else {
                while (t08VarF != null) {
                    if ((t08VarF.c & 1024) != 0) {
                        d78 d78Var2 = null;
                        while (t08VarF != null) {
                            if (t08VarF instanceof l55) {
                                l55 l55Var2 = (l55) t08VarF;
                                int i3 = i + 1;
                                if (objArr.length < i3) {
                                    int length = objArr.length;
                                    Object[] objArr2 = new Object[Math.max(i3, length * 2)];
                                    System.arraycopy(objArr, 0, objArr2, 0, length);
                                    objArr = objArr2;
                                }
                                objArr[i] = l55Var2;
                                i = i3;
                            } else if ((t08VarF.c & 1024) != 0 && (t08VarF instanceof u14)) {
                                int i4 = 0;
                                for (t08 t08Var3 = ((u14) t08VarF).D1; t08Var3 != null; t08Var3 = t08Var3.f) {
                                    if ((t08Var3.c & 1024) != 0) {
                                        i4++;
                                        if (i4 == 1) {
                                            t08VarF = t08Var3;
                                        } else {
                                            if (d78Var2 == null) {
                                                d78Var2 = new d78(new t08[16]);
                                            }
                                            if (t08VarF != null) {
                                                d78Var2.b(t08VarF);
                                                t08VarF = null;
                                            }
                                            d78Var2.b(t08Var3);
                                        }
                                    }
                                }
                                if (i4 == 1) {
                                }
                            }
                            t08VarF = anf.f(d78Var2);
                        }
                        break;
                    }
                    t08VarF = t08VarF.f;
                }
            }
        }
        Arrays.sort(objArr, 0, i, p55.b);
        int i5 = i - 1;
        if (i5 < objArr.length) {
            while (i5 >= 0) {
                l55 l55Var3 = (l55) objArr[i5];
                if (nf5.f(l55Var3) && d(l55Var3, grVar)) {
                    return true;
                }
                i5--;
            }
        }
        return false;
    }

    public static final boolean h(l55 l55Var, gr grVar) {
        Object[] objArr = new l55[16];
        if (!l55Var.a.B1) {
            o86.b("visitChildren called on an unattached node");
        }
        d78 d78Var = new d78(new t08[16]);
        t08 t08Var = l55Var.a;
        t08 t08Var2 = t08Var.f;
        if (t08Var2 == null) {
            anf.c(d78Var, t08Var);
        } else {
            d78Var.b(t08Var2);
        }
        int i = 0;
        while (true) {
            int i2 = d78Var.c;
            if (i2 == 0) {
                break;
            }
            t08 t08VarF = (t08) d78Var.l(i2 - 1);
            if ((t08VarF.d & 1024) == 0) {
                anf.c(d78Var, t08VarF);
            } else {
                while (t08VarF != null) {
                    if ((t08VarF.c & 1024) != 0) {
                        d78 d78Var2 = null;
                        while (t08VarF != null) {
                            if (t08VarF instanceof l55) {
                                l55 l55Var2 = (l55) t08VarF;
                                int i3 = i + 1;
                                if (objArr.length < i3) {
                                    int length = objArr.length;
                                    Object[] objArr2 = new Object[Math.max(i3, length * 2)];
                                    System.arraycopy(objArr, 0, objArr2, 0, length);
                                    objArr = objArr2;
                                }
                                objArr[i] = l55Var2;
                                i = i3;
                            } else if ((t08VarF.c & 1024) != 0 && (t08VarF instanceof u14)) {
                                int i4 = 0;
                                for (t08 t08Var3 = ((u14) t08VarF).D1; t08Var3 != null; t08Var3 = t08Var3.f) {
                                    if ((t08Var3.c & 1024) != 0) {
                                        i4++;
                                        if (i4 == 1) {
                                            t08VarF = t08Var3;
                                        } else {
                                            if (d78Var2 == null) {
                                                d78Var2 = new d78(new t08[16]);
                                            }
                                            if (t08VarF != null) {
                                                d78Var2.b(t08VarF);
                                                t08VarF = null;
                                            }
                                            d78Var2.b(t08Var3);
                                        }
                                    }
                                }
                                if (i4 == 1) {
                                }
                            }
                            t08VarF = anf.f(d78Var2);
                        }
                        break;
                    }
                    t08VarF = t08VarF.f;
                }
            }
        }
        Arrays.sort(objArr, 0, i, p55.b);
        for (int i5 = 0; i5 < i; i5++) {
            l55 l55Var3 = (l55) objArr[i5];
            if (nf5.f(l55Var3) && e(l55Var3, grVar)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x014c  */
    /* JADX WARN: Code duplicated, block: B:129:0x019e  */
    /* JADX WARN: Code duplicated, block: B:158:0x014a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:166:0x0187 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x011f  */
    /* JADX WARN: Code duplicated, block: B:90:0x012e  */
    /* JADX WARN: Code duplicated, block: B:92:0x013a A[ADDED_TO_REGION, LOOP:6: B:92:0x013a->B:120:0x0187, LOOP_START, PHI: r13
      0x013a: PHI (r13v13 t08) = (r13v7 t08), (r13v14 t08) binds: [B:91:0x0138, B:120:0x0187] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:93:0x013c  */
    /* JADX WARN: Code duplicated, block: B:95:0x0142  */
    /* JADX WARN: Code duplicated, block: B:97:0x0146  */
    public static final boolean i(l55 l55Var, l55 l55Var2, int i, gr grVar) {
        t08 t08Var;
        t08 t08Var2;
        lw6 lw6VarJ;
        i9 i9Var;
        t08 t08VarF;
        d78 d78Var;
        if (l55Var.f1() != h55.b) {
            oq3.j("This function should only be used within a parent that has focus.");
            return false;
        }
        Object[] objArr = new l55[16];
        if (!l55Var.a.B1) {
            o86.b("visitChildren called on an unattached node");
        }
        d78 d78Var2 = new d78(new t08[16]);
        t08 t08Var3 = l55Var.a;
        t08 t08Var4 = t08Var3.f;
        if (t08Var4 == null) {
            anf.c(d78Var2, t08Var3);
        } else {
            d78Var2.b(t08Var4);
        }
        int i2 = 0;
        while (true) {
            int i3 = d78Var2.c;
            t08Var = null;
            if (i3 == 0) {
                break;
            }
            t08 t08VarF2 = (t08) d78Var2.l(i3 - 1);
            if ((t08VarF2.d & 1024) == 0) {
                anf.c(d78Var2, t08VarF2);
            } else {
                while (t08VarF2 != null) {
                    if ((t08VarF2.c & 1024) != 0) {
                        d78 d78Var3 = null;
                        while (t08VarF2 != null) {
                            if (t08VarF2 instanceof l55) {
                                l55 l55Var3 = (l55) t08VarF2;
                                int i4 = i2 + 1;
                                if (objArr.length < i4) {
                                    int length = objArr.length;
                                    Object[] objArr2 = new Object[Math.max(i4, length * 2)];
                                    System.arraycopy(objArr, 0, objArr2, 0, length);
                                    objArr = objArr2;
                                }
                                objArr[i2] = l55Var3;
                                i2 = i4;
                            } else if ((t08VarF2.c & 1024) != 0 && (t08VarF2 instanceof u14)) {
                                int i5 = 0;
                                for (t08 t08Var5 = ((u14) t08VarF2).D1; t08Var5 != null; t08Var5 = t08Var5.f) {
                                    if ((t08Var5.c & 1024) != 0) {
                                        i5++;
                                        if (i5 == 1) {
                                            t08VarF2 = t08Var5;
                                        } else {
                                            if (d78Var3 == null) {
                                                d78Var3 = new d78(new t08[16]);
                                            }
                                            if (t08VarF2 != null) {
                                                d78Var3.b(t08VarF2);
                                                t08VarF2 = null;
                                            }
                                            d78Var3.b(t08Var5);
                                        }
                                    }
                                }
                                if (i5 == 1) {
                                }
                            }
                            t08VarF2 = anf.f(d78Var3);
                        }
                        break;
                    }
                    t08VarF2 = t08VarF2.f;
                }
            }
        }
        Arrays.sort(objArr, 0, i2, p55.b);
        if (i != 1) {
            if (i != 2) {
                oq3.j("This function should only be used for 1-D focus search");
                return false;
            }
            sa6 sa6VarM = pj1.m(0, i2);
            int i6 = sa6VarM.a;
            int i7 = sa6VarM.b;
            if (i6 <= i7) {
                boolean z = false;
                while (true) {
                    if (z) {
                        l55 l55Var4 = (l55) objArr[i7];
                        if (nf5.f(l55Var4) && d(l55Var4, grVar)) {
                            return true;
                        }
                    }
                    if (rg6.d(objArr[i7], l55Var2)) {
                        z = true;
                    }
                    if (i7 == i6) {
                        break;
                    }
                    i7--;
                }
            }
            if (i != 1) {
                if (!l55Var.a.B1) {
                    o86.b("visitAncestors called on an unattached node");
                }
                t08Var2 = l55Var.a.e;
                lw6VarJ = anf.j(l55Var);
                loop5: while (lw6VarJ != null) {
                    if ((((t08) lw6VarJ.T1.g).d & 1024) != 0) {
                        while (t08Var2 != null) {
                            if ((t08Var2.c & 1024) != 0) {
                                t08VarF = t08Var2;
                                d78Var = null;
                                while (t08VarF != null) {
                                    if (t08VarF instanceof l55) {
                                        t08Var = t08VarF;
                                        break loop5;
                                    }
                                    if ((t08VarF.c & 1024) == 0) {
                                    }
                                    t08VarF = anf.f(d78Var);
                                }
                            }
                            t08Var2 = t08Var2.e;
                        }
                    }
                    lw6VarJ = lw6VarJ.w();
                    if (lw6VarJ != null) {
                    }
                }
                if (t08Var != null) {
                    return ((Boolean) grVar.invoke(l55Var)).booleanValue();
                }
            }
            return false;
        }
        sa6 sa6VarM2 = pj1.m(0, i2);
        int i8 = sa6VarM2.a;
        int i9 = sa6VarM2.b;
        if (i8 <= i9) {
            boolean z2 = false;
            while (true) {
                if (z2) {
                    l55 l55Var5 = (l55) objArr[i8];
                    if (nf5.f(l55Var5) && e(l55Var5, grVar)) {
                        return true;
                    }
                }
                if (rg6.d(objArr[i8], l55Var2)) {
                    z2 = true;
                }
                if (i8 == i9) {
                    break;
                }
                i8++;
            }
        }
        if (i != 1 && l55Var.c1().a) {
            if (!l55Var.a.B1) {
                o86.b("visitAncestors called on an unattached node");
            }
            t08Var2 = l55Var.a.e;
            lw6VarJ = anf.j(l55Var);
            loop5: while (lw6VarJ != null) {
                if ((((t08) lw6VarJ.T1.g).d & 1024) != 0) {
                    while (t08Var2 != null) {
                        if ((t08Var2.c & 1024) != 0) {
                            t08VarF = t08Var2;
                            d78Var = null;
                            while (t08VarF != null) {
                                if (t08VarF instanceof l55) {
                                    t08Var = t08VarF;
                                    break loop5;
                                }
                                if ((t08VarF.c & 1024) == 0 && (t08VarF instanceof u14)) {
                                    int i10 = 0;
                                    for (t08 t08Var6 = ((u14) t08VarF).D1; t08Var6 != null; t08Var6 = t08Var6.f) {
                                        if ((t08Var6.c & 1024) != 0) {
                                            i10++;
                                            if (i10 == 1) {
                                                t08VarF = t08Var6;
                                            } else {
                                                if (d78Var == null) {
                                                    d78Var = new d78(new t08[16]);
                                                }
                                                if (t08VarF != null) {
                                                    d78Var.b(t08VarF);
                                                    t08VarF = null;
                                                }
                                                d78Var.b(t08Var6);
                                            }
                                        }
                                    }
                                    if (i10 == 1) {
                                    }
                                }
                                t08VarF = anf.f(d78Var);
                            }
                        }
                        t08Var2 = t08Var2.e;
                    }
                }
                lw6VarJ = lw6VarJ.w();
                t08Var2 = (lw6VarJ != null || (i9Var = lw6VarJ.T1) == null) ? null : (pyb) i9Var.f;
            }
            if (t08Var != null) {
                return ((Boolean) grVar.invoke(l55Var)).booleanValue();
            }
        }
        return false;
    }
}
