package defpackage;

import android.content.Context;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.j;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class gwe {
    public static final Object a = new Object();

    /* JADX WARN: Code duplicated, block: B:101:0x019e  */
    /* JADX WARN: Code duplicated, block: B:103:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:105:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:106:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:108:0x0203  */
    /* JADX WARN: Code duplicated, block: B:109:0x0226  */
    /* JADX WARN: Code duplicated, block: B:111:0x022a  */
    /* JADX WARN: Code duplicated, block: B:113:0x025e  */
    /* JADX WARN: Code duplicated, block: B:115:0x0267  */
    /* JADX WARN: Code duplicated, block: B:118:0x0274  */
    /* JADX WARN: Code duplicated, block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x0082  */
    /* JADX WARN: Code duplicated, block: B:50:0x0087  */
    /* JADX WARN: Code duplicated, block: B:52:0x008a  */
    /* JADX WARN: Code duplicated, block: B:54:0x0092  */
    /* JADX WARN: Code duplicated, block: B:55:0x0095  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:60:0x00a4  */
    /* JADX WARN: Code duplicated, block: B:63:0x00ad A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x00af  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:74:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:78:0x00e5 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:79:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:84:0x0112  */
    /* JADX WARN: Code duplicated, block: B:87:0x0129  */
    /* JADX WARN: Code duplicated, block: B:89:0x0131 A[ADDED_TO_REGION] */
    public static final void a(final String str, wg wgVar, final i6c i6cVar, final long j, boolean z, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        boolean z2;
        int i4;
        Modifier modifier2;
        int i5;
        int i6;
        boolean z3;
        final wg wgVar2;
        qc5 qc5Var;
        final boolean z4;
        final Modifier modifier3;
        sm9 sm9VarU;
        boolean z5;
        Modifier modifier4;
        w00 w00Var;
        Object objS;
        j48 j48Var;
        y68 y68Var;
        int i7;
        boolean z6;
        boolean zI;
        Object objS2;
        y68 y68Var2;
        int i8;
        j48 j48Var2;
        Object objS3;
        h34 h34Var;
        boolean z7;
        Modifier modifier5;
        boolean z8;
        Object vs0Var;
        nn5 nn5Var;
        wgVar.getClass();
        qc5 qc5Var2 = (qc5) composer;
        qc5Var2.g0(-1443315888);
        if ((i & 6) == 0) {
            i3 = (qc5Var2.g(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= (i & 64) == 0 ? qc5Var2.g(wgVar) : qc5Var2.i(wgVar) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= qc5Var2.g(i6cVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= qc5Var2.f(j) ? 2048 : 1024;
        }
        int i9 = i2 & 16;
        if (i9 == 0) {
            if ((i & 24576) == 0) {
                z2 = z;
                i3 |= qc5Var2.h(z2) ? 16384 : 8192;
            }
            i4 = i2 & 32;
            if (i4 != 0) {
                if ((196608 & i) == 0) {
                    modifier2 = modifier;
                    if (qc5Var2.g(modifier2)) {
                        i5 = 131072;
                    } else {
                        i5 = 65536;
                    }
                    i3 |= i5;
                }
                i6 = i3;
                if ((74899 & i6) != 74898) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (qc5Var2.V(i6 & 1, z3)) {
                    if (i9 != 0) {
                        z5 = false;
                    } else {
                        z5 = z2;
                    }
                    if (i4 != 0) {
                        modifier4 = r08.b;
                    } else {
                        modifier4 = modifier2;
                    }
                    w00Var = wgVar.c;
                    objS = qc5Var2.S();
                    j48Var = s43.a;
                    if (objS == j48Var) {
                        objS = j.f(null);
                        qc5Var2.o0(objS);
                    }
                    y68Var = (y68) objS;
                    i7 = i6 & 14;
                    if (i7 == 4) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    zI = z6 | qc5Var2.i(w00Var);
                    objS2 = qc5Var2.S();
                    if (!zI || objS2 == j48Var) {
                        y68Var2 = y68Var;
                        i8 = i7;
                        j48Var2 = j48Var;
                        qn qnVar = new qn(str, w00Var, y68Var2, (jf3) null, 6);
                        qc5Var2.o0(qnVar);
                        objS2 = qnVar;
                    } else {
                        i8 = i7;
                        j48Var2 = j48Var;
                        y68Var2 = y68Var;
                    }
                    xze.f((bb5) objS2, qc5Var2, str);
                    Context context = (Context) qc5Var2.k(AndroidCompositionLocals_androidKt.b);
                    objS3 = qc5Var2.S();
                    if (objS3 == j48Var2) {
                        objS3 = xze.n(qc5Var2);
                        qc5Var2.o0(objS3);
                    }
                    xh3 xh3Var = (xh3) objS3;
                    h34Var = (h34) y68Var2.getValue();
                    if (rg6.d(h34Var, e34.a)) {
                        qc5Var2.e0(-905151398);
                        if (str != null || w00Var == null) {
                            qc5Var = qc5Var2;
                            z7 = z5;
                            qc5Var.e0(-903997547);
                            modifier5 = modifier4;
                            b("Needs permission", z7, wgVar, modifier5, qc5Var, ((i6 >> 9) & 112) | 518 | ((i6 << 3) & 896) | ((i6 >> 6) & 7168));
                            z8 = false;
                            qc5Var.q(false);
                        } else {
                            qc5Var2.e0(-905104805);
                            nn5 nn5Var2 = new nn5(pn5.b, -8.0d);
                            boolean zI2 = qc5Var2.i(xh3Var) | qc5Var2.i(w00Var) | (i8 == 4) | qc5Var2.i(context);
                            Object objS4 = qc5Var2.S();
                            if (zI2 || objS4 == j48Var2) {
                                nn5Var = nn5Var2;
                                vs0Var = new vs0(xh3Var, w00Var, str, context, y68Var2, 0);
                                qc5Var2.o0(vs0Var);
                            } else {
                                vs0Var = objS4;
                                nn5Var = nn5Var2;
                            }
                            ma5 ma5Var = (ma5) vs0Var;
                            Modifier modifier6 = modifier4;
                            Modifier modifierC = ns3.c(modifier6, wgVar, nn5Var, false, ma5Var, qc5Var2, 12);
                            qc5Var = qc5Var2;
                            z7 = z5;
                            b("Needs permission", z7, wgVar, modifierC, qc5Var, ((i6 >> 9) & 112) | 518 | ((i6 << 3) & 896));
                            z8 = false;
                            qc5Var.q(false);
                            modifier5 = modifier6;
                        }
                        qc5Var.q(z8);
                        wgVar2 = wgVar;
                    } else {
                        qc5Var = qc5Var2;
                        z7 = z5;
                        modifier5 = modifier4;
                        if (rg6.d(h34Var, f34.a)) {
                            qc5Var.e0(247938381);
                            wgVar2 = wgVar;
                            b("Pending approval", z7, wgVar2, modifier5, qc5Var, ((i6 >> 9) & 112) | 518 | ((i6 << 3) & 896) | ((i6 >> 6) & 7168));
                            qc5Var.q(false);
                        } else if (rg6.d(h34Var, g34.a)) {
                            qc5Var.e0(247941769);
                            wgVar2 = wgVar;
                            b("Unavailable", z7, wgVar2, modifier5, qc5Var, ((i6 >> 9) & 112) | 518 | ((i6 << 3) & 896) | ((i6 >> 6) & 7168));
                            qc5Var.q(false);
                        } else {
                            wgVar2 = wgVar;
                            if (h34Var == null) {
                                throw ih1.n(qc5Var, 247890059, false);
                            }
                            qc5Var.e0(247944179);
                            yv0.m(wgVar2, acf.a(m8b.m(modifier5, 34.0f, 12.0f), new qn5(6.0d, 6.0d, 6.0d, 6.0d).a()), qc5Var, ((i6 >> 3) & 14) | 8);
                            qc5Var.q(false);
                        }
                    }
                    z4 = z7;
                    modifier3 = modifier5;
                } else {
                    wgVar2 = wgVar;
                    qc5Var = qc5Var2;
                    qc5Var.Y();
                    z4 = z2;
                    modifier3 = modifier2;
                }
                sm9VarU = qc5Var.u();
                if (sm9VarU != null) {
                    sm9VarU.d = new bb5() { // from class: ws0
                        @Override // defpackage.bb5
                        public final Object invoke(Object obj, Object obj2) {
                            ((Integer) obj2).getClass();
                            gwe.a(str, wgVar2, i6cVar, j, z4, modifier3, (Composer) obj, bc3.h(i | 1), i2);
                            return iic.a;
                        }
                    };
                }
            }
            i3 |= 196608;
            modifier2 = modifier;
            i6 = i3;
            if ((74899 & i6) != 74898) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (qc5Var2.V(i6 & 1, z3)) {
                if (i9 != 0) {
                    z5 = false;
                } else {
                    z5 = z2;
                }
                if (i4 != 0) {
                    modifier4 = r08.b;
                } else {
                    modifier4 = modifier2;
                }
                w00Var = wgVar.c;
                objS = qc5Var2.S();
                j48Var = s43.a;
                if (objS == j48Var) {
                    objS = j.f(null);
                    qc5Var2.o0(objS);
                }
                y68Var = (y68) objS;
                i7 = i6 & 14;
                if (i7 == 4) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                zI = z6 | qc5Var2.i(w00Var);
                objS2 = qc5Var2.S();
                if (zI) {
                    y68Var2 = y68Var;
                    i8 = i7;
                    j48Var2 = j48Var;
                    qn qnVar2 = new qn(str, w00Var, y68Var2, (jf3) null, 6);
                    qc5Var2.o0(qnVar2);
                    objS2 = qnVar2;
                } else {
                    y68Var2 = y68Var;
                    i8 = i7;
                    j48Var2 = j48Var;
                    qn qnVar3 = new qn(str, w00Var, y68Var2, (jf3) null, 6);
                    qc5Var2.o0(qnVar3);
                    objS2 = qnVar3;
                }
                xze.f((bb5) objS2, qc5Var2, str);
                Context context2 = (Context) qc5Var2.k(AndroidCompositionLocals_androidKt.b);
                objS3 = qc5Var2.S();
                if (objS3 == j48Var2) {
                    objS3 = xze.n(qc5Var2);
                    qc5Var2.o0(objS3);
                }
                xh3 xh3Var2 = (xh3) objS3;
                h34Var = (h34) y68Var2.getValue();
                if (rg6.d(h34Var, e34.a)) {
                    qc5Var2.e0(-905151398);
                    if (str != null) {
                        qc5Var = qc5Var2;
                        z7 = z5;
                        qc5Var.e0(-903997547);
                        modifier5 = modifier4;
                        b("Needs permission", z7, wgVar, modifier5, qc5Var, ((i6 >> 9) & 112) | 518 | ((i6 << 3) & 896) | ((i6 >> 6) & 7168));
                        z8 = false;
                        qc5Var.q(false);
                    } else {
                        qc5Var = qc5Var2;
                        z7 = z5;
                        qc5Var.e0(-903997547);
                        modifier5 = modifier4;
                        b("Needs permission", z7, wgVar, modifier5, qc5Var, ((i6 >> 9) & 112) | 518 | ((i6 << 3) & 896) | ((i6 >> 6) & 7168));
                        z8 = false;
                        qc5Var.q(false);
                    }
                    qc5Var.q(z8);
                    wgVar2 = wgVar;
                } else {
                    qc5Var = qc5Var2;
                    z7 = z5;
                    modifier5 = modifier4;
                    if (rg6.d(h34Var, f34.a)) {
                        qc5Var.e0(247938381);
                        wgVar2 = wgVar;
                        b("Pending approval", z7, wgVar2, modifier5, qc5Var, ((i6 >> 9) & 112) | 518 | ((i6 << 3) & 896) | ((i6 >> 6) & 7168));
                        qc5Var.q(false);
                    } else if (rg6.d(h34Var, g34.a)) {
                        qc5Var.e0(247941769);
                        wgVar2 = wgVar;
                        b("Unavailable", z7, wgVar2, modifier5, qc5Var, ((i6 >> 9) & 112) | 518 | ((i6 << 3) & 896) | ((i6 >> 6) & 7168));
                        qc5Var.q(false);
                    } else {
                        wgVar2 = wgVar;
                        if (h34Var == null) {
                            throw ih1.n(qc5Var, 247890059, false);
                        }
                        qc5Var.e0(247944179);
                        yv0.m(wgVar2, acf.a(m8b.m(modifier5, 34.0f, 12.0f), new qn5(6.0d, 6.0d, 6.0d, 6.0d).a()), qc5Var, ((i6 >> 3) & 14) | 8);
                        qc5Var.q(false);
                    }
                }
                z4 = z7;
                modifier3 = modifier5;
            } else {
                wgVar2 = wgVar;
                qc5Var = qc5Var2;
                qc5Var.Y();
                z4 = z2;
                modifier3 = modifier2;
            }
            sm9VarU = qc5Var.u();
            if (sm9VarU != null) {
                sm9VarU.d = new bb5() { // from class: ws0
                    @Override // defpackage.bb5
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        gwe.a(str, wgVar2, i6cVar, j, z4, modifier3, (Composer) obj, bc3.h(i | 1), i2);
                        return iic.a;
                    }
                };
            }
        }
        i3 |= 24576;
        z2 = z;
        i4 = i2 & 32;
        if (i4 != 0) {
            if ((196608 & i) == 0) {
                modifier2 = modifier;
                if (qc5Var2.g(modifier2)) {
                    i5 = 131072;
                } else {
                    i5 = 65536;
                }
                i3 |= i5;
            }
            i6 = i3;
            if ((74899 & i6) != 74898) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (qc5Var2.V(i6 & 1, z3)) {
                if (i9 != 0) {
                    z5 = false;
                } else {
                    z5 = z2;
                }
                if (i4 != 0) {
                    modifier4 = r08.b;
                } else {
                    modifier4 = modifier2;
                }
                w00Var = wgVar.c;
                objS = qc5Var2.S();
                j48Var = s43.a;
                if (objS == j48Var) {
                    objS = j.f(null);
                    qc5Var2.o0(objS);
                }
                y68Var = (y68) objS;
                i7 = i6 & 14;
                if (i7 == 4) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                zI = z6 | qc5Var2.i(w00Var);
                objS2 = qc5Var2.S();
                if (zI) {
                    y68Var2 = y68Var;
                    i8 = i7;
                    j48Var2 = j48Var;
                    qn qnVar4 = new qn(str, w00Var, y68Var2, (jf3) null, 6);
                    qc5Var2.o0(qnVar4);
                    objS2 = qnVar4;
                } else {
                    y68Var2 = y68Var;
                    i8 = i7;
                    j48Var2 = j48Var;
                    qn qnVar5 = new qn(str, w00Var, y68Var2, (jf3) null, 6);
                    qc5Var2.o0(qnVar5);
                    objS2 = qnVar5;
                }
                xze.f((bb5) objS2, qc5Var2, str);
                Context context3 = (Context) qc5Var2.k(AndroidCompositionLocals_androidKt.b);
                objS3 = qc5Var2.S();
                if (objS3 == j48Var2) {
                    objS3 = xze.n(qc5Var2);
                    qc5Var2.o0(objS3);
                }
                xh3 xh3Var3 = (xh3) objS3;
                h34Var = (h34) y68Var2.getValue();
                if (rg6.d(h34Var, e34.a)) {
                    qc5Var2.e0(-905151398);
                    if (str != null) {
                        qc5Var = qc5Var2;
                        z7 = z5;
                        qc5Var.e0(-903997547);
                        modifier5 = modifier4;
                        b("Needs permission", z7, wgVar, modifier5, qc5Var, ((i6 >> 9) & 112) | 518 | ((i6 << 3) & 896) | ((i6 >> 6) & 7168));
                        z8 = false;
                        qc5Var.q(false);
                    } else {
                        qc5Var = qc5Var2;
                        z7 = z5;
                        qc5Var.e0(-903997547);
                        modifier5 = modifier4;
                        b("Needs permission", z7, wgVar, modifier5, qc5Var, ((i6 >> 9) & 112) | 518 | ((i6 << 3) & 896) | ((i6 >> 6) & 7168));
                        z8 = false;
                        qc5Var.q(false);
                    }
                    qc5Var.q(z8);
                    wgVar2 = wgVar;
                } else {
                    qc5Var = qc5Var2;
                    z7 = z5;
                    modifier5 = modifier4;
                    if (rg6.d(h34Var, f34.a)) {
                        qc5Var.e0(247938381);
                        wgVar2 = wgVar;
                        b("Pending approval", z7, wgVar2, modifier5, qc5Var, ((i6 >> 9) & 112) | 518 | ((i6 << 3) & 896) | ((i6 >> 6) & 7168));
                        qc5Var.q(false);
                    } else if (rg6.d(h34Var, g34.a)) {
                        qc5Var.e0(247941769);
                        wgVar2 = wgVar;
                        b("Unavailable", z7, wgVar2, modifier5, qc5Var, ((i6 >> 9) & 112) | 518 | ((i6 << 3) & 896) | ((i6 >> 6) & 7168));
                        qc5Var.q(false);
                    } else {
                        wgVar2 = wgVar;
                        if (h34Var == null) {
                            throw ih1.n(qc5Var, 247890059, false);
                        }
                        qc5Var.e0(247944179);
                        yv0.m(wgVar2, acf.a(m8b.m(modifier5, 34.0f, 12.0f), new qn5(6.0d, 6.0d, 6.0d, 6.0d).a()), qc5Var, ((i6 >> 3) & 14) | 8);
                        qc5Var.q(false);
                    }
                }
                z4 = z7;
                modifier3 = modifier5;
            } else {
                wgVar2 = wgVar;
                qc5Var = qc5Var2;
                qc5Var.Y();
                z4 = z2;
                modifier3 = modifier2;
            }
            sm9VarU = qc5Var.u();
            if (sm9VarU != null) {
                sm9VarU.d = new bb5() { // from class: ws0
                    @Override // defpackage.bb5
                    public final Object invoke(Object obj, Object obj2) {
                        ((Integer) obj2).getClass();
                        gwe.a(str, wgVar2, i6cVar, j, z4, modifier3, (Composer) obj, bc3.h(i | 1), i2);
                        return iic.a;
                    }
                };
            }
        }
        i3 |= 196608;
        modifier2 = modifier;
        i6 = i3;
        if ((74899 & i6) != 74898) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (qc5Var2.V(i6 & 1, z3)) {
            if (i9 != 0) {
                z5 = false;
            } else {
                z5 = z2;
            }
            if (i4 != 0) {
                modifier4 = r08.b;
            } else {
                modifier4 = modifier2;
            }
            w00Var = wgVar.c;
            objS = qc5Var2.S();
            j48Var = s43.a;
            if (objS == j48Var) {
                objS = j.f(null);
                qc5Var2.o0(objS);
            }
            y68Var = (y68) objS;
            i7 = i6 & 14;
            if (i7 == 4) {
                z6 = true;
            } else {
                z6 = false;
            }
            zI = z6 | qc5Var2.i(w00Var);
            objS2 = qc5Var2.S();
            if (zI) {
                y68Var2 = y68Var;
                i8 = i7;
                j48Var2 = j48Var;
                qn qnVar6 = new qn(str, w00Var, y68Var2, (jf3) null, 6);
                qc5Var2.o0(qnVar6);
                objS2 = qnVar6;
            } else {
                y68Var2 = y68Var;
                i8 = i7;
                j48Var2 = j48Var;
                qn qnVar7 = new qn(str, w00Var, y68Var2, (jf3) null, 6);
                qc5Var2.o0(qnVar7);
                objS2 = qnVar7;
            }
            xze.f((bb5) objS2, qc5Var2, str);
            Context context4 = (Context) qc5Var2.k(AndroidCompositionLocals_androidKt.b);
            objS3 = qc5Var2.S();
            if (objS3 == j48Var2) {
                objS3 = xze.n(qc5Var2);
                qc5Var2.o0(objS3);
            }
            xh3 xh3Var4 = (xh3) objS3;
            h34Var = (h34) y68Var2.getValue();
            if (rg6.d(h34Var, e34.a)) {
                qc5Var2.e0(-905151398);
                if (str != null) {
                    qc5Var = qc5Var2;
                    z7 = z5;
                    qc5Var.e0(-903997547);
                    modifier5 = modifier4;
                    b("Needs permission", z7, wgVar, modifier5, qc5Var, ((i6 >> 9) & 112) | 518 | ((i6 << 3) & 896) | ((i6 >> 6) & 7168));
                    z8 = false;
                    qc5Var.q(false);
                } else {
                    qc5Var = qc5Var2;
                    z7 = z5;
                    qc5Var.e0(-903997547);
                    modifier5 = modifier4;
                    b("Needs permission", z7, wgVar, modifier5, qc5Var, ((i6 >> 9) & 112) | 518 | ((i6 << 3) & 896) | ((i6 >> 6) & 7168));
                    z8 = false;
                    qc5Var.q(false);
                }
                qc5Var.q(z8);
                wgVar2 = wgVar;
            } else {
                qc5Var = qc5Var2;
                z7 = z5;
                modifier5 = modifier4;
                if (rg6.d(h34Var, f34.a)) {
                    qc5Var.e0(247938381);
                    wgVar2 = wgVar;
                    b("Pending approval", z7, wgVar2, modifier5, qc5Var, ((i6 >> 9) & 112) | 518 | ((i6 << 3) & 896) | ((i6 >> 6) & 7168));
                    qc5Var.q(false);
                } else if (rg6.d(h34Var, g34.a)) {
                    qc5Var.e0(247941769);
                    wgVar2 = wgVar;
                    b("Unavailable", z7, wgVar2, modifier5, qc5Var, ((i6 >> 9) & 112) | 518 | ((i6 << 3) & 896) | ((i6 >> 6) & 7168));
                    qc5Var.q(false);
                } else {
                    wgVar2 = wgVar;
                    if (h34Var == null) {
                        throw ih1.n(qc5Var, 247890059, false);
                    }
                    qc5Var.e0(247944179);
                    yv0.m(wgVar2, acf.a(m8b.m(modifier5, 34.0f, 12.0f), new qn5(6.0d, 6.0d, 6.0d, 6.0d).a()), qc5Var, ((i6 >> 3) & 14) | 8);
                    qc5Var.q(false);
                }
            }
            z4 = z7;
            modifier3 = modifier5;
        } else {
            wgVar2 = wgVar;
            qc5Var = qc5Var2;
            qc5Var.Y();
            z4 = z2;
            modifier3 = modifier2;
        }
        sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new bb5() { // from class: ws0
                @Override // defpackage.bb5
                public final Object invoke(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    gwe.a(str, wgVar2, i6cVar, j, z4, modifier3, (Composer) obj, bc3.h(i | 1), i2);
                    return iic.a;
                }
            };
        }
    }

    public static final void b(String str, boolean z, wg wgVar, Modifier modifier, Composer composer, int i) {
        int i2;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(342681180);
        if ((i & 6) == 0) {
            i2 = (qc5Var.g(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= qc5Var.h(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= (i & 512) == 0 ? qc5Var.g(wgVar) : qc5Var.i(wgVar) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= qc5Var.g(modifier) ? 2048 : 1024;
        }
        int i3 = i2;
        if (qc5Var.V(i3 & 1, (i3 & 1171) != 1170)) {
            kp9 kp9Var = yv0.a;
            wgVar.getClass();
            f9c f9cVar = (f9c) wgVar.d.b.get("typeLabelSmall");
            int i4 = 14;
            int i5 = (i3 >> 6) & 14;
            double d = f9cVar != null ? f9cVar.a : 16.0d;
            i6c i6cVarH = yv0.H(wgVar, "typeLabelSmall", yv0.u(wgVar, "textTertiary"), 0.0d, qc5Var, 56 | i5, 12);
            if (z) {
                qc5Var.e0(-321919179);
                Modifier modifierA = rg6.a(modifier, 0.8f);
                iw2 iw2VarA = hw2.a(new z30(5.0f, true, new oq3(i4)), mm5.B1, qc5Var, 54);
                int iHashCode = Long.hashCode(qc5Var.T);
                gx8 gx8VarM = qc5Var.m();
                Modifier modifierF = gjf.f(qc5Var, modifierA);
                m43.r.getClass();
                f63 f63Var = l43.b;
                qc5Var.i0();
                if (qc5Var.S) {
                    qc5Var.l(f63Var);
                } else {
                    qc5Var.r0();
                }
                bjf.j(l43.f, qc5Var, iw2VarA);
                bjf.j(l43.e, qc5Var, gx8VarM);
                bjf.j(l43.g, qc5Var, Integer.valueOf(iHashCode));
                bjf.i(qc5Var, l43.h);
                bjf.j(l43.d, qc5Var, modifierF);
                yv0.f(wgVar, 11.0d, 15.5d, null, qc5Var, 440 | i5, 8);
                tz8 tz8Var = tz8.a;
                yue.b(str, null, i6cVarH, null, 2, false, 1, 0, new ph0(tz8.a(0.85d * d, qc5Var), tz8.a(d, qc5Var), paf.d(0.25d)), qc5Var, (i3 & 14) | 1597440, 426);
                qc5Var = qc5Var;
                qc5Var.q(true);
                qc5Var.q(false);
            } else {
                qc5Var.e0(-321267156);
                Modifier modifierA2 = rg6.a(modifier, 0.8f);
                z1a z1aVarA = y1a.a(new z30(4.0f, true, new oq3(i4)), mm5.y1, qc5Var, 54);
                int iHashCode2 = Long.hashCode(qc5Var.T);
                gx8 gx8VarM2 = qc5Var.m();
                Modifier modifierF2 = gjf.f(qc5Var, modifierA2);
                m43.r.getClass();
                f63 f63Var2 = l43.b;
                qc5Var.i0();
                if (qc5Var.S) {
                    qc5Var.l(f63Var2);
                } else {
                    qc5Var.r0();
                }
                bjf.j(l43.f, qc5Var, z1aVarA);
                bjf.j(l43.e, qc5Var, gx8VarM2);
                bjf.j(l43.g, qc5Var, Integer.valueOf(iHashCode2));
                bjf.i(qc5Var, l43.h);
                bjf.j(l43.d, qc5Var, modifierF2);
                yv0.f(wgVar, 0.0d, 0.0d, null, qc5Var, 8 | i5, 14);
                yue.b(str, null, i6cVarH, null, 0, false, 0, 0, null, qc5Var, i3 & 14, 1018);
                qc5Var = qc5Var;
                qc5Var.q(true);
                qc5Var.q(false);
            }
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new us0(str, z, wgVar, modifier, i, 0);
        }
    }

    public static final fn9 c(t08 t08Var, boolean z, boolean z2) {
        if (!t08Var.a.B1) {
            return fn9.e;
        }
        if (z) {
            return anf.h(t08Var, 8).y1();
        }
        we8 we8VarH = anf.h(t08Var, 8);
        return j3f.e(we8VarH).N(we8VarH, z2);
    }

    public static final void d(tta ttaVar) {
        anf.j(ttaVar).G();
    }

    public static final long e(long j, long j2) {
        return (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j >> 32)) + ((int) (j2 >> 32)))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j & 4294967295L)) + ((int) (j2 & 4294967295L)))) & 4294967295L);
    }

    public static final long f(long j) {
        int iRound = Math.round(Float.intBitsToFloat((int) (j >> 32)));
        return (((long) Math.round(Float.intBitsToFloat((int) (j & 4294967295L)))) & 4294967295L) | (((long) iRound) << 32);
    }
}
