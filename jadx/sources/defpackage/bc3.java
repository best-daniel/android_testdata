package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.c;
import androidx.compose.runtime.j;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class bc3 {
    public static final void a(Function1 function1, Modifier modifier, Function1 function2, Composer composer, int i, int i2) {
        int i3;
        Function1 function3;
        jb jbVar = jb.K1;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-1783766393);
        if ((i & 6) == 0) {
            i3 = (qc5Var.i(function1) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= qc5Var.g(modifier) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= qc5Var.i(function2) ? 256 : 128;
        }
        if (qc5Var.V(i3 & 1, (i3 & 147) != 146)) {
            Function1 function4 = i4 != 0 ? jbVar : function2;
            b(function1, modifier, null, jbVar, function4, qc5Var, (i3 & 14) | 3072 | (i3 & 112) | ((i3 << 6) & 57344), 4);
            function3 = function4;
        } else {
            qc5Var.Y();
            function3 = function2;
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new gm(function1, modifier, function3, i, i2, 1);
        }
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0055  */
    /* JADX WARN: Code duplicated, block: B:32:0x005b  */
    /* JADX WARN: Code duplicated, block: B:33:0x005e  */
    /* JADX WARN: Code duplicated, block: B:37:0x0065  */
    /* JADX WARN: Code duplicated, block: B:39:0x006a  */
    /* JADX WARN: Code duplicated, block: B:41:0x006e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0076  */
    /* JADX WARN: Code duplicated, block: B:44:0x0079  */
    /* JADX WARN: Code duplicated, block: B:48:0x0083  */
    /* JADX WARN: Code duplicated, block: B:49:0x0085  */
    /* JADX WARN: Code duplicated, block: B:52:0x008e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x0090  */
    /* JADX WARN: Code duplicated, block: B:56:0x0094  */
    /* JADX WARN: Code duplicated, block: B:59:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:61:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:65:0x0104  */
    /* JADX WARN: Code duplicated, block: B:67:0x0122  */
    /* JADX WARN: Code duplicated, block: B:69:0x0126  */
    /* JADX WARN: Code duplicated, block: B:71:0x013c  */
    /* JADX WARN: Code duplicated, block: B:73:0x014a  */
    /* JADX WARN: Code duplicated, block: B:74:0x014e  */
    /* JADX WARN: Code duplicated, block: B:77:0x0169  */
    /* JADX WARN: Code duplicated, block: B:79:0x016e  */
    /* JADX WARN: Code duplicated, block: B:82:0x0179  */
    /* JADX WARN: Code duplicated, block: B:84:? A[RETURN, SYNTHETIC] */
    public static final void b(Function1 function1, Modifier modifier, Function1 function2, Function1 function3, Function1 function4, Composer composer, int i, int i2) {
        int i3;
        Function1 function5;
        int i4;
        Function1 function6;
        int i5;
        boolean z;
        Function1 function7;
        Function1 function8;
        sm9 sm9VarU;
        int iHashCode;
        Modifier modifierF;
        p24 p24Var;
        vv6 vv6Var;
        gx8 gx8VarM;
        a37 a37Var;
        v9a v9aVar;
        Function1 function9;
        ma5 ma5VarE;
        ma5 ma5VarE2;
        int i6;
        Function1 function10 = jb.K1;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-180024211);
        g1 g1Var = qc5Var.a;
        if ((i & 6) == 0) {
            i3 = (qc5Var.i(function1) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= qc5Var.g(modifier) ? 32 : 16;
        }
        int i7 = i2 & 4;
        if (i7 == 0) {
            if ((i & 384) == 0) {
                function5 = function2;
                i3 |= qc5Var.i(function5) ? 256 : 128;
            }
            if ((i & 3072) == 0) {
                if (qc5Var.i(function3)) {
                    i6 = 2048;
                } else {
                    i6 = 1024;
                }
                i3 |= i6;
            }
            i4 = i2 & 16;
            if (i4 != 0) {
                if ((i & 24576) == 0) {
                    function6 = function4;
                    if (qc5Var.i(function6)) {
                        i5 = 16384;
                    } else {
                        i5 = 8192;
                    }
                    i3 |= i5;
                }
                if ((i3 & 9363) != 9362) {
                    z = true;
                } else {
                    z = false;
                }
                if (qc5Var.V(i3 & 1, z)) {
                    if (i7 != 0) {
                        function5 = null;
                    }
                    if (i4 == 0) {
                        function10 = function6;
                    }
                    iHashCode = Long.hashCode(qc5Var.T);
                    modifierF = gjf.f(qc5Var, modifier.e(n45.b).e(k55.b).e(m55.b).e(i55.b));
                    p24Var = (p24) qc5Var.k(h63.h);
                    vv6Var = (vv6) qc5Var.k(h63.n);
                    gx8VarM = qc5Var.m();
                    a37Var = (a37) qc5Var.k(ff7.a);
                    v9aVar = (v9a) qc5Var.k(zf7.a);
                    if (function5 != null) {
                        qc5Var.e0(1313917368);
                        ma5VarE2 = e(function1, qc5Var, i3 & 14);
                        if (g1Var instanceof hhc) {
                            cjf.f();
                            throw null;
                        }
                        qc5Var.i0();
                        if (qc5Var.S) {
                            qc5Var.l(ma5VarE2);
                        } else {
                            qc5Var.r0();
                        }
                        function9 = function5;
                        i(qc5Var, modifierF, iHashCode, p24Var, a37Var, v9aVar, vv6Var, gx8VarM);
                        bjf.j(nr.b, qc5Var, function9);
                        bjf.j(nr.c, qc5Var, function10);
                        bjf.j(nr.d, qc5Var, function3);
                        qc5Var.q(true);
                        qc5Var.q(false);
                    } else {
                        function9 = function5;
                        qc5Var.e0(1314774735);
                        ma5VarE = e(function1, qc5Var, i3 & 14);
                        if (g1Var instanceof hhc) {
                            cjf.f();
                            throw null;
                        }
                        qc5Var.Z(125, null, null, 1);
                        qc5Var.r = true;
                        if (qc5Var.S) {
                            qc5Var.l(ma5VarE);
                        } else {
                            qc5Var.r0();
                        }
                        i(qc5Var, modifierF, iHashCode, p24Var, a37Var, v9aVar, vv6Var, gx8VarM);
                        bjf.j(nr.e, qc5Var, function10);
                        bjf.j(nr.f, qc5Var, function3);
                        qc5Var.q(true);
                        qc5Var.q(false);
                    }
                    function8 = function10;
                    function7 = function9;
                } else {
                    qc5Var.Y();
                    function7 = function5;
                    function8 = function6;
                }
                sm9VarU = qc5Var.u();
                if (sm9VarU != null) {
                    sm9VarU.d = new or(function1, modifier, function7, function3, function8, i, i2, 0);
                }
            }
            i3 |= 24576;
            function6 = function4;
            if ((i3 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (qc5Var.V(i3 & 1, z)) {
                if (i7 != 0) {
                    function5 = null;
                }
                if (i4 == 0) {
                    function10 = function6;
                }
                iHashCode = Long.hashCode(qc5Var.T);
                modifierF = gjf.f(qc5Var, modifier.e(n45.b).e(k55.b).e(m55.b).e(i55.b));
                p24Var = (p24) qc5Var.k(h63.h);
                vv6Var = (vv6) qc5Var.k(h63.n);
                gx8VarM = qc5Var.m();
                a37Var = (a37) qc5Var.k(ff7.a);
                v9aVar = (v9a) qc5Var.k(zf7.a);
                if (function5 != null) {
                    qc5Var.e0(1313917368);
                    ma5VarE2 = e(function1, qc5Var, i3 & 14);
                    if (g1Var instanceof hhc) {
                        cjf.f();
                        throw null;
                    }
                    qc5Var.i0();
                    if (qc5Var.S) {
                        qc5Var.l(ma5VarE2);
                    } else {
                        qc5Var.r0();
                    }
                    function9 = function5;
                    i(qc5Var, modifierF, iHashCode, p24Var, a37Var, v9aVar, vv6Var, gx8VarM);
                    bjf.j(nr.b, qc5Var, function9);
                    bjf.j(nr.c, qc5Var, function10);
                    bjf.j(nr.d, qc5Var, function3);
                    qc5Var.q(true);
                    qc5Var.q(false);
                } else {
                    function9 = function5;
                    qc5Var.e0(1314774735);
                    ma5VarE = e(function1, qc5Var, i3 & 14);
                    if (g1Var instanceof hhc) {
                        cjf.f();
                        throw null;
                    }
                    qc5Var.Z(125, null, null, 1);
                    qc5Var.r = true;
                    if (qc5Var.S) {
                        qc5Var.l(ma5VarE);
                    } else {
                        qc5Var.r0();
                    }
                    i(qc5Var, modifierF, iHashCode, p24Var, a37Var, v9aVar, vv6Var, gx8VarM);
                    bjf.j(nr.e, qc5Var, function10);
                    bjf.j(nr.f, qc5Var, function3);
                    qc5Var.q(true);
                    qc5Var.q(false);
                }
                function8 = function10;
                function7 = function9;
            } else {
                qc5Var.Y();
                function7 = function5;
                function8 = function6;
            }
            sm9VarU = qc5Var.u();
            if (sm9VarU != null) {
                sm9VarU.d = new or(function1, modifier, function7, function3, function8, i, i2, 0);
            }
        }
        i3 |= 384;
        function5 = function2;
        if ((i & 3072) == 0) {
            if (qc5Var.i(function3)) {
                i6 = 2048;
            } else {
                i6 = 1024;
            }
            i3 |= i6;
        }
        i4 = i2 & 16;
        if (i4 != 0) {
            if ((i & 24576) == 0) {
                function6 = function4;
                if (qc5Var.i(function6)) {
                    i5 = 16384;
                } else {
                    i5 = 8192;
                }
                i3 |= i5;
            }
            if ((i3 & 9363) != 9362) {
                z = true;
            } else {
                z = false;
            }
            if (qc5Var.V(i3 & 1, z)) {
                if (i7 != 0) {
                    function5 = null;
                }
                if (i4 == 0) {
                    function10 = function6;
                }
                iHashCode = Long.hashCode(qc5Var.T);
                modifierF = gjf.f(qc5Var, modifier.e(n45.b).e(k55.b).e(m55.b).e(i55.b));
                p24Var = (p24) qc5Var.k(h63.h);
                vv6Var = (vv6) qc5Var.k(h63.n);
                gx8VarM = qc5Var.m();
                a37Var = (a37) qc5Var.k(ff7.a);
                v9aVar = (v9a) qc5Var.k(zf7.a);
                if (function5 != null) {
                    qc5Var.e0(1313917368);
                    ma5VarE2 = e(function1, qc5Var, i3 & 14);
                    if (g1Var instanceof hhc) {
                        cjf.f();
                        throw null;
                    }
                    qc5Var.i0();
                    if (qc5Var.S) {
                        qc5Var.l(ma5VarE2);
                    } else {
                        qc5Var.r0();
                    }
                    function9 = function5;
                    i(qc5Var, modifierF, iHashCode, p24Var, a37Var, v9aVar, vv6Var, gx8VarM);
                    bjf.j(nr.b, qc5Var, function9);
                    bjf.j(nr.c, qc5Var, function10);
                    bjf.j(nr.d, qc5Var, function3);
                    qc5Var.q(true);
                    qc5Var.q(false);
                } else {
                    function9 = function5;
                    qc5Var.e0(1314774735);
                    ma5VarE = e(function1, qc5Var, i3 & 14);
                    if (g1Var instanceof hhc) {
                        cjf.f();
                        throw null;
                    }
                    qc5Var.Z(125, null, null, 1);
                    qc5Var.r = true;
                    if (qc5Var.S) {
                        qc5Var.l(ma5VarE);
                    } else {
                        qc5Var.r0();
                    }
                    i(qc5Var, modifierF, iHashCode, p24Var, a37Var, v9aVar, vv6Var, gx8VarM);
                    bjf.j(nr.e, qc5Var, function10);
                    bjf.j(nr.f, qc5Var, function3);
                    qc5Var.q(true);
                    qc5Var.q(false);
                }
                function8 = function10;
                function7 = function9;
            } else {
                qc5Var.Y();
                function7 = function5;
                function8 = function6;
            }
            sm9VarU = qc5Var.u();
            if (sm9VarU != null) {
                sm9VarU.d = new or(function1, modifier, function7, function3, function8, i, i2, 0);
            }
        }
        i3 |= 24576;
        function6 = function4;
        if ((i3 & 9363) != 9362) {
            z = true;
        } else {
            z = false;
        }
        if (qc5Var.V(i3 & 1, z)) {
            if (i7 != 0) {
                function5 = null;
            }
            if (i4 == 0) {
                function10 = function6;
            }
            iHashCode = Long.hashCode(qc5Var.T);
            modifierF = gjf.f(qc5Var, modifier.e(n45.b).e(k55.b).e(m55.b).e(i55.b));
            p24Var = (p24) qc5Var.k(h63.h);
            vv6Var = (vv6) qc5Var.k(h63.n);
            gx8VarM = qc5Var.m();
            a37Var = (a37) qc5Var.k(ff7.a);
            v9aVar = (v9a) qc5Var.k(zf7.a);
            if (function5 != null) {
                qc5Var.e0(1313917368);
                ma5VarE2 = e(function1, qc5Var, i3 & 14);
                if (g1Var instanceof hhc) {
                    cjf.f();
                    throw null;
                }
                qc5Var.i0();
                if (qc5Var.S) {
                    qc5Var.l(ma5VarE2);
                } else {
                    qc5Var.r0();
                }
                function9 = function5;
                i(qc5Var, modifierF, iHashCode, p24Var, a37Var, v9aVar, vv6Var, gx8VarM);
                bjf.j(nr.b, qc5Var, function9);
                bjf.j(nr.c, qc5Var, function10);
                bjf.j(nr.d, qc5Var, function3);
                qc5Var.q(true);
                qc5Var.q(false);
            } else {
                function9 = function5;
                qc5Var.e0(1314774735);
                ma5VarE = e(function1, qc5Var, i3 & 14);
                if (g1Var instanceof hhc) {
                    cjf.f();
                    throw null;
                }
                qc5Var.Z(125, null, null, 1);
                qc5Var.r = true;
                if (qc5Var.S) {
                    qc5Var.l(ma5VarE);
                } else {
                    qc5Var.r0();
                }
                i(qc5Var, modifierF, iHashCode, p24Var, a37Var, v9aVar, vv6Var, gx8VarM);
                bjf.j(nr.e, qc5Var, function10);
                bjf.j(nr.f, qc5Var, function3);
                qc5Var.q(true);
                qc5Var.q(false);
            }
            function8 = function10;
            function7 = function9;
        } else {
            qc5Var.Y();
            function7 = function5;
            function8 = function6;
        }
        sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new or(function1, modifier, function7, function3, function8, i, i2, 0);
        }
    }

    public static final u25 c(t58 t58Var) {
        t58Var.getClass();
        return s21.c(he0.a(new v83(t58Var, (jf3) null, 23)), -1);
    }

    public static void d(u25 u25Var) {
        v83 v83Var = new v83(u25Var, (jf3) null, 24);
        sh3 sh3Var = new sh3();
        xrb xrbVar = new xrb(null);
        fv3 fv3Var = q84.a;
        yk5 yk5Var = in7.a.f;
        yk5Var.getClass();
        cf3 cf3VarA = qkf.a(jkf.u(yk5Var, ym4.a).plus(xrbVar));
        wi2 wi2Var = new wi2(sh3Var, 11);
        x7a x7aVar = new x7a();
        x7aVar.a = sh3Var;
        x7aVar.b = v83Var;
        x7aVar.c = cf3VarA;
        x7aVar.d = wi2Var;
        sh3Var.m = x7aVar;
        if (u25Var instanceof zkb) {
            if (v30.e().f()) {
                sh3Var.j(((zkb) u25Var).getValue());
            } else {
                sh3Var.k(((zkb) u25Var).getValue());
            }
        }
    }

    public static final ma5 e(Function1 function1, Composer composer, int i) {
        qc5 qc5Var = (qc5) composer;
        int iHashCode = Long.hashCode(qc5Var.T);
        Context context = (Context) qc5Var.k(AndroidCompositionLocals_androidKt.b);
        c cVarH = cjf.h(qc5Var);
        e9a e9aVar = (e9a) qc5Var.k(g9a.a);
        View view = (View) qc5Var.k(AndroidCompositionLocals_androidKt.f);
        boolean zI = ((((i & 14) ^ 6) > 4 && qc5Var.g(function1)) || (i & 6) == 4) | qc5Var.i(context) | qc5Var.i(cVarH) | qc5Var.i(e9aVar) | qc5Var.e(iHashCode) | qc5Var.i(view);
        Object objS = qc5Var.S();
        if (zI || objS == s43.a) {
            pr prVar = new pr(context, function1, cVarH, e9aVar, iHashCode, view);
            qc5Var.o0(prVar);
            objS = prVar;
        }
        return (ma5) objS;
    }

    public static final rn7 f(qb qbVar, Function1 function1, Composer composer) {
        Object ecVar;
        qb qbVar2;
        dc dcVar;
        j.g(qbVar, composer);
        y68 y68VarG = j.g(function1, composer);
        Object[] objArr = new Object[0];
        qc5 qc5Var = (qc5) composer;
        Object objS = qc5Var.S();
        j48 j48Var = s43.a;
        if (objS == j48Var) {
            objS = new t6(4);
            qc5Var.o0(objS);
        }
        String str = (String) qr7.k(objArr, (ma5) objS, qc5Var);
        gc gcVar = (gc) qc5Var.k(te7.a);
        if (gcVar == null) {
            qc5Var.e0(1213380307);
            Object baseContext = (Context) qc5Var.k(AndroidCompositionLocals_androidKt.b);
            while (true) {
                if (!(baseContext instanceof ContextWrapper)) {
                    baseContext = null;
                    break;
                }
                if (baseContext instanceof gc) {
                    break;
                }
                baseContext = ((ContextWrapper) baseContext).getBaseContext();
            }
            gcVar = (gc) baseContext;
        } else {
            qc5Var.e0(1213379439);
        }
        qc5Var.q(false);
        if (gcVar == null) {
            oq3.j("No ActivityResultRegistryOwner was provided via LocalActivityResultRegistryOwner");
            return null;
        }
        dc activityResultRegistry = gcVar.getActivityResultRegistry();
        Object objS2 = qc5Var.S();
        if (objS2 == j48Var) {
            objS2 = new yb();
            qc5Var.o0(objS2);
        }
        yb ybVar = (yb) objS2;
        Object objS3 = qc5Var.S();
        if (objS3 == j48Var) {
            objS3 = new rn7(ybVar);
            qc5Var.o0(objS3);
        }
        rn7 rn7Var = (rn7) objS3;
        boolean zI = qc5Var.i(ybVar) | qc5Var.i(activityResultRegistry) | qc5Var.g(str) | qc5Var.i(qbVar) | qc5Var.g(y68VarG);
        Object objS4 = qc5Var.S();
        if (zI || objS4 == j48Var) {
            qbVar2 = qbVar;
            dcVar = activityResultRegistry;
            ecVar = new ec(ybVar, dcVar, str, qbVar2, y68VarG, 0);
            qc5Var.o0(ecVar);
        } else {
            dcVar = activityResultRegistry;
            ecVar = objS4;
            qbVar2 = qbVar;
        }
        xze.a(dcVar, str, qbVar2, (Function1) ecVar, qc5Var);
        return rn7Var;
    }

    public static final wsc g(lw6 lw6Var) {
        wsc wscVar = lw6Var.C1;
        if (wscVar != null) {
            return wscVar;
        }
        throw hh3.s("Required value was null.");
    }

    public static final int h(int i) {
        int i2 = 306783378 & i;
        int i3 = 613566756 & i;
        return (i & (-920350135)) | (i3 >> 1) | i2 | ((i2 << 1) & i3);
    }

    public static final void i(Composer composer, Modifier modifier, int i, p24 p24Var, a37 a37Var, v9a v9aVar, vv6 vv6Var, gx8 gx8Var) {
        m43.r.getClass();
        bjf.j(l43.e, composer, gx8Var);
        bjf.j(nr.g, composer, modifier);
        bjf.j(nr.X, composer, p24Var);
        bjf.j(nr.Y, composer, a37Var);
        bjf.j(nr.Z, composer, v9aVar);
        bjf.j(nr.y1, composer, vv6Var);
        bjf.j(l43.g, composer, Integer.valueOf(i));
    }
}
