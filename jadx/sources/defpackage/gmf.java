package defpackage;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class gmf {
    /* JADX WARN: Code duplicated, block: B:105:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:108:0x01cd A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:109:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:111:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:113:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:114:0x020d  */
    /* JADX WARN: Code duplicated, block: B:116:0x0219  */
    /* JADX WARN: Code duplicated, block: B:119:0x0228  */
    /* JADX WARN: Code duplicated, block: B:122:0x0239  */
    /* JADX WARN: Code duplicated, block: B:124:0x0247  */
    /* JADX WARN: Code duplicated, block: B:126:0x024e  */
    /* JADX WARN: Code duplicated, block: B:129:0x0255  */
    /* JADX WARN: Code duplicated, block: B:130:0x0266  */
    /* JADX WARN: Code duplicated, block: B:132:0x0274  */
    /* JADX WARN: Code duplicated, block: B:133:0x0288  */
    /* JADX WARN: Code duplicated, block: B:136:0x029d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:139:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:142:0x02bb A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:145:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:148:0x0320  */
    /* JADX WARN: Code duplicated, block: B:150:0x0323  */
    /* JADX WARN: Code duplicated, block: B:152:0x0326  */
    /* JADX WARN: Code duplicated, block: B:154:0x0329  */
    /* JADX WARN: Code duplicated, block: B:155:0x0332  */
    /* JADX WARN: Code duplicated, block: B:157:0x0336  */
    /* JADX WARN: Code duplicated, block: B:158:0x0339  */
    /* JADX WARN: Code duplicated, block: B:159:0x033c  */
    /* JADX WARN: Code duplicated, block: B:161:0x0341  */
    /* JADX WARN: Code duplicated, block: B:164:0x034a  */
    /* JADX WARN: Code duplicated, block: B:167:0x0358  */
    /* JADX WARN: Code duplicated, block: B:168:0x0365  */
    /* JADX WARN: Code duplicated, block: B:171:0x0371  */
    /* JADX WARN: Code duplicated, block: B:172:0x0376  */
    /* JADX WARN: Code duplicated, block: B:174:0x037a  */
    /* JADX WARN: Code duplicated, block: B:175:0x0396  */
    /* JADX WARN: Code duplicated, block: B:177:0x03ad  */
    /* JADX WARN: Code duplicated, block: B:179:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:181:0x03bc  */
    /* JADX WARN: Code duplicated, block: B:183:0x03d4 A[LOOP:0: B:182:0x03d2->B:183:0x03d4, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:185:0x03ff  */
    /* JADX WARN: Code duplicated, block: B:187:0x0409  */
    /* JADX WARN: Code duplicated, block: B:188:0x040c  */
    /* JADX WARN: Code duplicated, block: B:192:0x0441  */
    /* JADX WARN: Code duplicated, block: B:193:0x0443  */
    /* JADX WARN: Code duplicated, block: B:196:0x0485  */
    /* JADX WARN: Code duplicated, block: B:198:0x0489  */
    /* JADX WARN: Code duplicated, block: B:200:0x04c3  */
    /* JADX WARN: Code duplicated, block: B:208:0x017b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:209:0x0181 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:210:0x017f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:47:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:54:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:56:0x0102  */
    /* JADX WARN: Code duplicated, block: B:58:0x010f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x0118  */
    /* JADX WARN: Code duplicated, block: B:66:0x0125  */
    /* JADX WARN: Code duplicated, block: B:68:0x012a  */
    /* JADX WARN: Code duplicated, block: B:71:0x0138 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x013a  */
    /* JADX WARN: Code duplicated, block: B:74:0x0142  */
    /* JADX WARN: Code duplicated, block: B:75:0x0145  */
    /* JADX WARN: Code duplicated, block: B:77:0x014e  */
    /* JADX WARN: Code duplicated, block: B:79:0x0162  */
    /* JADX WARN: Code duplicated, block: B:80:0x0167  */
    /* JADX WARN: Code duplicated, block: B:82:0x016b  */
    /* JADX WARN: Code duplicated, block: B:86:0x0176 A[LOOP:1: B:76:0x014c->B:86:0x0176, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:91:0x0184  */
    /* JADX WARN: Code duplicated, block: B:94:0x0195  */
    /* JADX WARN: Code duplicated, block: B:96:0x01a4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:97:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:99:0x01b3  */
    public static final void a(z80 z80Var, Composer composer, int i) {
        int i2;
        du9 du9Var;
        boolean z;
        qv2 qv2Var;
        qv2 qv2Var2;
        iy2 iy2Var;
        dz2 dz2Var;
        iff iffVar;
        g9c g9cVar;
        pc6 pc6Var;
        qv2 qv2Var3;
        c9c c9cVarN;
        pif pifVar;
        double dDoubleValue;
        final double d;
        qv2 qv2Var4;
        boolean z2;
        ArrayList arrayList;
        int size;
        int i3;
        int i4;
        c9c c9cVar;
        ArrayList arrayList2;
        double d2;
        List list;
        r08 r08Var;
        r08 r08Var2;
        Modifier modifierB;
        boolean z3;
        boolean zI;
        Object objS;
        boolean z4;
        boolean z5;
        r28 r28Var;
        Modifier modifier;
        final double d3;
        boolean z6;
        dx8 dx8VarF;
        kbb kbbVar;
        boolean zI2;
        Object objS2;
        boolean zI3;
        Object objS3;
        final qv2 qv2Var5;
        g9c g9cVar2;
        r08 r08Var3;
        qv2 qv2Var6;
        aj0 aj0Var;
        dx8 dx8Var;
        dz2 dz2Var2;
        int iOrdinal;
        rn5 rn5VarE;
        kbb kbbVar2;
        Boolean bool;
        Boolean bool2;
        Modifier t79Var;
        n89 n89Var;
        c9c c9cVar2;
        long j;
        long jA;
        aj0 aj0Var2;
        dz2 dz2Var3;
        qv2 qv2Var7;
        long j2;
        List listM;
        Modifier modifier2;
        boolean z7;
        Modifier modifier3;
        ArrayList arrayList3;
        ArrayList arrayList4;
        int size2;
        int i5;
        boolean z8;
        final rn5 rn5Var;
        boolean zI4;
        Object objS4;
        Double dB;
        rd6 rd6Var = z80Var.d;
        g9c g9cVar3 = rd6Var.c;
        qc5 qc5Var = (qc5) composer;
        qc5Var.g0(-1565270149);
        if ((i & 6) == 0) {
            i2 = i | ((i & 8) == 0 ? qc5Var.g(z80Var) : qc5Var.i(z80Var) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (qc5Var.V(i2 & 1, (i2 & 3) != 2)) {
            iz2 iz2Var = z80Var.a;
            int i6 = i2;
            du9 du9Var2 = z80Var.b;
            nr4 nr4Var = z80Var.c;
            final aj0 aj0Var3 = new aj0(iz2Var, 2);
            long j3 = ((qv2) qc5Var.k(lf5.a)).a;
            final int i7 = 1;
            pc6 pc6Var2 = (pc6) qc5Var.k(sd6.a);
            boolean z9 = pc6Var2.q || rg6.d(du9Var2.S, Boolean.TRUE);
            oif oifVar = (oif) aj0Var3.c;
            if (oifVar instanceof gy2) {
                du9Var = du9Var2;
                z = z9;
                qv2Var2 = new qv2(lf5.a(((gy2) oifVar).b, j3));
            } else {
                du9Var = du9Var2;
                z = z9;
                if (oifVar instanceof hy2) {
                    c9c c9cVarN2 = xbf.n(bv4.d(bv4.b(((hy2) oifVar).b, nr4Var)));
                    if (c9cVarN2 != null) {
                        qv2Var2 = new qv2(lf5.a(c9cVarN2, j3));
                    }
                    if (oifVar instanceof iy2) {
                        iy2Var = (iy2) oifVar;
                    } else {
                        iy2Var = null;
                    }
                    if (iy2Var != null) {
                        dz2Var = iy2Var.b;
                    } else {
                        dz2Var = null;
                    }
                    iffVar = (iff) aj0Var3.a;
                    if (iffVar instanceof ey2) {
                        g9cVar = g9cVar3;
                        pc6Var = pc6Var2;
                        qv2Var3 = new qv2(lf5.a(((ey2) iffVar).b, j3));
                    } else {
                        g9cVar = g9cVar3;
                        pc6Var = pc6Var2;
                        if (iffVar instanceof fy2) {
                            c9cVarN = xbf.n(bv4.d(bv4.b(((fy2) iffVar).b, nr4Var)));
                            if (c9cVarN != null) {
                                qv2Var3 = new qv2(lf5.a(c9cVarN, j3));
                            }
                        } else if (iffVar != null) {
                            x21.d();
                            return;
                        }
                        qv2Var3 = null;
                    }
                    pifVar = (pif) aj0Var3.h;
                    if (pifVar != null || (dB = pifVar.b(nr4Var)) == null) {
                        dDoubleValue = 1.0d;
                    } else {
                        dDoubleValue = dB.doubleValue();
                    }
                    d = dDoubleValue;
                    if (qv2Var == null && qv2.d(qv2Var.a) > 0.0f) {
                        qv2Var4 = qv2Var;
                    } else if (dz2Var != null) {
                        arrayList = dz2Var.b;
                        if (arrayList.isEmpty()) {
                            qv2Var4 = qv2Var;
                        } else {
                            size = arrayList.size();
                            qv2Var4 = qv2Var;
                            i3 = 0;
                            while (true) {
                                if (i3 < size) {
                                    Object obj = arrayList.get(i3);
                                    i4 = i3 + 1;
                                    c9cVar = ((cz2) obj).a;
                                    arrayList2 = arrayList;
                                    if (c9cVar instanceof b9c) {
                                        d2 = ((b9c) c9cVar).d;
                                    } else {
                                        if (!(c9cVar instanceof a9c)) {
                                            x21.d();
                                            return;
                                        }
                                        d2 = ((a9c) c9cVar).a;
                                    }
                                    if (d2 <= 0.0d) {
                                        arrayList = arrayList2;
                                        i3 = i4;
                                    }
                                }
                            }
                        }
                        if (qv2Var3 != null) {
                            z2 = false;
                        }
                        list = (List) iz2Var.i.get("tap");
                        r08Var = r08.b;
                        j48 j48Var = s43.a;
                        if (z) {
                            qc5Var.e0(-986013501);
                            qc5Var.q(false);
                            r08Var2 = r08Var;
                        } else {
                            if (list != null) {
                                qc5Var.e0(-986011170);
                                pn5 pn5Var = pn5.b;
                                if ((i6 & 14) != 4 || ((i6 & 8) != 0 && qc5Var.i(z80Var))) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                zI = z3 | qc5Var.i(list);
                                objS = qc5Var.S();
                                if (zI || objS == j48Var) {
                                    objS = new x26(z80Var, list, 2);
                                    qc5Var.o0(objS);
                                }
                                Modifier modifierF = ppb.f(r08Var, pn5Var, true, false, null, 0.0d, null, null, false, (ma5) objS, 480);
                                r08Var2 = r08Var;
                                qc5Var.q(false);
                                modifierB = modifierF;
                            } else {
                                r08Var2 = r08Var;
                                if (z2) {
                                    qc5Var.e0(-986005046);
                                    qc5Var.q(false);
                                    modifierB = ppb.b(r08Var2);
                                } else {
                                    qc5Var.e0(-986003901);
                                    qc5Var.q(false);
                                }
                            }
                            if (dz2Var == null && rg6.d((Boolean) aj0Var3.i, Boolean.TRUE)) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            z5 = z4;
                            r28Var = (r28) rd6Var.d.a.get("gradient-sweep");
                            if (r28Var != null) {
                                modifier = modifierB;
                                Double d4 = (Double) r28Var.c.get("period");
                                double dDoubleValue2 = d4 != null ? d4.doubleValue() : 2.0d;
                                d3 = dDoubleValue2;
                                if (z5) {
                                    qc5Var.e0(-985995926);
                                    dx8VarF = bpf.f(r28Var, qc5Var, 48);
                                    z6 = false;
                                    qc5Var.q(false);
                                } else {
                                    z6 = false;
                                    qc5Var.e0(-501082142);
                                    qc5Var.q(false);
                                    dx8VarF = null;
                                }
                                if (dx8VarF != null) {
                                    qc5Var.e0(-985993083);
                                    kbb kbbVarA = bpf.a(!dx8VarF.b, qc5Var);
                                    qc5Var.q(z6);
                                    kbbVar = kbbVarA;
                                } else {
                                    qc5Var.e0(-500968062);
                                    qc5Var.q(z6);
                                    kbbVar = null;
                                }
                                zI2 = qc5Var.i(aj0Var3);
                                objS2 = qc5Var.S();
                                if (zI2 || objS2 == j48Var) {
                                    final int i8 = 0;
                                    objS2 = new Function1() { // from class: h3b
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj2) {
                                            int i9 = i8;
                                            iic iicVar = iic.a;
                                            aj0 aj0Var4 = aj0Var3;
                                            fw9 fw9Var = (fw9) obj2;
                                            fw9Var.getClass();
                                            switch (i9) {
                                                case 0:
                                                    Double d5 = (Double) aj0Var4.g;
                                                    fw9Var.l((float) (d5 != null ? d5.doubleValue() : 0.0d));
                                                    break;
                                                default:
                                                    mh8 mh8Var = (mh8) aj0Var4.b;
                                                    if (mh8Var != null) {
                                                        fw9Var.x((float) (mh8Var.a * ((double) fw9Var.E1.c())));
                                                        fw9Var.z((float) (mh8Var.b * ((double) fw9Var.E1.c())));
                                                    }
                                                    break;
                                            }
                                            return iicVar;
                                        }
                                    };
                                    qc5Var.o0(objS2);
                                }
                                Modifier modifierE = w2f.e(r08Var2, (Function1) objS2);
                                zI3 = qc5Var.i(aj0Var3);
                                objS3 = qc5Var.S();
                                if (zI3 || objS3 == j48Var) {
                                    objS3 = new Function1() { // from class: h3b
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj2) {
                                            int i9 = i7;
                                            iic iicVar = iic.a;
                                            aj0 aj0Var4 = aj0Var3;
                                            fw9 fw9Var = (fw9) obj2;
                                            fw9Var.getClass();
                                            switch (i9) {
                                                case 0:
                                                    Double d5 = (Double) aj0Var4.g;
                                                    fw9Var.l((float) (d5 != null ? d5.doubleValue() : 0.0d));
                                                    break;
                                                default:
                                                    mh8 mh8Var = (mh8) aj0Var4.b;
                                                    if (mh8Var != null) {
                                                        fw9Var.x((float) (mh8Var.a * ((double) fw9Var.E1.c())));
                                                        fw9Var.z((float) (mh8Var.b * ((double) fw9Var.E1.c())));
                                                    }
                                                    break;
                                            }
                                            return iicVar;
                                        }
                                    };
                                    qc5Var.o0(objS3);
                                }
                                Modifier modifierE2 = w2f.e(modifierE, (Function1) objS3);
                                Modifier modifier4 = z80Var.f;
                                r28 r28Var2 = ipb.a;
                                qv2Var5 = qv2Var3;
                                g9cVar2 = g9cVar;
                                r08Var3 = r08Var2;
                                qv2Var6 = qv2Var4;
                                aj0Var = aj0Var3;
                                Modifier modifier5 = modifier;
                                dx8Var = dx8VarF;
                                dz2Var2 = dz2Var;
                                Modifier modifierE3 = modifier4.e(ipb.d(du9Var, nr4Var, g9cVar2, modifier5, null, null, null, null, null, qc5Var, 0, 1008)).e(modifierE2);
                                iOrdinal = ((t3b) aj0Var.d).ordinal();
                                if (iOrdinal != 0) {
                                    rn5VarE = in5.b;
                                } else if (iOrdinal != 1) {
                                    rn5VarE = jn5.b;
                                } else if (iOrdinal != 2) {
                                    rn5VarE = pn5.b;
                                } else if (iOrdinal == 3) {
                                    x21.d();
                                    return;
                                } else {
                                    int i9 = rn5.a;
                                    rn5VarE = ood.e(z80Var.b);
                                }
                                if (dx8Var != null || dx8Var.a) {
                                    kbbVar2 = null;
                                } else {
                                    kbbVar2 = kbbVar;
                                }
                                bool = (Boolean) aj0Var.e;
                                bool2 = Boolean.TRUE;
                                if (rg6.d(bool, bool2)) {
                                    i46 i46Var = rd6Var.o;
                                    i46Var.getClass();
                                    t79Var = new t79(i46Var);
                                } else {
                                    t79Var = r08Var3;
                                }
                                if (rg6.d((Boolean) aj0Var.f, bool2)) {
                                    n89Var = pc6Var.E;
                                } else {
                                    n89Var = null;
                                }
                                if (n89Var == null) {
                                    qc5Var.e0(-500120025);
                                    qc5Var.q(false);
                                    aj0Var2 = aj0Var;
                                    t79Var = t79Var;
                                    dz2Var3 = dz2Var2;
                                    modifier3 = r08Var3;
                                    modifier2 = modifier3;
                                    z7 = false;
                                    qv2Var7 = qv2Var6;
                                } else {
                                    qc5Var.e0(-500066891);
                                    h89 h89VarD = adf.d(qc5Var);
                                    c9cVar2 = (c9c) g9cVar2.a.get("surfaceScreen");
                                    if (c9cVar2 != null) {
                                        j = j3;
                                        jA = lf5.a(c9cVar2, j);
                                    } else {
                                        j = j3;
                                        jA = qv2.e;
                                    }
                                    long j4 = jA;
                                    if (dz2Var2 != null) {
                                        dz2Var3 = dz2Var2;
                                        arrayList3 = dz2Var3.b;
                                        arrayList4 = new ArrayList(kv2.d(arrayList3, 10));
                                        size2 = arrayList3.size();
                                        i5 = 0;
                                        while (i5 < size2) {
                                            arrayList4.add(new qv2(lf5.a(((cz2) arrayList3.get(i5)).a, j)));
                                            i5++;
                                            size2 = size2;
                                            aj0Var = aj0Var;
                                        }
                                        aj0Var2 = aj0Var;
                                        listM = arrayList4;
                                        qv2Var7 = qv2Var6;
                                    } else {
                                        aj0Var2 = aj0Var;
                                        dz2Var3 = dz2Var2;
                                        qv2Var7 = qv2Var6;
                                        if (qv2Var7 != null) {
                                            j2 = qv2Var7.a;
                                        } else {
                                            j2 = qv2.i;
                                        }
                                        listM = kv2.m(new qv2(j2));
                                    }
                                    long jD = irf.d(j4, listM);
                                    modifier2 = r08Var3;
                                    Modifier modifierC = adf.c(modifier2, n89Var.a, h89VarD);
                                    Float f = irf.f(n89Var.b, jD);
                                    modifierC.getClass();
                                    Modifier modifierA = k76.a(modifierC, h89VarD.a, new ilb(h89VarD, jD, f));
                                    z7 = false;
                                    qc5Var.q(false);
                                    modifier3 = modifierA;
                                }
                                if (n89Var != null) {
                                    j = j3;
                                    z8 = true;
                                } else {
                                    j = j3;
                                    z8 = z7;
                                }
                                rn5Var = rn5VarE;
                                zI4 = qc5Var.i(rn5VarE) | qc5Var.i(aj0Var2) | qc5Var.i(dz2Var3) | qc5Var.f(j) | qc5Var.g(qv2Var5) | qc5Var.c(d) | qc5Var.g(kbbVar2) | qc5Var.c(d3) | qc5Var.g(qv2Var7) | qc5Var.h(z8);
                                objS4 = qc5Var.S();
                                if (zI4 || objS4 == j48Var) {
                                    final kbb kbbVar3 = kbbVar2;
                                    final boolean z10 = z8;
                                    final qv2 qv2Var8 = qv2Var7;
                                    final dz2 dz2Var4 = dz2Var3;
                                    final long j5 = j;
                                    final aj0 aj0Var4 = aj0Var2;
                                    objS4 = new Function1() { // from class: i3b
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj2) {
                                            cz2 cz2Var;
                                            cz2 cz2Var2;
                                            a61 a61Var = (a61) obj2;
                                            a61Var.getClass();
                                            t3b t3bVar = (t3b) aj0Var4.d;
                                            long jF = a61Var.a.f();
                                            float fC = a61Var.c();
                                            vv6 layoutDirection = a61Var.a.getLayoutDirection();
                                            rn5 rn5Var2 = rn5Var;
                                            final ko koVarF = gmf.f(rn5Var2, t3bVar, jF, fC, layoutDirection, 0.0f);
                                            dz2 dz2Var5 = dz2Var4;
                                            ko koVarA = null;
                                            final n47 n47VarC = dz2Var5 != null ? ppb.c(dz2Var5, a61Var.a.f(), j5) : null;
                                            final qv2 qv2Var9 = qv2Var5;
                                            if (qv2Var9 != null) {
                                                double dC = a61Var.c();
                                                double d5 = d;
                                                ko koVarF2 = gmf.f(rn5Var2.c(d5), t3bVar, a61Var.a.f(), a61Var.c(), a61Var.a.getLayoutDirection(), (float) (dC * d5));
                                                koVarA = oo.a();
                                                koVarA.k(koVarF, koVarF2, 0);
                                            }
                                            final ko koVar = koVarA;
                                            final double d6 = -((dz2Var5 == null || (cz2Var2 = (cz2) jv2.X(dz2Var5.b)) == null) ? 1.0d : cz2Var2.b);
                                            final double d7 = 1.0d - ((dz2Var5 == null || (cz2Var = (cz2) jv2.P(dz2Var5.b)) == null) ? 0.0d : cz2Var.b);
                                            final double dIntBitsToFloat = dz2Var5 != null ? (dz2Var5.a().a - dz2Var5.b().a) * ((double) Float.intBitsToFloat((int) (a61Var.a.f() >> 32))) : 0.0d;
                                            final double dIntBitsToFloat2 = dz2Var5 != null ? ((double) Float.intBitsToFloat((int) (a61Var.a.f() & 4294967295L))) * (dz2Var5.a().b - dz2Var5.b().b) : 0.0d;
                                            final ykb ykbVar = kbbVar3;
                                            final double d8 = d3;
                                            final qv2 qv2Var10 = qv2Var8;
                                            final boolean z11 = z10;
                                            return a61Var.d(new Function1() { // from class: j3b
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj3) throws Throwable {
                                                    ko koVar2;
                                                    nw6 nw6Var;
                                                    qv2 qv2Var11;
                                                    long j6;
                                                    float f2;
                                                    nw6 nw6Var2 = (nw6) obj3;
                                                    nw6Var2.getClass();
                                                    si1 si1Var = nw6Var2.a;
                                                    f11 f11Var = n47VarC;
                                                    ko koVar3 = koVarF;
                                                    if (f11Var != null) {
                                                        ykb ykbVar2 = ykbVar;
                                                        if (ykbVar2 != null) {
                                                            double dDoubleValue3 = ((Number) ykbVar2.getValue()).doubleValue();
                                                            double d9 = d8;
                                                            double d10 = 0.0d;
                                                            if (d9 > 0.0d) {
                                                                double d11 = dDoubleValue3 % d9;
                                                                if (d11 < 0.0d) {
                                                                    d11 += d9;
                                                                }
                                                                d10 = d11 / d9;
                                                            }
                                                            double d12 = d10;
                                                            double d13 = d7;
                                                            double d14 = d6;
                                                            double dE = ksb.e(d13, d14, d12, d14);
                                                            float f3 = (float) (dIntBitsToFloat * dE);
                                                            float f4 = (float) (dIntBitsToFloat2 * dE);
                                                            b20 b20Var = si1Var.b;
                                                            long jL = b20Var.L();
                                                            b20Var.B().i();
                                                            try {
                                                                ((h9d) b20Var.a).m(koVar3, 1);
                                                                ((h9d) si1Var.b.a).z(f3, f4);
                                                                float f5 = -f3;
                                                                float f6 = -f4;
                                                                try {
                                                                    j6 = jL;
                                                                    try {
                                                                        f2 = f6;
                                                                        try {
                                                                            pc4.F0(nw6Var2, f11Var, (((long) Float.floatToRawIntBits(f5)) << 32) | (((long) Float.floatToRawIntBits(f6)) & 4294967295L), si1Var.f(), 0.0f, null, 0, 120);
                                                                            try {
                                                                                ((h9d) si1Var.b.a).z(f5, f2);
                                                                                ch0.u(b20Var, j6);
                                                                                koVar2 = koVar3;
                                                                            } catch (Throwable th) {
                                                                                th = th;
                                                                                j6 = j6;
                                                                                ch0.u(b20Var, j6);
                                                                                throw th;
                                                                            }
                                                                        } catch (Throwable th2) {
                                                                            th = th2;
                                                                            j6 = j6;
                                                                            try {
                                                                                ((h9d) si1Var.b.a).z(f5, f2);
                                                                                throw th;
                                                                            } catch (Throwable th3) {
                                                                                th = th3;
                                                                                ch0.u(b20Var, j6);
                                                                                throw th;
                                                                            }
                                                                        }
                                                                    } catch (Throwable th4) {
                                                                        th = th4;
                                                                        f2 = f6;
                                                                    }
                                                                } catch (Throwable th5) {
                                                                    th = th5;
                                                                    f2 = f6;
                                                                    j6 = jL;
                                                                }
                                                            } catch (Throwable th6) {
                                                                th = th6;
                                                                j6 = jL;
                                                            }
                                                        } else {
                                                            koVar2 = koVar3;
                                                            pc4.g0(nw6Var2, koVar2, f11Var, 0.0f, null, 60);
                                                        }
                                                    } else {
                                                        koVar2 = koVar3;
                                                        qv2 qv2Var12 = qv2Var10;
                                                        if (qv2Var12 != null) {
                                                            pc4.N0(nw6Var2, koVar2, qv2Var12.a, 0.0f, null, 60);
                                                        }
                                                    }
                                                    boolean z12 = z11;
                                                    if (z12) {
                                                        b20 b20Var2 = si1Var.b;
                                                        long jL2 = b20Var2.L();
                                                        b20Var2.B().i();
                                                        try {
                                                            ((h9d) b20Var2.a).m(koVar2, 1);
                                                            nw6Var2.a();
                                                            ch0.u(b20Var2, jL2);
                                                        } catch (Throwable th7) {
                                                            ch0.u(b20Var2, jL2);
                                                            throw th7;
                                                        }
                                                    }
                                                    ko koVar4 = koVar;
                                                    if (koVar4 == null || (qv2Var11 = qv2Var9) == null) {
                                                        nw6Var = nw6Var2;
                                                    } else {
                                                        pc4.N0(nw6Var2, koVar4, qv2Var11.a, 0.0f, null, 60);
                                                    }
                                                    if (!z12) {
                                                        nw6Var = nw6Var2;
                                                        nw6Var.a();
                                                    }
                                                    nw6Var = nw6Var2;
                                                    return iic.a;
                                                }
                                            });
                                        }
                                    };
                                    qc5Var.o0(objS4);
                                }
                                i1f.a(qc5Var, modifierE3.e(m8b.c).e(t79Var).e(xye.c(modifier2, (Function1) objS4)).e(modifier3));
                            } else {
                                modifier = modifierB;
                            }
                            d3 = dDoubleValue2;
                            if (z5) {
                                qc5Var.e0(-985995926);
                                dx8VarF = bpf.f(r28Var, qc5Var, 48);
                                z6 = false;
                                qc5Var.q(false);
                            } else {
                                z6 = false;
                                qc5Var.e0(-501082142);
                                qc5Var.q(false);
                                dx8VarF = null;
                            }
                            if (dx8VarF != null) {
                                qc5Var.e0(-985993083);
                                kbb kbbVarA2 = bpf.a(!dx8VarF.b, qc5Var);
                                qc5Var.q(z6);
                                kbbVar = kbbVarA2;
                            } else {
                                qc5Var.e0(-500968062);
                                qc5Var.q(z6);
                                kbbVar = null;
                            }
                            zI2 = qc5Var.i(aj0Var3);
                            objS2 = qc5Var.S();
                            if (zI2) {
                                final int i10 = 0;
                                objS2 = new Function1() { // from class: h3b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        int i11 = i10;
                                        iic iicVar = iic.a;
                                        aj0 aj0Var5 = aj0Var3;
                                        fw9 fw9Var = (fw9) obj2;
                                        fw9Var.getClass();
                                        switch (i11) {
                                            case 0:
                                                Double d5 = (Double) aj0Var5.g;
                                                fw9Var.l((float) (d5 != null ? d5.doubleValue() : 0.0d));
                                                break;
                                            default:
                                                mh8 mh8Var = (mh8) aj0Var5.b;
                                                if (mh8Var != null) {
                                                    fw9Var.x((float) (mh8Var.a * ((double) fw9Var.E1.c())));
                                                    fw9Var.z((float) (mh8Var.b * ((double) fw9Var.E1.c())));
                                                }
                                                break;
                                        }
                                        return iicVar;
                                    }
                                };
                                qc5Var.o0(objS2);
                            } else {
                                final int i11 = 0;
                                objS2 = new Function1() { // from class: h3b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        int i12 = i11;
                                        iic iicVar = iic.a;
                                        aj0 aj0Var5 = aj0Var3;
                                        fw9 fw9Var = (fw9) obj2;
                                        fw9Var.getClass();
                                        switch (i12) {
                                            case 0:
                                                Double d5 = (Double) aj0Var5.g;
                                                fw9Var.l((float) (d5 != null ? d5.doubleValue() : 0.0d));
                                                break;
                                            default:
                                                mh8 mh8Var = (mh8) aj0Var5.b;
                                                if (mh8Var != null) {
                                                    fw9Var.x((float) (mh8Var.a * ((double) fw9Var.E1.c())));
                                                    fw9Var.z((float) (mh8Var.b * ((double) fw9Var.E1.c())));
                                                }
                                                break;
                                        }
                                        return iicVar;
                                    }
                                };
                                qc5Var.o0(objS2);
                            }
                            Modifier modifierE4 = w2f.e(r08Var2, (Function1) objS2);
                            zI3 = qc5Var.i(aj0Var3);
                            objS3 = qc5Var.S();
                            if (zI3) {
                                objS3 = new Function1() { // from class: h3b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        int i12 = i7;
                                        iic iicVar = iic.a;
                                        aj0 aj0Var5 = aj0Var3;
                                        fw9 fw9Var = (fw9) obj2;
                                        fw9Var.getClass();
                                        switch (i12) {
                                            case 0:
                                                Double d5 = (Double) aj0Var5.g;
                                                fw9Var.l((float) (d5 != null ? d5.doubleValue() : 0.0d));
                                                break;
                                            default:
                                                mh8 mh8Var = (mh8) aj0Var5.b;
                                                if (mh8Var != null) {
                                                    fw9Var.x((float) (mh8Var.a * ((double) fw9Var.E1.c())));
                                                    fw9Var.z((float) (mh8Var.b * ((double) fw9Var.E1.c())));
                                                }
                                                break;
                                        }
                                        return iicVar;
                                    }
                                };
                                qc5Var.o0(objS3);
                            } else {
                                objS3 = new Function1() { // from class: h3b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        int i12 = i7;
                                        iic iicVar = iic.a;
                                        aj0 aj0Var5 = aj0Var3;
                                        fw9 fw9Var = (fw9) obj2;
                                        fw9Var.getClass();
                                        switch (i12) {
                                            case 0:
                                                Double d5 = (Double) aj0Var5.g;
                                                fw9Var.l((float) (d5 != null ? d5.doubleValue() : 0.0d));
                                                break;
                                            default:
                                                mh8 mh8Var = (mh8) aj0Var5.b;
                                                if (mh8Var != null) {
                                                    fw9Var.x((float) (mh8Var.a * ((double) fw9Var.E1.c())));
                                                    fw9Var.z((float) (mh8Var.b * ((double) fw9Var.E1.c())));
                                                }
                                                break;
                                        }
                                        return iicVar;
                                    }
                                };
                                qc5Var.o0(objS3);
                            }
                            Modifier modifierE5 = w2f.e(modifierE4, (Function1) objS3);
                            Modifier modifier6 = z80Var.f;
                            r28 r28Var3 = ipb.a;
                            qv2Var5 = qv2Var3;
                            g9cVar2 = g9cVar;
                            r08Var3 = r08Var2;
                            qv2Var6 = qv2Var4;
                            aj0Var = aj0Var3;
                            Modifier modifier7 = modifier;
                            dx8Var = dx8VarF;
                            dz2Var2 = dz2Var;
                            Modifier modifierE6 = modifier6.e(ipb.d(du9Var, nr4Var, g9cVar2, modifier7, null, null, null, null, null, qc5Var, 0, 1008)).e(modifierE5);
                            iOrdinal = ((t3b) aj0Var.d).ordinal();
                            if (iOrdinal != 0) {
                                rn5VarE = in5.b;
                            } else if (iOrdinal != 1) {
                                rn5VarE = jn5.b;
                            } else if (iOrdinal != 2) {
                                rn5VarE = pn5.b;
                            } else if (iOrdinal == 3) {
                                x21.d();
                                return;
                            } else {
                                int i12 = rn5.a;
                                rn5VarE = ood.e(z80Var.b);
                            }
                            if (dx8Var != null) {
                                kbbVar2 = null;
                            } else {
                                kbbVar2 = null;
                            }
                            bool = (Boolean) aj0Var.e;
                            bool2 = Boolean.TRUE;
                            if (rg6.d(bool, bool2)) {
                                i46 i46Var2 = rd6Var.o;
                                i46Var2.getClass();
                                t79Var = new t79(i46Var2);
                            } else {
                                t79Var = r08Var3;
                            }
                            if (rg6.d((Boolean) aj0Var.f, bool2)) {
                                n89Var = pc6Var.E;
                            } else {
                                n89Var = null;
                            }
                            if (n89Var == null) {
                                qc5Var.e0(-500120025);
                                qc5Var.q(false);
                                aj0Var2 = aj0Var;
                                t79Var = t79Var;
                                dz2Var3 = dz2Var2;
                                modifier3 = r08Var3;
                                modifier2 = modifier3;
                                z7 = false;
                                qv2Var7 = qv2Var6;
                            } else {
                                qc5Var.e0(-500066891);
                                h89 h89VarD2 = adf.d(qc5Var);
                                c9cVar2 = (c9c) g9cVar2.a.get("surfaceScreen");
                                if (c9cVar2 != null) {
                                    j = j3;
                                    jA = lf5.a(c9cVar2, j);
                                } else {
                                    j = j3;
                                    jA = qv2.e;
                                }
                                long j6 = jA;
                                if (dz2Var2 != null) {
                                    dz2Var3 = dz2Var2;
                                    arrayList3 = dz2Var3.b;
                                    arrayList4 = new ArrayList(kv2.d(arrayList3, 10));
                                    size2 = arrayList3.size();
                                    i5 = 0;
                                    while (i5 < size2) {
                                        arrayList4.add(new qv2(lf5.a(((cz2) arrayList3.get(i5)).a, j)));
                                        i5++;
                                        size2 = size2;
                                        aj0Var = aj0Var;
                                    }
                                    aj0Var2 = aj0Var;
                                    listM = arrayList4;
                                    qv2Var7 = qv2Var6;
                                } else {
                                    aj0Var2 = aj0Var;
                                    dz2Var3 = dz2Var2;
                                    qv2Var7 = qv2Var6;
                                    if (qv2Var7 != null) {
                                        j2 = qv2Var7.a;
                                    } else {
                                        j2 = qv2.i;
                                    }
                                    listM = kv2.m(new qv2(j2));
                                }
                                long jD2 = irf.d(j6, listM);
                                modifier2 = r08Var3;
                                Modifier modifierC2 = adf.c(modifier2, n89Var.a, h89VarD2);
                                Float f2 = irf.f(n89Var.b, jD2);
                                modifierC2.getClass();
                                Modifier modifierA2 = k76.a(modifierC2, h89VarD2.a, new ilb(h89VarD2, jD2, f2));
                                z7 = false;
                                qc5Var.q(false);
                                modifier3 = modifierA2;
                            }
                            if (n89Var != null) {
                                j = j3;
                                z8 = true;
                            } else {
                                j = j3;
                                z8 = z7;
                            }
                            rn5Var = rn5VarE;
                            zI4 = qc5Var.i(rn5VarE) | qc5Var.i(aj0Var2) | qc5Var.i(dz2Var3) | qc5Var.f(j) | qc5Var.g(qv2Var5) | qc5Var.c(d) | qc5Var.g(kbbVar2) | qc5Var.c(d3) | qc5Var.g(qv2Var7) | qc5Var.h(z8);
                            objS4 = qc5Var.S();
                            if (zI4) {
                                final kbb kbbVar4 = kbbVar2;
                                final boolean z11 = z8;
                                final qv2 qv2Var9 = qv2Var7;
                                final dz2 dz2Var5 = dz2Var3;
                                final long j7 = j;
                                final aj0 aj0Var5 = aj0Var2;
                                objS4 = new Function1() { // from class: i3b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        cz2 cz2Var;
                                        cz2 cz2Var2;
                                        a61 a61Var = (a61) obj2;
                                        a61Var.getClass();
                                        t3b t3bVar = (t3b) aj0Var5.d;
                                        long jF = a61Var.a.f();
                                        float fC = a61Var.c();
                                        vv6 layoutDirection = a61Var.a.getLayoutDirection();
                                        rn5 rn5Var2 = rn5Var;
                                        final ko koVarF = gmf.f(rn5Var2, t3bVar, jF, fC, layoutDirection, 0.0f);
                                        dz2 dz2Var6 = dz2Var5;
                                        ko koVarA = null;
                                        final n47 n47VarC = dz2Var6 != null ? ppb.c(dz2Var6, a61Var.a.f(), j7) : null;
                                        final qv2 qv2Var10 = qv2Var5;
                                        if (qv2Var10 != null) {
                                            double dC = a61Var.c();
                                            double d5 = d;
                                            ko koVarF2 = gmf.f(rn5Var2.c(d5), t3bVar, a61Var.a.f(), a61Var.c(), a61Var.a.getLayoutDirection(), (float) (dC * d5));
                                            koVarA = oo.a();
                                            koVarA.k(koVarF, koVarF2, 0);
                                        }
                                        final ko koVar = koVarA;
                                        final double d6 = -((dz2Var6 == null || (cz2Var2 = (cz2) jv2.X(dz2Var6.b)) == null) ? 1.0d : cz2Var2.b);
                                        final double d7 = 1.0d - ((dz2Var6 == null || (cz2Var = (cz2) jv2.P(dz2Var6.b)) == null) ? 0.0d : cz2Var.b);
                                        final double dIntBitsToFloat = dz2Var6 != null ? (dz2Var6.a().a - dz2Var6.b().a) * ((double) Float.intBitsToFloat((int) (a61Var.a.f() >> 32))) : 0.0d;
                                        final double dIntBitsToFloat2 = dz2Var6 != null ? ((double) Float.intBitsToFloat((int) (a61Var.a.f() & 4294967295L))) * (dz2Var6.a().b - dz2Var6.b().b) : 0.0d;
                                        final ykb ykbVar = kbbVar4;
                                        final double d8 = d3;
                                        final qv2 qv2Var11 = qv2Var9;
                                        final boolean z12 = z11;
                                        return a61Var.d(new Function1() { // from class: j3b
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj3) throws Throwable {
                                                ko koVar2;
                                                nw6 nw6Var;
                                                qv2 qv2Var12;
                                                long j8;
                                                float f3;
                                                nw6 nw6Var2 = (nw6) obj3;
                                                nw6Var2.getClass();
                                                si1 si1Var = nw6Var2.a;
                                                f11 f11Var = n47VarC;
                                                ko koVar3 = koVarF;
                                                if (f11Var != null) {
                                                    ykb ykbVar2 = ykbVar;
                                                    if (ykbVar2 != null) {
                                                        double dDoubleValue3 = ((Number) ykbVar2.getValue()).doubleValue();
                                                        double d9 = d8;
                                                        double d10 = 0.0d;
                                                        if (d9 > 0.0d) {
                                                            double d11 = dDoubleValue3 % d9;
                                                            if (d11 < 0.0d) {
                                                                d11 += d9;
                                                            }
                                                            d10 = d11 / d9;
                                                        }
                                                        double d12 = d10;
                                                        double d13 = d7;
                                                        double d14 = d6;
                                                        double dE = ksb.e(d13, d14, d12, d14);
                                                        float f4 = (float) (dIntBitsToFloat * dE);
                                                        float f5 = (float) (dIntBitsToFloat2 * dE);
                                                        b20 b20Var = si1Var.b;
                                                        long jL = b20Var.L();
                                                        b20Var.B().i();
                                                        try {
                                                            ((h9d) b20Var.a).m(koVar3, 1);
                                                            ((h9d) si1Var.b.a).z(f4, f5);
                                                            float f6 = -f4;
                                                            float f7 = -f5;
                                                            try {
                                                                j8 = jL;
                                                                try {
                                                                    f3 = f7;
                                                                    try {
                                                                        pc4.F0(nw6Var2, f11Var, (((long) Float.floatToRawIntBits(f6)) << 32) | (((long) Float.floatToRawIntBits(f7)) & 4294967295L), si1Var.f(), 0.0f, null, 0, 120);
                                                                        try {
                                                                            ((h9d) si1Var.b.a).z(f6, f3);
                                                                            ch0.u(b20Var, j8);
                                                                            koVar2 = koVar3;
                                                                        } catch (Throwable th) {
                                                                            th = th;
                                                                            j8 = j8;
                                                                            ch0.u(b20Var, j8);
                                                                            throw th;
                                                                        }
                                                                    } catch (Throwable th2) {
                                                                        th = th2;
                                                                        j8 = j8;
                                                                        try {
                                                                            ((h9d) si1Var.b.a).z(f6, f3);
                                                                            throw th;
                                                                        } catch (Throwable th3) {
                                                                            th = th3;
                                                                            ch0.u(b20Var, j8);
                                                                            throw th;
                                                                        }
                                                                    }
                                                                } catch (Throwable th4) {
                                                                    th = th4;
                                                                    f3 = f7;
                                                                }
                                                            } catch (Throwable th5) {
                                                                th = th5;
                                                                f3 = f7;
                                                                j8 = jL;
                                                            }
                                                        } catch (Throwable th6) {
                                                            th = th6;
                                                            j8 = jL;
                                                        }
                                                    } else {
                                                        koVar2 = koVar3;
                                                        pc4.g0(nw6Var2, koVar2, f11Var, 0.0f, null, 60);
                                                    }
                                                } else {
                                                    koVar2 = koVar3;
                                                    qv2 qv2Var13 = qv2Var11;
                                                    if (qv2Var13 != null) {
                                                        pc4.N0(nw6Var2, koVar2, qv2Var13.a, 0.0f, null, 60);
                                                    }
                                                }
                                                boolean z13 = z12;
                                                if (z13) {
                                                    b20 b20Var2 = si1Var.b;
                                                    long jL2 = b20Var2.L();
                                                    b20Var2.B().i();
                                                    try {
                                                        ((h9d) b20Var2.a).m(koVar2, 1);
                                                        nw6Var2.a();
                                                        ch0.u(b20Var2, jL2);
                                                    } catch (Throwable th7) {
                                                        ch0.u(b20Var2, jL2);
                                                        throw th7;
                                                    }
                                                }
                                                ko koVar4 = koVar;
                                                if (koVar4 == null || (qv2Var12 = qv2Var10) == null) {
                                                    nw6Var = nw6Var2;
                                                } else {
                                                    pc4.N0(nw6Var2, koVar4, qv2Var12.a, 0.0f, null, 60);
                                                }
                                                if (!z13) {
                                                    nw6Var = nw6Var2;
                                                    nw6Var.a();
                                                }
                                                nw6Var = nw6Var2;
                                                return iic.a;
                                            }
                                        });
                                    }
                                };
                                qc5Var.o0(objS4);
                            } else {
                                final kbb kbbVar5 = kbbVar2;
                                final boolean z12 = z8;
                                final qv2 qv2Var10 = qv2Var7;
                                final dz2 dz2Var6 = dz2Var3;
                                final long j8 = j;
                                final aj0 aj0Var6 = aj0Var2;
                                objS4 = new Function1() { // from class: i3b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        cz2 cz2Var;
                                        cz2 cz2Var2;
                                        a61 a61Var = (a61) obj2;
                                        a61Var.getClass();
                                        t3b t3bVar = (t3b) aj0Var6.d;
                                        long jF = a61Var.a.f();
                                        float fC = a61Var.c();
                                        vv6 layoutDirection = a61Var.a.getLayoutDirection();
                                        rn5 rn5Var2 = rn5Var;
                                        final ko koVarF = gmf.f(rn5Var2, t3bVar, jF, fC, layoutDirection, 0.0f);
                                        dz2 dz2Var7 = dz2Var6;
                                        ko koVarA = null;
                                        final n47 n47VarC = dz2Var7 != null ? ppb.c(dz2Var7, a61Var.a.f(), j8) : null;
                                        final qv2 qv2Var11 = qv2Var5;
                                        if (qv2Var11 != null) {
                                            double dC = a61Var.c();
                                            double d5 = d;
                                            ko koVarF2 = gmf.f(rn5Var2.c(d5), t3bVar, a61Var.a.f(), a61Var.c(), a61Var.a.getLayoutDirection(), (float) (dC * d5));
                                            koVarA = oo.a();
                                            koVarA.k(koVarF, koVarF2, 0);
                                        }
                                        final ko koVar = koVarA;
                                        final double d6 = -((dz2Var7 == null || (cz2Var2 = (cz2) jv2.X(dz2Var7.b)) == null) ? 1.0d : cz2Var2.b);
                                        final double d7 = 1.0d - ((dz2Var7 == null || (cz2Var = (cz2) jv2.P(dz2Var7.b)) == null) ? 0.0d : cz2Var.b);
                                        final double dIntBitsToFloat = dz2Var7 != null ? (dz2Var7.a().a - dz2Var7.b().a) * ((double) Float.intBitsToFloat((int) (a61Var.a.f() >> 32))) : 0.0d;
                                        final double dIntBitsToFloat2 = dz2Var7 != null ? ((double) Float.intBitsToFloat((int) (a61Var.a.f() & 4294967295L))) * (dz2Var7.a().b - dz2Var7.b().b) : 0.0d;
                                        final ykb ykbVar = kbbVar5;
                                        final double d8 = d3;
                                        final qv2 qv2Var12 = qv2Var10;
                                        final boolean z13 = z12;
                                        return a61Var.d(new Function1() { // from class: j3b
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj3) throws Throwable {
                                                ko koVar2;
                                                nw6 nw6Var;
                                                qv2 qv2Var13;
                                                long j9;
                                                float f3;
                                                nw6 nw6Var2 = (nw6) obj3;
                                                nw6Var2.getClass();
                                                si1 si1Var = nw6Var2.a;
                                                f11 f11Var = n47VarC;
                                                ko koVar3 = koVarF;
                                                if (f11Var != null) {
                                                    ykb ykbVar2 = ykbVar;
                                                    if (ykbVar2 != null) {
                                                        double dDoubleValue3 = ((Number) ykbVar2.getValue()).doubleValue();
                                                        double d9 = d8;
                                                        double d10 = 0.0d;
                                                        if (d9 > 0.0d) {
                                                            double d11 = dDoubleValue3 % d9;
                                                            if (d11 < 0.0d) {
                                                                d11 += d9;
                                                            }
                                                            d10 = d11 / d9;
                                                        }
                                                        double d12 = d10;
                                                        double d13 = d7;
                                                        double d14 = d6;
                                                        double dE = ksb.e(d13, d14, d12, d14);
                                                        float f4 = (float) (dIntBitsToFloat * dE);
                                                        float f5 = (float) (dIntBitsToFloat2 * dE);
                                                        b20 b20Var = si1Var.b;
                                                        long jL = b20Var.L();
                                                        b20Var.B().i();
                                                        try {
                                                            ((h9d) b20Var.a).m(koVar3, 1);
                                                            ((h9d) si1Var.b.a).z(f4, f5);
                                                            float f6 = -f4;
                                                            float f7 = -f5;
                                                            try {
                                                                j9 = jL;
                                                                try {
                                                                    f3 = f7;
                                                                    try {
                                                                        pc4.F0(nw6Var2, f11Var, (((long) Float.floatToRawIntBits(f6)) << 32) | (((long) Float.floatToRawIntBits(f7)) & 4294967295L), si1Var.f(), 0.0f, null, 0, 120);
                                                                        try {
                                                                            ((h9d) si1Var.b.a).z(f6, f3);
                                                                            ch0.u(b20Var, j9);
                                                                            koVar2 = koVar3;
                                                                        } catch (Throwable th) {
                                                                            th = th;
                                                                            j9 = j9;
                                                                            ch0.u(b20Var, j9);
                                                                            throw th;
                                                                        }
                                                                    } catch (Throwable th2) {
                                                                        th = th2;
                                                                        j9 = j9;
                                                                        try {
                                                                            ((h9d) si1Var.b.a).z(f6, f3);
                                                                            throw th;
                                                                        } catch (Throwable th3) {
                                                                            th = th3;
                                                                            ch0.u(b20Var, j9);
                                                                            throw th;
                                                                        }
                                                                    }
                                                                } catch (Throwable th4) {
                                                                    th = th4;
                                                                    f3 = f7;
                                                                }
                                                            } catch (Throwable th5) {
                                                                th = th5;
                                                                f3 = f7;
                                                                j9 = jL;
                                                            }
                                                        } catch (Throwable th6) {
                                                            th = th6;
                                                            j9 = jL;
                                                        }
                                                    } else {
                                                        koVar2 = koVar3;
                                                        pc4.g0(nw6Var2, koVar2, f11Var, 0.0f, null, 60);
                                                    }
                                                } else {
                                                    koVar2 = koVar3;
                                                    qv2 qv2Var14 = qv2Var12;
                                                    if (qv2Var14 != null) {
                                                        pc4.N0(nw6Var2, koVar2, qv2Var14.a, 0.0f, null, 60);
                                                    }
                                                }
                                                boolean z14 = z13;
                                                if (z14) {
                                                    b20 b20Var2 = si1Var.b;
                                                    long jL2 = b20Var2.L();
                                                    b20Var2.B().i();
                                                    try {
                                                        ((h9d) b20Var2.a).m(koVar2, 1);
                                                        nw6Var2.a();
                                                        ch0.u(b20Var2, jL2);
                                                    } catch (Throwable th7) {
                                                        ch0.u(b20Var2, jL2);
                                                        throw th7;
                                                    }
                                                }
                                                ko koVar4 = koVar;
                                                if (koVar4 == null || (qv2Var13 = qv2Var11) == null) {
                                                    nw6Var = nw6Var2;
                                                } else {
                                                    pc4.N0(nw6Var2, koVar4, qv2Var13.a, 0.0f, null, 60);
                                                }
                                                if (!z14) {
                                                    nw6Var = nw6Var2;
                                                    nw6Var.a();
                                                }
                                                nw6Var = nw6Var2;
                                                return iic.a;
                                            }
                                        });
                                    }
                                };
                                qc5Var.o0(objS4);
                            }
                            i1f.a(qc5Var, modifierE6.e(m8b.c).e(t79Var).e(xye.c(modifier2, (Function1) objS4)).e(modifier3));
                        }
                        modifierB = r08Var2;
                        if (dz2Var == null) {
                            z4 = false;
                        } else {
                            z4 = false;
                        }
                        z5 = z4;
                        r28Var = (r28) rd6Var.d.a.get("gradient-sweep");
                        if (r28Var != null) {
                            modifier = modifierB;
                            Double d5 = (Double) r28Var.c.get("period");
                            if (d5 != null) {
                            }
                            d3 = dDoubleValue2;
                            if (z5) {
                                qc5Var.e0(-985995926);
                                dx8VarF = bpf.f(r28Var, qc5Var, 48);
                                z6 = false;
                                qc5Var.q(false);
                            } else {
                                z6 = false;
                                qc5Var.e0(-501082142);
                                qc5Var.q(false);
                                dx8VarF = null;
                            }
                            if (dx8VarF != null) {
                                qc5Var.e0(-985993083);
                                kbb kbbVarA3 = bpf.a(!dx8VarF.b, qc5Var);
                                qc5Var.q(z6);
                                kbbVar = kbbVarA3;
                            } else {
                                qc5Var.e0(-500968062);
                                qc5Var.q(z6);
                                kbbVar = null;
                            }
                            zI2 = qc5Var.i(aj0Var3);
                            objS2 = qc5Var.S();
                            if (zI2) {
                                final int i13 = 0;
                                objS2 = new Function1() { // from class: h3b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        int i14 = i13;
                                        iic iicVar = iic.a;
                                        aj0 aj0Var7 = aj0Var3;
                                        fw9 fw9Var = (fw9) obj2;
                                        fw9Var.getClass();
                                        switch (i14) {
                                            case 0:
                                                Double d6 = (Double) aj0Var7.g;
                                                fw9Var.l((float) (d6 != null ? d6.doubleValue() : 0.0d));
                                                break;
                                            default:
                                                mh8 mh8Var = (mh8) aj0Var7.b;
                                                if (mh8Var != null) {
                                                    fw9Var.x((float) (mh8Var.a * ((double) fw9Var.E1.c())));
                                                    fw9Var.z((float) (mh8Var.b * ((double) fw9Var.E1.c())));
                                                }
                                                break;
                                        }
                                        return iicVar;
                                    }
                                };
                                qc5Var.o0(objS2);
                            } else {
                                final int i14 = 0;
                                objS2 = new Function1() { // from class: h3b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        int i15 = i14;
                                        iic iicVar = iic.a;
                                        aj0 aj0Var7 = aj0Var3;
                                        fw9 fw9Var = (fw9) obj2;
                                        fw9Var.getClass();
                                        switch (i15) {
                                            case 0:
                                                Double d6 = (Double) aj0Var7.g;
                                                fw9Var.l((float) (d6 != null ? d6.doubleValue() : 0.0d));
                                                break;
                                            default:
                                                mh8 mh8Var = (mh8) aj0Var7.b;
                                                if (mh8Var != null) {
                                                    fw9Var.x((float) (mh8Var.a * ((double) fw9Var.E1.c())));
                                                    fw9Var.z((float) (mh8Var.b * ((double) fw9Var.E1.c())));
                                                }
                                                break;
                                        }
                                        return iicVar;
                                    }
                                };
                                qc5Var.o0(objS2);
                            }
                            Modifier modifierE7 = w2f.e(r08Var2, (Function1) objS2);
                            zI3 = qc5Var.i(aj0Var3);
                            objS3 = qc5Var.S();
                            if (zI3) {
                                objS3 = new Function1() { // from class: h3b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        int i15 = i7;
                                        iic iicVar = iic.a;
                                        aj0 aj0Var7 = aj0Var3;
                                        fw9 fw9Var = (fw9) obj2;
                                        fw9Var.getClass();
                                        switch (i15) {
                                            case 0:
                                                Double d6 = (Double) aj0Var7.g;
                                                fw9Var.l((float) (d6 != null ? d6.doubleValue() : 0.0d));
                                                break;
                                            default:
                                                mh8 mh8Var = (mh8) aj0Var7.b;
                                                if (mh8Var != null) {
                                                    fw9Var.x((float) (mh8Var.a * ((double) fw9Var.E1.c())));
                                                    fw9Var.z((float) (mh8Var.b * ((double) fw9Var.E1.c())));
                                                }
                                                break;
                                        }
                                        return iicVar;
                                    }
                                };
                                qc5Var.o0(objS3);
                            } else {
                                objS3 = new Function1() { // from class: h3b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        int i15 = i7;
                                        iic iicVar = iic.a;
                                        aj0 aj0Var7 = aj0Var3;
                                        fw9 fw9Var = (fw9) obj2;
                                        fw9Var.getClass();
                                        switch (i15) {
                                            case 0:
                                                Double d6 = (Double) aj0Var7.g;
                                                fw9Var.l((float) (d6 != null ? d6.doubleValue() : 0.0d));
                                                break;
                                            default:
                                                mh8 mh8Var = (mh8) aj0Var7.b;
                                                if (mh8Var != null) {
                                                    fw9Var.x((float) (mh8Var.a * ((double) fw9Var.E1.c())));
                                                    fw9Var.z((float) (mh8Var.b * ((double) fw9Var.E1.c())));
                                                }
                                                break;
                                        }
                                        return iicVar;
                                    }
                                };
                                qc5Var.o0(objS3);
                            }
                            Modifier modifierE8 = w2f.e(modifierE7, (Function1) objS3);
                            Modifier modifier8 = z80Var.f;
                            r28 r28Var4 = ipb.a;
                            qv2Var5 = qv2Var3;
                            g9cVar2 = g9cVar;
                            r08Var3 = r08Var2;
                            qv2Var6 = qv2Var4;
                            aj0Var = aj0Var3;
                            Modifier modifier9 = modifier;
                            dx8Var = dx8VarF;
                            dz2Var2 = dz2Var;
                            Modifier modifierE9 = modifier8.e(ipb.d(du9Var, nr4Var, g9cVar2, modifier9, null, null, null, null, null, qc5Var, 0, 1008)).e(modifierE8);
                            iOrdinal = ((t3b) aj0Var.d).ordinal();
                            if (iOrdinal != 0) {
                                rn5VarE = in5.b;
                            } else if (iOrdinal != 1) {
                                rn5VarE = jn5.b;
                            } else if (iOrdinal != 2) {
                                rn5VarE = pn5.b;
                            } else if (iOrdinal == 3) {
                                x21.d();
                                return;
                            } else {
                                int i15 = rn5.a;
                                rn5VarE = ood.e(z80Var.b);
                            }
                            if (dx8Var != null) {
                                kbbVar2 = null;
                            } else {
                                kbbVar2 = null;
                            }
                            bool = (Boolean) aj0Var.e;
                            bool2 = Boolean.TRUE;
                            if (rg6.d(bool, bool2)) {
                                i46 i46Var3 = rd6Var.o;
                                i46Var3.getClass();
                                t79Var = new t79(i46Var3);
                            } else {
                                t79Var = r08Var3;
                            }
                            if (rg6.d((Boolean) aj0Var.f, bool2)) {
                                n89Var = pc6Var.E;
                            } else {
                                n89Var = null;
                            }
                            if (n89Var == null) {
                                qc5Var.e0(-500120025);
                                qc5Var.q(false);
                                aj0Var2 = aj0Var;
                                t79Var = t79Var;
                                dz2Var3 = dz2Var2;
                                modifier3 = r08Var3;
                                modifier2 = modifier3;
                                z7 = false;
                                qv2Var7 = qv2Var6;
                            } else {
                                qc5Var.e0(-500066891);
                                h89 h89VarD3 = adf.d(qc5Var);
                                c9cVar2 = (c9c) g9cVar2.a.get("surfaceScreen");
                                if (c9cVar2 != null) {
                                    j = j3;
                                    jA = lf5.a(c9cVar2, j);
                                } else {
                                    j = j3;
                                    jA = qv2.e;
                                }
                                long j9 = jA;
                                if (dz2Var2 != null) {
                                    dz2Var3 = dz2Var2;
                                    arrayList3 = dz2Var3.b;
                                    arrayList4 = new ArrayList(kv2.d(arrayList3, 10));
                                    size2 = arrayList3.size();
                                    i5 = 0;
                                    while (i5 < size2) {
                                        arrayList4.add(new qv2(lf5.a(((cz2) arrayList3.get(i5)).a, j)));
                                        i5++;
                                        size2 = size2;
                                        aj0Var = aj0Var;
                                    }
                                    aj0Var2 = aj0Var;
                                    listM = arrayList4;
                                    qv2Var7 = qv2Var6;
                                } else {
                                    aj0Var2 = aj0Var;
                                    dz2Var3 = dz2Var2;
                                    qv2Var7 = qv2Var6;
                                    if (qv2Var7 != null) {
                                        j2 = qv2Var7.a;
                                    } else {
                                        j2 = qv2.i;
                                    }
                                    listM = kv2.m(new qv2(j2));
                                }
                                long jD3 = irf.d(j9, listM);
                                modifier2 = r08Var3;
                                Modifier modifierC3 = adf.c(modifier2, n89Var.a, h89VarD3);
                                Float f3 = irf.f(n89Var.b, jD3);
                                modifierC3.getClass();
                                Modifier modifierA3 = k76.a(modifierC3, h89VarD3.a, new ilb(h89VarD3, jD3, f3));
                                z7 = false;
                                qc5Var.q(false);
                                modifier3 = modifierA3;
                            }
                            if (n89Var != null) {
                                j = j3;
                                z8 = true;
                            } else {
                                j = j3;
                                z8 = z7;
                            }
                            rn5Var = rn5VarE;
                            zI4 = qc5Var.i(rn5VarE) | qc5Var.i(aj0Var2) | qc5Var.i(dz2Var3) | qc5Var.f(j) | qc5Var.g(qv2Var5) | qc5Var.c(d) | qc5Var.g(kbbVar2) | qc5Var.c(d3) | qc5Var.g(qv2Var7) | qc5Var.h(z8);
                            objS4 = qc5Var.S();
                            if (zI4) {
                                final kbb kbbVar6 = kbbVar2;
                                final boolean z13 = z8;
                                final qv2 qv2Var11 = qv2Var7;
                                final dz2 dz2Var7 = dz2Var3;
                                final long j10 = j;
                                final aj0 aj0Var7 = aj0Var2;
                                objS4 = new Function1() { // from class: i3b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        cz2 cz2Var;
                                        cz2 cz2Var2;
                                        a61 a61Var = (a61) obj2;
                                        a61Var.getClass();
                                        t3b t3bVar = (t3b) aj0Var7.d;
                                        long jF = a61Var.a.f();
                                        float fC = a61Var.c();
                                        vv6 layoutDirection = a61Var.a.getLayoutDirection();
                                        rn5 rn5Var2 = rn5Var;
                                        final ko koVarF = gmf.f(rn5Var2, t3bVar, jF, fC, layoutDirection, 0.0f);
                                        dz2 dz2Var8 = dz2Var7;
                                        ko koVarA = null;
                                        final n47 n47VarC = dz2Var8 != null ? ppb.c(dz2Var8, a61Var.a.f(), j10) : null;
                                        final qv2 qv2Var12 = qv2Var5;
                                        if (qv2Var12 != null) {
                                            double dC = a61Var.c();
                                            double d6 = d;
                                            ko koVarF2 = gmf.f(rn5Var2.c(d6), t3bVar, a61Var.a.f(), a61Var.c(), a61Var.a.getLayoutDirection(), (float) (dC * d6));
                                            koVarA = oo.a();
                                            koVarA.k(koVarF, koVarF2, 0);
                                        }
                                        final ko koVar = koVarA;
                                        final double d7 = -((dz2Var8 == null || (cz2Var2 = (cz2) jv2.X(dz2Var8.b)) == null) ? 1.0d : cz2Var2.b);
                                        final double d8 = 1.0d - ((dz2Var8 == null || (cz2Var = (cz2) jv2.P(dz2Var8.b)) == null) ? 0.0d : cz2Var.b);
                                        final double dIntBitsToFloat = dz2Var8 != null ? (dz2Var8.a().a - dz2Var8.b().a) * ((double) Float.intBitsToFloat((int) (a61Var.a.f() >> 32))) : 0.0d;
                                        final double dIntBitsToFloat2 = dz2Var8 != null ? ((double) Float.intBitsToFloat((int) (a61Var.a.f() & 4294967295L))) * (dz2Var8.a().b - dz2Var8.b().b) : 0.0d;
                                        final ykb ykbVar = kbbVar6;
                                        final double d9 = d3;
                                        final qv2 qv2Var13 = qv2Var11;
                                        final boolean z14 = z13;
                                        return a61Var.d(new Function1() { // from class: j3b
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj3) throws Throwable {
                                                ko koVar2;
                                                nw6 nw6Var;
                                                qv2 qv2Var14;
                                                long j11;
                                                float f4;
                                                nw6 nw6Var2 = (nw6) obj3;
                                                nw6Var2.getClass();
                                                si1 si1Var = nw6Var2.a;
                                                f11 f11Var = n47VarC;
                                                ko koVar3 = koVarF;
                                                if (f11Var != null) {
                                                    ykb ykbVar2 = ykbVar;
                                                    if (ykbVar2 != null) {
                                                        double dDoubleValue3 = ((Number) ykbVar2.getValue()).doubleValue();
                                                        double d10 = d9;
                                                        double d11 = 0.0d;
                                                        if (d10 > 0.0d) {
                                                            double d12 = dDoubleValue3 % d10;
                                                            if (d12 < 0.0d) {
                                                                d12 += d10;
                                                            }
                                                            d11 = d12 / d10;
                                                        }
                                                        double d13 = d11;
                                                        double d14 = d8;
                                                        double d15 = d7;
                                                        double dE = ksb.e(d14, d15, d13, d15);
                                                        float f5 = (float) (dIntBitsToFloat * dE);
                                                        float f6 = (float) (dIntBitsToFloat2 * dE);
                                                        b20 b20Var = si1Var.b;
                                                        long jL = b20Var.L();
                                                        b20Var.B().i();
                                                        try {
                                                            ((h9d) b20Var.a).m(koVar3, 1);
                                                            ((h9d) si1Var.b.a).z(f5, f6);
                                                            float f7 = -f5;
                                                            float f8 = -f6;
                                                            try {
                                                                j11 = jL;
                                                                try {
                                                                    f4 = f8;
                                                                    try {
                                                                        pc4.F0(nw6Var2, f11Var, (((long) Float.floatToRawIntBits(f7)) << 32) | (((long) Float.floatToRawIntBits(f8)) & 4294967295L), si1Var.f(), 0.0f, null, 0, 120);
                                                                        try {
                                                                            ((h9d) si1Var.b.a).z(f7, f4);
                                                                            ch0.u(b20Var, j11);
                                                                            koVar2 = koVar3;
                                                                        } catch (Throwable th) {
                                                                            th = th;
                                                                            j11 = j11;
                                                                            ch0.u(b20Var, j11);
                                                                            throw th;
                                                                        }
                                                                    } catch (Throwable th2) {
                                                                        th = th2;
                                                                        j11 = j11;
                                                                        try {
                                                                            ((h9d) si1Var.b.a).z(f7, f4);
                                                                            throw th;
                                                                        } catch (Throwable th3) {
                                                                            th = th3;
                                                                            ch0.u(b20Var, j11);
                                                                            throw th;
                                                                        }
                                                                    }
                                                                } catch (Throwable th4) {
                                                                    th = th4;
                                                                    f4 = f8;
                                                                }
                                                            } catch (Throwable th5) {
                                                                th = th5;
                                                                f4 = f8;
                                                                j11 = jL;
                                                            }
                                                        } catch (Throwable th6) {
                                                            th = th6;
                                                            j11 = jL;
                                                        }
                                                    } else {
                                                        koVar2 = koVar3;
                                                        pc4.g0(nw6Var2, koVar2, f11Var, 0.0f, null, 60);
                                                    }
                                                } else {
                                                    koVar2 = koVar3;
                                                    qv2 qv2Var15 = qv2Var13;
                                                    if (qv2Var15 != null) {
                                                        pc4.N0(nw6Var2, koVar2, qv2Var15.a, 0.0f, null, 60);
                                                    }
                                                }
                                                boolean z15 = z14;
                                                if (z15) {
                                                    b20 b20Var2 = si1Var.b;
                                                    long jL2 = b20Var2.L();
                                                    b20Var2.B().i();
                                                    try {
                                                        ((h9d) b20Var2.a).m(koVar2, 1);
                                                        nw6Var2.a();
                                                        ch0.u(b20Var2, jL2);
                                                    } catch (Throwable th7) {
                                                        ch0.u(b20Var2, jL2);
                                                        throw th7;
                                                    }
                                                }
                                                ko koVar4 = koVar;
                                                if (koVar4 == null || (qv2Var14 = qv2Var12) == null) {
                                                    nw6Var = nw6Var2;
                                                } else {
                                                    pc4.N0(nw6Var2, koVar4, qv2Var14.a, 0.0f, null, 60);
                                                }
                                                if (!z15) {
                                                    nw6Var = nw6Var2;
                                                    nw6Var.a();
                                                }
                                                nw6Var = nw6Var2;
                                                return iic.a;
                                            }
                                        });
                                    }
                                };
                                qc5Var.o0(objS4);
                            } else {
                                final kbb kbbVar7 = kbbVar2;
                                final boolean z14 = z8;
                                final qv2 qv2Var12 = qv2Var7;
                                final dz2 dz2Var8 = dz2Var3;
                                final long j11 = j;
                                final aj0 aj0Var8 = aj0Var2;
                                objS4 = new Function1() { // from class: i3b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        cz2 cz2Var;
                                        cz2 cz2Var2;
                                        a61 a61Var = (a61) obj2;
                                        a61Var.getClass();
                                        t3b t3bVar = (t3b) aj0Var8.d;
                                        long jF = a61Var.a.f();
                                        float fC = a61Var.c();
                                        vv6 layoutDirection = a61Var.a.getLayoutDirection();
                                        rn5 rn5Var2 = rn5Var;
                                        final ko koVarF = gmf.f(rn5Var2, t3bVar, jF, fC, layoutDirection, 0.0f);
                                        dz2 dz2Var9 = dz2Var8;
                                        ko koVarA = null;
                                        final n47 n47VarC = dz2Var9 != null ? ppb.c(dz2Var9, a61Var.a.f(), j11) : null;
                                        final qv2 qv2Var13 = qv2Var5;
                                        if (qv2Var13 != null) {
                                            double dC = a61Var.c();
                                            double d6 = d;
                                            ko koVarF2 = gmf.f(rn5Var2.c(d6), t3bVar, a61Var.a.f(), a61Var.c(), a61Var.a.getLayoutDirection(), (float) (dC * d6));
                                            koVarA = oo.a();
                                            koVarA.k(koVarF, koVarF2, 0);
                                        }
                                        final ko koVar = koVarA;
                                        final double d7 = -((dz2Var9 == null || (cz2Var2 = (cz2) jv2.X(dz2Var9.b)) == null) ? 1.0d : cz2Var2.b);
                                        final double d8 = 1.0d - ((dz2Var9 == null || (cz2Var = (cz2) jv2.P(dz2Var9.b)) == null) ? 0.0d : cz2Var.b);
                                        final double dIntBitsToFloat = dz2Var9 != null ? (dz2Var9.a().a - dz2Var9.b().a) * ((double) Float.intBitsToFloat((int) (a61Var.a.f() >> 32))) : 0.0d;
                                        final double dIntBitsToFloat2 = dz2Var9 != null ? ((double) Float.intBitsToFloat((int) (a61Var.a.f() & 4294967295L))) * (dz2Var9.a().b - dz2Var9.b().b) : 0.0d;
                                        final ykb ykbVar = kbbVar7;
                                        final double d9 = d3;
                                        final qv2 qv2Var14 = qv2Var12;
                                        final boolean z15 = z14;
                                        return a61Var.d(new Function1() { // from class: j3b
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj3) throws Throwable {
                                                ko koVar2;
                                                nw6 nw6Var;
                                                qv2 qv2Var15;
                                                long j12;
                                                float f4;
                                                nw6 nw6Var2 = (nw6) obj3;
                                                nw6Var2.getClass();
                                                si1 si1Var = nw6Var2.a;
                                                f11 f11Var = n47VarC;
                                                ko koVar3 = koVarF;
                                                if (f11Var != null) {
                                                    ykb ykbVar2 = ykbVar;
                                                    if (ykbVar2 != null) {
                                                        double dDoubleValue3 = ((Number) ykbVar2.getValue()).doubleValue();
                                                        double d10 = d9;
                                                        double d11 = 0.0d;
                                                        if (d10 > 0.0d) {
                                                            double d12 = dDoubleValue3 % d10;
                                                            if (d12 < 0.0d) {
                                                                d12 += d10;
                                                            }
                                                            d11 = d12 / d10;
                                                        }
                                                        double d13 = d11;
                                                        double d14 = d8;
                                                        double d15 = d7;
                                                        double dE = ksb.e(d14, d15, d13, d15);
                                                        float f5 = (float) (dIntBitsToFloat * dE);
                                                        float f6 = (float) (dIntBitsToFloat2 * dE);
                                                        b20 b20Var = si1Var.b;
                                                        long jL = b20Var.L();
                                                        b20Var.B().i();
                                                        try {
                                                            ((h9d) b20Var.a).m(koVar3, 1);
                                                            ((h9d) si1Var.b.a).z(f5, f6);
                                                            float f7 = -f5;
                                                            float f8 = -f6;
                                                            try {
                                                                j12 = jL;
                                                                try {
                                                                    f4 = f8;
                                                                    try {
                                                                        pc4.F0(nw6Var2, f11Var, (((long) Float.floatToRawIntBits(f7)) << 32) | (((long) Float.floatToRawIntBits(f8)) & 4294967295L), si1Var.f(), 0.0f, null, 0, 120);
                                                                        try {
                                                                            ((h9d) si1Var.b.a).z(f7, f4);
                                                                            ch0.u(b20Var, j12);
                                                                            koVar2 = koVar3;
                                                                        } catch (Throwable th) {
                                                                            th = th;
                                                                            j12 = j12;
                                                                            ch0.u(b20Var, j12);
                                                                            throw th;
                                                                        }
                                                                    } catch (Throwable th2) {
                                                                        th = th2;
                                                                        j12 = j12;
                                                                        try {
                                                                            ((h9d) si1Var.b.a).z(f7, f4);
                                                                            throw th;
                                                                        } catch (Throwable th3) {
                                                                            th = th3;
                                                                            ch0.u(b20Var, j12);
                                                                            throw th;
                                                                        }
                                                                    }
                                                                } catch (Throwable th4) {
                                                                    th = th4;
                                                                    f4 = f8;
                                                                }
                                                            } catch (Throwable th5) {
                                                                th = th5;
                                                                f4 = f8;
                                                                j12 = jL;
                                                            }
                                                        } catch (Throwable th6) {
                                                            th = th6;
                                                            j12 = jL;
                                                        }
                                                    } else {
                                                        koVar2 = koVar3;
                                                        pc4.g0(nw6Var2, koVar2, f11Var, 0.0f, null, 60);
                                                    }
                                                } else {
                                                    koVar2 = koVar3;
                                                    qv2 qv2Var16 = qv2Var14;
                                                    if (qv2Var16 != null) {
                                                        pc4.N0(nw6Var2, koVar2, qv2Var16.a, 0.0f, null, 60);
                                                    }
                                                }
                                                boolean z16 = z15;
                                                if (z16) {
                                                    b20 b20Var2 = si1Var.b;
                                                    long jL2 = b20Var2.L();
                                                    b20Var2.B().i();
                                                    try {
                                                        ((h9d) b20Var2.a).m(koVar2, 1);
                                                        nw6Var2.a();
                                                        ch0.u(b20Var2, jL2);
                                                    } catch (Throwable th7) {
                                                        ch0.u(b20Var2, jL2);
                                                        throw th7;
                                                    }
                                                }
                                                ko koVar4 = koVar;
                                                if (koVar4 == null || (qv2Var15 = qv2Var13) == null) {
                                                    nw6Var = nw6Var2;
                                                } else {
                                                    pc4.N0(nw6Var2, koVar4, qv2Var15.a, 0.0f, null, 60);
                                                }
                                                if (!z16) {
                                                    nw6Var = nw6Var2;
                                                    nw6Var.a();
                                                }
                                                nw6Var = nw6Var2;
                                                return iic.a;
                                            }
                                        });
                                    }
                                };
                                qc5Var.o0(objS4);
                            }
                            i1f.a(qc5Var, modifierE9.e(m8b.c).e(t79Var).e(xye.c(modifier2, (Function1) objS4)).e(modifier3));
                        } else {
                            modifier = modifierB;
                        }
                        d3 = dDoubleValue2;
                        if (z5) {
                            qc5Var.e0(-985995926);
                            dx8VarF = bpf.f(r28Var, qc5Var, 48);
                            z6 = false;
                            qc5Var.q(false);
                        } else {
                            z6 = false;
                            qc5Var.e0(-501082142);
                            qc5Var.q(false);
                            dx8VarF = null;
                        }
                        if (dx8VarF != null) {
                            qc5Var.e0(-985993083);
                            kbb kbbVarA4 = bpf.a(!dx8VarF.b, qc5Var);
                            qc5Var.q(z6);
                            kbbVar = kbbVarA4;
                        } else {
                            qc5Var.e0(-500968062);
                            qc5Var.q(z6);
                            kbbVar = null;
                        }
                        zI2 = qc5Var.i(aj0Var3);
                        objS2 = qc5Var.S();
                        if (zI2) {
                            final int i16 = 0;
                            objS2 = new Function1() { // from class: h3b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    int i17 = i16;
                                    iic iicVar = iic.a;
                                    aj0 aj0Var9 = aj0Var3;
                                    fw9 fw9Var = (fw9) obj2;
                                    fw9Var.getClass();
                                    switch (i17) {
                                        case 0:
                                            Double d6 = (Double) aj0Var9.g;
                                            fw9Var.l((float) (d6 != null ? d6.doubleValue() : 0.0d));
                                            break;
                                        default:
                                            mh8 mh8Var = (mh8) aj0Var9.b;
                                            if (mh8Var != null) {
                                                fw9Var.x((float) (mh8Var.a * ((double) fw9Var.E1.c())));
                                                fw9Var.z((float) (mh8Var.b * ((double) fw9Var.E1.c())));
                                            }
                                            break;
                                    }
                                    return iicVar;
                                }
                            };
                            qc5Var.o0(objS2);
                        } else {
                            final int i17 = 0;
                            objS2 = new Function1() { // from class: h3b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    int i18 = i17;
                                    iic iicVar = iic.a;
                                    aj0 aj0Var9 = aj0Var3;
                                    fw9 fw9Var = (fw9) obj2;
                                    fw9Var.getClass();
                                    switch (i18) {
                                        case 0:
                                            Double d6 = (Double) aj0Var9.g;
                                            fw9Var.l((float) (d6 != null ? d6.doubleValue() : 0.0d));
                                            break;
                                        default:
                                            mh8 mh8Var = (mh8) aj0Var9.b;
                                            if (mh8Var != null) {
                                                fw9Var.x((float) (mh8Var.a * ((double) fw9Var.E1.c())));
                                                fw9Var.z((float) (mh8Var.b * ((double) fw9Var.E1.c())));
                                            }
                                            break;
                                    }
                                    return iicVar;
                                }
                            };
                            qc5Var.o0(objS2);
                        }
                        Modifier modifierE10 = w2f.e(r08Var2, (Function1) objS2);
                        zI3 = qc5Var.i(aj0Var3);
                        objS3 = qc5Var.S();
                        if (zI3) {
                            objS3 = new Function1() { // from class: h3b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    int i18 = i7;
                                    iic iicVar = iic.a;
                                    aj0 aj0Var9 = aj0Var3;
                                    fw9 fw9Var = (fw9) obj2;
                                    fw9Var.getClass();
                                    switch (i18) {
                                        case 0:
                                            Double d6 = (Double) aj0Var9.g;
                                            fw9Var.l((float) (d6 != null ? d6.doubleValue() : 0.0d));
                                            break;
                                        default:
                                            mh8 mh8Var = (mh8) aj0Var9.b;
                                            if (mh8Var != null) {
                                                fw9Var.x((float) (mh8Var.a * ((double) fw9Var.E1.c())));
                                                fw9Var.z((float) (mh8Var.b * ((double) fw9Var.E1.c())));
                                            }
                                            break;
                                    }
                                    return iicVar;
                                }
                            };
                            qc5Var.o0(objS3);
                        } else {
                            objS3 = new Function1() { // from class: h3b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    int i18 = i7;
                                    iic iicVar = iic.a;
                                    aj0 aj0Var9 = aj0Var3;
                                    fw9 fw9Var = (fw9) obj2;
                                    fw9Var.getClass();
                                    switch (i18) {
                                        case 0:
                                            Double d6 = (Double) aj0Var9.g;
                                            fw9Var.l((float) (d6 != null ? d6.doubleValue() : 0.0d));
                                            break;
                                        default:
                                            mh8 mh8Var = (mh8) aj0Var9.b;
                                            if (mh8Var != null) {
                                                fw9Var.x((float) (mh8Var.a * ((double) fw9Var.E1.c())));
                                                fw9Var.z((float) (mh8Var.b * ((double) fw9Var.E1.c())));
                                            }
                                            break;
                                    }
                                    return iicVar;
                                }
                            };
                            qc5Var.o0(objS3);
                        }
                        Modifier modifierE11 = w2f.e(modifierE10, (Function1) objS3);
                        Modifier modifier10 = z80Var.f;
                        r28 r28Var5 = ipb.a;
                        qv2Var5 = qv2Var3;
                        g9cVar2 = g9cVar;
                        r08Var3 = r08Var2;
                        qv2Var6 = qv2Var4;
                        aj0Var = aj0Var3;
                        Modifier modifier11 = modifier;
                        dx8Var = dx8VarF;
                        dz2Var2 = dz2Var;
                        Modifier modifierE12 = modifier10.e(ipb.d(du9Var, nr4Var, g9cVar2, modifier11, null, null, null, null, null, qc5Var, 0, 1008)).e(modifierE11);
                        iOrdinal = ((t3b) aj0Var.d).ordinal();
                        if (iOrdinal != 0) {
                            rn5VarE = in5.b;
                        } else if (iOrdinal != 1) {
                            rn5VarE = jn5.b;
                        } else if (iOrdinal != 2) {
                            rn5VarE = pn5.b;
                        } else if (iOrdinal == 3) {
                            x21.d();
                            return;
                        } else {
                            int i18 = rn5.a;
                            rn5VarE = ood.e(z80Var.b);
                        }
                        if (dx8Var != null) {
                            kbbVar2 = null;
                        } else {
                            kbbVar2 = null;
                        }
                        bool = (Boolean) aj0Var.e;
                        bool2 = Boolean.TRUE;
                        if (rg6.d(bool, bool2)) {
                            i46 i46Var4 = rd6Var.o;
                            i46Var4.getClass();
                            t79Var = new t79(i46Var4);
                        } else {
                            t79Var = r08Var3;
                        }
                        if (rg6.d((Boolean) aj0Var.f, bool2)) {
                            n89Var = pc6Var.E;
                        } else {
                            n89Var = null;
                        }
                        if (n89Var == null) {
                            qc5Var.e0(-500120025);
                            qc5Var.q(false);
                            aj0Var2 = aj0Var;
                            t79Var = t79Var;
                            dz2Var3 = dz2Var2;
                            modifier3 = r08Var3;
                            modifier2 = modifier3;
                            z7 = false;
                            qv2Var7 = qv2Var6;
                        } else {
                            qc5Var.e0(-500066891);
                            h89 h89VarD4 = adf.d(qc5Var);
                            c9cVar2 = (c9c) g9cVar2.a.get("surfaceScreen");
                            if (c9cVar2 != null) {
                                j = j3;
                                jA = lf5.a(c9cVar2, j);
                            } else {
                                j = j3;
                                jA = qv2.e;
                            }
                            long j12 = jA;
                            if (dz2Var2 != null) {
                                dz2Var3 = dz2Var2;
                                arrayList3 = dz2Var3.b;
                                arrayList4 = new ArrayList(kv2.d(arrayList3, 10));
                                size2 = arrayList3.size();
                                i5 = 0;
                                while (i5 < size2) {
                                    arrayList4.add(new qv2(lf5.a(((cz2) arrayList3.get(i5)).a, j)));
                                    i5++;
                                    size2 = size2;
                                    aj0Var = aj0Var;
                                }
                                aj0Var2 = aj0Var;
                                listM = arrayList4;
                                qv2Var7 = qv2Var6;
                            } else {
                                aj0Var2 = aj0Var;
                                dz2Var3 = dz2Var2;
                                qv2Var7 = qv2Var6;
                                if (qv2Var7 != null) {
                                    j2 = qv2Var7.a;
                                } else {
                                    j2 = qv2.i;
                                }
                                listM = kv2.m(new qv2(j2));
                            }
                            long jD4 = irf.d(j12, listM);
                            modifier2 = r08Var3;
                            Modifier modifierC4 = adf.c(modifier2, n89Var.a, h89VarD4);
                            Float f4 = irf.f(n89Var.b, jD4);
                            modifierC4.getClass();
                            Modifier modifierA4 = k76.a(modifierC4, h89VarD4.a, new ilb(h89VarD4, jD4, f4));
                            z7 = false;
                            qc5Var.q(false);
                            modifier3 = modifierA4;
                        }
                        if (n89Var != null) {
                            j = j3;
                            z8 = true;
                        } else {
                            j = j3;
                            z8 = z7;
                        }
                        rn5Var = rn5VarE;
                        zI4 = qc5Var.i(rn5VarE) | qc5Var.i(aj0Var2) | qc5Var.i(dz2Var3) | qc5Var.f(j) | qc5Var.g(qv2Var5) | qc5Var.c(d) | qc5Var.g(kbbVar2) | qc5Var.c(d3) | qc5Var.g(qv2Var7) | qc5Var.h(z8);
                        objS4 = qc5Var.S();
                        if (zI4) {
                            final kbb kbbVar8 = kbbVar2;
                            final boolean z15 = z8;
                            final qv2 qv2Var13 = qv2Var7;
                            final dz2 dz2Var9 = dz2Var3;
                            final long j13 = j;
                            final aj0 aj0Var9 = aj0Var2;
                            objS4 = new Function1() { // from class: i3b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    cz2 cz2Var;
                                    cz2 cz2Var2;
                                    a61 a61Var = (a61) obj2;
                                    a61Var.getClass();
                                    t3b t3bVar = (t3b) aj0Var9.d;
                                    long jF = a61Var.a.f();
                                    float fC = a61Var.c();
                                    vv6 layoutDirection = a61Var.a.getLayoutDirection();
                                    rn5 rn5Var2 = rn5Var;
                                    final ko koVarF = gmf.f(rn5Var2, t3bVar, jF, fC, layoutDirection, 0.0f);
                                    dz2 dz2Var10 = dz2Var9;
                                    ko koVarA = null;
                                    final n47 n47VarC = dz2Var10 != null ? ppb.c(dz2Var10, a61Var.a.f(), j13) : null;
                                    final qv2 qv2Var14 = qv2Var5;
                                    if (qv2Var14 != null) {
                                        double dC = a61Var.c();
                                        double d6 = d;
                                        ko koVarF2 = gmf.f(rn5Var2.c(d6), t3bVar, a61Var.a.f(), a61Var.c(), a61Var.a.getLayoutDirection(), (float) (dC * d6));
                                        koVarA = oo.a();
                                        koVarA.k(koVarF, koVarF2, 0);
                                    }
                                    final ko koVar = koVarA;
                                    final double d7 = -((dz2Var10 == null || (cz2Var2 = (cz2) jv2.X(dz2Var10.b)) == null) ? 1.0d : cz2Var2.b);
                                    final double d8 = 1.0d - ((dz2Var10 == null || (cz2Var = (cz2) jv2.P(dz2Var10.b)) == null) ? 0.0d : cz2Var.b);
                                    final double dIntBitsToFloat = dz2Var10 != null ? (dz2Var10.a().a - dz2Var10.b().a) * ((double) Float.intBitsToFloat((int) (a61Var.a.f() >> 32))) : 0.0d;
                                    final double dIntBitsToFloat2 = dz2Var10 != null ? ((double) Float.intBitsToFloat((int) (a61Var.a.f() & 4294967295L))) * (dz2Var10.a().b - dz2Var10.b().b) : 0.0d;
                                    final ykb ykbVar = kbbVar8;
                                    final double d9 = d3;
                                    final qv2 qv2Var15 = qv2Var13;
                                    final boolean z16 = z15;
                                    return a61Var.d(new Function1() { // from class: j3b
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj3) throws Throwable {
                                            ko koVar2;
                                            nw6 nw6Var;
                                            qv2 qv2Var16;
                                            long j14;
                                            float f5;
                                            nw6 nw6Var2 = (nw6) obj3;
                                            nw6Var2.getClass();
                                            si1 si1Var = nw6Var2.a;
                                            f11 f11Var = n47VarC;
                                            ko koVar3 = koVarF;
                                            if (f11Var != null) {
                                                ykb ykbVar2 = ykbVar;
                                                if (ykbVar2 != null) {
                                                    double dDoubleValue3 = ((Number) ykbVar2.getValue()).doubleValue();
                                                    double d10 = d9;
                                                    double d11 = 0.0d;
                                                    if (d10 > 0.0d) {
                                                        double d12 = dDoubleValue3 % d10;
                                                        if (d12 < 0.0d) {
                                                            d12 += d10;
                                                        }
                                                        d11 = d12 / d10;
                                                    }
                                                    double d13 = d11;
                                                    double d14 = d8;
                                                    double d15 = d7;
                                                    double dE = ksb.e(d14, d15, d13, d15);
                                                    float f6 = (float) (dIntBitsToFloat * dE);
                                                    float f7 = (float) (dIntBitsToFloat2 * dE);
                                                    b20 b20Var = si1Var.b;
                                                    long jL = b20Var.L();
                                                    b20Var.B().i();
                                                    try {
                                                        ((h9d) b20Var.a).m(koVar3, 1);
                                                        ((h9d) si1Var.b.a).z(f6, f7);
                                                        float f8 = -f6;
                                                        float f9 = -f7;
                                                        try {
                                                            j14 = jL;
                                                            try {
                                                                f5 = f9;
                                                                try {
                                                                    pc4.F0(nw6Var2, f11Var, (((long) Float.floatToRawIntBits(f8)) << 32) | (((long) Float.floatToRawIntBits(f9)) & 4294967295L), si1Var.f(), 0.0f, null, 0, 120);
                                                                    try {
                                                                        ((h9d) si1Var.b.a).z(f8, f5);
                                                                        ch0.u(b20Var, j14);
                                                                        koVar2 = koVar3;
                                                                    } catch (Throwable th) {
                                                                        th = th;
                                                                        j14 = j14;
                                                                        ch0.u(b20Var, j14);
                                                                        throw th;
                                                                    }
                                                                } catch (Throwable th2) {
                                                                    th = th2;
                                                                    j14 = j14;
                                                                    try {
                                                                        ((h9d) si1Var.b.a).z(f8, f5);
                                                                        throw th;
                                                                    } catch (Throwable th3) {
                                                                        th = th3;
                                                                        ch0.u(b20Var, j14);
                                                                        throw th;
                                                                    }
                                                                }
                                                            } catch (Throwable th4) {
                                                                th = th4;
                                                                f5 = f9;
                                                            }
                                                        } catch (Throwable th5) {
                                                            th = th5;
                                                            f5 = f9;
                                                            j14 = jL;
                                                        }
                                                    } catch (Throwable th6) {
                                                        th = th6;
                                                        j14 = jL;
                                                    }
                                                } else {
                                                    koVar2 = koVar3;
                                                    pc4.g0(nw6Var2, koVar2, f11Var, 0.0f, null, 60);
                                                }
                                            } else {
                                                koVar2 = koVar3;
                                                qv2 qv2Var17 = qv2Var15;
                                                if (qv2Var17 != null) {
                                                    pc4.N0(nw6Var2, koVar2, qv2Var17.a, 0.0f, null, 60);
                                                }
                                            }
                                            boolean z17 = z16;
                                            if (z17) {
                                                b20 b20Var2 = si1Var.b;
                                                long jL2 = b20Var2.L();
                                                b20Var2.B().i();
                                                try {
                                                    ((h9d) b20Var2.a).m(koVar2, 1);
                                                    nw6Var2.a();
                                                    ch0.u(b20Var2, jL2);
                                                } catch (Throwable th7) {
                                                    ch0.u(b20Var2, jL2);
                                                    throw th7;
                                                }
                                            }
                                            ko koVar4 = koVar;
                                            if (koVar4 == null || (qv2Var16 = qv2Var14) == null) {
                                                nw6Var = nw6Var2;
                                            } else {
                                                pc4.N0(nw6Var2, koVar4, qv2Var16.a, 0.0f, null, 60);
                                            }
                                            if (!z17) {
                                                nw6Var = nw6Var2;
                                                nw6Var.a();
                                            }
                                            nw6Var = nw6Var2;
                                            return iic.a;
                                        }
                                    });
                                }
                            };
                            qc5Var.o0(objS4);
                        } else {
                            final kbb kbbVar9 = kbbVar2;
                            final boolean z16 = z8;
                            final qv2 qv2Var14 = qv2Var7;
                            final dz2 dz2Var10 = dz2Var3;
                            final long j14 = j;
                            final aj0 aj0Var10 = aj0Var2;
                            objS4 = new Function1() { // from class: i3b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    cz2 cz2Var;
                                    cz2 cz2Var2;
                                    a61 a61Var = (a61) obj2;
                                    a61Var.getClass();
                                    t3b t3bVar = (t3b) aj0Var10.d;
                                    long jF = a61Var.a.f();
                                    float fC = a61Var.c();
                                    vv6 layoutDirection = a61Var.a.getLayoutDirection();
                                    rn5 rn5Var2 = rn5Var;
                                    final ko koVarF = gmf.f(rn5Var2, t3bVar, jF, fC, layoutDirection, 0.0f);
                                    dz2 dz2Var11 = dz2Var10;
                                    ko koVarA = null;
                                    final n47 n47VarC = dz2Var11 != null ? ppb.c(dz2Var11, a61Var.a.f(), j14) : null;
                                    final qv2 qv2Var15 = qv2Var5;
                                    if (qv2Var15 != null) {
                                        double dC = a61Var.c();
                                        double d6 = d;
                                        ko koVarF2 = gmf.f(rn5Var2.c(d6), t3bVar, a61Var.a.f(), a61Var.c(), a61Var.a.getLayoutDirection(), (float) (dC * d6));
                                        koVarA = oo.a();
                                        koVarA.k(koVarF, koVarF2, 0);
                                    }
                                    final ko koVar = koVarA;
                                    final double d7 = -((dz2Var11 == null || (cz2Var2 = (cz2) jv2.X(dz2Var11.b)) == null) ? 1.0d : cz2Var2.b);
                                    final double d8 = 1.0d - ((dz2Var11 == null || (cz2Var = (cz2) jv2.P(dz2Var11.b)) == null) ? 0.0d : cz2Var.b);
                                    final double dIntBitsToFloat = dz2Var11 != null ? (dz2Var11.a().a - dz2Var11.b().a) * ((double) Float.intBitsToFloat((int) (a61Var.a.f() >> 32))) : 0.0d;
                                    final double dIntBitsToFloat2 = dz2Var11 != null ? ((double) Float.intBitsToFloat((int) (a61Var.a.f() & 4294967295L))) * (dz2Var11.a().b - dz2Var11.b().b) : 0.0d;
                                    final ykb ykbVar = kbbVar9;
                                    final double d9 = d3;
                                    final qv2 qv2Var16 = qv2Var14;
                                    final boolean z17 = z16;
                                    return a61Var.d(new Function1() { // from class: j3b
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj3) throws Throwable {
                                            ko koVar2;
                                            nw6 nw6Var;
                                            qv2 qv2Var17;
                                            long j15;
                                            float f5;
                                            nw6 nw6Var2 = (nw6) obj3;
                                            nw6Var2.getClass();
                                            si1 si1Var = nw6Var2.a;
                                            f11 f11Var = n47VarC;
                                            ko koVar3 = koVarF;
                                            if (f11Var != null) {
                                                ykb ykbVar2 = ykbVar;
                                                if (ykbVar2 != null) {
                                                    double dDoubleValue3 = ((Number) ykbVar2.getValue()).doubleValue();
                                                    double d10 = d9;
                                                    double d11 = 0.0d;
                                                    if (d10 > 0.0d) {
                                                        double d12 = dDoubleValue3 % d10;
                                                        if (d12 < 0.0d) {
                                                            d12 += d10;
                                                        }
                                                        d11 = d12 / d10;
                                                    }
                                                    double d13 = d11;
                                                    double d14 = d8;
                                                    double d15 = d7;
                                                    double dE = ksb.e(d14, d15, d13, d15);
                                                    float f6 = (float) (dIntBitsToFloat * dE);
                                                    float f7 = (float) (dIntBitsToFloat2 * dE);
                                                    b20 b20Var = si1Var.b;
                                                    long jL = b20Var.L();
                                                    b20Var.B().i();
                                                    try {
                                                        ((h9d) b20Var.a).m(koVar3, 1);
                                                        ((h9d) si1Var.b.a).z(f6, f7);
                                                        float f8 = -f6;
                                                        float f9 = -f7;
                                                        try {
                                                            j15 = jL;
                                                            try {
                                                                f5 = f9;
                                                                try {
                                                                    pc4.F0(nw6Var2, f11Var, (((long) Float.floatToRawIntBits(f8)) << 32) | (((long) Float.floatToRawIntBits(f9)) & 4294967295L), si1Var.f(), 0.0f, null, 0, 120);
                                                                    try {
                                                                        ((h9d) si1Var.b.a).z(f8, f5);
                                                                        ch0.u(b20Var, j15);
                                                                        koVar2 = koVar3;
                                                                    } catch (Throwable th) {
                                                                        th = th;
                                                                        j15 = j15;
                                                                        ch0.u(b20Var, j15);
                                                                        throw th;
                                                                    }
                                                                } catch (Throwable th2) {
                                                                    th = th2;
                                                                    j15 = j15;
                                                                    try {
                                                                        ((h9d) si1Var.b.a).z(f8, f5);
                                                                        throw th;
                                                                    } catch (Throwable th3) {
                                                                        th = th3;
                                                                        ch0.u(b20Var, j15);
                                                                        throw th;
                                                                    }
                                                                }
                                                            } catch (Throwable th4) {
                                                                th = th4;
                                                                f5 = f9;
                                                            }
                                                        } catch (Throwable th5) {
                                                            th = th5;
                                                            f5 = f9;
                                                            j15 = jL;
                                                        }
                                                    } catch (Throwable th6) {
                                                        th = th6;
                                                        j15 = jL;
                                                    }
                                                } else {
                                                    koVar2 = koVar3;
                                                    pc4.g0(nw6Var2, koVar2, f11Var, 0.0f, null, 60);
                                                }
                                            } else {
                                                koVar2 = koVar3;
                                                qv2 qv2Var18 = qv2Var16;
                                                if (qv2Var18 != null) {
                                                    pc4.N0(nw6Var2, koVar2, qv2Var18.a, 0.0f, null, 60);
                                                }
                                            }
                                            boolean z18 = z17;
                                            if (z18) {
                                                b20 b20Var2 = si1Var.b;
                                                long jL2 = b20Var2.L();
                                                b20Var2.B().i();
                                                try {
                                                    ((h9d) b20Var2.a).m(koVar2, 1);
                                                    nw6Var2.a();
                                                    ch0.u(b20Var2, jL2);
                                                } catch (Throwable th7) {
                                                    ch0.u(b20Var2, jL2);
                                                    throw th7;
                                                }
                                            }
                                            ko koVar4 = koVar;
                                            if (koVar4 == null || (qv2Var17 = qv2Var15) == null) {
                                                nw6Var = nw6Var2;
                                            } else {
                                                pc4.N0(nw6Var2, koVar4, qv2Var17.a, 0.0f, null, 60);
                                            }
                                            if (!z18) {
                                                nw6Var = nw6Var2;
                                                nw6Var.a();
                                            }
                                            nw6Var = nw6Var2;
                                            return iic.a;
                                        }
                                    });
                                }
                            };
                            qc5Var.o0(objS4);
                        }
                        i1f.a(qc5Var, modifierE12.e(m8b.c).e(t79Var).e(xye.c(modifier2, (Function1) objS4)).e(modifier3));
                    } else {
                        qv2Var4 = qv2Var;
                        if (qv2Var3 != null) {
                            z2 = false;
                        }
                        list = (List) iz2Var.i.get("tap");
                        r08Var = r08.b;
                        j48 j48Var2 = s43.a;
                        if (z) {
                            qc5Var.e0(-986013501);
                            qc5Var.q(false);
                            r08Var2 = r08Var;
                        } else {
                            if (list != null) {
                                qc5Var.e0(-986011170);
                                pn5 pn5Var2 = pn5.b;
                                if ((i6 & 14) != 4) {
                                    z3 = true;
                                } else {
                                    z3 = true;
                                }
                                zI = z3 | qc5Var.i(list);
                                objS = qc5Var.S();
                                if (zI) {
                                    objS = new x26(z80Var, list, 2);
                                    qc5Var.o0(objS);
                                } else {
                                    objS = new x26(z80Var, list, 2);
                                    qc5Var.o0(objS);
                                }
                                Modifier modifierF2 = ppb.f(r08Var, pn5Var2, true, false, null, 0.0d, null, null, false, (ma5) objS, 480);
                                r08Var2 = r08Var;
                                qc5Var.q(false);
                                modifierB = modifierF2;
                            } else {
                                r08Var2 = r08Var;
                                if (z2) {
                                    qc5Var.e0(-986005046);
                                    qc5Var.q(false);
                                    modifierB = ppb.b(r08Var2);
                                } else {
                                    qc5Var.e0(-986003901);
                                    qc5Var.q(false);
                                }
                            }
                            if (dz2Var == null) {
                                z4 = false;
                            } else {
                                z4 = false;
                            }
                            z5 = z4;
                            r28Var = (r28) rd6Var.d.a.get("gradient-sweep");
                            if (r28Var != null) {
                                modifier = modifierB;
                                Double d6 = (Double) r28Var.c.get("period");
                                if (d6 != null) {
                                }
                                d3 = dDoubleValue2;
                                if (z5) {
                                    qc5Var.e0(-985995926);
                                    dx8VarF = bpf.f(r28Var, qc5Var, 48);
                                    z6 = false;
                                    qc5Var.q(false);
                                } else {
                                    z6 = false;
                                    qc5Var.e0(-501082142);
                                    qc5Var.q(false);
                                    dx8VarF = null;
                                }
                                if (dx8VarF != null) {
                                    qc5Var.e0(-985993083);
                                    kbb kbbVarA5 = bpf.a(!dx8VarF.b, qc5Var);
                                    qc5Var.q(z6);
                                    kbbVar = kbbVarA5;
                                } else {
                                    qc5Var.e0(-500968062);
                                    qc5Var.q(z6);
                                    kbbVar = null;
                                }
                                zI2 = qc5Var.i(aj0Var3);
                                objS2 = qc5Var.S();
                                if (zI2) {
                                    final int i19 = 0;
                                    objS2 = new Function1() { // from class: h3b
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj2) {
                                            int i110 = i19;
                                            iic iicVar = iic.a;
                                            aj0 aj0Var11 = aj0Var3;
                                            fw9 fw9Var = (fw9) obj2;
                                            fw9Var.getClass();
                                            switch (i110) {
                                                case 0:
                                                    Double d7 = (Double) aj0Var11.g;
                                                    fw9Var.l((float) (d7 != null ? d7.doubleValue() : 0.0d));
                                                    break;
                                                default:
                                                    mh8 mh8Var = (mh8) aj0Var11.b;
                                                    if (mh8Var != null) {
                                                        fw9Var.x((float) (mh8Var.a * ((double) fw9Var.E1.c())));
                                                        fw9Var.z((float) (mh8Var.b * ((double) fw9Var.E1.c())));
                                                    }
                                                    break;
                                            }
                                            return iicVar;
                                        }
                                    };
                                    qc5Var.o0(objS2);
                                } else {
                                    final int i110 = 0;
                                    objS2 = new Function1() { // from class: h3b
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj2) {
                                            int i111 = i110;
                                            iic iicVar = iic.a;
                                            aj0 aj0Var11 = aj0Var3;
                                            fw9 fw9Var = (fw9) obj2;
                                            fw9Var.getClass();
                                            switch (i111) {
                                                case 0:
                                                    Double d7 = (Double) aj0Var11.g;
                                                    fw9Var.l((float) (d7 != null ? d7.doubleValue() : 0.0d));
                                                    break;
                                                default:
                                                    mh8 mh8Var = (mh8) aj0Var11.b;
                                                    if (mh8Var != null) {
                                                        fw9Var.x((float) (mh8Var.a * ((double) fw9Var.E1.c())));
                                                        fw9Var.z((float) (mh8Var.b * ((double) fw9Var.E1.c())));
                                                    }
                                                    break;
                                            }
                                            return iicVar;
                                        }
                                    };
                                    qc5Var.o0(objS2);
                                }
                                Modifier modifierE13 = w2f.e(r08Var2, (Function1) objS2);
                                zI3 = qc5Var.i(aj0Var3);
                                objS3 = qc5Var.S();
                                if (zI3) {
                                    objS3 = new Function1() { // from class: h3b
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj2) {
                                            int i111 = i7;
                                            iic iicVar = iic.a;
                                            aj0 aj0Var11 = aj0Var3;
                                            fw9 fw9Var = (fw9) obj2;
                                            fw9Var.getClass();
                                            switch (i111) {
                                                case 0:
                                                    Double d7 = (Double) aj0Var11.g;
                                                    fw9Var.l((float) (d7 != null ? d7.doubleValue() : 0.0d));
                                                    break;
                                                default:
                                                    mh8 mh8Var = (mh8) aj0Var11.b;
                                                    if (mh8Var != null) {
                                                        fw9Var.x((float) (mh8Var.a * ((double) fw9Var.E1.c())));
                                                        fw9Var.z((float) (mh8Var.b * ((double) fw9Var.E1.c())));
                                                    }
                                                    break;
                                            }
                                            return iicVar;
                                        }
                                    };
                                    qc5Var.o0(objS3);
                                } else {
                                    objS3 = new Function1() { // from class: h3b
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj2) {
                                            int i111 = i7;
                                            iic iicVar = iic.a;
                                            aj0 aj0Var11 = aj0Var3;
                                            fw9 fw9Var = (fw9) obj2;
                                            fw9Var.getClass();
                                            switch (i111) {
                                                case 0:
                                                    Double d7 = (Double) aj0Var11.g;
                                                    fw9Var.l((float) (d7 != null ? d7.doubleValue() : 0.0d));
                                                    break;
                                                default:
                                                    mh8 mh8Var = (mh8) aj0Var11.b;
                                                    if (mh8Var != null) {
                                                        fw9Var.x((float) (mh8Var.a * ((double) fw9Var.E1.c())));
                                                        fw9Var.z((float) (mh8Var.b * ((double) fw9Var.E1.c())));
                                                    }
                                                    break;
                                            }
                                            return iicVar;
                                        }
                                    };
                                    qc5Var.o0(objS3);
                                }
                                Modifier modifierE14 = w2f.e(modifierE13, (Function1) objS3);
                                Modifier modifier12 = z80Var.f;
                                r28 r28Var6 = ipb.a;
                                qv2Var5 = qv2Var3;
                                g9cVar2 = g9cVar;
                                r08Var3 = r08Var2;
                                qv2Var6 = qv2Var4;
                                aj0Var = aj0Var3;
                                Modifier modifier13 = modifier;
                                dx8Var = dx8VarF;
                                dz2Var2 = dz2Var;
                                Modifier modifierE15 = modifier12.e(ipb.d(du9Var, nr4Var, g9cVar2, modifier13, null, null, null, null, null, qc5Var, 0, 1008)).e(modifierE14);
                                iOrdinal = ((t3b) aj0Var.d).ordinal();
                                if (iOrdinal != 0) {
                                    rn5VarE = in5.b;
                                } else if (iOrdinal != 1) {
                                    rn5VarE = jn5.b;
                                } else if (iOrdinal != 2) {
                                    rn5VarE = pn5.b;
                                } else if (iOrdinal == 3) {
                                    x21.d();
                                    return;
                                } else {
                                    int i111 = rn5.a;
                                    rn5VarE = ood.e(z80Var.b);
                                }
                                if (dx8Var != null) {
                                    kbbVar2 = null;
                                } else {
                                    kbbVar2 = null;
                                }
                                bool = (Boolean) aj0Var.e;
                                bool2 = Boolean.TRUE;
                                if (rg6.d(bool, bool2)) {
                                    i46 i46Var5 = rd6Var.o;
                                    i46Var5.getClass();
                                    t79Var = new t79(i46Var5);
                                } else {
                                    t79Var = r08Var3;
                                }
                                if (rg6.d((Boolean) aj0Var.f, bool2)) {
                                    n89Var = pc6Var.E;
                                } else {
                                    n89Var = null;
                                }
                                if (n89Var == null) {
                                    qc5Var.e0(-500120025);
                                    qc5Var.q(false);
                                    aj0Var2 = aj0Var;
                                    t79Var = t79Var;
                                    dz2Var3 = dz2Var2;
                                    modifier3 = r08Var3;
                                    modifier2 = modifier3;
                                    z7 = false;
                                    qv2Var7 = qv2Var6;
                                } else {
                                    qc5Var.e0(-500066891);
                                    h89 h89VarD5 = adf.d(qc5Var);
                                    c9cVar2 = (c9c) g9cVar2.a.get("surfaceScreen");
                                    if (c9cVar2 != null) {
                                        j = j3;
                                        jA = lf5.a(c9cVar2, j);
                                    } else {
                                        j = j3;
                                        jA = qv2.e;
                                    }
                                    long j15 = jA;
                                    if (dz2Var2 != null) {
                                        dz2Var3 = dz2Var2;
                                        arrayList3 = dz2Var3.b;
                                        arrayList4 = new ArrayList(kv2.d(arrayList3, 10));
                                        size2 = arrayList3.size();
                                        i5 = 0;
                                        while (i5 < size2) {
                                            arrayList4.add(new qv2(lf5.a(((cz2) arrayList3.get(i5)).a, j)));
                                            i5++;
                                            size2 = size2;
                                            aj0Var = aj0Var;
                                        }
                                        aj0Var2 = aj0Var;
                                        listM = arrayList4;
                                        qv2Var7 = qv2Var6;
                                    } else {
                                        aj0Var2 = aj0Var;
                                        dz2Var3 = dz2Var2;
                                        qv2Var7 = qv2Var6;
                                        if (qv2Var7 != null) {
                                            j2 = qv2Var7.a;
                                        } else {
                                            j2 = qv2.i;
                                        }
                                        listM = kv2.m(new qv2(j2));
                                    }
                                    long jD5 = irf.d(j15, listM);
                                    modifier2 = r08Var3;
                                    Modifier modifierC5 = adf.c(modifier2, n89Var.a, h89VarD5);
                                    Float f5 = irf.f(n89Var.b, jD5);
                                    modifierC5.getClass();
                                    Modifier modifierA5 = k76.a(modifierC5, h89VarD5.a, new ilb(h89VarD5, jD5, f5));
                                    z7 = false;
                                    qc5Var.q(false);
                                    modifier3 = modifierA5;
                                }
                                if (n89Var != null) {
                                    j = j3;
                                    z8 = true;
                                } else {
                                    j = j3;
                                    z8 = z7;
                                }
                                rn5Var = rn5VarE;
                                zI4 = qc5Var.i(rn5VarE) | qc5Var.i(aj0Var2) | qc5Var.i(dz2Var3) | qc5Var.f(j) | qc5Var.g(qv2Var5) | qc5Var.c(d) | qc5Var.g(kbbVar2) | qc5Var.c(d3) | qc5Var.g(qv2Var7) | qc5Var.h(z8);
                                objS4 = qc5Var.S();
                                if (zI4) {
                                    final kbb kbbVar10 = kbbVar2;
                                    final boolean z17 = z8;
                                    final qv2 qv2Var15 = qv2Var7;
                                    final dz2 dz2Var11 = dz2Var3;
                                    final long j16 = j;
                                    final aj0 aj0Var11 = aj0Var2;
                                    objS4 = new Function1() { // from class: i3b
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj2) {
                                            cz2 cz2Var;
                                            cz2 cz2Var2;
                                            a61 a61Var = (a61) obj2;
                                            a61Var.getClass();
                                            t3b t3bVar = (t3b) aj0Var11.d;
                                            long jF = a61Var.a.f();
                                            float fC = a61Var.c();
                                            vv6 layoutDirection = a61Var.a.getLayoutDirection();
                                            rn5 rn5Var2 = rn5Var;
                                            final ko koVarF = gmf.f(rn5Var2, t3bVar, jF, fC, layoutDirection, 0.0f);
                                            dz2 dz2Var12 = dz2Var11;
                                            ko koVarA = null;
                                            final n47 n47VarC = dz2Var12 != null ? ppb.c(dz2Var12, a61Var.a.f(), j16) : null;
                                            final qv2 qv2Var16 = qv2Var5;
                                            if (qv2Var16 != null) {
                                                double dC = a61Var.c();
                                                double d7 = d;
                                                ko koVarF2 = gmf.f(rn5Var2.c(d7), t3bVar, a61Var.a.f(), a61Var.c(), a61Var.a.getLayoutDirection(), (float) (dC * d7));
                                                koVarA = oo.a();
                                                koVarA.k(koVarF, koVarF2, 0);
                                            }
                                            final ko koVar = koVarA;
                                            final double d8 = -((dz2Var12 == null || (cz2Var2 = (cz2) jv2.X(dz2Var12.b)) == null) ? 1.0d : cz2Var2.b);
                                            final double d9 = 1.0d - ((dz2Var12 == null || (cz2Var = (cz2) jv2.P(dz2Var12.b)) == null) ? 0.0d : cz2Var.b);
                                            final double dIntBitsToFloat = dz2Var12 != null ? (dz2Var12.a().a - dz2Var12.b().a) * ((double) Float.intBitsToFloat((int) (a61Var.a.f() >> 32))) : 0.0d;
                                            final double dIntBitsToFloat2 = dz2Var12 != null ? ((double) Float.intBitsToFloat((int) (a61Var.a.f() & 4294967295L))) * (dz2Var12.a().b - dz2Var12.b().b) : 0.0d;
                                            final ykb ykbVar = kbbVar10;
                                            final double d10 = d3;
                                            final qv2 qv2Var17 = qv2Var15;
                                            final boolean z18 = z17;
                                            return a61Var.d(new Function1() { // from class: j3b
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj3) throws Throwable {
                                                    ko koVar2;
                                                    nw6 nw6Var;
                                                    qv2 qv2Var18;
                                                    long j17;
                                                    float f6;
                                                    nw6 nw6Var2 = (nw6) obj3;
                                                    nw6Var2.getClass();
                                                    si1 si1Var = nw6Var2.a;
                                                    f11 f11Var = n47VarC;
                                                    ko koVar3 = koVarF;
                                                    if (f11Var != null) {
                                                        ykb ykbVar2 = ykbVar;
                                                        if (ykbVar2 != null) {
                                                            double dDoubleValue3 = ((Number) ykbVar2.getValue()).doubleValue();
                                                            double d11 = d10;
                                                            double d12 = 0.0d;
                                                            if (d11 > 0.0d) {
                                                                double d13 = dDoubleValue3 % d11;
                                                                if (d13 < 0.0d) {
                                                                    d13 += d11;
                                                                }
                                                                d12 = d13 / d11;
                                                            }
                                                            double d14 = d12;
                                                            double d15 = d9;
                                                            double d16 = d8;
                                                            double dE = ksb.e(d15, d16, d14, d16);
                                                            float f7 = (float) (dIntBitsToFloat * dE);
                                                            float f8 = (float) (dIntBitsToFloat2 * dE);
                                                            b20 b20Var = si1Var.b;
                                                            long jL = b20Var.L();
                                                            b20Var.B().i();
                                                            try {
                                                                ((h9d) b20Var.a).m(koVar3, 1);
                                                                ((h9d) si1Var.b.a).z(f7, f8);
                                                                float f9 = -f7;
                                                                float f10 = -f8;
                                                                try {
                                                                    j17 = jL;
                                                                    try {
                                                                        f6 = f10;
                                                                        try {
                                                                            pc4.F0(nw6Var2, f11Var, (((long) Float.floatToRawIntBits(f9)) << 32) | (((long) Float.floatToRawIntBits(f10)) & 4294967295L), si1Var.f(), 0.0f, null, 0, 120);
                                                                            try {
                                                                                ((h9d) si1Var.b.a).z(f9, f6);
                                                                                ch0.u(b20Var, j17);
                                                                                koVar2 = koVar3;
                                                                            } catch (Throwable th) {
                                                                                th = th;
                                                                                j17 = j17;
                                                                                ch0.u(b20Var, j17);
                                                                                throw th;
                                                                            }
                                                                        } catch (Throwable th2) {
                                                                            th = th2;
                                                                            j17 = j17;
                                                                            try {
                                                                                ((h9d) si1Var.b.a).z(f9, f6);
                                                                                throw th;
                                                                            } catch (Throwable th3) {
                                                                                th = th3;
                                                                                ch0.u(b20Var, j17);
                                                                                throw th;
                                                                            }
                                                                        }
                                                                    } catch (Throwable th4) {
                                                                        th = th4;
                                                                        f6 = f10;
                                                                    }
                                                                } catch (Throwable th5) {
                                                                    th = th5;
                                                                    f6 = f10;
                                                                    j17 = jL;
                                                                }
                                                            } catch (Throwable th6) {
                                                                th = th6;
                                                                j17 = jL;
                                                            }
                                                        } else {
                                                            koVar2 = koVar3;
                                                            pc4.g0(nw6Var2, koVar2, f11Var, 0.0f, null, 60);
                                                        }
                                                    } else {
                                                        koVar2 = koVar3;
                                                        qv2 qv2Var19 = qv2Var17;
                                                        if (qv2Var19 != null) {
                                                            pc4.N0(nw6Var2, koVar2, qv2Var19.a, 0.0f, null, 60);
                                                        }
                                                    }
                                                    boolean z19 = z18;
                                                    if (z19) {
                                                        b20 b20Var2 = si1Var.b;
                                                        long jL2 = b20Var2.L();
                                                        b20Var2.B().i();
                                                        try {
                                                            ((h9d) b20Var2.a).m(koVar2, 1);
                                                            nw6Var2.a();
                                                            ch0.u(b20Var2, jL2);
                                                        } catch (Throwable th7) {
                                                            ch0.u(b20Var2, jL2);
                                                            throw th7;
                                                        }
                                                    }
                                                    ko koVar4 = koVar;
                                                    if (koVar4 == null || (qv2Var18 = qv2Var16) == null) {
                                                        nw6Var = nw6Var2;
                                                    } else {
                                                        pc4.N0(nw6Var2, koVar4, qv2Var18.a, 0.0f, null, 60);
                                                    }
                                                    if (!z19) {
                                                        nw6Var = nw6Var2;
                                                        nw6Var.a();
                                                    }
                                                    nw6Var = nw6Var2;
                                                    return iic.a;
                                                }
                                            });
                                        }
                                    };
                                    qc5Var.o0(objS4);
                                } else {
                                    final kbb kbbVar11 = kbbVar2;
                                    final boolean z18 = z8;
                                    final qv2 qv2Var16 = qv2Var7;
                                    final dz2 dz2Var12 = dz2Var3;
                                    final long j17 = j;
                                    final aj0 aj0Var12 = aj0Var2;
                                    objS4 = new Function1() { // from class: i3b
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj2) {
                                            cz2 cz2Var;
                                            cz2 cz2Var2;
                                            a61 a61Var = (a61) obj2;
                                            a61Var.getClass();
                                            t3b t3bVar = (t3b) aj0Var12.d;
                                            long jF = a61Var.a.f();
                                            float fC = a61Var.c();
                                            vv6 layoutDirection = a61Var.a.getLayoutDirection();
                                            rn5 rn5Var2 = rn5Var;
                                            final ko koVarF = gmf.f(rn5Var2, t3bVar, jF, fC, layoutDirection, 0.0f);
                                            dz2 dz2Var13 = dz2Var12;
                                            ko koVarA = null;
                                            final n47 n47VarC = dz2Var13 != null ? ppb.c(dz2Var13, a61Var.a.f(), j17) : null;
                                            final qv2 qv2Var17 = qv2Var5;
                                            if (qv2Var17 != null) {
                                                double dC = a61Var.c();
                                                double d7 = d;
                                                ko koVarF2 = gmf.f(rn5Var2.c(d7), t3bVar, a61Var.a.f(), a61Var.c(), a61Var.a.getLayoutDirection(), (float) (dC * d7));
                                                koVarA = oo.a();
                                                koVarA.k(koVarF, koVarF2, 0);
                                            }
                                            final ko koVar = koVarA;
                                            final double d8 = -((dz2Var13 == null || (cz2Var2 = (cz2) jv2.X(dz2Var13.b)) == null) ? 1.0d : cz2Var2.b);
                                            final double d9 = 1.0d - ((dz2Var13 == null || (cz2Var = (cz2) jv2.P(dz2Var13.b)) == null) ? 0.0d : cz2Var.b);
                                            final double dIntBitsToFloat = dz2Var13 != null ? (dz2Var13.a().a - dz2Var13.b().a) * ((double) Float.intBitsToFloat((int) (a61Var.a.f() >> 32))) : 0.0d;
                                            final double dIntBitsToFloat2 = dz2Var13 != null ? ((double) Float.intBitsToFloat((int) (a61Var.a.f() & 4294967295L))) * (dz2Var13.a().b - dz2Var13.b().b) : 0.0d;
                                            final ykb ykbVar = kbbVar11;
                                            final double d10 = d3;
                                            final qv2 qv2Var18 = qv2Var16;
                                            final boolean z19 = z18;
                                            return a61Var.d(new Function1() { // from class: j3b
                                                @Override // kotlin.jvm.functions.Function1
                                                public final Object invoke(Object obj3) throws Throwable {
                                                    ko koVar2;
                                                    nw6 nw6Var;
                                                    qv2 qv2Var19;
                                                    long j18;
                                                    float f6;
                                                    nw6 nw6Var2 = (nw6) obj3;
                                                    nw6Var2.getClass();
                                                    si1 si1Var = nw6Var2.a;
                                                    f11 f11Var = n47VarC;
                                                    ko koVar3 = koVarF;
                                                    if (f11Var != null) {
                                                        ykb ykbVar2 = ykbVar;
                                                        if (ykbVar2 != null) {
                                                            double dDoubleValue3 = ((Number) ykbVar2.getValue()).doubleValue();
                                                            double d11 = d10;
                                                            double d12 = 0.0d;
                                                            if (d11 > 0.0d) {
                                                                double d13 = dDoubleValue3 % d11;
                                                                if (d13 < 0.0d) {
                                                                    d13 += d11;
                                                                }
                                                                d12 = d13 / d11;
                                                            }
                                                            double d14 = d12;
                                                            double d15 = d9;
                                                            double d16 = d8;
                                                            double dE = ksb.e(d15, d16, d14, d16);
                                                            float f7 = (float) (dIntBitsToFloat * dE);
                                                            float f8 = (float) (dIntBitsToFloat2 * dE);
                                                            b20 b20Var = si1Var.b;
                                                            long jL = b20Var.L();
                                                            b20Var.B().i();
                                                            try {
                                                                ((h9d) b20Var.a).m(koVar3, 1);
                                                                ((h9d) si1Var.b.a).z(f7, f8);
                                                                float f9 = -f7;
                                                                float f10 = -f8;
                                                                try {
                                                                    j18 = jL;
                                                                    try {
                                                                        f6 = f10;
                                                                        try {
                                                                            pc4.F0(nw6Var2, f11Var, (((long) Float.floatToRawIntBits(f9)) << 32) | (((long) Float.floatToRawIntBits(f10)) & 4294967295L), si1Var.f(), 0.0f, null, 0, 120);
                                                                            try {
                                                                                ((h9d) si1Var.b.a).z(f9, f6);
                                                                                ch0.u(b20Var, j18);
                                                                                koVar2 = koVar3;
                                                                            } catch (Throwable th) {
                                                                                th = th;
                                                                                j18 = j18;
                                                                                ch0.u(b20Var, j18);
                                                                                throw th;
                                                                            }
                                                                        } catch (Throwable th2) {
                                                                            th = th2;
                                                                            j18 = j18;
                                                                            try {
                                                                                ((h9d) si1Var.b.a).z(f9, f6);
                                                                                throw th;
                                                                            } catch (Throwable th3) {
                                                                                th = th3;
                                                                                ch0.u(b20Var, j18);
                                                                                throw th;
                                                                            }
                                                                        }
                                                                    } catch (Throwable th4) {
                                                                        th = th4;
                                                                        f6 = f10;
                                                                    }
                                                                } catch (Throwable th5) {
                                                                    th = th5;
                                                                    f6 = f10;
                                                                    j18 = jL;
                                                                }
                                                            } catch (Throwable th6) {
                                                                th = th6;
                                                                j18 = jL;
                                                            }
                                                        } else {
                                                            koVar2 = koVar3;
                                                            pc4.g0(nw6Var2, koVar2, f11Var, 0.0f, null, 60);
                                                        }
                                                    } else {
                                                        koVar2 = koVar3;
                                                        qv2 qv2Var110 = qv2Var18;
                                                        if (qv2Var110 != null) {
                                                            pc4.N0(nw6Var2, koVar2, qv2Var110.a, 0.0f, null, 60);
                                                        }
                                                    }
                                                    boolean z110 = z19;
                                                    if (z110) {
                                                        b20 b20Var2 = si1Var.b;
                                                        long jL2 = b20Var2.L();
                                                        b20Var2.B().i();
                                                        try {
                                                            ((h9d) b20Var2.a).m(koVar2, 1);
                                                            nw6Var2.a();
                                                            ch0.u(b20Var2, jL2);
                                                        } catch (Throwable th7) {
                                                            ch0.u(b20Var2, jL2);
                                                            throw th7;
                                                        }
                                                    }
                                                    ko koVar4 = koVar;
                                                    if (koVar4 == null || (qv2Var19 = qv2Var17) == null) {
                                                        nw6Var = nw6Var2;
                                                    } else {
                                                        pc4.N0(nw6Var2, koVar4, qv2Var19.a, 0.0f, null, 60);
                                                    }
                                                    if (!z110) {
                                                        nw6Var = nw6Var2;
                                                        nw6Var.a();
                                                    }
                                                    nw6Var = nw6Var2;
                                                    return iic.a;
                                                }
                                            });
                                        }
                                    };
                                    qc5Var.o0(objS4);
                                }
                                i1f.a(qc5Var, modifierE15.e(m8b.c).e(t79Var).e(xye.c(modifier2, (Function1) objS4)).e(modifier3));
                            } else {
                                modifier = modifierB;
                            }
                            d3 = dDoubleValue2;
                            if (z5) {
                                qc5Var.e0(-985995926);
                                dx8VarF = bpf.f(r28Var, qc5Var, 48);
                                z6 = false;
                                qc5Var.q(false);
                            } else {
                                z6 = false;
                                qc5Var.e0(-501082142);
                                qc5Var.q(false);
                                dx8VarF = null;
                            }
                            if (dx8VarF != null) {
                                qc5Var.e0(-985993083);
                                kbb kbbVarA6 = bpf.a(!dx8VarF.b, qc5Var);
                                qc5Var.q(z6);
                                kbbVar = kbbVarA6;
                            } else {
                                qc5Var.e0(-500968062);
                                qc5Var.q(z6);
                                kbbVar = null;
                            }
                            zI2 = qc5Var.i(aj0Var3);
                            objS2 = qc5Var.S();
                            if (zI2) {
                                final int i112 = 0;
                                objS2 = new Function1() { // from class: h3b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        int i113 = i112;
                                        iic iicVar = iic.a;
                                        aj0 aj0Var13 = aj0Var3;
                                        fw9 fw9Var = (fw9) obj2;
                                        fw9Var.getClass();
                                        switch (i113) {
                                            case 0:
                                                Double d7 = (Double) aj0Var13.g;
                                                fw9Var.l((float) (d7 != null ? d7.doubleValue() : 0.0d));
                                                break;
                                            default:
                                                mh8 mh8Var = (mh8) aj0Var13.b;
                                                if (mh8Var != null) {
                                                    fw9Var.x((float) (mh8Var.a * ((double) fw9Var.E1.c())));
                                                    fw9Var.z((float) (mh8Var.b * ((double) fw9Var.E1.c())));
                                                }
                                                break;
                                        }
                                        return iicVar;
                                    }
                                };
                                qc5Var.o0(objS2);
                            } else {
                                final int i113 = 0;
                                objS2 = new Function1() { // from class: h3b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        int i114 = i113;
                                        iic iicVar = iic.a;
                                        aj0 aj0Var13 = aj0Var3;
                                        fw9 fw9Var = (fw9) obj2;
                                        fw9Var.getClass();
                                        switch (i114) {
                                            case 0:
                                                Double d7 = (Double) aj0Var13.g;
                                                fw9Var.l((float) (d7 != null ? d7.doubleValue() : 0.0d));
                                                break;
                                            default:
                                                mh8 mh8Var = (mh8) aj0Var13.b;
                                                if (mh8Var != null) {
                                                    fw9Var.x((float) (mh8Var.a * ((double) fw9Var.E1.c())));
                                                    fw9Var.z((float) (mh8Var.b * ((double) fw9Var.E1.c())));
                                                }
                                                break;
                                        }
                                        return iicVar;
                                    }
                                };
                                qc5Var.o0(objS2);
                            }
                            Modifier modifierE16 = w2f.e(r08Var2, (Function1) objS2);
                            zI3 = qc5Var.i(aj0Var3);
                            objS3 = qc5Var.S();
                            if (zI3) {
                                objS3 = new Function1() { // from class: h3b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        int i114 = i7;
                                        iic iicVar = iic.a;
                                        aj0 aj0Var13 = aj0Var3;
                                        fw9 fw9Var = (fw9) obj2;
                                        fw9Var.getClass();
                                        switch (i114) {
                                            case 0:
                                                Double d7 = (Double) aj0Var13.g;
                                                fw9Var.l((float) (d7 != null ? d7.doubleValue() : 0.0d));
                                                break;
                                            default:
                                                mh8 mh8Var = (mh8) aj0Var13.b;
                                                if (mh8Var != null) {
                                                    fw9Var.x((float) (mh8Var.a * ((double) fw9Var.E1.c())));
                                                    fw9Var.z((float) (mh8Var.b * ((double) fw9Var.E1.c())));
                                                }
                                                break;
                                        }
                                        return iicVar;
                                    }
                                };
                                qc5Var.o0(objS3);
                            } else {
                                objS3 = new Function1() { // from class: h3b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        int i114 = i7;
                                        iic iicVar = iic.a;
                                        aj0 aj0Var13 = aj0Var3;
                                        fw9 fw9Var = (fw9) obj2;
                                        fw9Var.getClass();
                                        switch (i114) {
                                            case 0:
                                                Double d7 = (Double) aj0Var13.g;
                                                fw9Var.l((float) (d7 != null ? d7.doubleValue() : 0.0d));
                                                break;
                                            default:
                                                mh8 mh8Var = (mh8) aj0Var13.b;
                                                if (mh8Var != null) {
                                                    fw9Var.x((float) (mh8Var.a * ((double) fw9Var.E1.c())));
                                                    fw9Var.z((float) (mh8Var.b * ((double) fw9Var.E1.c())));
                                                }
                                                break;
                                        }
                                        return iicVar;
                                    }
                                };
                                qc5Var.o0(objS3);
                            }
                            Modifier modifierE17 = w2f.e(modifierE16, (Function1) objS3);
                            Modifier modifier14 = z80Var.f;
                            r28 r28Var7 = ipb.a;
                            qv2Var5 = qv2Var3;
                            g9cVar2 = g9cVar;
                            r08Var3 = r08Var2;
                            qv2Var6 = qv2Var4;
                            aj0Var = aj0Var3;
                            Modifier modifier15 = modifier;
                            dx8Var = dx8VarF;
                            dz2Var2 = dz2Var;
                            Modifier modifierE18 = modifier14.e(ipb.d(du9Var, nr4Var, g9cVar2, modifier15, null, null, null, null, null, qc5Var, 0, 1008)).e(modifierE17);
                            iOrdinal = ((t3b) aj0Var.d).ordinal();
                            if (iOrdinal != 0) {
                                rn5VarE = in5.b;
                            } else if (iOrdinal != 1) {
                                rn5VarE = jn5.b;
                            } else if (iOrdinal != 2) {
                                rn5VarE = pn5.b;
                            } else if (iOrdinal == 3) {
                                x21.d();
                                return;
                            } else {
                                int i114 = rn5.a;
                                rn5VarE = ood.e(z80Var.b);
                            }
                            if (dx8Var != null) {
                                kbbVar2 = null;
                            } else {
                                kbbVar2 = null;
                            }
                            bool = (Boolean) aj0Var.e;
                            bool2 = Boolean.TRUE;
                            if (rg6.d(bool, bool2)) {
                                i46 i46Var6 = rd6Var.o;
                                i46Var6.getClass();
                                t79Var = new t79(i46Var6);
                            } else {
                                t79Var = r08Var3;
                            }
                            if (rg6.d((Boolean) aj0Var.f, bool2)) {
                                n89Var = pc6Var.E;
                            } else {
                                n89Var = null;
                            }
                            if (n89Var == null) {
                                qc5Var.e0(-500120025);
                                qc5Var.q(false);
                                aj0Var2 = aj0Var;
                                t79Var = t79Var;
                                dz2Var3 = dz2Var2;
                                modifier3 = r08Var3;
                                modifier2 = modifier3;
                                z7 = false;
                                qv2Var7 = qv2Var6;
                            } else {
                                qc5Var.e0(-500066891);
                                h89 h89VarD6 = adf.d(qc5Var);
                                c9cVar2 = (c9c) g9cVar2.a.get("surfaceScreen");
                                if (c9cVar2 != null) {
                                    j = j3;
                                    jA = lf5.a(c9cVar2, j);
                                } else {
                                    j = j3;
                                    jA = qv2.e;
                                }
                                long j18 = jA;
                                if (dz2Var2 != null) {
                                    dz2Var3 = dz2Var2;
                                    arrayList3 = dz2Var3.b;
                                    arrayList4 = new ArrayList(kv2.d(arrayList3, 10));
                                    size2 = arrayList3.size();
                                    i5 = 0;
                                    while (i5 < size2) {
                                        arrayList4.add(new qv2(lf5.a(((cz2) arrayList3.get(i5)).a, j)));
                                        i5++;
                                        size2 = size2;
                                        aj0Var = aj0Var;
                                    }
                                    aj0Var2 = aj0Var;
                                    listM = arrayList4;
                                    qv2Var7 = qv2Var6;
                                } else {
                                    aj0Var2 = aj0Var;
                                    dz2Var3 = dz2Var2;
                                    qv2Var7 = qv2Var6;
                                    if (qv2Var7 != null) {
                                        j2 = qv2Var7.a;
                                    } else {
                                        j2 = qv2.i;
                                    }
                                    listM = kv2.m(new qv2(j2));
                                }
                                long jD6 = irf.d(j18, listM);
                                modifier2 = r08Var3;
                                Modifier modifierC6 = adf.c(modifier2, n89Var.a, h89VarD6);
                                Float f6 = irf.f(n89Var.b, jD6);
                                modifierC6.getClass();
                                Modifier modifierA6 = k76.a(modifierC6, h89VarD6.a, new ilb(h89VarD6, jD6, f6));
                                z7 = false;
                                qc5Var.q(false);
                                modifier3 = modifierA6;
                            }
                            if (n89Var != null) {
                                j = j3;
                                z8 = true;
                            } else {
                                j = j3;
                                z8 = z7;
                            }
                            rn5Var = rn5VarE;
                            zI4 = qc5Var.i(rn5VarE) | qc5Var.i(aj0Var2) | qc5Var.i(dz2Var3) | qc5Var.f(j) | qc5Var.g(qv2Var5) | qc5Var.c(d) | qc5Var.g(kbbVar2) | qc5Var.c(d3) | qc5Var.g(qv2Var7) | qc5Var.h(z8);
                            objS4 = qc5Var.S();
                            if (zI4) {
                                final kbb kbbVar12 = kbbVar2;
                                final boolean z19 = z8;
                                final qv2 qv2Var17 = qv2Var7;
                                final dz2 dz2Var13 = dz2Var3;
                                final long j19 = j;
                                final aj0 aj0Var13 = aj0Var2;
                                objS4 = new Function1() { // from class: i3b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        cz2 cz2Var;
                                        cz2 cz2Var2;
                                        a61 a61Var = (a61) obj2;
                                        a61Var.getClass();
                                        t3b t3bVar = (t3b) aj0Var13.d;
                                        long jF = a61Var.a.f();
                                        float fC = a61Var.c();
                                        vv6 layoutDirection = a61Var.a.getLayoutDirection();
                                        rn5 rn5Var2 = rn5Var;
                                        final ko koVarF = gmf.f(rn5Var2, t3bVar, jF, fC, layoutDirection, 0.0f);
                                        dz2 dz2Var14 = dz2Var13;
                                        ko koVarA = null;
                                        final n47 n47VarC = dz2Var14 != null ? ppb.c(dz2Var14, a61Var.a.f(), j19) : null;
                                        final qv2 qv2Var18 = qv2Var5;
                                        if (qv2Var18 != null) {
                                            double dC = a61Var.c();
                                            double d7 = d;
                                            ko koVarF2 = gmf.f(rn5Var2.c(d7), t3bVar, a61Var.a.f(), a61Var.c(), a61Var.a.getLayoutDirection(), (float) (dC * d7));
                                            koVarA = oo.a();
                                            koVarA.k(koVarF, koVarF2, 0);
                                        }
                                        final ko koVar = koVarA;
                                        final double d8 = -((dz2Var14 == null || (cz2Var2 = (cz2) jv2.X(dz2Var14.b)) == null) ? 1.0d : cz2Var2.b);
                                        final double d9 = 1.0d - ((dz2Var14 == null || (cz2Var = (cz2) jv2.P(dz2Var14.b)) == null) ? 0.0d : cz2Var.b);
                                        final double dIntBitsToFloat = dz2Var14 != null ? (dz2Var14.a().a - dz2Var14.b().a) * ((double) Float.intBitsToFloat((int) (a61Var.a.f() >> 32))) : 0.0d;
                                        final double dIntBitsToFloat2 = dz2Var14 != null ? ((double) Float.intBitsToFloat((int) (a61Var.a.f() & 4294967295L))) * (dz2Var14.a().b - dz2Var14.b().b) : 0.0d;
                                        final ykb ykbVar = kbbVar12;
                                        final double d10 = d3;
                                        final qv2 qv2Var19 = qv2Var17;
                                        final boolean z110 = z19;
                                        return a61Var.d(new Function1() { // from class: j3b
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj3) throws Throwable {
                                                ko koVar2;
                                                nw6 nw6Var;
                                                qv2 qv2Var110;
                                                long j110;
                                                float f7;
                                                nw6 nw6Var2 = (nw6) obj3;
                                                nw6Var2.getClass();
                                                si1 si1Var = nw6Var2.a;
                                                f11 f11Var = n47VarC;
                                                ko koVar3 = koVarF;
                                                if (f11Var != null) {
                                                    ykb ykbVar2 = ykbVar;
                                                    if (ykbVar2 != null) {
                                                        double dDoubleValue3 = ((Number) ykbVar2.getValue()).doubleValue();
                                                        double d11 = d10;
                                                        double d12 = 0.0d;
                                                        if (d11 > 0.0d) {
                                                            double d13 = dDoubleValue3 % d11;
                                                            if (d13 < 0.0d) {
                                                                d13 += d11;
                                                            }
                                                            d12 = d13 / d11;
                                                        }
                                                        double d14 = d12;
                                                        double d15 = d9;
                                                        double d16 = d8;
                                                        double dE = ksb.e(d15, d16, d14, d16);
                                                        float f8 = (float) (dIntBitsToFloat * dE);
                                                        float f9 = (float) (dIntBitsToFloat2 * dE);
                                                        b20 b20Var = si1Var.b;
                                                        long jL = b20Var.L();
                                                        b20Var.B().i();
                                                        try {
                                                            ((h9d) b20Var.a).m(koVar3, 1);
                                                            ((h9d) si1Var.b.a).z(f8, f9);
                                                            float f10 = -f8;
                                                            float f11 = -f9;
                                                            try {
                                                                j110 = jL;
                                                                try {
                                                                    f7 = f11;
                                                                    try {
                                                                        pc4.F0(nw6Var2, f11Var, (((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(f11)) & 4294967295L), si1Var.f(), 0.0f, null, 0, 120);
                                                                        try {
                                                                            ((h9d) si1Var.b.a).z(f10, f7);
                                                                            ch0.u(b20Var, j110);
                                                                            koVar2 = koVar3;
                                                                        } catch (Throwable th) {
                                                                            th = th;
                                                                            j110 = j110;
                                                                            ch0.u(b20Var, j110);
                                                                            throw th;
                                                                        }
                                                                    } catch (Throwable th2) {
                                                                        th = th2;
                                                                        j110 = j110;
                                                                        try {
                                                                            ((h9d) si1Var.b.a).z(f10, f7);
                                                                            throw th;
                                                                        } catch (Throwable th3) {
                                                                            th = th3;
                                                                            ch0.u(b20Var, j110);
                                                                            throw th;
                                                                        }
                                                                    }
                                                                } catch (Throwable th4) {
                                                                    th = th4;
                                                                    f7 = f11;
                                                                }
                                                            } catch (Throwable th5) {
                                                                th = th5;
                                                                f7 = f11;
                                                                j110 = jL;
                                                            }
                                                        } catch (Throwable th6) {
                                                            th = th6;
                                                            j110 = jL;
                                                        }
                                                    } else {
                                                        koVar2 = koVar3;
                                                        pc4.g0(nw6Var2, koVar2, f11Var, 0.0f, null, 60);
                                                    }
                                                } else {
                                                    koVar2 = koVar3;
                                                    qv2 qv2Var111 = qv2Var19;
                                                    if (qv2Var111 != null) {
                                                        pc4.N0(nw6Var2, koVar2, qv2Var111.a, 0.0f, null, 60);
                                                    }
                                                }
                                                boolean z111 = z110;
                                                if (z111) {
                                                    b20 b20Var2 = si1Var.b;
                                                    long jL2 = b20Var2.L();
                                                    b20Var2.B().i();
                                                    try {
                                                        ((h9d) b20Var2.a).m(koVar2, 1);
                                                        nw6Var2.a();
                                                        ch0.u(b20Var2, jL2);
                                                    } catch (Throwable th7) {
                                                        ch0.u(b20Var2, jL2);
                                                        throw th7;
                                                    }
                                                }
                                                ko koVar4 = koVar;
                                                if (koVar4 == null || (qv2Var110 = qv2Var18) == null) {
                                                    nw6Var = nw6Var2;
                                                } else {
                                                    pc4.N0(nw6Var2, koVar4, qv2Var110.a, 0.0f, null, 60);
                                                }
                                                if (!z111) {
                                                    nw6Var = nw6Var2;
                                                    nw6Var.a();
                                                }
                                                nw6Var = nw6Var2;
                                                return iic.a;
                                            }
                                        });
                                    }
                                };
                                qc5Var.o0(objS4);
                            } else {
                                final kbb kbbVar13 = kbbVar2;
                                final boolean z110 = z8;
                                final qv2 qv2Var18 = qv2Var7;
                                final dz2 dz2Var14 = dz2Var3;
                                final long j110 = j;
                                final aj0 aj0Var14 = aj0Var2;
                                objS4 = new Function1() { // from class: i3b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        cz2 cz2Var;
                                        cz2 cz2Var2;
                                        a61 a61Var = (a61) obj2;
                                        a61Var.getClass();
                                        t3b t3bVar = (t3b) aj0Var14.d;
                                        long jF = a61Var.a.f();
                                        float fC = a61Var.c();
                                        vv6 layoutDirection = a61Var.a.getLayoutDirection();
                                        rn5 rn5Var2 = rn5Var;
                                        final ko koVarF = gmf.f(rn5Var2, t3bVar, jF, fC, layoutDirection, 0.0f);
                                        dz2 dz2Var15 = dz2Var14;
                                        ko koVarA = null;
                                        final n47 n47VarC = dz2Var15 != null ? ppb.c(dz2Var15, a61Var.a.f(), j110) : null;
                                        final qv2 qv2Var19 = qv2Var5;
                                        if (qv2Var19 != null) {
                                            double dC = a61Var.c();
                                            double d7 = d;
                                            ko koVarF2 = gmf.f(rn5Var2.c(d7), t3bVar, a61Var.a.f(), a61Var.c(), a61Var.a.getLayoutDirection(), (float) (dC * d7));
                                            koVarA = oo.a();
                                            koVarA.k(koVarF, koVarF2, 0);
                                        }
                                        final ko koVar = koVarA;
                                        final double d8 = -((dz2Var15 == null || (cz2Var2 = (cz2) jv2.X(dz2Var15.b)) == null) ? 1.0d : cz2Var2.b);
                                        final double d9 = 1.0d - ((dz2Var15 == null || (cz2Var = (cz2) jv2.P(dz2Var15.b)) == null) ? 0.0d : cz2Var.b);
                                        final double dIntBitsToFloat = dz2Var15 != null ? (dz2Var15.a().a - dz2Var15.b().a) * ((double) Float.intBitsToFloat((int) (a61Var.a.f() >> 32))) : 0.0d;
                                        final double dIntBitsToFloat2 = dz2Var15 != null ? ((double) Float.intBitsToFloat((int) (a61Var.a.f() & 4294967295L))) * (dz2Var15.a().b - dz2Var15.b().b) : 0.0d;
                                        final ykb ykbVar = kbbVar13;
                                        final double d10 = d3;
                                        final qv2 qv2Var110 = qv2Var18;
                                        final boolean z111 = z110;
                                        return a61Var.d(new Function1() { // from class: j3b
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj3) throws Throwable {
                                                ko koVar2;
                                                nw6 nw6Var;
                                                qv2 qv2Var111;
                                                long j111;
                                                float f7;
                                                nw6 nw6Var2 = (nw6) obj3;
                                                nw6Var2.getClass();
                                                si1 si1Var = nw6Var2.a;
                                                f11 f11Var = n47VarC;
                                                ko koVar3 = koVarF;
                                                if (f11Var != null) {
                                                    ykb ykbVar2 = ykbVar;
                                                    if (ykbVar2 != null) {
                                                        double dDoubleValue3 = ((Number) ykbVar2.getValue()).doubleValue();
                                                        double d11 = d10;
                                                        double d12 = 0.0d;
                                                        if (d11 > 0.0d) {
                                                            double d13 = dDoubleValue3 % d11;
                                                            if (d13 < 0.0d) {
                                                                d13 += d11;
                                                            }
                                                            d12 = d13 / d11;
                                                        }
                                                        double d14 = d12;
                                                        double d15 = d9;
                                                        double d16 = d8;
                                                        double dE = ksb.e(d15, d16, d14, d16);
                                                        float f8 = (float) (dIntBitsToFloat * dE);
                                                        float f9 = (float) (dIntBitsToFloat2 * dE);
                                                        b20 b20Var = si1Var.b;
                                                        long jL = b20Var.L();
                                                        b20Var.B().i();
                                                        try {
                                                            ((h9d) b20Var.a).m(koVar3, 1);
                                                            ((h9d) si1Var.b.a).z(f8, f9);
                                                            float f10 = -f8;
                                                            float f11 = -f9;
                                                            try {
                                                                j111 = jL;
                                                                try {
                                                                    f7 = f11;
                                                                    try {
                                                                        pc4.F0(nw6Var2, f11Var, (((long) Float.floatToRawIntBits(f10)) << 32) | (((long) Float.floatToRawIntBits(f11)) & 4294967295L), si1Var.f(), 0.0f, null, 0, 120);
                                                                        try {
                                                                            ((h9d) si1Var.b.a).z(f10, f7);
                                                                            ch0.u(b20Var, j111);
                                                                            koVar2 = koVar3;
                                                                        } catch (Throwable th) {
                                                                            th = th;
                                                                            j111 = j111;
                                                                            ch0.u(b20Var, j111);
                                                                            throw th;
                                                                        }
                                                                    } catch (Throwable th2) {
                                                                        th = th2;
                                                                        j111 = j111;
                                                                        try {
                                                                            ((h9d) si1Var.b.a).z(f10, f7);
                                                                            throw th;
                                                                        } catch (Throwable th3) {
                                                                            th = th3;
                                                                            ch0.u(b20Var, j111);
                                                                            throw th;
                                                                        }
                                                                    }
                                                                } catch (Throwable th4) {
                                                                    th = th4;
                                                                    f7 = f11;
                                                                }
                                                            } catch (Throwable th5) {
                                                                th = th5;
                                                                f7 = f11;
                                                                j111 = jL;
                                                            }
                                                        } catch (Throwable th6) {
                                                            th = th6;
                                                            j111 = jL;
                                                        }
                                                    } else {
                                                        koVar2 = koVar3;
                                                        pc4.g0(nw6Var2, koVar2, f11Var, 0.0f, null, 60);
                                                    }
                                                } else {
                                                    koVar2 = koVar3;
                                                    qv2 qv2Var112 = qv2Var110;
                                                    if (qv2Var112 != null) {
                                                        pc4.N0(nw6Var2, koVar2, qv2Var112.a, 0.0f, null, 60);
                                                    }
                                                }
                                                boolean z112 = z111;
                                                if (z112) {
                                                    b20 b20Var2 = si1Var.b;
                                                    long jL2 = b20Var2.L();
                                                    b20Var2.B().i();
                                                    try {
                                                        ((h9d) b20Var2.a).m(koVar2, 1);
                                                        nw6Var2.a();
                                                        ch0.u(b20Var2, jL2);
                                                    } catch (Throwable th7) {
                                                        ch0.u(b20Var2, jL2);
                                                        throw th7;
                                                    }
                                                }
                                                ko koVar4 = koVar;
                                                if (koVar4 == null || (qv2Var111 = qv2Var19) == null) {
                                                    nw6Var = nw6Var2;
                                                } else {
                                                    pc4.N0(nw6Var2, koVar4, qv2Var111.a, 0.0f, null, 60);
                                                }
                                                if (!z112) {
                                                    nw6Var = nw6Var2;
                                                    nw6Var.a();
                                                }
                                                nw6Var = nw6Var2;
                                                return iic.a;
                                            }
                                        });
                                    }
                                };
                                qc5Var.o0(objS4);
                            }
                            i1f.a(qc5Var, modifierE18.e(m8b.c).e(t79Var).e(xye.c(modifier2, (Function1) objS4)).e(modifier3));
                        }
                        modifierB = r08Var2;
                        if (dz2Var == null) {
                            z4 = false;
                        } else {
                            z4 = false;
                        }
                        z5 = z4;
                        r28Var = (r28) rd6Var.d.a.get("gradient-sweep");
                        if (r28Var != null) {
                            modifier = modifierB;
                            Double d7 = (Double) r28Var.c.get("period");
                            if (d7 != null) {
                            }
                            d3 = dDoubleValue2;
                            if (z5) {
                                qc5Var.e0(-985995926);
                                dx8VarF = bpf.f(r28Var, qc5Var, 48);
                                z6 = false;
                                qc5Var.q(false);
                            } else {
                                z6 = false;
                                qc5Var.e0(-501082142);
                                qc5Var.q(false);
                                dx8VarF = null;
                            }
                            if (dx8VarF != null) {
                                qc5Var.e0(-985993083);
                                kbb kbbVarA7 = bpf.a(!dx8VarF.b, qc5Var);
                                qc5Var.q(z6);
                                kbbVar = kbbVarA7;
                            } else {
                                qc5Var.e0(-500968062);
                                qc5Var.q(z6);
                                kbbVar = null;
                            }
                            zI2 = qc5Var.i(aj0Var3);
                            objS2 = qc5Var.S();
                            if (zI2) {
                                final int i115 = 0;
                                objS2 = new Function1() { // from class: h3b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        int i116 = i115;
                                        iic iicVar = iic.a;
                                        aj0 aj0Var15 = aj0Var3;
                                        fw9 fw9Var = (fw9) obj2;
                                        fw9Var.getClass();
                                        switch (i116) {
                                            case 0:
                                                Double d8 = (Double) aj0Var15.g;
                                                fw9Var.l((float) (d8 != null ? d8.doubleValue() : 0.0d));
                                                break;
                                            default:
                                                mh8 mh8Var = (mh8) aj0Var15.b;
                                                if (mh8Var != null) {
                                                    fw9Var.x((float) (mh8Var.a * ((double) fw9Var.E1.c())));
                                                    fw9Var.z((float) (mh8Var.b * ((double) fw9Var.E1.c())));
                                                }
                                                break;
                                        }
                                        return iicVar;
                                    }
                                };
                                qc5Var.o0(objS2);
                            } else {
                                final int i116 = 0;
                                objS2 = new Function1() { // from class: h3b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        int i117 = i116;
                                        iic iicVar = iic.a;
                                        aj0 aj0Var15 = aj0Var3;
                                        fw9 fw9Var = (fw9) obj2;
                                        fw9Var.getClass();
                                        switch (i117) {
                                            case 0:
                                                Double d8 = (Double) aj0Var15.g;
                                                fw9Var.l((float) (d8 != null ? d8.doubleValue() : 0.0d));
                                                break;
                                            default:
                                                mh8 mh8Var = (mh8) aj0Var15.b;
                                                if (mh8Var != null) {
                                                    fw9Var.x((float) (mh8Var.a * ((double) fw9Var.E1.c())));
                                                    fw9Var.z((float) (mh8Var.b * ((double) fw9Var.E1.c())));
                                                }
                                                break;
                                        }
                                        return iicVar;
                                    }
                                };
                                qc5Var.o0(objS2);
                            }
                            Modifier modifierE19 = w2f.e(r08Var2, (Function1) objS2);
                            zI3 = qc5Var.i(aj0Var3);
                            objS3 = qc5Var.S();
                            if (zI3) {
                                objS3 = new Function1() { // from class: h3b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        int i117 = i7;
                                        iic iicVar = iic.a;
                                        aj0 aj0Var15 = aj0Var3;
                                        fw9 fw9Var = (fw9) obj2;
                                        fw9Var.getClass();
                                        switch (i117) {
                                            case 0:
                                                Double d8 = (Double) aj0Var15.g;
                                                fw9Var.l((float) (d8 != null ? d8.doubleValue() : 0.0d));
                                                break;
                                            default:
                                                mh8 mh8Var = (mh8) aj0Var15.b;
                                                if (mh8Var != null) {
                                                    fw9Var.x((float) (mh8Var.a * ((double) fw9Var.E1.c())));
                                                    fw9Var.z((float) (mh8Var.b * ((double) fw9Var.E1.c())));
                                                }
                                                break;
                                        }
                                        return iicVar;
                                    }
                                };
                                qc5Var.o0(objS3);
                            } else {
                                objS3 = new Function1() { // from class: h3b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        int i117 = i7;
                                        iic iicVar = iic.a;
                                        aj0 aj0Var15 = aj0Var3;
                                        fw9 fw9Var = (fw9) obj2;
                                        fw9Var.getClass();
                                        switch (i117) {
                                            case 0:
                                                Double d8 = (Double) aj0Var15.g;
                                                fw9Var.l((float) (d8 != null ? d8.doubleValue() : 0.0d));
                                                break;
                                            default:
                                                mh8 mh8Var = (mh8) aj0Var15.b;
                                                if (mh8Var != null) {
                                                    fw9Var.x((float) (mh8Var.a * ((double) fw9Var.E1.c())));
                                                    fw9Var.z((float) (mh8Var.b * ((double) fw9Var.E1.c())));
                                                }
                                                break;
                                        }
                                        return iicVar;
                                    }
                                };
                                qc5Var.o0(objS3);
                            }
                            Modifier modifierE110 = w2f.e(modifierE19, (Function1) objS3);
                            Modifier modifier16 = z80Var.f;
                            r28 r28Var8 = ipb.a;
                            qv2Var5 = qv2Var3;
                            g9cVar2 = g9cVar;
                            r08Var3 = r08Var2;
                            qv2Var6 = qv2Var4;
                            aj0Var = aj0Var3;
                            Modifier modifier17 = modifier;
                            dx8Var = dx8VarF;
                            dz2Var2 = dz2Var;
                            Modifier modifierE111 = modifier16.e(ipb.d(du9Var, nr4Var, g9cVar2, modifier17, null, null, null, null, null, qc5Var, 0, 1008)).e(modifierE110);
                            iOrdinal = ((t3b) aj0Var.d).ordinal();
                            if (iOrdinal != 0) {
                                rn5VarE = in5.b;
                            } else if (iOrdinal != 1) {
                                rn5VarE = jn5.b;
                            } else if (iOrdinal != 2) {
                                rn5VarE = pn5.b;
                            } else if (iOrdinal == 3) {
                                x21.d();
                                return;
                            } else {
                                int i117 = rn5.a;
                                rn5VarE = ood.e(z80Var.b);
                            }
                            if (dx8Var != null) {
                                kbbVar2 = null;
                            } else {
                                kbbVar2 = null;
                            }
                            bool = (Boolean) aj0Var.e;
                            bool2 = Boolean.TRUE;
                            if (rg6.d(bool, bool2)) {
                                i46 i46Var7 = rd6Var.o;
                                i46Var7.getClass();
                                t79Var = new t79(i46Var7);
                            } else {
                                t79Var = r08Var3;
                            }
                            if (rg6.d((Boolean) aj0Var.f, bool2)) {
                                n89Var = pc6Var.E;
                            } else {
                                n89Var = null;
                            }
                            if (n89Var == null) {
                                qc5Var.e0(-500120025);
                                qc5Var.q(false);
                                aj0Var2 = aj0Var;
                                t79Var = t79Var;
                                dz2Var3 = dz2Var2;
                                modifier3 = r08Var3;
                                modifier2 = modifier3;
                                z7 = false;
                                qv2Var7 = qv2Var6;
                            } else {
                                qc5Var.e0(-500066891);
                                h89 h89VarD7 = adf.d(qc5Var);
                                c9cVar2 = (c9c) g9cVar2.a.get("surfaceScreen");
                                if (c9cVar2 != null) {
                                    j = j3;
                                    jA = lf5.a(c9cVar2, j);
                                } else {
                                    j = j3;
                                    jA = qv2.e;
                                }
                                long j111 = jA;
                                if (dz2Var2 != null) {
                                    dz2Var3 = dz2Var2;
                                    arrayList3 = dz2Var3.b;
                                    arrayList4 = new ArrayList(kv2.d(arrayList3, 10));
                                    size2 = arrayList3.size();
                                    i5 = 0;
                                    while (i5 < size2) {
                                        arrayList4.add(new qv2(lf5.a(((cz2) arrayList3.get(i5)).a, j)));
                                        i5++;
                                        size2 = size2;
                                        aj0Var = aj0Var;
                                    }
                                    aj0Var2 = aj0Var;
                                    listM = arrayList4;
                                    qv2Var7 = qv2Var6;
                                } else {
                                    aj0Var2 = aj0Var;
                                    dz2Var3 = dz2Var2;
                                    qv2Var7 = qv2Var6;
                                    if (qv2Var7 != null) {
                                        j2 = qv2Var7.a;
                                    } else {
                                        j2 = qv2.i;
                                    }
                                    listM = kv2.m(new qv2(j2));
                                }
                                long jD7 = irf.d(j111, listM);
                                modifier2 = r08Var3;
                                Modifier modifierC7 = adf.c(modifier2, n89Var.a, h89VarD7);
                                Float f7 = irf.f(n89Var.b, jD7);
                                modifierC7.getClass();
                                Modifier modifierA7 = k76.a(modifierC7, h89VarD7.a, new ilb(h89VarD7, jD7, f7));
                                z7 = false;
                                qc5Var.q(false);
                                modifier3 = modifierA7;
                            }
                            if (n89Var != null) {
                                j = j3;
                                z8 = true;
                            } else {
                                j = j3;
                                z8 = z7;
                            }
                            rn5Var = rn5VarE;
                            zI4 = qc5Var.i(rn5VarE) | qc5Var.i(aj0Var2) | qc5Var.i(dz2Var3) | qc5Var.f(j) | qc5Var.g(qv2Var5) | qc5Var.c(d) | qc5Var.g(kbbVar2) | qc5Var.c(d3) | qc5Var.g(qv2Var7) | qc5Var.h(z8);
                            objS4 = qc5Var.S();
                            if (zI4) {
                                final kbb kbbVar14 = kbbVar2;
                                final boolean z111 = z8;
                                final qv2 qv2Var19 = qv2Var7;
                                final dz2 dz2Var15 = dz2Var3;
                                final long j112 = j;
                                final aj0 aj0Var15 = aj0Var2;
                                objS4 = new Function1() { // from class: i3b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        cz2 cz2Var;
                                        cz2 cz2Var2;
                                        a61 a61Var = (a61) obj2;
                                        a61Var.getClass();
                                        t3b t3bVar = (t3b) aj0Var15.d;
                                        long jF = a61Var.a.f();
                                        float fC = a61Var.c();
                                        vv6 layoutDirection = a61Var.a.getLayoutDirection();
                                        rn5 rn5Var2 = rn5Var;
                                        final ko koVarF = gmf.f(rn5Var2, t3bVar, jF, fC, layoutDirection, 0.0f);
                                        dz2 dz2Var16 = dz2Var15;
                                        ko koVarA = null;
                                        final n47 n47VarC = dz2Var16 != null ? ppb.c(dz2Var16, a61Var.a.f(), j112) : null;
                                        final qv2 qv2Var110 = qv2Var5;
                                        if (qv2Var110 != null) {
                                            double dC = a61Var.c();
                                            double d8 = d;
                                            ko koVarF2 = gmf.f(rn5Var2.c(d8), t3bVar, a61Var.a.f(), a61Var.c(), a61Var.a.getLayoutDirection(), (float) (dC * d8));
                                            koVarA = oo.a();
                                            koVarA.k(koVarF, koVarF2, 0);
                                        }
                                        final ko koVar = koVarA;
                                        final double d9 = -((dz2Var16 == null || (cz2Var2 = (cz2) jv2.X(dz2Var16.b)) == null) ? 1.0d : cz2Var2.b);
                                        final double d10 = 1.0d - ((dz2Var16 == null || (cz2Var = (cz2) jv2.P(dz2Var16.b)) == null) ? 0.0d : cz2Var.b);
                                        final double dIntBitsToFloat = dz2Var16 != null ? (dz2Var16.a().a - dz2Var16.b().a) * ((double) Float.intBitsToFloat((int) (a61Var.a.f() >> 32))) : 0.0d;
                                        final double dIntBitsToFloat2 = dz2Var16 != null ? ((double) Float.intBitsToFloat((int) (a61Var.a.f() & 4294967295L))) * (dz2Var16.a().b - dz2Var16.b().b) : 0.0d;
                                        final ykb ykbVar = kbbVar14;
                                        final double d11 = d3;
                                        final qv2 qv2Var111 = qv2Var19;
                                        final boolean z112 = z111;
                                        return a61Var.d(new Function1() { // from class: j3b
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj3) throws Throwable {
                                                ko koVar2;
                                                nw6 nw6Var;
                                                qv2 qv2Var112;
                                                long j113;
                                                float f8;
                                                nw6 nw6Var2 = (nw6) obj3;
                                                nw6Var2.getClass();
                                                si1 si1Var = nw6Var2.a;
                                                f11 f11Var = n47VarC;
                                                ko koVar3 = koVarF;
                                                if (f11Var != null) {
                                                    ykb ykbVar2 = ykbVar;
                                                    if (ykbVar2 != null) {
                                                        double dDoubleValue3 = ((Number) ykbVar2.getValue()).doubleValue();
                                                        double d12 = d11;
                                                        double d13 = 0.0d;
                                                        if (d12 > 0.0d) {
                                                            double d14 = dDoubleValue3 % d12;
                                                            if (d14 < 0.0d) {
                                                                d14 += d12;
                                                            }
                                                            d13 = d14 / d12;
                                                        }
                                                        double d15 = d13;
                                                        double d16 = d10;
                                                        double d17 = d9;
                                                        double dE = ksb.e(d16, d17, d15, d17);
                                                        float f9 = (float) (dIntBitsToFloat * dE);
                                                        float f10 = (float) (dIntBitsToFloat2 * dE);
                                                        b20 b20Var = si1Var.b;
                                                        long jL = b20Var.L();
                                                        b20Var.B().i();
                                                        try {
                                                            ((h9d) b20Var.a).m(koVar3, 1);
                                                            ((h9d) si1Var.b.a).z(f9, f10);
                                                            float f11 = -f9;
                                                            float f12 = -f10;
                                                            try {
                                                                j113 = jL;
                                                                try {
                                                                    f8 = f12;
                                                                    try {
                                                                        pc4.F0(nw6Var2, f11Var, (((long) Float.floatToRawIntBits(f11)) << 32) | (((long) Float.floatToRawIntBits(f12)) & 4294967295L), si1Var.f(), 0.0f, null, 0, 120);
                                                                        try {
                                                                            ((h9d) si1Var.b.a).z(f11, f8);
                                                                            ch0.u(b20Var, j113);
                                                                            koVar2 = koVar3;
                                                                        } catch (Throwable th) {
                                                                            th = th;
                                                                            j113 = j113;
                                                                            ch0.u(b20Var, j113);
                                                                            throw th;
                                                                        }
                                                                    } catch (Throwable th2) {
                                                                        th = th2;
                                                                        j113 = j113;
                                                                        try {
                                                                            ((h9d) si1Var.b.a).z(f11, f8);
                                                                            throw th;
                                                                        } catch (Throwable th3) {
                                                                            th = th3;
                                                                            ch0.u(b20Var, j113);
                                                                            throw th;
                                                                        }
                                                                    }
                                                                } catch (Throwable th4) {
                                                                    th = th4;
                                                                    f8 = f12;
                                                                }
                                                            } catch (Throwable th5) {
                                                                th = th5;
                                                                f8 = f12;
                                                                j113 = jL;
                                                            }
                                                        } catch (Throwable th6) {
                                                            th = th6;
                                                            j113 = jL;
                                                        }
                                                    } else {
                                                        koVar2 = koVar3;
                                                        pc4.g0(nw6Var2, koVar2, f11Var, 0.0f, null, 60);
                                                    }
                                                } else {
                                                    koVar2 = koVar3;
                                                    qv2 qv2Var113 = qv2Var111;
                                                    if (qv2Var113 != null) {
                                                        pc4.N0(nw6Var2, koVar2, qv2Var113.a, 0.0f, null, 60);
                                                    }
                                                }
                                                boolean z113 = z112;
                                                if (z113) {
                                                    b20 b20Var2 = si1Var.b;
                                                    long jL2 = b20Var2.L();
                                                    b20Var2.B().i();
                                                    try {
                                                        ((h9d) b20Var2.a).m(koVar2, 1);
                                                        nw6Var2.a();
                                                        ch0.u(b20Var2, jL2);
                                                    } catch (Throwable th7) {
                                                        ch0.u(b20Var2, jL2);
                                                        throw th7;
                                                    }
                                                }
                                                ko koVar4 = koVar;
                                                if (koVar4 == null || (qv2Var112 = qv2Var110) == null) {
                                                    nw6Var = nw6Var2;
                                                } else {
                                                    pc4.N0(nw6Var2, koVar4, qv2Var112.a, 0.0f, null, 60);
                                                }
                                                if (!z113) {
                                                    nw6Var = nw6Var2;
                                                    nw6Var.a();
                                                }
                                                nw6Var = nw6Var2;
                                                return iic.a;
                                            }
                                        });
                                    }
                                };
                                qc5Var.o0(objS4);
                            } else {
                                final kbb kbbVar15 = kbbVar2;
                                final boolean z112 = z8;
                                final qv2 qv2Var110 = qv2Var7;
                                final dz2 dz2Var16 = dz2Var3;
                                final long j113 = j;
                                final aj0 aj0Var16 = aj0Var2;
                                objS4 = new Function1() { // from class: i3b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        cz2 cz2Var;
                                        cz2 cz2Var2;
                                        a61 a61Var = (a61) obj2;
                                        a61Var.getClass();
                                        t3b t3bVar = (t3b) aj0Var16.d;
                                        long jF = a61Var.a.f();
                                        float fC = a61Var.c();
                                        vv6 layoutDirection = a61Var.a.getLayoutDirection();
                                        rn5 rn5Var2 = rn5Var;
                                        final ko koVarF = gmf.f(rn5Var2, t3bVar, jF, fC, layoutDirection, 0.0f);
                                        dz2 dz2Var17 = dz2Var16;
                                        ko koVarA = null;
                                        final n47 n47VarC = dz2Var17 != null ? ppb.c(dz2Var17, a61Var.a.f(), j113) : null;
                                        final qv2 qv2Var111 = qv2Var5;
                                        if (qv2Var111 != null) {
                                            double dC = a61Var.c();
                                            double d8 = d;
                                            ko koVarF2 = gmf.f(rn5Var2.c(d8), t3bVar, a61Var.a.f(), a61Var.c(), a61Var.a.getLayoutDirection(), (float) (dC * d8));
                                            koVarA = oo.a();
                                            koVarA.k(koVarF, koVarF2, 0);
                                        }
                                        final ko koVar = koVarA;
                                        final double d9 = -((dz2Var17 == null || (cz2Var2 = (cz2) jv2.X(dz2Var17.b)) == null) ? 1.0d : cz2Var2.b);
                                        final double d10 = 1.0d - ((dz2Var17 == null || (cz2Var = (cz2) jv2.P(dz2Var17.b)) == null) ? 0.0d : cz2Var.b);
                                        final double dIntBitsToFloat = dz2Var17 != null ? (dz2Var17.a().a - dz2Var17.b().a) * ((double) Float.intBitsToFloat((int) (a61Var.a.f() >> 32))) : 0.0d;
                                        final double dIntBitsToFloat2 = dz2Var17 != null ? ((double) Float.intBitsToFloat((int) (a61Var.a.f() & 4294967295L))) * (dz2Var17.a().b - dz2Var17.b().b) : 0.0d;
                                        final ykb ykbVar = kbbVar15;
                                        final double d11 = d3;
                                        final qv2 qv2Var112 = qv2Var110;
                                        final boolean z113 = z112;
                                        return a61Var.d(new Function1() { // from class: j3b
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj3) throws Throwable {
                                                ko koVar2;
                                                nw6 nw6Var;
                                                qv2 qv2Var113;
                                                long j114;
                                                float f8;
                                                nw6 nw6Var2 = (nw6) obj3;
                                                nw6Var2.getClass();
                                                si1 si1Var = nw6Var2.a;
                                                f11 f11Var = n47VarC;
                                                ko koVar3 = koVarF;
                                                if (f11Var != null) {
                                                    ykb ykbVar2 = ykbVar;
                                                    if (ykbVar2 != null) {
                                                        double dDoubleValue3 = ((Number) ykbVar2.getValue()).doubleValue();
                                                        double d12 = d11;
                                                        double d13 = 0.0d;
                                                        if (d12 > 0.0d) {
                                                            double d14 = dDoubleValue3 % d12;
                                                            if (d14 < 0.0d) {
                                                                d14 += d12;
                                                            }
                                                            d13 = d14 / d12;
                                                        }
                                                        double d15 = d13;
                                                        double d16 = d10;
                                                        double d17 = d9;
                                                        double dE = ksb.e(d16, d17, d15, d17);
                                                        float f9 = (float) (dIntBitsToFloat * dE);
                                                        float f10 = (float) (dIntBitsToFloat2 * dE);
                                                        b20 b20Var = si1Var.b;
                                                        long jL = b20Var.L();
                                                        b20Var.B().i();
                                                        try {
                                                            ((h9d) b20Var.a).m(koVar3, 1);
                                                            ((h9d) si1Var.b.a).z(f9, f10);
                                                            float f11 = -f9;
                                                            float f12 = -f10;
                                                            try {
                                                                j114 = jL;
                                                                try {
                                                                    f8 = f12;
                                                                    try {
                                                                        pc4.F0(nw6Var2, f11Var, (((long) Float.floatToRawIntBits(f11)) << 32) | (((long) Float.floatToRawIntBits(f12)) & 4294967295L), si1Var.f(), 0.0f, null, 0, 120);
                                                                        try {
                                                                            ((h9d) si1Var.b.a).z(f11, f8);
                                                                            ch0.u(b20Var, j114);
                                                                            koVar2 = koVar3;
                                                                        } catch (Throwable th) {
                                                                            th = th;
                                                                            j114 = j114;
                                                                            ch0.u(b20Var, j114);
                                                                            throw th;
                                                                        }
                                                                    } catch (Throwable th2) {
                                                                        th = th2;
                                                                        j114 = j114;
                                                                        try {
                                                                            ((h9d) si1Var.b.a).z(f11, f8);
                                                                            throw th;
                                                                        } catch (Throwable th3) {
                                                                            th = th3;
                                                                            ch0.u(b20Var, j114);
                                                                            throw th;
                                                                        }
                                                                    }
                                                                } catch (Throwable th4) {
                                                                    th = th4;
                                                                    f8 = f12;
                                                                }
                                                            } catch (Throwable th5) {
                                                                th = th5;
                                                                f8 = f12;
                                                                j114 = jL;
                                                            }
                                                        } catch (Throwable th6) {
                                                            th = th6;
                                                            j114 = jL;
                                                        }
                                                    } else {
                                                        koVar2 = koVar3;
                                                        pc4.g0(nw6Var2, koVar2, f11Var, 0.0f, null, 60);
                                                    }
                                                } else {
                                                    koVar2 = koVar3;
                                                    qv2 qv2Var114 = qv2Var112;
                                                    if (qv2Var114 != null) {
                                                        pc4.N0(nw6Var2, koVar2, qv2Var114.a, 0.0f, null, 60);
                                                    }
                                                }
                                                boolean z114 = z113;
                                                if (z114) {
                                                    b20 b20Var2 = si1Var.b;
                                                    long jL2 = b20Var2.L();
                                                    b20Var2.B().i();
                                                    try {
                                                        ((h9d) b20Var2.a).m(koVar2, 1);
                                                        nw6Var2.a();
                                                        ch0.u(b20Var2, jL2);
                                                    } catch (Throwable th7) {
                                                        ch0.u(b20Var2, jL2);
                                                        throw th7;
                                                    }
                                                }
                                                ko koVar4 = koVar;
                                                if (koVar4 == null || (qv2Var113 = qv2Var111) == null) {
                                                    nw6Var = nw6Var2;
                                                } else {
                                                    pc4.N0(nw6Var2, koVar4, qv2Var113.a, 0.0f, null, 60);
                                                }
                                                if (!z114) {
                                                    nw6Var = nw6Var2;
                                                    nw6Var.a();
                                                }
                                                nw6Var = nw6Var2;
                                                return iic.a;
                                            }
                                        });
                                    }
                                };
                                qc5Var.o0(objS4);
                            }
                            i1f.a(qc5Var, modifierE111.e(m8b.c).e(t79Var).e(xye.c(modifier2, (Function1) objS4)).e(modifier3));
                        } else {
                            modifier = modifierB;
                        }
                        d3 = dDoubleValue2;
                        if (z5) {
                            qc5Var.e0(-985995926);
                            dx8VarF = bpf.f(r28Var, qc5Var, 48);
                            z6 = false;
                            qc5Var.q(false);
                        } else {
                            z6 = false;
                            qc5Var.e0(-501082142);
                            qc5Var.q(false);
                            dx8VarF = null;
                        }
                        if (dx8VarF != null) {
                            qc5Var.e0(-985993083);
                            kbb kbbVarA8 = bpf.a(!dx8VarF.b, qc5Var);
                            qc5Var.q(z6);
                            kbbVar = kbbVarA8;
                        } else {
                            qc5Var.e0(-500968062);
                            qc5Var.q(z6);
                            kbbVar = null;
                        }
                        zI2 = qc5Var.i(aj0Var3);
                        objS2 = qc5Var.S();
                        if (zI2) {
                            final int i118 = 0;
                            objS2 = new Function1() { // from class: h3b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    int i119 = i118;
                                    iic iicVar = iic.a;
                                    aj0 aj0Var17 = aj0Var3;
                                    fw9 fw9Var = (fw9) obj2;
                                    fw9Var.getClass();
                                    switch (i119) {
                                        case 0:
                                            Double d8 = (Double) aj0Var17.g;
                                            fw9Var.l((float) (d8 != null ? d8.doubleValue() : 0.0d));
                                            break;
                                        default:
                                            mh8 mh8Var = (mh8) aj0Var17.b;
                                            if (mh8Var != null) {
                                                fw9Var.x((float) (mh8Var.a * ((double) fw9Var.E1.c())));
                                                fw9Var.z((float) (mh8Var.b * ((double) fw9Var.E1.c())));
                                            }
                                            break;
                                    }
                                    return iicVar;
                                }
                            };
                            qc5Var.o0(objS2);
                        } else {
                            final int i119 = 0;
                            objS2 = new Function1() { // from class: h3b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    int i1110 = i119;
                                    iic iicVar = iic.a;
                                    aj0 aj0Var17 = aj0Var3;
                                    fw9 fw9Var = (fw9) obj2;
                                    fw9Var.getClass();
                                    switch (i1110) {
                                        case 0:
                                            Double d8 = (Double) aj0Var17.g;
                                            fw9Var.l((float) (d8 != null ? d8.doubleValue() : 0.0d));
                                            break;
                                        default:
                                            mh8 mh8Var = (mh8) aj0Var17.b;
                                            if (mh8Var != null) {
                                                fw9Var.x((float) (mh8Var.a * ((double) fw9Var.E1.c())));
                                                fw9Var.z((float) (mh8Var.b * ((double) fw9Var.E1.c())));
                                            }
                                            break;
                                    }
                                    return iicVar;
                                }
                            };
                            qc5Var.o0(objS2);
                        }
                        Modifier modifierE112 = w2f.e(r08Var2, (Function1) objS2);
                        zI3 = qc5Var.i(aj0Var3);
                        objS3 = qc5Var.S();
                        if (zI3) {
                            objS3 = new Function1() { // from class: h3b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    int i1110 = i7;
                                    iic iicVar = iic.a;
                                    aj0 aj0Var17 = aj0Var3;
                                    fw9 fw9Var = (fw9) obj2;
                                    fw9Var.getClass();
                                    switch (i1110) {
                                        case 0:
                                            Double d8 = (Double) aj0Var17.g;
                                            fw9Var.l((float) (d8 != null ? d8.doubleValue() : 0.0d));
                                            break;
                                        default:
                                            mh8 mh8Var = (mh8) aj0Var17.b;
                                            if (mh8Var != null) {
                                                fw9Var.x((float) (mh8Var.a * ((double) fw9Var.E1.c())));
                                                fw9Var.z((float) (mh8Var.b * ((double) fw9Var.E1.c())));
                                            }
                                            break;
                                    }
                                    return iicVar;
                                }
                            };
                            qc5Var.o0(objS3);
                        } else {
                            objS3 = new Function1() { // from class: h3b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    int i1110 = i7;
                                    iic iicVar = iic.a;
                                    aj0 aj0Var17 = aj0Var3;
                                    fw9 fw9Var = (fw9) obj2;
                                    fw9Var.getClass();
                                    switch (i1110) {
                                        case 0:
                                            Double d8 = (Double) aj0Var17.g;
                                            fw9Var.l((float) (d8 != null ? d8.doubleValue() : 0.0d));
                                            break;
                                        default:
                                            mh8 mh8Var = (mh8) aj0Var17.b;
                                            if (mh8Var != null) {
                                                fw9Var.x((float) (mh8Var.a * ((double) fw9Var.E1.c())));
                                                fw9Var.z((float) (mh8Var.b * ((double) fw9Var.E1.c())));
                                            }
                                            break;
                                    }
                                    return iicVar;
                                }
                            };
                            qc5Var.o0(objS3);
                        }
                        Modifier modifierE113 = w2f.e(modifierE112, (Function1) objS3);
                        Modifier modifier18 = z80Var.f;
                        r28 r28Var9 = ipb.a;
                        qv2Var5 = qv2Var3;
                        g9cVar2 = g9cVar;
                        r08Var3 = r08Var2;
                        qv2Var6 = qv2Var4;
                        aj0Var = aj0Var3;
                        Modifier modifier19 = modifier;
                        dx8Var = dx8VarF;
                        dz2Var2 = dz2Var;
                        Modifier modifierE114 = modifier18.e(ipb.d(du9Var, nr4Var, g9cVar2, modifier19, null, null, null, null, null, qc5Var, 0, 1008)).e(modifierE113);
                        iOrdinal = ((t3b) aj0Var.d).ordinal();
                        if (iOrdinal != 0) {
                            rn5VarE = in5.b;
                        } else if (iOrdinal != 1) {
                            rn5VarE = jn5.b;
                        } else if (iOrdinal != 2) {
                            rn5VarE = pn5.b;
                        } else if (iOrdinal == 3) {
                            x21.d();
                            return;
                        } else {
                            int i1110 = rn5.a;
                            rn5VarE = ood.e(z80Var.b);
                        }
                        if (dx8Var != null) {
                            kbbVar2 = null;
                        } else {
                            kbbVar2 = null;
                        }
                        bool = (Boolean) aj0Var.e;
                        bool2 = Boolean.TRUE;
                        if (rg6.d(bool, bool2)) {
                            i46 i46Var8 = rd6Var.o;
                            i46Var8.getClass();
                            t79Var = new t79(i46Var8);
                        } else {
                            t79Var = r08Var3;
                        }
                        if (rg6.d((Boolean) aj0Var.f, bool2)) {
                            n89Var = pc6Var.E;
                        } else {
                            n89Var = null;
                        }
                        if (n89Var == null) {
                            qc5Var.e0(-500120025);
                            qc5Var.q(false);
                            aj0Var2 = aj0Var;
                            t79Var = t79Var;
                            dz2Var3 = dz2Var2;
                            modifier3 = r08Var3;
                            modifier2 = modifier3;
                            z7 = false;
                            qv2Var7 = qv2Var6;
                        } else {
                            qc5Var.e0(-500066891);
                            h89 h89VarD8 = adf.d(qc5Var);
                            c9cVar2 = (c9c) g9cVar2.a.get("surfaceScreen");
                            if (c9cVar2 != null) {
                                j = j3;
                                jA = lf5.a(c9cVar2, j);
                            } else {
                                j = j3;
                                jA = qv2.e;
                            }
                            long j114 = jA;
                            if (dz2Var2 != null) {
                                dz2Var3 = dz2Var2;
                                arrayList3 = dz2Var3.b;
                                arrayList4 = new ArrayList(kv2.d(arrayList3, 10));
                                size2 = arrayList3.size();
                                i5 = 0;
                                while (i5 < size2) {
                                    arrayList4.add(new qv2(lf5.a(((cz2) arrayList3.get(i5)).a, j)));
                                    i5++;
                                    size2 = size2;
                                    aj0Var = aj0Var;
                                }
                                aj0Var2 = aj0Var;
                                listM = arrayList4;
                                qv2Var7 = qv2Var6;
                            } else {
                                aj0Var2 = aj0Var;
                                dz2Var3 = dz2Var2;
                                qv2Var7 = qv2Var6;
                                if (qv2Var7 != null) {
                                    j2 = qv2Var7.a;
                                } else {
                                    j2 = qv2.i;
                                }
                                listM = kv2.m(new qv2(j2));
                            }
                            long jD8 = irf.d(j114, listM);
                            modifier2 = r08Var3;
                            Modifier modifierC8 = adf.c(modifier2, n89Var.a, h89VarD8);
                            Float f8 = irf.f(n89Var.b, jD8);
                            modifierC8.getClass();
                            Modifier modifierA8 = k76.a(modifierC8, h89VarD8.a, new ilb(h89VarD8, jD8, f8));
                            z7 = false;
                            qc5Var.q(false);
                            modifier3 = modifierA8;
                        }
                        if (n89Var != null) {
                            j = j3;
                            z8 = true;
                        } else {
                            j = j3;
                            z8 = z7;
                        }
                        rn5Var = rn5VarE;
                        zI4 = qc5Var.i(rn5VarE) | qc5Var.i(aj0Var2) | qc5Var.i(dz2Var3) | qc5Var.f(j) | qc5Var.g(qv2Var5) | qc5Var.c(d) | qc5Var.g(kbbVar2) | qc5Var.c(d3) | qc5Var.g(qv2Var7) | qc5Var.h(z8);
                        objS4 = qc5Var.S();
                        if (zI4) {
                            final kbb kbbVar16 = kbbVar2;
                            final boolean z113 = z8;
                            final qv2 qv2Var111 = qv2Var7;
                            final dz2 dz2Var17 = dz2Var3;
                            final long j115 = j;
                            final aj0 aj0Var17 = aj0Var2;
                            objS4 = new Function1() { // from class: i3b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    cz2 cz2Var;
                                    cz2 cz2Var2;
                                    a61 a61Var = (a61) obj2;
                                    a61Var.getClass();
                                    t3b t3bVar = (t3b) aj0Var17.d;
                                    long jF = a61Var.a.f();
                                    float fC = a61Var.c();
                                    vv6 layoutDirection = a61Var.a.getLayoutDirection();
                                    rn5 rn5Var2 = rn5Var;
                                    final ko koVarF = gmf.f(rn5Var2, t3bVar, jF, fC, layoutDirection, 0.0f);
                                    dz2 dz2Var18 = dz2Var17;
                                    ko koVarA = null;
                                    final n47 n47VarC = dz2Var18 != null ? ppb.c(dz2Var18, a61Var.a.f(), j115) : null;
                                    final qv2 qv2Var112 = qv2Var5;
                                    if (qv2Var112 != null) {
                                        double dC = a61Var.c();
                                        double d8 = d;
                                        ko koVarF2 = gmf.f(rn5Var2.c(d8), t3bVar, a61Var.a.f(), a61Var.c(), a61Var.a.getLayoutDirection(), (float) (dC * d8));
                                        koVarA = oo.a();
                                        koVarA.k(koVarF, koVarF2, 0);
                                    }
                                    final ko koVar = koVarA;
                                    final double d9 = -((dz2Var18 == null || (cz2Var2 = (cz2) jv2.X(dz2Var18.b)) == null) ? 1.0d : cz2Var2.b);
                                    final double d10 = 1.0d - ((dz2Var18 == null || (cz2Var = (cz2) jv2.P(dz2Var18.b)) == null) ? 0.0d : cz2Var.b);
                                    final double dIntBitsToFloat = dz2Var18 != null ? (dz2Var18.a().a - dz2Var18.b().a) * ((double) Float.intBitsToFloat((int) (a61Var.a.f() >> 32))) : 0.0d;
                                    final double dIntBitsToFloat2 = dz2Var18 != null ? ((double) Float.intBitsToFloat((int) (a61Var.a.f() & 4294967295L))) * (dz2Var18.a().b - dz2Var18.b().b) : 0.0d;
                                    final ykb ykbVar = kbbVar16;
                                    final double d11 = d3;
                                    final qv2 qv2Var113 = qv2Var111;
                                    final boolean z114 = z113;
                                    return a61Var.d(new Function1() { // from class: j3b
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj3) throws Throwable {
                                            ko koVar2;
                                            nw6 nw6Var;
                                            qv2 qv2Var114;
                                            long j116;
                                            float f9;
                                            nw6 nw6Var2 = (nw6) obj3;
                                            nw6Var2.getClass();
                                            si1 si1Var = nw6Var2.a;
                                            f11 f11Var = n47VarC;
                                            ko koVar3 = koVarF;
                                            if (f11Var != null) {
                                                ykb ykbVar2 = ykbVar;
                                                if (ykbVar2 != null) {
                                                    double dDoubleValue3 = ((Number) ykbVar2.getValue()).doubleValue();
                                                    double d12 = d11;
                                                    double d13 = 0.0d;
                                                    if (d12 > 0.0d) {
                                                        double d14 = dDoubleValue3 % d12;
                                                        if (d14 < 0.0d) {
                                                            d14 += d12;
                                                        }
                                                        d13 = d14 / d12;
                                                    }
                                                    double d15 = d13;
                                                    double d16 = d10;
                                                    double d17 = d9;
                                                    double dE = ksb.e(d16, d17, d15, d17);
                                                    float f10 = (float) (dIntBitsToFloat * dE);
                                                    float f11 = (float) (dIntBitsToFloat2 * dE);
                                                    b20 b20Var = si1Var.b;
                                                    long jL = b20Var.L();
                                                    b20Var.B().i();
                                                    try {
                                                        ((h9d) b20Var.a).m(koVar3, 1);
                                                        ((h9d) si1Var.b.a).z(f10, f11);
                                                        float f12 = -f10;
                                                        float f13 = -f11;
                                                        try {
                                                            j116 = jL;
                                                            try {
                                                                f9 = f13;
                                                                try {
                                                                    pc4.F0(nw6Var2, f11Var, (((long) Float.floatToRawIntBits(f12)) << 32) | (((long) Float.floatToRawIntBits(f13)) & 4294967295L), si1Var.f(), 0.0f, null, 0, 120);
                                                                    try {
                                                                        ((h9d) si1Var.b.a).z(f12, f9);
                                                                        ch0.u(b20Var, j116);
                                                                        koVar2 = koVar3;
                                                                    } catch (Throwable th) {
                                                                        th = th;
                                                                        j116 = j116;
                                                                        ch0.u(b20Var, j116);
                                                                        throw th;
                                                                    }
                                                                } catch (Throwable th2) {
                                                                    th = th2;
                                                                    j116 = j116;
                                                                    try {
                                                                        ((h9d) si1Var.b.a).z(f12, f9);
                                                                        throw th;
                                                                    } catch (Throwable th3) {
                                                                        th = th3;
                                                                        ch0.u(b20Var, j116);
                                                                        throw th;
                                                                    }
                                                                }
                                                            } catch (Throwable th4) {
                                                                th = th4;
                                                                f9 = f13;
                                                            }
                                                        } catch (Throwable th5) {
                                                            th = th5;
                                                            f9 = f13;
                                                            j116 = jL;
                                                        }
                                                    } catch (Throwable th6) {
                                                        th = th6;
                                                        j116 = jL;
                                                    }
                                                } else {
                                                    koVar2 = koVar3;
                                                    pc4.g0(nw6Var2, koVar2, f11Var, 0.0f, null, 60);
                                                }
                                            } else {
                                                koVar2 = koVar3;
                                                qv2 qv2Var115 = qv2Var113;
                                                if (qv2Var115 != null) {
                                                    pc4.N0(nw6Var2, koVar2, qv2Var115.a, 0.0f, null, 60);
                                                }
                                            }
                                            boolean z115 = z114;
                                            if (z115) {
                                                b20 b20Var2 = si1Var.b;
                                                long jL2 = b20Var2.L();
                                                b20Var2.B().i();
                                                try {
                                                    ((h9d) b20Var2.a).m(koVar2, 1);
                                                    nw6Var2.a();
                                                    ch0.u(b20Var2, jL2);
                                                } catch (Throwable th7) {
                                                    ch0.u(b20Var2, jL2);
                                                    throw th7;
                                                }
                                            }
                                            ko koVar4 = koVar;
                                            if (koVar4 == null || (qv2Var114 = qv2Var112) == null) {
                                                nw6Var = nw6Var2;
                                            } else {
                                                pc4.N0(nw6Var2, koVar4, qv2Var114.a, 0.0f, null, 60);
                                            }
                                            if (!z115) {
                                                nw6Var = nw6Var2;
                                                nw6Var.a();
                                            }
                                            nw6Var = nw6Var2;
                                            return iic.a;
                                        }
                                    });
                                }
                            };
                            qc5Var.o0(objS4);
                        } else {
                            final kbb kbbVar17 = kbbVar2;
                            final boolean z114 = z8;
                            final qv2 qv2Var112 = qv2Var7;
                            final dz2 dz2Var18 = dz2Var3;
                            final long j116 = j;
                            final aj0 aj0Var18 = aj0Var2;
                            objS4 = new Function1() { // from class: i3b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    cz2 cz2Var;
                                    cz2 cz2Var2;
                                    a61 a61Var = (a61) obj2;
                                    a61Var.getClass();
                                    t3b t3bVar = (t3b) aj0Var18.d;
                                    long jF = a61Var.a.f();
                                    float fC = a61Var.c();
                                    vv6 layoutDirection = a61Var.a.getLayoutDirection();
                                    rn5 rn5Var2 = rn5Var;
                                    final ko koVarF = gmf.f(rn5Var2, t3bVar, jF, fC, layoutDirection, 0.0f);
                                    dz2 dz2Var19 = dz2Var18;
                                    ko koVarA = null;
                                    final n47 n47VarC = dz2Var19 != null ? ppb.c(dz2Var19, a61Var.a.f(), j116) : null;
                                    final qv2 qv2Var113 = qv2Var5;
                                    if (qv2Var113 != null) {
                                        double dC = a61Var.c();
                                        double d8 = d;
                                        ko koVarF2 = gmf.f(rn5Var2.c(d8), t3bVar, a61Var.a.f(), a61Var.c(), a61Var.a.getLayoutDirection(), (float) (dC * d8));
                                        koVarA = oo.a();
                                        koVarA.k(koVarF, koVarF2, 0);
                                    }
                                    final ko koVar = koVarA;
                                    final double d9 = -((dz2Var19 == null || (cz2Var2 = (cz2) jv2.X(dz2Var19.b)) == null) ? 1.0d : cz2Var2.b);
                                    final double d10 = 1.0d - ((dz2Var19 == null || (cz2Var = (cz2) jv2.P(dz2Var19.b)) == null) ? 0.0d : cz2Var.b);
                                    final double dIntBitsToFloat = dz2Var19 != null ? (dz2Var19.a().a - dz2Var19.b().a) * ((double) Float.intBitsToFloat((int) (a61Var.a.f() >> 32))) : 0.0d;
                                    final double dIntBitsToFloat2 = dz2Var19 != null ? ((double) Float.intBitsToFloat((int) (a61Var.a.f() & 4294967295L))) * (dz2Var19.a().b - dz2Var19.b().b) : 0.0d;
                                    final ykb ykbVar = kbbVar17;
                                    final double d11 = d3;
                                    final qv2 qv2Var114 = qv2Var112;
                                    final boolean z115 = z114;
                                    return a61Var.d(new Function1() { // from class: j3b
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj3) throws Throwable {
                                            ko koVar2;
                                            nw6 nw6Var;
                                            qv2 qv2Var115;
                                            long j117;
                                            float f9;
                                            nw6 nw6Var2 = (nw6) obj3;
                                            nw6Var2.getClass();
                                            si1 si1Var = nw6Var2.a;
                                            f11 f11Var = n47VarC;
                                            ko koVar3 = koVarF;
                                            if (f11Var != null) {
                                                ykb ykbVar2 = ykbVar;
                                                if (ykbVar2 != null) {
                                                    double dDoubleValue3 = ((Number) ykbVar2.getValue()).doubleValue();
                                                    double d12 = d11;
                                                    double d13 = 0.0d;
                                                    if (d12 > 0.0d) {
                                                        double d14 = dDoubleValue3 % d12;
                                                        if (d14 < 0.0d) {
                                                            d14 += d12;
                                                        }
                                                        d13 = d14 / d12;
                                                    }
                                                    double d15 = d13;
                                                    double d16 = d10;
                                                    double d17 = d9;
                                                    double dE = ksb.e(d16, d17, d15, d17);
                                                    float f10 = (float) (dIntBitsToFloat * dE);
                                                    float f11 = (float) (dIntBitsToFloat2 * dE);
                                                    b20 b20Var = si1Var.b;
                                                    long jL = b20Var.L();
                                                    b20Var.B().i();
                                                    try {
                                                        ((h9d) b20Var.a).m(koVar3, 1);
                                                        ((h9d) si1Var.b.a).z(f10, f11);
                                                        float f12 = -f10;
                                                        float f13 = -f11;
                                                        try {
                                                            j117 = jL;
                                                            try {
                                                                f9 = f13;
                                                                try {
                                                                    pc4.F0(nw6Var2, f11Var, (((long) Float.floatToRawIntBits(f12)) << 32) | (((long) Float.floatToRawIntBits(f13)) & 4294967295L), si1Var.f(), 0.0f, null, 0, 120);
                                                                    try {
                                                                        ((h9d) si1Var.b.a).z(f12, f9);
                                                                        ch0.u(b20Var, j117);
                                                                        koVar2 = koVar3;
                                                                    } catch (Throwable th) {
                                                                        th = th;
                                                                        j117 = j117;
                                                                        ch0.u(b20Var, j117);
                                                                        throw th;
                                                                    }
                                                                } catch (Throwable th2) {
                                                                    th = th2;
                                                                    j117 = j117;
                                                                    try {
                                                                        ((h9d) si1Var.b.a).z(f12, f9);
                                                                        throw th;
                                                                    } catch (Throwable th3) {
                                                                        th = th3;
                                                                        ch0.u(b20Var, j117);
                                                                        throw th;
                                                                    }
                                                                }
                                                            } catch (Throwable th4) {
                                                                th = th4;
                                                                f9 = f13;
                                                            }
                                                        } catch (Throwable th5) {
                                                            th = th5;
                                                            f9 = f13;
                                                            j117 = jL;
                                                        }
                                                    } catch (Throwable th6) {
                                                        th = th6;
                                                        j117 = jL;
                                                    }
                                                } else {
                                                    koVar2 = koVar3;
                                                    pc4.g0(nw6Var2, koVar2, f11Var, 0.0f, null, 60);
                                                }
                                            } else {
                                                koVar2 = koVar3;
                                                qv2 qv2Var116 = qv2Var114;
                                                if (qv2Var116 != null) {
                                                    pc4.N0(nw6Var2, koVar2, qv2Var116.a, 0.0f, null, 60);
                                                }
                                            }
                                            boolean z116 = z115;
                                            if (z116) {
                                                b20 b20Var2 = si1Var.b;
                                                long jL2 = b20Var2.L();
                                                b20Var2.B().i();
                                                try {
                                                    ((h9d) b20Var2.a).m(koVar2, 1);
                                                    nw6Var2.a();
                                                    ch0.u(b20Var2, jL2);
                                                } catch (Throwable th7) {
                                                    ch0.u(b20Var2, jL2);
                                                    throw th7;
                                                }
                                            }
                                            ko koVar4 = koVar;
                                            if (koVar4 == null || (qv2Var115 = qv2Var113) == null) {
                                                nw6Var = nw6Var2;
                                            } else {
                                                pc4.N0(nw6Var2, koVar4, qv2Var115.a, 0.0f, null, 60);
                                            }
                                            if (!z116) {
                                                nw6Var = nw6Var2;
                                                nw6Var.a();
                                            }
                                            nw6Var = nw6Var2;
                                            return iic.a;
                                        }
                                    });
                                }
                            };
                            qc5Var.o0(objS4);
                        }
                        i1f.a(qc5Var, modifierE114.e(m8b.c).e(t79Var).e(xye.c(modifier2, (Function1) objS4)).e(modifier3));
                    }
                    z2 = true;
                    list = (List) iz2Var.i.get("tap");
                    r08Var = r08.b;
                    j48 j48Var3 = s43.a;
                    if (z) {
                        qc5Var.e0(-986013501);
                        qc5Var.q(false);
                        r08Var2 = r08Var;
                    } else {
                        if (list != null) {
                            qc5Var.e0(-986011170);
                            pn5 pn5Var3 = pn5.b;
                            if ((i6 & 14) != 4) {
                                z3 = true;
                            } else {
                                z3 = true;
                            }
                            zI = z3 | qc5Var.i(list);
                            objS = qc5Var.S();
                            if (zI) {
                                objS = new x26(z80Var, list, 2);
                                qc5Var.o0(objS);
                            } else {
                                objS = new x26(z80Var, list, 2);
                                qc5Var.o0(objS);
                            }
                            Modifier modifierF3 = ppb.f(r08Var, pn5Var3, true, false, null, 0.0d, null, null, false, (ma5) objS, 480);
                            r08Var2 = r08Var;
                            qc5Var.q(false);
                            modifierB = modifierF3;
                        } else {
                            r08Var2 = r08Var;
                            if (z2) {
                                qc5Var.e0(-986005046);
                                qc5Var.q(false);
                                modifierB = ppb.b(r08Var2);
                            } else {
                                qc5Var.e0(-986003901);
                                qc5Var.q(false);
                            }
                        }
                        if (dz2Var == null) {
                            z4 = false;
                        } else {
                            z4 = false;
                        }
                        z5 = z4;
                        r28Var = (r28) rd6Var.d.a.get("gradient-sweep");
                        if (r28Var != null) {
                            modifier = modifierB;
                            Double d8 = (Double) r28Var.c.get("period");
                            if (d8 != null) {
                            }
                            d3 = dDoubleValue2;
                            if (z5) {
                                qc5Var.e0(-985995926);
                                dx8VarF = bpf.f(r28Var, qc5Var, 48);
                                z6 = false;
                                qc5Var.q(false);
                            } else {
                                z6 = false;
                                qc5Var.e0(-501082142);
                                qc5Var.q(false);
                                dx8VarF = null;
                            }
                            if (dx8VarF != null) {
                                qc5Var.e0(-985993083);
                                kbb kbbVarA9 = bpf.a(!dx8VarF.b, qc5Var);
                                qc5Var.q(z6);
                                kbbVar = kbbVarA9;
                            } else {
                                qc5Var.e0(-500968062);
                                qc5Var.q(z6);
                                kbbVar = null;
                            }
                            zI2 = qc5Var.i(aj0Var3);
                            objS2 = qc5Var.S();
                            if (zI2) {
                                final int i1111 = 0;
                                objS2 = new Function1() { // from class: h3b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        int i1112 = i1111;
                                        iic iicVar = iic.a;
                                        aj0 aj0Var19 = aj0Var3;
                                        fw9 fw9Var = (fw9) obj2;
                                        fw9Var.getClass();
                                        switch (i1112) {
                                            case 0:
                                                Double d9 = (Double) aj0Var19.g;
                                                fw9Var.l((float) (d9 != null ? d9.doubleValue() : 0.0d));
                                                break;
                                            default:
                                                mh8 mh8Var = (mh8) aj0Var19.b;
                                                if (mh8Var != null) {
                                                    fw9Var.x((float) (mh8Var.a * ((double) fw9Var.E1.c())));
                                                    fw9Var.z((float) (mh8Var.b * ((double) fw9Var.E1.c())));
                                                }
                                                break;
                                        }
                                        return iicVar;
                                    }
                                };
                                qc5Var.o0(objS2);
                            } else {
                                final int i1112 = 0;
                                objS2 = new Function1() { // from class: h3b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        int i1113 = i1112;
                                        iic iicVar = iic.a;
                                        aj0 aj0Var19 = aj0Var3;
                                        fw9 fw9Var = (fw9) obj2;
                                        fw9Var.getClass();
                                        switch (i1113) {
                                            case 0:
                                                Double d9 = (Double) aj0Var19.g;
                                                fw9Var.l((float) (d9 != null ? d9.doubleValue() : 0.0d));
                                                break;
                                            default:
                                                mh8 mh8Var = (mh8) aj0Var19.b;
                                                if (mh8Var != null) {
                                                    fw9Var.x((float) (mh8Var.a * ((double) fw9Var.E1.c())));
                                                    fw9Var.z((float) (mh8Var.b * ((double) fw9Var.E1.c())));
                                                }
                                                break;
                                        }
                                        return iicVar;
                                    }
                                };
                                qc5Var.o0(objS2);
                            }
                            Modifier modifierE115 = w2f.e(r08Var2, (Function1) objS2);
                            zI3 = qc5Var.i(aj0Var3);
                            objS3 = qc5Var.S();
                            if (zI3) {
                                objS3 = new Function1() { // from class: h3b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        int i1113 = i7;
                                        iic iicVar = iic.a;
                                        aj0 aj0Var19 = aj0Var3;
                                        fw9 fw9Var = (fw9) obj2;
                                        fw9Var.getClass();
                                        switch (i1113) {
                                            case 0:
                                                Double d9 = (Double) aj0Var19.g;
                                                fw9Var.l((float) (d9 != null ? d9.doubleValue() : 0.0d));
                                                break;
                                            default:
                                                mh8 mh8Var = (mh8) aj0Var19.b;
                                                if (mh8Var != null) {
                                                    fw9Var.x((float) (mh8Var.a * ((double) fw9Var.E1.c())));
                                                    fw9Var.z((float) (mh8Var.b * ((double) fw9Var.E1.c())));
                                                }
                                                break;
                                        }
                                        return iicVar;
                                    }
                                };
                                qc5Var.o0(objS3);
                            } else {
                                objS3 = new Function1() { // from class: h3b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        int i1113 = i7;
                                        iic iicVar = iic.a;
                                        aj0 aj0Var19 = aj0Var3;
                                        fw9 fw9Var = (fw9) obj2;
                                        fw9Var.getClass();
                                        switch (i1113) {
                                            case 0:
                                                Double d9 = (Double) aj0Var19.g;
                                                fw9Var.l((float) (d9 != null ? d9.doubleValue() : 0.0d));
                                                break;
                                            default:
                                                mh8 mh8Var = (mh8) aj0Var19.b;
                                                if (mh8Var != null) {
                                                    fw9Var.x((float) (mh8Var.a * ((double) fw9Var.E1.c())));
                                                    fw9Var.z((float) (mh8Var.b * ((double) fw9Var.E1.c())));
                                                }
                                                break;
                                        }
                                        return iicVar;
                                    }
                                };
                                qc5Var.o0(objS3);
                            }
                            Modifier modifierE116 = w2f.e(modifierE115, (Function1) objS3);
                            Modifier modifier110 = z80Var.f;
                            r28 r28Var10 = ipb.a;
                            qv2Var5 = qv2Var3;
                            g9cVar2 = g9cVar;
                            r08Var3 = r08Var2;
                            qv2Var6 = qv2Var4;
                            aj0Var = aj0Var3;
                            Modifier modifier111 = modifier;
                            dx8Var = dx8VarF;
                            dz2Var2 = dz2Var;
                            Modifier modifierE117 = modifier110.e(ipb.d(du9Var, nr4Var, g9cVar2, modifier111, null, null, null, null, null, qc5Var, 0, 1008)).e(modifierE116);
                            iOrdinal = ((t3b) aj0Var.d).ordinal();
                            if (iOrdinal != 0) {
                                rn5VarE = in5.b;
                            } else if (iOrdinal != 1) {
                                rn5VarE = jn5.b;
                            } else if (iOrdinal != 2) {
                                rn5VarE = pn5.b;
                            } else if (iOrdinal == 3) {
                                x21.d();
                                return;
                            } else {
                                int i1113 = rn5.a;
                                rn5VarE = ood.e(z80Var.b);
                            }
                            if (dx8Var != null) {
                                kbbVar2 = null;
                            } else {
                                kbbVar2 = null;
                            }
                            bool = (Boolean) aj0Var.e;
                            bool2 = Boolean.TRUE;
                            if (rg6.d(bool, bool2)) {
                                i46 i46Var9 = rd6Var.o;
                                i46Var9.getClass();
                                t79Var = new t79(i46Var9);
                            } else {
                                t79Var = r08Var3;
                            }
                            if (rg6.d((Boolean) aj0Var.f, bool2)) {
                                n89Var = pc6Var.E;
                            } else {
                                n89Var = null;
                            }
                            if (n89Var == null) {
                                qc5Var.e0(-500120025);
                                qc5Var.q(false);
                                aj0Var2 = aj0Var;
                                t79Var = t79Var;
                                dz2Var3 = dz2Var2;
                                modifier3 = r08Var3;
                                modifier2 = modifier3;
                                z7 = false;
                                qv2Var7 = qv2Var6;
                            } else {
                                qc5Var.e0(-500066891);
                                h89 h89VarD9 = adf.d(qc5Var);
                                c9cVar2 = (c9c) g9cVar2.a.get("surfaceScreen");
                                if (c9cVar2 != null) {
                                    j = j3;
                                    jA = lf5.a(c9cVar2, j);
                                } else {
                                    j = j3;
                                    jA = qv2.e;
                                }
                                long j117 = jA;
                                if (dz2Var2 != null) {
                                    dz2Var3 = dz2Var2;
                                    arrayList3 = dz2Var3.b;
                                    arrayList4 = new ArrayList(kv2.d(arrayList3, 10));
                                    size2 = arrayList3.size();
                                    i5 = 0;
                                    while (i5 < size2) {
                                        arrayList4.add(new qv2(lf5.a(((cz2) arrayList3.get(i5)).a, j)));
                                        i5++;
                                        size2 = size2;
                                        aj0Var = aj0Var;
                                    }
                                    aj0Var2 = aj0Var;
                                    listM = arrayList4;
                                    qv2Var7 = qv2Var6;
                                } else {
                                    aj0Var2 = aj0Var;
                                    dz2Var3 = dz2Var2;
                                    qv2Var7 = qv2Var6;
                                    if (qv2Var7 != null) {
                                        j2 = qv2Var7.a;
                                    } else {
                                        j2 = qv2.i;
                                    }
                                    listM = kv2.m(new qv2(j2));
                                }
                                long jD9 = irf.d(j117, listM);
                                modifier2 = r08Var3;
                                Modifier modifierC9 = adf.c(modifier2, n89Var.a, h89VarD9);
                                Float f9 = irf.f(n89Var.b, jD9);
                                modifierC9.getClass();
                                Modifier modifierA9 = k76.a(modifierC9, h89VarD9.a, new ilb(h89VarD9, jD9, f9));
                                z7 = false;
                                qc5Var.q(false);
                                modifier3 = modifierA9;
                            }
                            if (n89Var != null) {
                                j = j3;
                                z8 = true;
                            } else {
                                j = j3;
                                z8 = z7;
                            }
                            rn5Var = rn5VarE;
                            zI4 = qc5Var.i(rn5VarE) | qc5Var.i(aj0Var2) | qc5Var.i(dz2Var3) | qc5Var.f(j) | qc5Var.g(qv2Var5) | qc5Var.c(d) | qc5Var.g(kbbVar2) | qc5Var.c(d3) | qc5Var.g(qv2Var7) | qc5Var.h(z8);
                            objS4 = qc5Var.S();
                            if (zI4) {
                                final kbb kbbVar18 = kbbVar2;
                                final boolean z115 = z8;
                                final qv2 qv2Var113 = qv2Var7;
                                final dz2 dz2Var19 = dz2Var3;
                                final long j118 = j;
                                final aj0 aj0Var19 = aj0Var2;
                                objS4 = new Function1() { // from class: i3b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        cz2 cz2Var;
                                        cz2 cz2Var2;
                                        a61 a61Var = (a61) obj2;
                                        a61Var.getClass();
                                        t3b t3bVar = (t3b) aj0Var19.d;
                                        long jF = a61Var.a.f();
                                        float fC = a61Var.c();
                                        vv6 layoutDirection = a61Var.a.getLayoutDirection();
                                        rn5 rn5Var2 = rn5Var;
                                        final ko koVarF = gmf.f(rn5Var2, t3bVar, jF, fC, layoutDirection, 0.0f);
                                        dz2 dz2Var110 = dz2Var19;
                                        ko koVarA = null;
                                        final n47 n47VarC = dz2Var110 != null ? ppb.c(dz2Var110, a61Var.a.f(), j118) : null;
                                        final qv2 qv2Var114 = qv2Var5;
                                        if (qv2Var114 != null) {
                                            double dC = a61Var.c();
                                            double d9 = d;
                                            ko koVarF2 = gmf.f(rn5Var2.c(d9), t3bVar, a61Var.a.f(), a61Var.c(), a61Var.a.getLayoutDirection(), (float) (dC * d9));
                                            koVarA = oo.a();
                                            koVarA.k(koVarF, koVarF2, 0);
                                        }
                                        final ko koVar = koVarA;
                                        final double d10 = -((dz2Var110 == null || (cz2Var2 = (cz2) jv2.X(dz2Var110.b)) == null) ? 1.0d : cz2Var2.b);
                                        final double d11 = 1.0d - ((dz2Var110 == null || (cz2Var = (cz2) jv2.P(dz2Var110.b)) == null) ? 0.0d : cz2Var.b);
                                        final double dIntBitsToFloat = dz2Var110 != null ? (dz2Var110.a().a - dz2Var110.b().a) * ((double) Float.intBitsToFloat((int) (a61Var.a.f() >> 32))) : 0.0d;
                                        final double dIntBitsToFloat2 = dz2Var110 != null ? ((double) Float.intBitsToFloat((int) (a61Var.a.f() & 4294967295L))) * (dz2Var110.a().b - dz2Var110.b().b) : 0.0d;
                                        final ykb ykbVar = kbbVar18;
                                        final double d12 = d3;
                                        final qv2 qv2Var115 = qv2Var113;
                                        final boolean z116 = z115;
                                        return a61Var.d(new Function1() { // from class: j3b
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj3) throws Throwable {
                                                ko koVar2;
                                                nw6 nw6Var;
                                                qv2 qv2Var116;
                                                long j119;
                                                float f10;
                                                nw6 nw6Var2 = (nw6) obj3;
                                                nw6Var2.getClass();
                                                si1 si1Var = nw6Var2.a;
                                                f11 f11Var = n47VarC;
                                                ko koVar3 = koVarF;
                                                if (f11Var != null) {
                                                    ykb ykbVar2 = ykbVar;
                                                    if (ykbVar2 != null) {
                                                        double dDoubleValue3 = ((Number) ykbVar2.getValue()).doubleValue();
                                                        double d13 = d12;
                                                        double d14 = 0.0d;
                                                        if (d13 > 0.0d) {
                                                            double d15 = dDoubleValue3 % d13;
                                                            if (d15 < 0.0d) {
                                                                d15 += d13;
                                                            }
                                                            d14 = d15 / d13;
                                                        }
                                                        double d16 = d14;
                                                        double d17 = d11;
                                                        double d18 = d10;
                                                        double dE = ksb.e(d17, d18, d16, d18);
                                                        float f11 = (float) (dIntBitsToFloat * dE);
                                                        float f12 = (float) (dIntBitsToFloat2 * dE);
                                                        b20 b20Var = si1Var.b;
                                                        long jL = b20Var.L();
                                                        b20Var.B().i();
                                                        try {
                                                            ((h9d) b20Var.a).m(koVar3, 1);
                                                            ((h9d) si1Var.b.a).z(f11, f12);
                                                            float f13 = -f11;
                                                            float f14 = -f12;
                                                            try {
                                                                j119 = jL;
                                                                try {
                                                                    f10 = f14;
                                                                    try {
                                                                        pc4.F0(nw6Var2, f11Var, (((long) Float.floatToRawIntBits(f13)) << 32) | (((long) Float.floatToRawIntBits(f14)) & 4294967295L), si1Var.f(), 0.0f, null, 0, 120);
                                                                        try {
                                                                            ((h9d) si1Var.b.a).z(f13, f10);
                                                                            ch0.u(b20Var, j119);
                                                                            koVar2 = koVar3;
                                                                        } catch (Throwable th) {
                                                                            th = th;
                                                                            j119 = j119;
                                                                            ch0.u(b20Var, j119);
                                                                            throw th;
                                                                        }
                                                                    } catch (Throwable th2) {
                                                                        th = th2;
                                                                        j119 = j119;
                                                                        try {
                                                                            ((h9d) si1Var.b.a).z(f13, f10);
                                                                            throw th;
                                                                        } catch (Throwable th3) {
                                                                            th = th3;
                                                                            ch0.u(b20Var, j119);
                                                                            throw th;
                                                                        }
                                                                    }
                                                                } catch (Throwable th4) {
                                                                    th = th4;
                                                                    f10 = f14;
                                                                }
                                                            } catch (Throwable th5) {
                                                                th = th5;
                                                                f10 = f14;
                                                                j119 = jL;
                                                            }
                                                        } catch (Throwable th6) {
                                                            th = th6;
                                                            j119 = jL;
                                                        }
                                                    } else {
                                                        koVar2 = koVar3;
                                                        pc4.g0(nw6Var2, koVar2, f11Var, 0.0f, null, 60);
                                                    }
                                                } else {
                                                    koVar2 = koVar3;
                                                    qv2 qv2Var117 = qv2Var115;
                                                    if (qv2Var117 != null) {
                                                        pc4.N0(nw6Var2, koVar2, qv2Var117.a, 0.0f, null, 60);
                                                    }
                                                }
                                                boolean z117 = z116;
                                                if (z117) {
                                                    b20 b20Var2 = si1Var.b;
                                                    long jL2 = b20Var2.L();
                                                    b20Var2.B().i();
                                                    try {
                                                        ((h9d) b20Var2.a).m(koVar2, 1);
                                                        nw6Var2.a();
                                                        ch0.u(b20Var2, jL2);
                                                    } catch (Throwable th7) {
                                                        ch0.u(b20Var2, jL2);
                                                        throw th7;
                                                    }
                                                }
                                                ko koVar4 = koVar;
                                                if (koVar4 == null || (qv2Var116 = qv2Var114) == null) {
                                                    nw6Var = nw6Var2;
                                                } else {
                                                    pc4.N0(nw6Var2, koVar4, qv2Var116.a, 0.0f, null, 60);
                                                }
                                                if (!z117) {
                                                    nw6Var = nw6Var2;
                                                    nw6Var.a();
                                                }
                                                nw6Var = nw6Var2;
                                                return iic.a;
                                            }
                                        });
                                    }
                                };
                                qc5Var.o0(objS4);
                            } else {
                                final kbb kbbVar19 = kbbVar2;
                                final boolean z116 = z8;
                                final qv2 qv2Var114 = qv2Var7;
                                final dz2 dz2Var110 = dz2Var3;
                                final long j119 = j;
                                final aj0 aj0Var110 = aj0Var2;
                                objS4 = new Function1() { // from class: i3b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        cz2 cz2Var;
                                        cz2 cz2Var2;
                                        a61 a61Var = (a61) obj2;
                                        a61Var.getClass();
                                        t3b t3bVar = (t3b) aj0Var110.d;
                                        long jF = a61Var.a.f();
                                        float fC = a61Var.c();
                                        vv6 layoutDirection = a61Var.a.getLayoutDirection();
                                        rn5 rn5Var2 = rn5Var;
                                        final ko koVarF = gmf.f(rn5Var2, t3bVar, jF, fC, layoutDirection, 0.0f);
                                        dz2 dz2Var111 = dz2Var110;
                                        ko koVarA = null;
                                        final n47 n47VarC = dz2Var111 != null ? ppb.c(dz2Var111, a61Var.a.f(), j119) : null;
                                        final qv2 qv2Var115 = qv2Var5;
                                        if (qv2Var115 != null) {
                                            double dC = a61Var.c();
                                            double d9 = d;
                                            ko koVarF2 = gmf.f(rn5Var2.c(d9), t3bVar, a61Var.a.f(), a61Var.c(), a61Var.a.getLayoutDirection(), (float) (dC * d9));
                                            koVarA = oo.a();
                                            koVarA.k(koVarF, koVarF2, 0);
                                        }
                                        final ko koVar = koVarA;
                                        final double d10 = -((dz2Var111 == null || (cz2Var2 = (cz2) jv2.X(dz2Var111.b)) == null) ? 1.0d : cz2Var2.b);
                                        final double d11 = 1.0d - ((dz2Var111 == null || (cz2Var = (cz2) jv2.P(dz2Var111.b)) == null) ? 0.0d : cz2Var.b);
                                        final double dIntBitsToFloat = dz2Var111 != null ? (dz2Var111.a().a - dz2Var111.b().a) * ((double) Float.intBitsToFloat((int) (a61Var.a.f() >> 32))) : 0.0d;
                                        final double dIntBitsToFloat2 = dz2Var111 != null ? ((double) Float.intBitsToFloat((int) (a61Var.a.f() & 4294967295L))) * (dz2Var111.a().b - dz2Var111.b().b) : 0.0d;
                                        final ykb ykbVar = kbbVar19;
                                        final double d12 = d3;
                                        final qv2 qv2Var116 = qv2Var114;
                                        final boolean z117 = z116;
                                        return a61Var.d(new Function1() { // from class: j3b
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj3) throws Throwable {
                                                ko koVar2;
                                                nw6 nw6Var;
                                                qv2 qv2Var117;
                                                long j1110;
                                                float f10;
                                                nw6 nw6Var2 = (nw6) obj3;
                                                nw6Var2.getClass();
                                                si1 si1Var = nw6Var2.a;
                                                f11 f11Var = n47VarC;
                                                ko koVar3 = koVarF;
                                                if (f11Var != null) {
                                                    ykb ykbVar2 = ykbVar;
                                                    if (ykbVar2 != null) {
                                                        double dDoubleValue3 = ((Number) ykbVar2.getValue()).doubleValue();
                                                        double d13 = d12;
                                                        double d14 = 0.0d;
                                                        if (d13 > 0.0d) {
                                                            double d15 = dDoubleValue3 % d13;
                                                            if (d15 < 0.0d) {
                                                                d15 += d13;
                                                            }
                                                            d14 = d15 / d13;
                                                        }
                                                        double d16 = d14;
                                                        double d17 = d11;
                                                        double d18 = d10;
                                                        double dE = ksb.e(d17, d18, d16, d18);
                                                        float f11 = (float) (dIntBitsToFloat * dE);
                                                        float f12 = (float) (dIntBitsToFloat2 * dE);
                                                        b20 b20Var = si1Var.b;
                                                        long jL = b20Var.L();
                                                        b20Var.B().i();
                                                        try {
                                                            ((h9d) b20Var.a).m(koVar3, 1);
                                                            ((h9d) si1Var.b.a).z(f11, f12);
                                                            float f13 = -f11;
                                                            float f14 = -f12;
                                                            try {
                                                                j1110 = jL;
                                                                try {
                                                                    f10 = f14;
                                                                    try {
                                                                        pc4.F0(nw6Var2, f11Var, (((long) Float.floatToRawIntBits(f13)) << 32) | (((long) Float.floatToRawIntBits(f14)) & 4294967295L), si1Var.f(), 0.0f, null, 0, 120);
                                                                        try {
                                                                            ((h9d) si1Var.b.a).z(f13, f10);
                                                                            ch0.u(b20Var, j1110);
                                                                            koVar2 = koVar3;
                                                                        } catch (Throwable th) {
                                                                            th = th;
                                                                            j1110 = j1110;
                                                                            ch0.u(b20Var, j1110);
                                                                            throw th;
                                                                        }
                                                                    } catch (Throwable th2) {
                                                                        th = th2;
                                                                        j1110 = j1110;
                                                                        try {
                                                                            ((h9d) si1Var.b.a).z(f13, f10);
                                                                            throw th;
                                                                        } catch (Throwable th3) {
                                                                            th = th3;
                                                                            ch0.u(b20Var, j1110);
                                                                            throw th;
                                                                        }
                                                                    }
                                                                } catch (Throwable th4) {
                                                                    th = th4;
                                                                    f10 = f14;
                                                                }
                                                            } catch (Throwable th5) {
                                                                th = th5;
                                                                f10 = f14;
                                                                j1110 = jL;
                                                            }
                                                        } catch (Throwable th6) {
                                                            th = th6;
                                                            j1110 = jL;
                                                        }
                                                    } else {
                                                        koVar2 = koVar3;
                                                        pc4.g0(nw6Var2, koVar2, f11Var, 0.0f, null, 60);
                                                    }
                                                } else {
                                                    koVar2 = koVar3;
                                                    qv2 qv2Var118 = qv2Var116;
                                                    if (qv2Var118 != null) {
                                                        pc4.N0(nw6Var2, koVar2, qv2Var118.a, 0.0f, null, 60);
                                                    }
                                                }
                                                boolean z118 = z117;
                                                if (z118) {
                                                    b20 b20Var2 = si1Var.b;
                                                    long jL2 = b20Var2.L();
                                                    b20Var2.B().i();
                                                    try {
                                                        ((h9d) b20Var2.a).m(koVar2, 1);
                                                        nw6Var2.a();
                                                        ch0.u(b20Var2, jL2);
                                                    } catch (Throwable th7) {
                                                        ch0.u(b20Var2, jL2);
                                                        throw th7;
                                                    }
                                                }
                                                ko koVar4 = koVar;
                                                if (koVar4 == null || (qv2Var117 = qv2Var115) == null) {
                                                    nw6Var = nw6Var2;
                                                } else {
                                                    pc4.N0(nw6Var2, koVar4, qv2Var117.a, 0.0f, null, 60);
                                                }
                                                if (!z118) {
                                                    nw6Var = nw6Var2;
                                                    nw6Var.a();
                                                }
                                                nw6Var = nw6Var2;
                                                return iic.a;
                                            }
                                        });
                                    }
                                };
                                qc5Var.o0(objS4);
                            }
                            i1f.a(qc5Var, modifierE117.e(m8b.c).e(t79Var).e(xye.c(modifier2, (Function1) objS4)).e(modifier3));
                        } else {
                            modifier = modifierB;
                        }
                        d3 = dDoubleValue2;
                        if (z5) {
                            qc5Var.e0(-985995926);
                            dx8VarF = bpf.f(r28Var, qc5Var, 48);
                            z6 = false;
                            qc5Var.q(false);
                        } else {
                            z6 = false;
                            qc5Var.e0(-501082142);
                            qc5Var.q(false);
                            dx8VarF = null;
                        }
                        if (dx8VarF != null) {
                            qc5Var.e0(-985993083);
                            kbb kbbVarA10 = bpf.a(!dx8VarF.b, qc5Var);
                            qc5Var.q(z6);
                            kbbVar = kbbVarA10;
                        } else {
                            qc5Var.e0(-500968062);
                            qc5Var.q(z6);
                            kbbVar = null;
                        }
                        zI2 = qc5Var.i(aj0Var3);
                        objS2 = qc5Var.S();
                        if (zI2) {
                            final int i1114 = 0;
                            objS2 = new Function1() { // from class: h3b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    int i1115 = i1114;
                                    iic iicVar = iic.a;
                                    aj0 aj0Var111 = aj0Var3;
                                    fw9 fw9Var = (fw9) obj2;
                                    fw9Var.getClass();
                                    switch (i1115) {
                                        case 0:
                                            Double d9 = (Double) aj0Var111.g;
                                            fw9Var.l((float) (d9 != null ? d9.doubleValue() : 0.0d));
                                            break;
                                        default:
                                            mh8 mh8Var = (mh8) aj0Var111.b;
                                            if (mh8Var != null) {
                                                fw9Var.x((float) (mh8Var.a * ((double) fw9Var.E1.c())));
                                                fw9Var.z((float) (mh8Var.b * ((double) fw9Var.E1.c())));
                                            }
                                            break;
                                    }
                                    return iicVar;
                                }
                            };
                            qc5Var.o0(objS2);
                        } else {
                            final int i1115 = 0;
                            objS2 = new Function1() { // from class: h3b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    int i1116 = i1115;
                                    iic iicVar = iic.a;
                                    aj0 aj0Var111 = aj0Var3;
                                    fw9 fw9Var = (fw9) obj2;
                                    fw9Var.getClass();
                                    switch (i1116) {
                                        case 0:
                                            Double d9 = (Double) aj0Var111.g;
                                            fw9Var.l((float) (d9 != null ? d9.doubleValue() : 0.0d));
                                            break;
                                        default:
                                            mh8 mh8Var = (mh8) aj0Var111.b;
                                            if (mh8Var != null) {
                                                fw9Var.x((float) (mh8Var.a * ((double) fw9Var.E1.c())));
                                                fw9Var.z((float) (mh8Var.b * ((double) fw9Var.E1.c())));
                                            }
                                            break;
                                    }
                                    return iicVar;
                                }
                            };
                            qc5Var.o0(objS2);
                        }
                        Modifier modifierE118 = w2f.e(r08Var2, (Function1) objS2);
                        zI3 = qc5Var.i(aj0Var3);
                        objS3 = qc5Var.S();
                        if (zI3) {
                            objS3 = new Function1() { // from class: h3b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    int i1116 = i7;
                                    iic iicVar = iic.a;
                                    aj0 aj0Var111 = aj0Var3;
                                    fw9 fw9Var = (fw9) obj2;
                                    fw9Var.getClass();
                                    switch (i1116) {
                                        case 0:
                                            Double d9 = (Double) aj0Var111.g;
                                            fw9Var.l((float) (d9 != null ? d9.doubleValue() : 0.0d));
                                            break;
                                        default:
                                            mh8 mh8Var = (mh8) aj0Var111.b;
                                            if (mh8Var != null) {
                                                fw9Var.x((float) (mh8Var.a * ((double) fw9Var.E1.c())));
                                                fw9Var.z((float) (mh8Var.b * ((double) fw9Var.E1.c())));
                                            }
                                            break;
                                    }
                                    return iicVar;
                                }
                            };
                            qc5Var.o0(objS3);
                        } else {
                            objS3 = new Function1() { // from class: h3b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    int i1116 = i7;
                                    iic iicVar = iic.a;
                                    aj0 aj0Var111 = aj0Var3;
                                    fw9 fw9Var = (fw9) obj2;
                                    fw9Var.getClass();
                                    switch (i1116) {
                                        case 0:
                                            Double d9 = (Double) aj0Var111.g;
                                            fw9Var.l((float) (d9 != null ? d9.doubleValue() : 0.0d));
                                            break;
                                        default:
                                            mh8 mh8Var = (mh8) aj0Var111.b;
                                            if (mh8Var != null) {
                                                fw9Var.x((float) (mh8Var.a * ((double) fw9Var.E1.c())));
                                                fw9Var.z((float) (mh8Var.b * ((double) fw9Var.E1.c())));
                                            }
                                            break;
                                    }
                                    return iicVar;
                                }
                            };
                            qc5Var.o0(objS3);
                        }
                        Modifier modifierE119 = w2f.e(modifierE118, (Function1) objS3);
                        Modifier modifier112 = z80Var.f;
                        r28 r28Var11 = ipb.a;
                        qv2Var5 = qv2Var3;
                        g9cVar2 = g9cVar;
                        r08Var3 = r08Var2;
                        qv2Var6 = qv2Var4;
                        aj0Var = aj0Var3;
                        Modifier modifier113 = modifier;
                        dx8Var = dx8VarF;
                        dz2Var2 = dz2Var;
                        Modifier modifierE1110 = modifier112.e(ipb.d(du9Var, nr4Var, g9cVar2, modifier113, null, null, null, null, null, qc5Var, 0, 1008)).e(modifierE119);
                        iOrdinal = ((t3b) aj0Var.d).ordinal();
                        if (iOrdinal != 0) {
                            rn5VarE = in5.b;
                        } else if (iOrdinal != 1) {
                            rn5VarE = jn5.b;
                        } else if (iOrdinal != 2) {
                            rn5VarE = pn5.b;
                        } else if (iOrdinal == 3) {
                            x21.d();
                            return;
                        } else {
                            int i1116 = rn5.a;
                            rn5VarE = ood.e(z80Var.b);
                        }
                        if (dx8Var != null) {
                            kbbVar2 = null;
                        } else {
                            kbbVar2 = null;
                        }
                        bool = (Boolean) aj0Var.e;
                        bool2 = Boolean.TRUE;
                        if (rg6.d(bool, bool2)) {
                            i46 i46Var10 = rd6Var.o;
                            i46Var10.getClass();
                            t79Var = new t79(i46Var10);
                        } else {
                            t79Var = r08Var3;
                        }
                        if (rg6.d((Boolean) aj0Var.f, bool2)) {
                            n89Var = pc6Var.E;
                        } else {
                            n89Var = null;
                        }
                        if (n89Var == null) {
                            qc5Var.e0(-500120025);
                            qc5Var.q(false);
                            aj0Var2 = aj0Var;
                            t79Var = t79Var;
                            dz2Var3 = dz2Var2;
                            modifier3 = r08Var3;
                            modifier2 = modifier3;
                            z7 = false;
                            qv2Var7 = qv2Var6;
                        } else {
                            qc5Var.e0(-500066891);
                            h89 h89VarD10 = adf.d(qc5Var);
                            c9cVar2 = (c9c) g9cVar2.a.get("surfaceScreen");
                            if (c9cVar2 != null) {
                                j = j3;
                                jA = lf5.a(c9cVar2, j);
                            } else {
                                j = j3;
                                jA = qv2.e;
                            }
                            long j1110 = jA;
                            if (dz2Var2 != null) {
                                dz2Var3 = dz2Var2;
                                arrayList3 = dz2Var3.b;
                                arrayList4 = new ArrayList(kv2.d(arrayList3, 10));
                                size2 = arrayList3.size();
                                i5 = 0;
                                while (i5 < size2) {
                                    arrayList4.add(new qv2(lf5.a(((cz2) arrayList3.get(i5)).a, j)));
                                    i5++;
                                    size2 = size2;
                                    aj0Var = aj0Var;
                                }
                                aj0Var2 = aj0Var;
                                listM = arrayList4;
                                qv2Var7 = qv2Var6;
                            } else {
                                aj0Var2 = aj0Var;
                                dz2Var3 = dz2Var2;
                                qv2Var7 = qv2Var6;
                                if (qv2Var7 != null) {
                                    j2 = qv2Var7.a;
                                } else {
                                    j2 = qv2.i;
                                }
                                listM = kv2.m(new qv2(j2));
                            }
                            long jD10 = irf.d(j1110, listM);
                            modifier2 = r08Var3;
                            Modifier modifierC10 = adf.c(modifier2, n89Var.a, h89VarD10);
                            Float f10 = irf.f(n89Var.b, jD10);
                            modifierC10.getClass();
                            Modifier modifierA10 = k76.a(modifierC10, h89VarD10.a, new ilb(h89VarD10, jD10, f10));
                            z7 = false;
                            qc5Var.q(false);
                            modifier3 = modifierA10;
                        }
                        if (n89Var != null) {
                            j = j3;
                            z8 = true;
                        } else {
                            j = j3;
                            z8 = z7;
                        }
                        rn5Var = rn5VarE;
                        zI4 = qc5Var.i(rn5VarE) | qc5Var.i(aj0Var2) | qc5Var.i(dz2Var3) | qc5Var.f(j) | qc5Var.g(qv2Var5) | qc5Var.c(d) | qc5Var.g(kbbVar2) | qc5Var.c(d3) | qc5Var.g(qv2Var7) | qc5Var.h(z8);
                        objS4 = qc5Var.S();
                        if (zI4) {
                            final kbb kbbVar110 = kbbVar2;
                            final boolean z117 = z8;
                            final qv2 qv2Var115 = qv2Var7;
                            final dz2 dz2Var111 = dz2Var3;
                            final long j1111 = j;
                            final aj0 aj0Var111 = aj0Var2;
                            objS4 = new Function1() { // from class: i3b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    cz2 cz2Var;
                                    cz2 cz2Var2;
                                    a61 a61Var = (a61) obj2;
                                    a61Var.getClass();
                                    t3b t3bVar = (t3b) aj0Var111.d;
                                    long jF = a61Var.a.f();
                                    float fC = a61Var.c();
                                    vv6 layoutDirection = a61Var.a.getLayoutDirection();
                                    rn5 rn5Var2 = rn5Var;
                                    final ko koVarF = gmf.f(rn5Var2, t3bVar, jF, fC, layoutDirection, 0.0f);
                                    dz2 dz2Var112 = dz2Var111;
                                    ko koVarA = null;
                                    final n47 n47VarC = dz2Var112 != null ? ppb.c(dz2Var112, a61Var.a.f(), j1111) : null;
                                    final qv2 qv2Var116 = qv2Var5;
                                    if (qv2Var116 != null) {
                                        double dC = a61Var.c();
                                        double d9 = d;
                                        ko koVarF2 = gmf.f(rn5Var2.c(d9), t3bVar, a61Var.a.f(), a61Var.c(), a61Var.a.getLayoutDirection(), (float) (dC * d9));
                                        koVarA = oo.a();
                                        koVarA.k(koVarF, koVarF2, 0);
                                    }
                                    final ko koVar = koVarA;
                                    final double d10 = -((dz2Var112 == null || (cz2Var2 = (cz2) jv2.X(dz2Var112.b)) == null) ? 1.0d : cz2Var2.b);
                                    final double d11 = 1.0d - ((dz2Var112 == null || (cz2Var = (cz2) jv2.P(dz2Var112.b)) == null) ? 0.0d : cz2Var.b);
                                    final double dIntBitsToFloat = dz2Var112 != null ? (dz2Var112.a().a - dz2Var112.b().a) * ((double) Float.intBitsToFloat((int) (a61Var.a.f() >> 32))) : 0.0d;
                                    final double dIntBitsToFloat2 = dz2Var112 != null ? ((double) Float.intBitsToFloat((int) (a61Var.a.f() & 4294967295L))) * (dz2Var112.a().b - dz2Var112.b().b) : 0.0d;
                                    final ykb ykbVar = kbbVar110;
                                    final double d12 = d3;
                                    final qv2 qv2Var117 = qv2Var115;
                                    final boolean z118 = z117;
                                    return a61Var.d(new Function1() { // from class: j3b
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj3) throws Throwable {
                                            ko koVar2;
                                            nw6 nw6Var;
                                            qv2 qv2Var118;
                                            long j1112;
                                            float f11;
                                            nw6 nw6Var2 = (nw6) obj3;
                                            nw6Var2.getClass();
                                            si1 si1Var = nw6Var2.a;
                                            f11 f11Var = n47VarC;
                                            ko koVar3 = koVarF;
                                            if (f11Var != null) {
                                                ykb ykbVar2 = ykbVar;
                                                if (ykbVar2 != null) {
                                                    double dDoubleValue3 = ((Number) ykbVar2.getValue()).doubleValue();
                                                    double d13 = d12;
                                                    double d14 = 0.0d;
                                                    if (d13 > 0.0d) {
                                                        double d15 = dDoubleValue3 % d13;
                                                        if (d15 < 0.0d) {
                                                            d15 += d13;
                                                        }
                                                        d14 = d15 / d13;
                                                    }
                                                    double d16 = d14;
                                                    double d17 = d11;
                                                    double d18 = d10;
                                                    double dE = ksb.e(d17, d18, d16, d18);
                                                    float f12 = (float) (dIntBitsToFloat * dE);
                                                    float f13 = (float) (dIntBitsToFloat2 * dE);
                                                    b20 b20Var = si1Var.b;
                                                    long jL = b20Var.L();
                                                    b20Var.B().i();
                                                    try {
                                                        ((h9d) b20Var.a).m(koVar3, 1);
                                                        ((h9d) si1Var.b.a).z(f12, f13);
                                                        float f14 = -f12;
                                                        float f15 = -f13;
                                                        try {
                                                            j1112 = jL;
                                                            try {
                                                                f11 = f15;
                                                                try {
                                                                    pc4.F0(nw6Var2, f11Var, (((long) Float.floatToRawIntBits(f14)) << 32) | (((long) Float.floatToRawIntBits(f15)) & 4294967295L), si1Var.f(), 0.0f, null, 0, 120);
                                                                    try {
                                                                        ((h9d) si1Var.b.a).z(f14, f11);
                                                                        ch0.u(b20Var, j1112);
                                                                        koVar2 = koVar3;
                                                                    } catch (Throwable th) {
                                                                        th = th;
                                                                        j1112 = j1112;
                                                                        ch0.u(b20Var, j1112);
                                                                        throw th;
                                                                    }
                                                                } catch (Throwable th2) {
                                                                    th = th2;
                                                                    j1112 = j1112;
                                                                    try {
                                                                        ((h9d) si1Var.b.a).z(f14, f11);
                                                                        throw th;
                                                                    } catch (Throwable th3) {
                                                                        th = th3;
                                                                        ch0.u(b20Var, j1112);
                                                                        throw th;
                                                                    }
                                                                }
                                                            } catch (Throwable th4) {
                                                                th = th4;
                                                                f11 = f15;
                                                            }
                                                        } catch (Throwable th5) {
                                                            th = th5;
                                                            f11 = f15;
                                                            j1112 = jL;
                                                        }
                                                    } catch (Throwable th6) {
                                                        th = th6;
                                                        j1112 = jL;
                                                    }
                                                } else {
                                                    koVar2 = koVar3;
                                                    pc4.g0(nw6Var2, koVar2, f11Var, 0.0f, null, 60);
                                                }
                                            } else {
                                                koVar2 = koVar3;
                                                qv2 qv2Var119 = qv2Var117;
                                                if (qv2Var119 != null) {
                                                    pc4.N0(nw6Var2, koVar2, qv2Var119.a, 0.0f, null, 60);
                                                }
                                            }
                                            boolean z119 = z118;
                                            if (z119) {
                                                b20 b20Var2 = si1Var.b;
                                                long jL2 = b20Var2.L();
                                                b20Var2.B().i();
                                                try {
                                                    ((h9d) b20Var2.a).m(koVar2, 1);
                                                    nw6Var2.a();
                                                    ch0.u(b20Var2, jL2);
                                                } catch (Throwable th7) {
                                                    ch0.u(b20Var2, jL2);
                                                    throw th7;
                                                }
                                            }
                                            ko koVar4 = koVar;
                                            if (koVar4 == null || (qv2Var118 = qv2Var116) == null) {
                                                nw6Var = nw6Var2;
                                            } else {
                                                pc4.N0(nw6Var2, koVar4, qv2Var118.a, 0.0f, null, 60);
                                            }
                                            if (!z119) {
                                                nw6Var = nw6Var2;
                                                nw6Var.a();
                                            }
                                            nw6Var = nw6Var2;
                                            return iic.a;
                                        }
                                    });
                                }
                            };
                            qc5Var.o0(objS4);
                        } else {
                            final kbb kbbVar111 = kbbVar2;
                            final boolean z118 = z8;
                            final qv2 qv2Var116 = qv2Var7;
                            final dz2 dz2Var112 = dz2Var3;
                            final long j1112 = j;
                            final aj0 aj0Var112 = aj0Var2;
                            objS4 = new Function1() { // from class: i3b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    cz2 cz2Var;
                                    cz2 cz2Var2;
                                    a61 a61Var = (a61) obj2;
                                    a61Var.getClass();
                                    t3b t3bVar = (t3b) aj0Var112.d;
                                    long jF = a61Var.a.f();
                                    float fC = a61Var.c();
                                    vv6 layoutDirection = a61Var.a.getLayoutDirection();
                                    rn5 rn5Var2 = rn5Var;
                                    final ko koVarF = gmf.f(rn5Var2, t3bVar, jF, fC, layoutDirection, 0.0f);
                                    dz2 dz2Var113 = dz2Var112;
                                    ko koVarA = null;
                                    final n47 n47VarC = dz2Var113 != null ? ppb.c(dz2Var113, a61Var.a.f(), j1112) : null;
                                    final qv2 qv2Var117 = qv2Var5;
                                    if (qv2Var117 != null) {
                                        double dC = a61Var.c();
                                        double d9 = d;
                                        ko koVarF2 = gmf.f(rn5Var2.c(d9), t3bVar, a61Var.a.f(), a61Var.c(), a61Var.a.getLayoutDirection(), (float) (dC * d9));
                                        koVarA = oo.a();
                                        koVarA.k(koVarF, koVarF2, 0);
                                    }
                                    final ko koVar = koVarA;
                                    final double d10 = -((dz2Var113 == null || (cz2Var2 = (cz2) jv2.X(dz2Var113.b)) == null) ? 1.0d : cz2Var2.b);
                                    final double d11 = 1.0d - ((dz2Var113 == null || (cz2Var = (cz2) jv2.P(dz2Var113.b)) == null) ? 0.0d : cz2Var.b);
                                    final double dIntBitsToFloat = dz2Var113 != null ? (dz2Var113.a().a - dz2Var113.b().a) * ((double) Float.intBitsToFloat((int) (a61Var.a.f() >> 32))) : 0.0d;
                                    final double dIntBitsToFloat2 = dz2Var113 != null ? ((double) Float.intBitsToFloat((int) (a61Var.a.f() & 4294967295L))) * (dz2Var113.a().b - dz2Var113.b().b) : 0.0d;
                                    final ykb ykbVar = kbbVar111;
                                    final double d12 = d3;
                                    final qv2 qv2Var118 = qv2Var116;
                                    final boolean z119 = z118;
                                    return a61Var.d(new Function1() { // from class: j3b
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj3) throws Throwable {
                                            ko koVar2;
                                            nw6 nw6Var;
                                            qv2 qv2Var119;
                                            long j1113;
                                            float f11;
                                            nw6 nw6Var2 = (nw6) obj3;
                                            nw6Var2.getClass();
                                            si1 si1Var = nw6Var2.a;
                                            f11 f11Var = n47VarC;
                                            ko koVar3 = koVarF;
                                            if (f11Var != null) {
                                                ykb ykbVar2 = ykbVar;
                                                if (ykbVar2 != null) {
                                                    double dDoubleValue3 = ((Number) ykbVar2.getValue()).doubleValue();
                                                    double d13 = d12;
                                                    double d14 = 0.0d;
                                                    if (d13 > 0.0d) {
                                                        double d15 = dDoubleValue3 % d13;
                                                        if (d15 < 0.0d) {
                                                            d15 += d13;
                                                        }
                                                        d14 = d15 / d13;
                                                    }
                                                    double d16 = d14;
                                                    double d17 = d11;
                                                    double d18 = d10;
                                                    double dE = ksb.e(d17, d18, d16, d18);
                                                    float f12 = (float) (dIntBitsToFloat * dE);
                                                    float f13 = (float) (dIntBitsToFloat2 * dE);
                                                    b20 b20Var = si1Var.b;
                                                    long jL = b20Var.L();
                                                    b20Var.B().i();
                                                    try {
                                                        ((h9d) b20Var.a).m(koVar3, 1);
                                                        ((h9d) si1Var.b.a).z(f12, f13);
                                                        float f14 = -f12;
                                                        float f15 = -f13;
                                                        try {
                                                            j1113 = jL;
                                                            try {
                                                                f11 = f15;
                                                                try {
                                                                    pc4.F0(nw6Var2, f11Var, (((long) Float.floatToRawIntBits(f14)) << 32) | (((long) Float.floatToRawIntBits(f15)) & 4294967295L), si1Var.f(), 0.0f, null, 0, 120);
                                                                    try {
                                                                        ((h9d) si1Var.b.a).z(f14, f11);
                                                                        ch0.u(b20Var, j1113);
                                                                        koVar2 = koVar3;
                                                                    } catch (Throwable th) {
                                                                        th = th;
                                                                        j1113 = j1113;
                                                                        ch0.u(b20Var, j1113);
                                                                        throw th;
                                                                    }
                                                                } catch (Throwable th2) {
                                                                    th = th2;
                                                                    j1113 = j1113;
                                                                    try {
                                                                        ((h9d) si1Var.b.a).z(f14, f11);
                                                                        throw th;
                                                                    } catch (Throwable th3) {
                                                                        th = th3;
                                                                        ch0.u(b20Var, j1113);
                                                                        throw th;
                                                                    }
                                                                }
                                                            } catch (Throwable th4) {
                                                                th = th4;
                                                                f11 = f15;
                                                            }
                                                        } catch (Throwable th5) {
                                                            th = th5;
                                                            f11 = f15;
                                                            j1113 = jL;
                                                        }
                                                    } catch (Throwable th6) {
                                                        th = th6;
                                                        j1113 = jL;
                                                    }
                                                } else {
                                                    koVar2 = koVar3;
                                                    pc4.g0(nw6Var2, koVar2, f11Var, 0.0f, null, 60);
                                                }
                                            } else {
                                                koVar2 = koVar3;
                                                qv2 qv2Var1110 = qv2Var118;
                                                if (qv2Var1110 != null) {
                                                    pc4.N0(nw6Var2, koVar2, qv2Var1110.a, 0.0f, null, 60);
                                                }
                                            }
                                            boolean z1110 = z119;
                                            if (z1110) {
                                                b20 b20Var2 = si1Var.b;
                                                long jL2 = b20Var2.L();
                                                b20Var2.B().i();
                                                try {
                                                    ((h9d) b20Var2.a).m(koVar2, 1);
                                                    nw6Var2.a();
                                                    ch0.u(b20Var2, jL2);
                                                } catch (Throwable th7) {
                                                    ch0.u(b20Var2, jL2);
                                                    throw th7;
                                                }
                                            }
                                            ko koVar4 = koVar;
                                            if (koVar4 == null || (qv2Var119 = qv2Var117) == null) {
                                                nw6Var = nw6Var2;
                                            } else {
                                                pc4.N0(nw6Var2, koVar4, qv2Var119.a, 0.0f, null, 60);
                                            }
                                            if (!z1110) {
                                                nw6Var = nw6Var2;
                                                nw6Var.a();
                                            }
                                            nw6Var = nw6Var2;
                                            return iic.a;
                                        }
                                    });
                                }
                            };
                            qc5Var.o0(objS4);
                        }
                        i1f.a(qc5Var, modifierE1110.e(m8b.c).e(t79Var).e(xye.c(modifier2, (Function1) objS4)).e(modifier3));
                    }
                    modifierB = r08Var2;
                    if (dz2Var == null) {
                        z4 = false;
                    } else {
                        z4 = false;
                    }
                    z5 = z4;
                    r28Var = (r28) rd6Var.d.a.get("gradient-sweep");
                    if (r28Var != null) {
                        modifier = modifierB;
                        Double d9 = (Double) r28Var.c.get("period");
                        if (d9 != null) {
                        }
                        d3 = dDoubleValue2;
                        if (z5) {
                            qc5Var.e0(-985995926);
                            dx8VarF = bpf.f(r28Var, qc5Var, 48);
                            z6 = false;
                            qc5Var.q(false);
                        } else {
                            z6 = false;
                            qc5Var.e0(-501082142);
                            qc5Var.q(false);
                            dx8VarF = null;
                        }
                        if (dx8VarF != null) {
                            qc5Var.e0(-985993083);
                            kbb kbbVarA11 = bpf.a(!dx8VarF.b, qc5Var);
                            qc5Var.q(z6);
                            kbbVar = kbbVarA11;
                        } else {
                            qc5Var.e0(-500968062);
                            qc5Var.q(z6);
                            kbbVar = null;
                        }
                        zI2 = qc5Var.i(aj0Var3);
                        objS2 = qc5Var.S();
                        if (zI2) {
                            final int i1117 = 0;
                            objS2 = new Function1() { // from class: h3b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    int i1118 = i1117;
                                    iic iicVar = iic.a;
                                    aj0 aj0Var113 = aj0Var3;
                                    fw9 fw9Var = (fw9) obj2;
                                    fw9Var.getClass();
                                    switch (i1118) {
                                        case 0:
                                            Double d10 = (Double) aj0Var113.g;
                                            fw9Var.l((float) (d10 != null ? d10.doubleValue() : 0.0d));
                                            break;
                                        default:
                                            mh8 mh8Var = (mh8) aj0Var113.b;
                                            if (mh8Var != null) {
                                                fw9Var.x((float) (mh8Var.a * ((double) fw9Var.E1.c())));
                                                fw9Var.z((float) (mh8Var.b * ((double) fw9Var.E1.c())));
                                            }
                                            break;
                                    }
                                    return iicVar;
                                }
                            };
                            qc5Var.o0(objS2);
                        } else {
                            final int i1118 = 0;
                            objS2 = new Function1() { // from class: h3b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    int i1119 = i1118;
                                    iic iicVar = iic.a;
                                    aj0 aj0Var113 = aj0Var3;
                                    fw9 fw9Var = (fw9) obj2;
                                    fw9Var.getClass();
                                    switch (i1119) {
                                        case 0:
                                            Double d10 = (Double) aj0Var113.g;
                                            fw9Var.l((float) (d10 != null ? d10.doubleValue() : 0.0d));
                                            break;
                                        default:
                                            mh8 mh8Var = (mh8) aj0Var113.b;
                                            if (mh8Var != null) {
                                                fw9Var.x((float) (mh8Var.a * ((double) fw9Var.E1.c())));
                                                fw9Var.z((float) (mh8Var.b * ((double) fw9Var.E1.c())));
                                            }
                                            break;
                                    }
                                    return iicVar;
                                }
                            };
                            qc5Var.o0(objS2);
                        }
                        Modifier modifierE1111 = w2f.e(r08Var2, (Function1) objS2);
                        zI3 = qc5Var.i(aj0Var3);
                        objS3 = qc5Var.S();
                        if (zI3) {
                            objS3 = new Function1() { // from class: h3b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    int i1119 = i7;
                                    iic iicVar = iic.a;
                                    aj0 aj0Var113 = aj0Var3;
                                    fw9 fw9Var = (fw9) obj2;
                                    fw9Var.getClass();
                                    switch (i1119) {
                                        case 0:
                                            Double d10 = (Double) aj0Var113.g;
                                            fw9Var.l((float) (d10 != null ? d10.doubleValue() : 0.0d));
                                            break;
                                        default:
                                            mh8 mh8Var = (mh8) aj0Var113.b;
                                            if (mh8Var != null) {
                                                fw9Var.x((float) (mh8Var.a * ((double) fw9Var.E1.c())));
                                                fw9Var.z((float) (mh8Var.b * ((double) fw9Var.E1.c())));
                                            }
                                            break;
                                    }
                                    return iicVar;
                                }
                            };
                            qc5Var.o0(objS3);
                        } else {
                            objS3 = new Function1() { // from class: h3b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    int i1119 = i7;
                                    iic iicVar = iic.a;
                                    aj0 aj0Var113 = aj0Var3;
                                    fw9 fw9Var = (fw9) obj2;
                                    fw9Var.getClass();
                                    switch (i1119) {
                                        case 0:
                                            Double d10 = (Double) aj0Var113.g;
                                            fw9Var.l((float) (d10 != null ? d10.doubleValue() : 0.0d));
                                            break;
                                        default:
                                            mh8 mh8Var = (mh8) aj0Var113.b;
                                            if (mh8Var != null) {
                                                fw9Var.x((float) (mh8Var.a * ((double) fw9Var.E1.c())));
                                                fw9Var.z((float) (mh8Var.b * ((double) fw9Var.E1.c())));
                                            }
                                            break;
                                    }
                                    return iicVar;
                                }
                            };
                            qc5Var.o0(objS3);
                        }
                        Modifier modifierE1112 = w2f.e(modifierE1111, (Function1) objS3);
                        Modifier modifier114 = z80Var.f;
                        r28 r28Var12 = ipb.a;
                        qv2Var5 = qv2Var3;
                        g9cVar2 = g9cVar;
                        r08Var3 = r08Var2;
                        qv2Var6 = qv2Var4;
                        aj0Var = aj0Var3;
                        Modifier modifier115 = modifier;
                        dx8Var = dx8VarF;
                        dz2Var2 = dz2Var;
                        Modifier modifierE1113 = modifier114.e(ipb.d(du9Var, nr4Var, g9cVar2, modifier115, null, null, null, null, null, qc5Var, 0, 1008)).e(modifierE1112);
                        iOrdinal = ((t3b) aj0Var.d).ordinal();
                        if (iOrdinal != 0) {
                            rn5VarE = in5.b;
                        } else if (iOrdinal != 1) {
                            rn5VarE = jn5.b;
                        } else if (iOrdinal != 2) {
                            rn5VarE = pn5.b;
                        } else if (iOrdinal == 3) {
                            x21.d();
                            return;
                        } else {
                            int i1119 = rn5.a;
                            rn5VarE = ood.e(z80Var.b);
                        }
                        if (dx8Var != null) {
                            kbbVar2 = null;
                        } else {
                            kbbVar2 = null;
                        }
                        bool = (Boolean) aj0Var.e;
                        bool2 = Boolean.TRUE;
                        if (rg6.d(bool, bool2)) {
                            i46 i46Var11 = rd6Var.o;
                            i46Var11.getClass();
                            t79Var = new t79(i46Var11);
                        } else {
                            t79Var = r08Var3;
                        }
                        if (rg6.d((Boolean) aj0Var.f, bool2)) {
                            n89Var = pc6Var.E;
                        } else {
                            n89Var = null;
                        }
                        if (n89Var == null) {
                            qc5Var.e0(-500120025);
                            qc5Var.q(false);
                            aj0Var2 = aj0Var;
                            t79Var = t79Var;
                            dz2Var3 = dz2Var2;
                            modifier3 = r08Var3;
                            modifier2 = modifier3;
                            z7 = false;
                            qv2Var7 = qv2Var6;
                        } else {
                            qc5Var.e0(-500066891);
                            h89 h89VarD11 = adf.d(qc5Var);
                            c9cVar2 = (c9c) g9cVar2.a.get("surfaceScreen");
                            if (c9cVar2 != null) {
                                j = j3;
                                jA = lf5.a(c9cVar2, j);
                            } else {
                                j = j3;
                                jA = qv2.e;
                            }
                            long j1113 = jA;
                            if (dz2Var2 != null) {
                                dz2Var3 = dz2Var2;
                                arrayList3 = dz2Var3.b;
                                arrayList4 = new ArrayList(kv2.d(arrayList3, 10));
                                size2 = arrayList3.size();
                                i5 = 0;
                                while (i5 < size2) {
                                    arrayList4.add(new qv2(lf5.a(((cz2) arrayList3.get(i5)).a, j)));
                                    i5++;
                                    size2 = size2;
                                    aj0Var = aj0Var;
                                }
                                aj0Var2 = aj0Var;
                                listM = arrayList4;
                                qv2Var7 = qv2Var6;
                            } else {
                                aj0Var2 = aj0Var;
                                dz2Var3 = dz2Var2;
                                qv2Var7 = qv2Var6;
                                if (qv2Var7 != null) {
                                    j2 = qv2Var7.a;
                                } else {
                                    j2 = qv2.i;
                                }
                                listM = kv2.m(new qv2(j2));
                            }
                            long jD11 = irf.d(j1113, listM);
                            modifier2 = r08Var3;
                            Modifier modifierC11 = adf.c(modifier2, n89Var.a, h89VarD11);
                            Float f11 = irf.f(n89Var.b, jD11);
                            modifierC11.getClass();
                            Modifier modifierA11 = k76.a(modifierC11, h89VarD11.a, new ilb(h89VarD11, jD11, f11));
                            z7 = false;
                            qc5Var.q(false);
                            modifier3 = modifierA11;
                        }
                        if (n89Var != null) {
                            j = j3;
                            z8 = true;
                        } else {
                            j = j3;
                            z8 = z7;
                        }
                        rn5Var = rn5VarE;
                        zI4 = qc5Var.i(rn5VarE) | qc5Var.i(aj0Var2) | qc5Var.i(dz2Var3) | qc5Var.f(j) | qc5Var.g(qv2Var5) | qc5Var.c(d) | qc5Var.g(kbbVar2) | qc5Var.c(d3) | qc5Var.g(qv2Var7) | qc5Var.h(z8);
                        objS4 = qc5Var.S();
                        if (zI4) {
                            final kbb kbbVar112 = kbbVar2;
                            final boolean z119 = z8;
                            final qv2 qv2Var117 = qv2Var7;
                            final dz2 dz2Var113 = dz2Var3;
                            final long j1114 = j;
                            final aj0 aj0Var113 = aj0Var2;
                            objS4 = new Function1() { // from class: i3b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    cz2 cz2Var;
                                    cz2 cz2Var2;
                                    a61 a61Var = (a61) obj2;
                                    a61Var.getClass();
                                    t3b t3bVar = (t3b) aj0Var113.d;
                                    long jF = a61Var.a.f();
                                    float fC = a61Var.c();
                                    vv6 layoutDirection = a61Var.a.getLayoutDirection();
                                    rn5 rn5Var2 = rn5Var;
                                    final ko koVarF = gmf.f(rn5Var2, t3bVar, jF, fC, layoutDirection, 0.0f);
                                    dz2 dz2Var114 = dz2Var113;
                                    ko koVarA = null;
                                    final n47 n47VarC = dz2Var114 != null ? ppb.c(dz2Var114, a61Var.a.f(), j1114) : null;
                                    final qv2 qv2Var118 = qv2Var5;
                                    if (qv2Var118 != null) {
                                        double dC = a61Var.c();
                                        double d10 = d;
                                        ko koVarF2 = gmf.f(rn5Var2.c(d10), t3bVar, a61Var.a.f(), a61Var.c(), a61Var.a.getLayoutDirection(), (float) (dC * d10));
                                        koVarA = oo.a();
                                        koVarA.k(koVarF, koVarF2, 0);
                                    }
                                    final ko koVar = koVarA;
                                    final double d11 = -((dz2Var114 == null || (cz2Var2 = (cz2) jv2.X(dz2Var114.b)) == null) ? 1.0d : cz2Var2.b);
                                    final double d12 = 1.0d - ((dz2Var114 == null || (cz2Var = (cz2) jv2.P(dz2Var114.b)) == null) ? 0.0d : cz2Var.b);
                                    final double dIntBitsToFloat = dz2Var114 != null ? (dz2Var114.a().a - dz2Var114.b().a) * ((double) Float.intBitsToFloat((int) (a61Var.a.f() >> 32))) : 0.0d;
                                    final double dIntBitsToFloat2 = dz2Var114 != null ? ((double) Float.intBitsToFloat((int) (a61Var.a.f() & 4294967295L))) * (dz2Var114.a().b - dz2Var114.b().b) : 0.0d;
                                    final ykb ykbVar = kbbVar112;
                                    final double d13 = d3;
                                    final qv2 qv2Var119 = qv2Var117;
                                    final boolean z1110 = z119;
                                    return a61Var.d(new Function1() { // from class: j3b
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj3) throws Throwable {
                                            ko koVar2;
                                            nw6 nw6Var;
                                            qv2 qv2Var1110;
                                            long j1115;
                                            float f12;
                                            nw6 nw6Var2 = (nw6) obj3;
                                            nw6Var2.getClass();
                                            si1 si1Var = nw6Var2.a;
                                            f11 f11Var = n47VarC;
                                            ko koVar3 = koVarF;
                                            if (f11Var != null) {
                                                ykb ykbVar2 = ykbVar;
                                                if (ykbVar2 != null) {
                                                    double dDoubleValue3 = ((Number) ykbVar2.getValue()).doubleValue();
                                                    double d14 = d13;
                                                    double d15 = 0.0d;
                                                    if (d14 > 0.0d) {
                                                        double d16 = dDoubleValue3 % d14;
                                                        if (d16 < 0.0d) {
                                                            d16 += d14;
                                                        }
                                                        d15 = d16 / d14;
                                                    }
                                                    double d17 = d15;
                                                    double d18 = d12;
                                                    double d19 = d11;
                                                    double dE = ksb.e(d18, d19, d17, d19);
                                                    float f13 = (float) (dIntBitsToFloat * dE);
                                                    float f14 = (float) (dIntBitsToFloat2 * dE);
                                                    b20 b20Var = si1Var.b;
                                                    long jL = b20Var.L();
                                                    b20Var.B().i();
                                                    try {
                                                        ((h9d) b20Var.a).m(koVar3, 1);
                                                        ((h9d) si1Var.b.a).z(f13, f14);
                                                        float f15 = -f13;
                                                        float f16 = -f14;
                                                        try {
                                                            j1115 = jL;
                                                            try {
                                                                f12 = f16;
                                                                try {
                                                                    pc4.F0(nw6Var2, f11Var, (((long) Float.floatToRawIntBits(f15)) << 32) | (((long) Float.floatToRawIntBits(f16)) & 4294967295L), si1Var.f(), 0.0f, null, 0, 120);
                                                                    try {
                                                                        ((h9d) si1Var.b.a).z(f15, f12);
                                                                        ch0.u(b20Var, j1115);
                                                                        koVar2 = koVar3;
                                                                    } catch (Throwable th) {
                                                                        th = th;
                                                                        j1115 = j1115;
                                                                        ch0.u(b20Var, j1115);
                                                                        throw th;
                                                                    }
                                                                } catch (Throwable th2) {
                                                                    th = th2;
                                                                    j1115 = j1115;
                                                                    try {
                                                                        ((h9d) si1Var.b.a).z(f15, f12);
                                                                        throw th;
                                                                    } catch (Throwable th3) {
                                                                        th = th3;
                                                                        ch0.u(b20Var, j1115);
                                                                        throw th;
                                                                    }
                                                                }
                                                            } catch (Throwable th4) {
                                                                th = th4;
                                                                f12 = f16;
                                                            }
                                                        } catch (Throwable th5) {
                                                            th = th5;
                                                            f12 = f16;
                                                            j1115 = jL;
                                                        }
                                                    } catch (Throwable th6) {
                                                        th = th6;
                                                        j1115 = jL;
                                                    }
                                                } else {
                                                    koVar2 = koVar3;
                                                    pc4.g0(nw6Var2, koVar2, f11Var, 0.0f, null, 60);
                                                }
                                            } else {
                                                koVar2 = koVar3;
                                                qv2 qv2Var1111 = qv2Var119;
                                                if (qv2Var1111 != null) {
                                                    pc4.N0(nw6Var2, koVar2, qv2Var1111.a, 0.0f, null, 60);
                                                }
                                            }
                                            boolean z1111 = z1110;
                                            if (z1111) {
                                                b20 b20Var2 = si1Var.b;
                                                long jL2 = b20Var2.L();
                                                b20Var2.B().i();
                                                try {
                                                    ((h9d) b20Var2.a).m(koVar2, 1);
                                                    nw6Var2.a();
                                                    ch0.u(b20Var2, jL2);
                                                } catch (Throwable th7) {
                                                    ch0.u(b20Var2, jL2);
                                                    throw th7;
                                                }
                                            }
                                            ko koVar4 = koVar;
                                            if (koVar4 == null || (qv2Var1110 = qv2Var118) == null) {
                                                nw6Var = nw6Var2;
                                            } else {
                                                pc4.N0(nw6Var2, koVar4, qv2Var1110.a, 0.0f, null, 60);
                                            }
                                            if (!z1111) {
                                                nw6Var = nw6Var2;
                                                nw6Var.a();
                                            }
                                            nw6Var = nw6Var2;
                                            return iic.a;
                                        }
                                    });
                                }
                            };
                            qc5Var.o0(objS4);
                        } else {
                            final kbb kbbVar113 = kbbVar2;
                            final boolean z1110 = z8;
                            final qv2 qv2Var118 = qv2Var7;
                            final dz2 dz2Var114 = dz2Var3;
                            final long j1115 = j;
                            final aj0 aj0Var114 = aj0Var2;
                            objS4 = new Function1() { // from class: i3b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    cz2 cz2Var;
                                    cz2 cz2Var2;
                                    a61 a61Var = (a61) obj2;
                                    a61Var.getClass();
                                    t3b t3bVar = (t3b) aj0Var114.d;
                                    long jF = a61Var.a.f();
                                    float fC = a61Var.c();
                                    vv6 layoutDirection = a61Var.a.getLayoutDirection();
                                    rn5 rn5Var2 = rn5Var;
                                    final ko koVarF = gmf.f(rn5Var2, t3bVar, jF, fC, layoutDirection, 0.0f);
                                    dz2 dz2Var115 = dz2Var114;
                                    ko koVarA = null;
                                    final n47 n47VarC = dz2Var115 != null ? ppb.c(dz2Var115, a61Var.a.f(), j1115) : null;
                                    final qv2 qv2Var119 = qv2Var5;
                                    if (qv2Var119 != null) {
                                        double dC = a61Var.c();
                                        double d10 = d;
                                        ko koVarF2 = gmf.f(rn5Var2.c(d10), t3bVar, a61Var.a.f(), a61Var.c(), a61Var.a.getLayoutDirection(), (float) (dC * d10));
                                        koVarA = oo.a();
                                        koVarA.k(koVarF, koVarF2, 0);
                                    }
                                    final ko koVar = koVarA;
                                    final double d11 = -((dz2Var115 == null || (cz2Var2 = (cz2) jv2.X(dz2Var115.b)) == null) ? 1.0d : cz2Var2.b);
                                    final double d12 = 1.0d - ((dz2Var115 == null || (cz2Var = (cz2) jv2.P(dz2Var115.b)) == null) ? 0.0d : cz2Var.b);
                                    final double dIntBitsToFloat = dz2Var115 != null ? (dz2Var115.a().a - dz2Var115.b().a) * ((double) Float.intBitsToFloat((int) (a61Var.a.f() >> 32))) : 0.0d;
                                    final double dIntBitsToFloat2 = dz2Var115 != null ? ((double) Float.intBitsToFloat((int) (a61Var.a.f() & 4294967295L))) * (dz2Var115.a().b - dz2Var115.b().b) : 0.0d;
                                    final ykb ykbVar = kbbVar113;
                                    final double d13 = d3;
                                    final qv2 qv2Var1110 = qv2Var118;
                                    final boolean z1111 = z1110;
                                    return a61Var.d(new Function1() { // from class: j3b
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj3) throws Throwable {
                                            ko koVar2;
                                            nw6 nw6Var;
                                            qv2 qv2Var1111;
                                            long j1116;
                                            float f12;
                                            nw6 nw6Var2 = (nw6) obj3;
                                            nw6Var2.getClass();
                                            si1 si1Var = nw6Var2.a;
                                            f11 f11Var = n47VarC;
                                            ko koVar3 = koVarF;
                                            if (f11Var != null) {
                                                ykb ykbVar2 = ykbVar;
                                                if (ykbVar2 != null) {
                                                    double dDoubleValue3 = ((Number) ykbVar2.getValue()).doubleValue();
                                                    double d14 = d13;
                                                    double d15 = 0.0d;
                                                    if (d14 > 0.0d) {
                                                        double d16 = dDoubleValue3 % d14;
                                                        if (d16 < 0.0d) {
                                                            d16 += d14;
                                                        }
                                                        d15 = d16 / d14;
                                                    }
                                                    double d17 = d15;
                                                    double d18 = d12;
                                                    double d19 = d11;
                                                    double dE = ksb.e(d18, d19, d17, d19);
                                                    float f13 = (float) (dIntBitsToFloat * dE);
                                                    float f14 = (float) (dIntBitsToFloat2 * dE);
                                                    b20 b20Var = si1Var.b;
                                                    long jL = b20Var.L();
                                                    b20Var.B().i();
                                                    try {
                                                        ((h9d) b20Var.a).m(koVar3, 1);
                                                        ((h9d) si1Var.b.a).z(f13, f14);
                                                        float f15 = -f13;
                                                        float f16 = -f14;
                                                        try {
                                                            j1116 = jL;
                                                            try {
                                                                f12 = f16;
                                                                try {
                                                                    pc4.F0(nw6Var2, f11Var, (((long) Float.floatToRawIntBits(f15)) << 32) | (((long) Float.floatToRawIntBits(f16)) & 4294967295L), si1Var.f(), 0.0f, null, 0, 120);
                                                                    try {
                                                                        ((h9d) si1Var.b.a).z(f15, f12);
                                                                        ch0.u(b20Var, j1116);
                                                                        koVar2 = koVar3;
                                                                    } catch (Throwable th) {
                                                                        th = th;
                                                                        j1116 = j1116;
                                                                        ch0.u(b20Var, j1116);
                                                                        throw th;
                                                                    }
                                                                } catch (Throwable th2) {
                                                                    th = th2;
                                                                    j1116 = j1116;
                                                                    try {
                                                                        ((h9d) si1Var.b.a).z(f15, f12);
                                                                        throw th;
                                                                    } catch (Throwable th3) {
                                                                        th = th3;
                                                                        ch0.u(b20Var, j1116);
                                                                        throw th;
                                                                    }
                                                                }
                                                            } catch (Throwable th4) {
                                                                th = th4;
                                                                f12 = f16;
                                                            }
                                                        } catch (Throwable th5) {
                                                            th = th5;
                                                            f12 = f16;
                                                            j1116 = jL;
                                                        }
                                                    } catch (Throwable th6) {
                                                        th = th6;
                                                        j1116 = jL;
                                                    }
                                                } else {
                                                    koVar2 = koVar3;
                                                    pc4.g0(nw6Var2, koVar2, f11Var, 0.0f, null, 60);
                                                }
                                            } else {
                                                koVar2 = koVar3;
                                                qv2 qv2Var1112 = qv2Var1110;
                                                if (qv2Var1112 != null) {
                                                    pc4.N0(nw6Var2, koVar2, qv2Var1112.a, 0.0f, null, 60);
                                                }
                                            }
                                            boolean z1112 = z1111;
                                            if (z1112) {
                                                b20 b20Var2 = si1Var.b;
                                                long jL2 = b20Var2.L();
                                                b20Var2.B().i();
                                                try {
                                                    ((h9d) b20Var2.a).m(koVar2, 1);
                                                    nw6Var2.a();
                                                    ch0.u(b20Var2, jL2);
                                                } catch (Throwable th7) {
                                                    ch0.u(b20Var2, jL2);
                                                    throw th7;
                                                }
                                            }
                                            ko koVar4 = koVar;
                                            if (koVar4 == null || (qv2Var1111 = qv2Var119) == null) {
                                                nw6Var = nw6Var2;
                                            } else {
                                                pc4.N0(nw6Var2, koVar4, qv2Var1111.a, 0.0f, null, 60);
                                            }
                                            if (!z1112) {
                                                nw6Var = nw6Var2;
                                                nw6Var.a();
                                            }
                                            nw6Var = nw6Var2;
                                            return iic.a;
                                        }
                                    });
                                }
                            };
                            qc5Var.o0(objS4);
                        }
                        i1f.a(qc5Var, modifierE1113.e(m8b.c).e(t79Var).e(xye.c(modifier2, (Function1) objS4)).e(modifier3));
                    } else {
                        modifier = modifierB;
                    }
                    d3 = dDoubleValue2;
                    if (z5) {
                        qc5Var.e0(-985995926);
                        dx8VarF = bpf.f(r28Var, qc5Var, 48);
                        z6 = false;
                        qc5Var.q(false);
                    } else {
                        z6 = false;
                        qc5Var.e0(-501082142);
                        qc5Var.q(false);
                        dx8VarF = null;
                    }
                    if (dx8VarF != null) {
                        qc5Var.e0(-985993083);
                        kbb kbbVarA12 = bpf.a(!dx8VarF.b, qc5Var);
                        qc5Var.q(z6);
                        kbbVar = kbbVarA12;
                    } else {
                        qc5Var.e0(-500968062);
                        qc5Var.q(z6);
                        kbbVar = null;
                    }
                    zI2 = qc5Var.i(aj0Var3);
                    objS2 = qc5Var.S();
                    if (zI2) {
                        final int i11110 = 0;
                        objS2 = new Function1() { // from class: h3b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                int i11111 = i11110;
                                iic iicVar = iic.a;
                                aj0 aj0Var115 = aj0Var3;
                                fw9 fw9Var = (fw9) obj2;
                                fw9Var.getClass();
                                switch (i11111) {
                                    case 0:
                                        Double d10 = (Double) aj0Var115.g;
                                        fw9Var.l((float) (d10 != null ? d10.doubleValue() : 0.0d));
                                        break;
                                    default:
                                        mh8 mh8Var = (mh8) aj0Var115.b;
                                        if (mh8Var != null) {
                                            fw9Var.x((float) (mh8Var.a * ((double) fw9Var.E1.c())));
                                            fw9Var.z((float) (mh8Var.b * ((double) fw9Var.E1.c())));
                                        }
                                        break;
                                }
                                return iicVar;
                            }
                        };
                        qc5Var.o0(objS2);
                    } else {
                        final int i11111 = 0;
                        objS2 = new Function1() { // from class: h3b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                int i11112 = i11111;
                                iic iicVar = iic.a;
                                aj0 aj0Var115 = aj0Var3;
                                fw9 fw9Var = (fw9) obj2;
                                fw9Var.getClass();
                                switch (i11112) {
                                    case 0:
                                        Double d10 = (Double) aj0Var115.g;
                                        fw9Var.l((float) (d10 != null ? d10.doubleValue() : 0.0d));
                                        break;
                                    default:
                                        mh8 mh8Var = (mh8) aj0Var115.b;
                                        if (mh8Var != null) {
                                            fw9Var.x((float) (mh8Var.a * ((double) fw9Var.E1.c())));
                                            fw9Var.z((float) (mh8Var.b * ((double) fw9Var.E1.c())));
                                        }
                                        break;
                                }
                                return iicVar;
                            }
                        };
                        qc5Var.o0(objS2);
                    }
                    Modifier modifierE1114 = w2f.e(r08Var2, (Function1) objS2);
                    zI3 = qc5Var.i(aj0Var3);
                    objS3 = qc5Var.S();
                    if (zI3) {
                        objS3 = new Function1() { // from class: h3b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                int i11112 = i7;
                                iic iicVar = iic.a;
                                aj0 aj0Var115 = aj0Var3;
                                fw9 fw9Var = (fw9) obj2;
                                fw9Var.getClass();
                                switch (i11112) {
                                    case 0:
                                        Double d10 = (Double) aj0Var115.g;
                                        fw9Var.l((float) (d10 != null ? d10.doubleValue() : 0.0d));
                                        break;
                                    default:
                                        mh8 mh8Var = (mh8) aj0Var115.b;
                                        if (mh8Var != null) {
                                            fw9Var.x((float) (mh8Var.a * ((double) fw9Var.E1.c())));
                                            fw9Var.z((float) (mh8Var.b * ((double) fw9Var.E1.c())));
                                        }
                                        break;
                                }
                                return iicVar;
                            }
                        };
                        qc5Var.o0(objS3);
                    } else {
                        objS3 = new Function1() { // from class: h3b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                int i11112 = i7;
                                iic iicVar = iic.a;
                                aj0 aj0Var115 = aj0Var3;
                                fw9 fw9Var = (fw9) obj2;
                                fw9Var.getClass();
                                switch (i11112) {
                                    case 0:
                                        Double d10 = (Double) aj0Var115.g;
                                        fw9Var.l((float) (d10 != null ? d10.doubleValue() : 0.0d));
                                        break;
                                    default:
                                        mh8 mh8Var = (mh8) aj0Var115.b;
                                        if (mh8Var != null) {
                                            fw9Var.x((float) (mh8Var.a * ((double) fw9Var.E1.c())));
                                            fw9Var.z((float) (mh8Var.b * ((double) fw9Var.E1.c())));
                                        }
                                        break;
                                }
                                return iicVar;
                            }
                        };
                        qc5Var.o0(objS3);
                    }
                    Modifier modifierE1115 = w2f.e(modifierE1114, (Function1) objS3);
                    Modifier modifier116 = z80Var.f;
                    r28 r28Var13 = ipb.a;
                    qv2Var5 = qv2Var3;
                    g9cVar2 = g9cVar;
                    r08Var3 = r08Var2;
                    qv2Var6 = qv2Var4;
                    aj0Var = aj0Var3;
                    Modifier modifier117 = modifier;
                    dx8Var = dx8VarF;
                    dz2Var2 = dz2Var;
                    Modifier modifierE1116 = modifier116.e(ipb.d(du9Var, nr4Var, g9cVar2, modifier117, null, null, null, null, null, qc5Var, 0, 1008)).e(modifierE1115);
                    iOrdinal = ((t3b) aj0Var.d).ordinal();
                    if (iOrdinal != 0) {
                        rn5VarE = in5.b;
                    } else if (iOrdinal != 1) {
                        rn5VarE = jn5.b;
                    } else if (iOrdinal != 2) {
                        rn5VarE = pn5.b;
                    } else if (iOrdinal == 3) {
                        x21.d();
                        return;
                    } else {
                        int i11112 = rn5.a;
                        rn5VarE = ood.e(z80Var.b);
                    }
                    if (dx8Var != null) {
                        kbbVar2 = null;
                    } else {
                        kbbVar2 = null;
                    }
                    bool = (Boolean) aj0Var.e;
                    bool2 = Boolean.TRUE;
                    if (rg6.d(bool, bool2)) {
                        i46 i46Var12 = rd6Var.o;
                        i46Var12.getClass();
                        t79Var = new t79(i46Var12);
                    } else {
                        t79Var = r08Var3;
                    }
                    if (rg6.d((Boolean) aj0Var.f, bool2)) {
                        n89Var = pc6Var.E;
                    } else {
                        n89Var = null;
                    }
                    if (n89Var == null) {
                        qc5Var.e0(-500120025);
                        qc5Var.q(false);
                        aj0Var2 = aj0Var;
                        t79Var = t79Var;
                        dz2Var3 = dz2Var2;
                        modifier3 = r08Var3;
                        modifier2 = modifier3;
                        z7 = false;
                        qv2Var7 = qv2Var6;
                    } else {
                        qc5Var.e0(-500066891);
                        h89 h89VarD12 = adf.d(qc5Var);
                        c9cVar2 = (c9c) g9cVar2.a.get("surfaceScreen");
                        if (c9cVar2 != null) {
                            j = j3;
                            jA = lf5.a(c9cVar2, j);
                        } else {
                            j = j3;
                            jA = qv2.e;
                        }
                        long j1116 = jA;
                        if (dz2Var2 != null) {
                            dz2Var3 = dz2Var2;
                            arrayList3 = dz2Var3.b;
                            arrayList4 = new ArrayList(kv2.d(arrayList3, 10));
                            size2 = arrayList3.size();
                            i5 = 0;
                            while (i5 < size2) {
                                arrayList4.add(new qv2(lf5.a(((cz2) arrayList3.get(i5)).a, j)));
                                i5++;
                                size2 = size2;
                                aj0Var = aj0Var;
                            }
                            aj0Var2 = aj0Var;
                            listM = arrayList4;
                            qv2Var7 = qv2Var6;
                        } else {
                            aj0Var2 = aj0Var;
                            dz2Var3 = dz2Var2;
                            qv2Var7 = qv2Var6;
                            if (qv2Var7 != null) {
                                j2 = qv2Var7.a;
                            } else {
                                j2 = qv2.i;
                            }
                            listM = kv2.m(new qv2(j2));
                        }
                        long jD12 = irf.d(j1116, listM);
                        modifier2 = r08Var3;
                        Modifier modifierC12 = adf.c(modifier2, n89Var.a, h89VarD12);
                        Float f12 = irf.f(n89Var.b, jD12);
                        modifierC12.getClass();
                        Modifier modifierA12 = k76.a(modifierC12, h89VarD12.a, new ilb(h89VarD12, jD12, f12));
                        z7 = false;
                        qc5Var.q(false);
                        modifier3 = modifierA12;
                    }
                    if (n89Var != null) {
                        j = j3;
                        z8 = true;
                    } else {
                        j = j3;
                        z8 = z7;
                    }
                    rn5Var = rn5VarE;
                    zI4 = qc5Var.i(rn5VarE) | qc5Var.i(aj0Var2) | qc5Var.i(dz2Var3) | qc5Var.f(j) | qc5Var.g(qv2Var5) | qc5Var.c(d) | qc5Var.g(kbbVar2) | qc5Var.c(d3) | qc5Var.g(qv2Var7) | qc5Var.h(z8);
                    objS4 = qc5Var.S();
                    if (zI4) {
                        final kbb kbbVar114 = kbbVar2;
                        final boolean z1111 = z8;
                        final qv2 qv2Var119 = qv2Var7;
                        final dz2 dz2Var115 = dz2Var3;
                        final long j1117 = j;
                        final aj0 aj0Var115 = aj0Var2;
                        objS4 = new Function1() { // from class: i3b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                cz2 cz2Var;
                                cz2 cz2Var2;
                                a61 a61Var = (a61) obj2;
                                a61Var.getClass();
                                t3b t3bVar = (t3b) aj0Var115.d;
                                long jF = a61Var.a.f();
                                float fC = a61Var.c();
                                vv6 layoutDirection = a61Var.a.getLayoutDirection();
                                rn5 rn5Var2 = rn5Var;
                                final ko koVarF = gmf.f(rn5Var2, t3bVar, jF, fC, layoutDirection, 0.0f);
                                dz2 dz2Var116 = dz2Var115;
                                ko koVarA = null;
                                final n47 n47VarC = dz2Var116 != null ? ppb.c(dz2Var116, a61Var.a.f(), j1117) : null;
                                final qv2 qv2Var1110 = qv2Var5;
                                if (qv2Var1110 != null) {
                                    double dC = a61Var.c();
                                    double d10 = d;
                                    ko koVarF2 = gmf.f(rn5Var2.c(d10), t3bVar, a61Var.a.f(), a61Var.c(), a61Var.a.getLayoutDirection(), (float) (dC * d10));
                                    koVarA = oo.a();
                                    koVarA.k(koVarF, koVarF2, 0);
                                }
                                final ko koVar = koVarA;
                                final double d11 = -((dz2Var116 == null || (cz2Var2 = (cz2) jv2.X(dz2Var116.b)) == null) ? 1.0d : cz2Var2.b);
                                final double d12 = 1.0d - ((dz2Var116 == null || (cz2Var = (cz2) jv2.P(dz2Var116.b)) == null) ? 0.0d : cz2Var.b);
                                final double dIntBitsToFloat = dz2Var116 != null ? (dz2Var116.a().a - dz2Var116.b().a) * ((double) Float.intBitsToFloat((int) (a61Var.a.f() >> 32))) : 0.0d;
                                final double dIntBitsToFloat2 = dz2Var116 != null ? ((double) Float.intBitsToFloat((int) (a61Var.a.f() & 4294967295L))) * (dz2Var116.a().b - dz2Var116.b().b) : 0.0d;
                                final ykb ykbVar = kbbVar114;
                                final double d13 = d3;
                                final qv2 qv2Var1111 = qv2Var119;
                                final boolean z1112 = z1111;
                                return a61Var.d(new Function1() { // from class: j3b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj3) throws Throwable {
                                        ko koVar2;
                                        nw6 nw6Var;
                                        qv2 qv2Var1112;
                                        long j1118;
                                        float f13;
                                        nw6 nw6Var2 = (nw6) obj3;
                                        nw6Var2.getClass();
                                        si1 si1Var = nw6Var2.a;
                                        f11 f11Var = n47VarC;
                                        ko koVar3 = koVarF;
                                        if (f11Var != null) {
                                            ykb ykbVar2 = ykbVar;
                                            if (ykbVar2 != null) {
                                                double dDoubleValue3 = ((Number) ykbVar2.getValue()).doubleValue();
                                                double d14 = d13;
                                                double d15 = 0.0d;
                                                if (d14 > 0.0d) {
                                                    double d16 = dDoubleValue3 % d14;
                                                    if (d16 < 0.0d) {
                                                        d16 += d14;
                                                    }
                                                    d15 = d16 / d14;
                                                }
                                                double d17 = d15;
                                                double d18 = d12;
                                                double d19 = d11;
                                                double dE = ksb.e(d18, d19, d17, d19);
                                                float f14 = (float) (dIntBitsToFloat * dE);
                                                float f15 = (float) (dIntBitsToFloat2 * dE);
                                                b20 b20Var = si1Var.b;
                                                long jL = b20Var.L();
                                                b20Var.B().i();
                                                try {
                                                    ((h9d) b20Var.a).m(koVar3, 1);
                                                    ((h9d) si1Var.b.a).z(f14, f15);
                                                    float f16 = -f14;
                                                    float f17 = -f15;
                                                    try {
                                                        j1118 = jL;
                                                        try {
                                                            f13 = f17;
                                                            try {
                                                                pc4.F0(nw6Var2, f11Var, (((long) Float.floatToRawIntBits(f16)) << 32) | (((long) Float.floatToRawIntBits(f17)) & 4294967295L), si1Var.f(), 0.0f, null, 0, 120);
                                                                try {
                                                                    ((h9d) si1Var.b.a).z(f16, f13);
                                                                    ch0.u(b20Var, j1118);
                                                                    koVar2 = koVar3;
                                                                } catch (Throwable th) {
                                                                    th = th;
                                                                    j1118 = j1118;
                                                                    ch0.u(b20Var, j1118);
                                                                    throw th;
                                                                }
                                                            } catch (Throwable th2) {
                                                                th = th2;
                                                                j1118 = j1118;
                                                                try {
                                                                    ((h9d) si1Var.b.a).z(f16, f13);
                                                                    throw th;
                                                                } catch (Throwable th3) {
                                                                    th = th3;
                                                                    ch0.u(b20Var, j1118);
                                                                    throw th;
                                                                }
                                                            }
                                                        } catch (Throwable th4) {
                                                            th = th4;
                                                            f13 = f17;
                                                        }
                                                    } catch (Throwable th5) {
                                                        th = th5;
                                                        f13 = f17;
                                                        j1118 = jL;
                                                    }
                                                } catch (Throwable th6) {
                                                    th = th6;
                                                    j1118 = jL;
                                                }
                                            } else {
                                                koVar2 = koVar3;
                                                pc4.g0(nw6Var2, koVar2, f11Var, 0.0f, null, 60);
                                            }
                                        } else {
                                            koVar2 = koVar3;
                                            qv2 qv2Var1113 = qv2Var1111;
                                            if (qv2Var1113 != null) {
                                                pc4.N0(nw6Var2, koVar2, qv2Var1113.a, 0.0f, null, 60);
                                            }
                                        }
                                        boolean z1113 = z1112;
                                        if (z1113) {
                                            b20 b20Var2 = si1Var.b;
                                            long jL2 = b20Var2.L();
                                            b20Var2.B().i();
                                            try {
                                                ((h9d) b20Var2.a).m(koVar2, 1);
                                                nw6Var2.a();
                                                ch0.u(b20Var2, jL2);
                                            } catch (Throwable th7) {
                                                ch0.u(b20Var2, jL2);
                                                throw th7;
                                            }
                                        }
                                        ko koVar4 = koVar;
                                        if (koVar4 == null || (qv2Var1112 = qv2Var1110) == null) {
                                            nw6Var = nw6Var2;
                                        } else {
                                            pc4.N0(nw6Var2, koVar4, qv2Var1112.a, 0.0f, null, 60);
                                        }
                                        if (!z1113) {
                                            nw6Var = nw6Var2;
                                            nw6Var.a();
                                        }
                                        nw6Var = nw6Var2;
                                        return iic.a;
                                    }
                                });
                            }
                        };
                        qc5Var.o0(objS4);
                    } else {
                        final kbb kbbVar115 = kbbVar2;
                        final boolean z1112 = z8;
                        final qv2 qv2Var1110 = qv2Var7;
                        final dz2 dz2Var116 = dz2Var3;
                        final long j1118 = j;
                        final aj0 aj0Var116 = aj0Var2;
                        objS4 = new Function1() { // from class: i3b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                cz2 cz2Var;
                                cz2 cz2Var2;
                                a61 a61Var = (a61) obj2;
                                a61Var.getClass();
                                t3b t3bVar = (t3b) aj0Var116.d;
                                long jF = a61Var.a.f();
                                float fC = a61Var.c();
                                vv6 layoutDirection = a61Var.a.getLayoutDirection();
                                rn5 rn5Var2 = rn5Var;
                                final ko koVarF = gmf.f(rn5Var2, t3bVar, jF, fC, layoutDirection, 0.0f);
                                dz2 dz2Var117 = dz2Var116;
                                ko koVarA = null;
                                final n47 n47VarC = dz2Var117 != null ? ppb.c(dz2Var117, a61Var.a.f(), j1118) : null;
                                final qv2 qv2Var1111 = qv2Var5;
                                if (qv2Var1111 != null) {
                                    double dC = a61Var.c();
                                    double d10 = d;
                                    ko koVarF2 = gmf.f(rn5Var2.c(d10), t3bVar, a61Var.a.f(), a61Var.c(), a61Var.a.getLayoutDirection(), (float) (dC * d10));
                                    koVarA = oo.a();
                                    koVarA.k(koVarF, koVarF2, 0);
                                }
                                final ko koVar = koVarA;
                                final double d11 = -((dz2Var117 == null || (cz2Var2 = (cz2) jv2.X(dz2Var117.b)) == null) ? 1.0d : cz2Var2.b);
                                final double d12 = 1.0d - ((dz2Var117 == null || (cz2Var = (cz2) jv2.P(dz2Var117.b)) == null) ? 0.0d : cz2Var.b);
                                final double dIntBitsToFloat = dz2Var117 != null ? (dz2Var117.a().a - dz2Var117.b().a) * ((double) Float.intBitsToFloat((int) (a61Var.a.f() >> 32))) : 0.0d;
                                final double dIntBitsToFloat2 = dz2Var117 != null ? ((double) Float.intBitsToFloat((int) (a61Var.a.f() & 4294967295L))) * (dz2Var117.a().b - dz2Var117.b().b) : 0.0d;
                                final ykb ykbVar = kbbVar115;
                                final double d13 = d3;
                                final qv2 qv2Var1112 = qv2Var1110;
                                final boolean z1113 = z1112;
                                return a61Var.d(new Function1() { // from class: j3b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj3) throws Throwable {
                                        ko koVar2;
                                        nw6 nw6Var;
                                        qv2 qv2Var1113;
                                        long j1119;
                                        float f13;
                                        nw6 nw6Var2 = (nw6) obj3;
                                        nw6Var2.getClass();
                                        si1 si1Var = nw6Var2.a;
                                        f11 f11Var = n47VarC;
                                        ko koVar3 = koVarF;
                                        if (f11Var != null) {
                                            ykb ykbVar2 = ykbVar;
                                            if (ykbVar2 != null) {
                                                double dDoubleValue3 = ((Number) ykbVar2.getValue()).doubleValue();
                                                double d14 = d13;
                                                double d15 = 0.0d;
                                                if (d14 > 0.0d) {
                                                    double d16 = dDoubleValue3 % d14;
                                                    if (d16 < 0.0d) {
                                                        d16 += d14;
                                                    }
                                                    d15 = d16 / d14;
                                                }
                                                double d17 = d15;
                                                double d18 = d12;
                                                double d19 = d11;
                                                double dE = ksb.e(d18, d19, d17, d19);
                                                float f14 = (float) (dIntBitsToFloat * dE);
                                                float f15 = (float) (dIntBitsToFloat2 * dE);
                                                b20 b20Var = si1Var.b;
                                                long jL = b20Var.L();
                                                b20Var.B().i();
                                                try {
                                                    ((h9d) b20Var.a).m(koVar3, 1);
                                                    ((h9d) si1Var.b.a).z(f14, f15);
                                                    float f16 = -f14;
                                                    float f17 = -f15;
                                                    try {
                                                        j1119 = jL;
                                                        try {
                                                            f13 = f17;
                                                            try {
                                                                pc4.F0(nw6Var2, f11Var, (((long) Float.floatToRawIntBits(f16)) << 32) | (((long) Float.floatToRawIntBits(f17)) & 4294967295L), si1Var.f(), 0.0f, null, 0, 120);
                                                                try {
                                                                    ((h9d) si1Var.b.a).z(f16, f13);
                                                                    ch0.u(b20Var, j1119);
                                                                    koVar2 = koVar3;
                                                                } catch (Throwable th) {
                                                                    th = th;
                                                                    j1119 = j1119;
                                                                    ch0.u(b20Var, j1119);
                                                                    throw th;
                                                                }
                                                            } catch (Throwable th2) {
                                                                th = th2;
                                                                j1119 = j1119;
                                                                try {
                                                                    ((h9d) si1Var.b.a).z(f16, f13);
                                                                    throw th;
                                                                } catch (Throwable th3) {
                                                                    th = th3;
                                                                    ch0.u(b20Var, j1119);
                                                                    throw th;
                                                                }
                                                            }
                                                        } catch (Throwable th4) {
                                                            th = th4;
                                                            f13 = f17;
                                                        }
                                                    } catch (Throwable th5) {
                                                        th = th5;
                                                        f13 = f17;
                                                        j1119 = jL;
                                                    }
                                                } catch (Throwable th6) {
                                                    th = th6;
                                                    j1119 = jL;
                                                }
                                            } else {
                                                koVar2 = koVar3;
                                                pc4.g0(nw6Var2, koVar2, f11Var, 0.0f, null, 60);
                                            }
                                        } else {
                                            koVar2 = koVar3;
                                            qv2 qv2Var1114 = qv2Var1112;
                                            if (qv2Var1114 != null) {
                                                pc4.N0(nw6Var2, koVar2, qv2Var1114.a, 0.0f, null, 60);
                                            }
                                        }
                                        boolean z1114 = z1113;
                                        if (z1114) {
                                            b20 b20Var2 = si1Var.b;
                                            long jL2 = b20Var2.L();
                                            b20Var2.B().i();
                                            try {
                                                ((h9d) b20Var2.a).m(koVar2, 1);
                                                nw6Var2.a();
                                                ch0.u(b20Var2, jL2);
                                            } catch (Throwable th7) {
                                                ch0.u(b20Var2, jL2);
                                                throw th7;
                                            }
                                        }
                                        ko koVar4 = koVar;
                                        if (koVar4 == null || (qv2Var1113 = qv2Var1111) == null) {
                                            nw6Var = nw6Var2;
                                        } else {
                                            pc4.N0(nw6Var2, koVar4, qv2Var1113.a, 0.0f, null, 60);
                                        }
                                        if (!z1114) {
                                            nw6Var = nw6Var2;
                                            nw6Var.a();
                                        }
                                        nw6Var = nw6Var2;
                                        return iic.a;
                                    }
                                });
                            }
                        };
                        qc5Var.o0(objS4);
                    }
                    i1f.a(qc5Var, modifierE1116.e(m8b.c).e(t79Var).e(xye.c(modifier2, (Function1) objS4)).e(modifier3));
                } else if (!(oifVar instanceof iy2) && oifVar != null) {
                    x21.d();
                    return;
                }
                qv2Var = null;
                if (oifVar instanceof iy2) {
                    iy2Var = (iy2) oifVar;
                } else {
                    iy2Var = null;
                }
                if (iy2Var != null) {
                    dz2Var = iy2Var.b;
                } else {
                    dz2Var = null;
                }
                iffVar = (iff) aj0Var3.a;
                if (iffVar instanceof ey2) {
                    g9cVar = g9cVar3;
                    pc6Var = pc6Var2;
                    qv2Var3 = new qv2(lf5.a(((ey2) iffVar).b, j3));
                } else {
                    g9cVar = g9cVar3;
                    pc6Var = pc6Var2;
                    if (iffVar instanceof fy2) {
                        c9cVarN = xbf.n(bv4.d(bv4.b(((fy2) iffVar).b, nr4Var)));
                        if (c9cVarN != null) {
                            qv2Var3 = new qv2(lf5.a(c9cVarN, j3));
                        }
                    } else if (iffVar != null) {
                        x21.d();
                        return;
                    }
                    qv2Var3 = null;
                }
                pifVar = (pif) aj0Var3.h;
                if (pifVar != null) {
                    dDoubleValue = 1.0d;
                } else {
                    dDoubleValue = 1.0d;
                }
                d = dDoubleValue;
                if (qv2Var == null) {
                    if (dz2Var != null) {
                        arrayList = dz2Var.b;
                        if (arrayList.isEmpty()) {
                            qv2Var4 = qv2Var;
                        } else {
                            size = arrayList.size();
                            qv2Var4 = qv2Var;
                            i3 = 0;
                            while (true) {
                                if (i3 < size) {
                                    Object obj2 = arrayList.get(i3);
                                    i4 = i3 + 1;
                                    c9cVar = ((cz2) obj2).a;
                                    arrayList2 = arrayList;
                                    if (c9cVar instanceof b9c) {
                                        d2 = ((b9c) c9cVar).d;
                                    } else {
                                        if (!(c9cVar instanceof a9c)) {
                                            x21.d();
                                            return;
                                        }
                                        d2 = ((a9c) c9cVar).a;
                                    }
                                    if (d2 <= 0.0d) {
                                        arrayList = arrayList2;
                                        i3 = i4;
                                    }
                                }
                            }
                        }
                        if (qv2Var3 != null) {
                            z2 = false;
                        }
                    } else {
                        qv2Var4 = qv2Var;
                        if (qv2Var3 != null) {
                            z2 = false;
                        }
                    }
                    z2 = true;
                } else {
                    if (dz2Var != null) {
                        arrayList = dz2Var.b;
                        if (arrayList.isEmpty()) {
                            qv2Var4 = qv2Var;
                        } else {
                            size = arrayList.size();
                            qv2Var4 = qv2Var;
                            i3 = 0;
                            while (true) {
                                if (i3 < size) {
                                    Object obj3 = arrayList.get(i3);
                                    i4 = i3 + 1;
                                    c9cVar = ((cz2) obj3).a;
                                    arrayList2 = arrayList;
                                    if (c9cVar instanceof b9c) {
                                        d2 = ((b9c) c9cVar).d;
                                    } else {
                                        if (!(c9cVar instanceof a9c)) {
                                            x21.d();
                                            return;
                                        }
                                        d2 = ((a9c) c9cVar).a;
                                    }
                                    if (d2 <= 0.0d) {
                                        arrayList = arrayList2;
                                        i3 = i4;
                                    }
                                }
                            }
                        }
                        if (qv2Var3 != null) {
                            z2 = false;
                        }
                    } else {
                        qv2Var4 = qv2Var;
                        if (qv2Var3 != null) {
                            z2 = false;
                        }
                    }
                    z2 = true;
                }
                list = (List) iz2Var.i.get("tap");
                r08Var = r08.b;
                j48 j48Var4 = s43.a;
                if (z) {
                    qc5Var.e0(-986013501);
                    qc5Var.q(false);
                    r08Var2 = r08Var;
                } else {
                    if (list != null) {
                        qc5Var.e0(-986011170);
                        pn5 pn5Var4 = pn5.b;
                        if ((i6 & 14) != 4) {
                            z3 = true;
                        } else {
                            z3 = true;
                        }
                        zI = z3 | qc5Var.i(list);
                        objS = qc5Var.S();
                        if (zI) {
                            objS = new x26(z80Var, list, 2);
                            qc5Var.o0(objS);
                        } else {
                            objS = new x26(z80Var, list, 2);
                            qc5Var.o0(objS);
                        }
                        Modifier modifierF4 = ppb.f(r08Var, pn5Var4, true, false, null, 0.0d, null, null, false, (ma5) objS, 480);
                        r08Var2 = r08Var;
                        qc5Var.q(false);
                        modifierB = modifierF4;
                    } else {
                        r08Var2 = r08Var;
                        if (z2) {
                            qc5Var.e0(-986005046);
                            qc5Var.q(false);
                            modifierB = ppb.b(r08Var2);
                        } else {
                            qc5Var.e0(-986003901);
                            qc5Var.q(false);
                        }
                    }
                    if (dz2Var == null) {
                        z4 = false;
                    } else {
                        z4 = false;
                    }
                    z5 = z4;
                    r28Var = (r28) rd6Var.d.a.get("gradient-sweep");
                    if (r28Var != null) {
                        modifier = modifierB;
                        Double d10 = (Double) r28Var.c.get("period");
                        if (d10 != null) {
                        }
                        d3 = dDoubleValue2;
                        if (z5) {
                            qc5Var.e0(-985995926);
                            dx8VarF = bpf.f(r28Var, qc5Var, 48);
                            z6 = false;
                            qc5Var.q(false);
                        } else {
                            z6 = false;
                            qc5Var.e0(-501082142);
                            qc5Var.q(false);
                            dx8VarF = null;
                        }
                        if (dx8VarF != null) {
                            qc5Var.e0(-985993083);
                            kbb kbbVarA13 = bpf.a(!dx8VarF.b, qc5Var);
                            qc5Var.q(z6);
                            kbbVar = kbbVarA13;
                        } else {
                            qc5Var.e0(-500968062);
                            qc5Var.q(z6);
                            kbbVar = null;
                        }
                        zI2 = qc5Var.i(aj0Var3);
                        objS2 = qc5Var.S();
                        if (zI2) {
                            final int i11113 = 0;
                            objS2 = new Function1() { // from class: h3b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj4) {
                                    int i11114 = i11113;
                                    iic iicVar = iic.a;
                                    aj0 aj0Var117 = aj0Var3;
                                    fw9 fw9Var = (fw9) obj4;
                                    fw9Var.getClass();
                                    switch (i11114) {
                                        case 0:
                                            Double d11 = (Double) aj0Var117.g;
                                            fw9Var.l((float) (d11 != null ? d11.doubleValue() : 0.0d));
                                            break;
                                        default:
                                            mh8 mh8Var = (mh8) aj0Var117.b;
                                            if (mh8Var != null) {
                                                fw9Var.x((float) (mh8Var.a * ((double) fw9Var.E1.c())));
                                                fw9Var.z((float) (mh8Var.b * ((double) fw9Var.E1.c())));
                                            }
                                            break;
                                    }
                                    return iicVar;
                                }
                            };
                            qc5Var.o0(objS2);
                        } else {
                            final int i11114 = 0;
                            objS2 = new Function1() { // from class: h3b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj4) {
                                    int i11115 = i11114;
                                    iic iicVar = iic.a;
                                    aj0 aj0Var117 = aj0Var3;
                                    fw9 fw9Var = (fw9) obj4;
                                    fw9Var.getClass();
                                    switch (i11115) {
                                        case 0:
                                            Double d11 = (Double) aj0Var117.g;
                                            fw9Var.l((float) (d11 != null ? d11.doubleValue() : 0.0d));
                                            break;
                                        default:
                                            mh8 mh8Var = (mh8) aj0Var117.b;
                                            if (mh8Var != null) {
                                                fw9Var.x((float) (mh8Var.a * ((double) fw9Var.E1.c())));
                                                fw9Var.z((float) (mh8Var.b * ((double) fw9Var.E1.c())));
                                            }
                                            break;
                                    }
                                    return iicVar;
                                }
                            };
                            qc5Var.o0(objS2);
                        }
                        Modifier modifierE1117 = w2f.e(r08Var2, (Function1) objS2);
                        zI3 = qc5Var.i(aj0Var3);
                        objS3 = qc5Var.S();
                        if (zI3) {
                            objS3 = new Function1() { // from class: h3b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj4) {
                                    int i11115 = i7;
                                    iic iicVar = iic.a;
                                    aj0 aj0Var117 = aj0Var3;
                                    fw9 fw9Var = (fw9) obj4;
                                    fw9Var.getClass();
                                    switch (i11115) {
                                        case 0:
                                            Double d11 = (Double) aj0Var117.g;
                                            fw9Var.l((float) (d11 != null ? d11.doubleValue() : 0.0d));
                                            break;
                                        default:
                                            mh8 mh8Var = (mh8) aj0Var117.b;
                                            if (mh8Var != null) {
                                                fw9Var.x((float) (mh8Var.a * ((double) fw9Var.E1.c())));
                                                fw9Var.z((float) (mh8Var.b * ((double) fw9Var.E1.c())));
                                            }
                                            break;
                                    }
                                    return iicVar;
                                }
                            };
                            qc5Var.o0(objS3);
                        } else {
                            objS3 = new Function1() { // from class: h3b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj4) {
                                    int i11115 = i7;
                                    iic iicVar = iic.a;
                                    aj0 aj0Var117 = aj0Var3;
                                    fw9 fw9Var = (fw9) obj4;
                                    fw9Var.getClass();
                                    switch (i11115) {
                                        case 0:
                                            Double d11 = (Double) aj0Var117.g;
                                            fw9Var.l((float) (d11 != null ? d11.doubleValue() : 0.0d));
                                            break;
                                        default:
                                            mh8 mh8Var = (mh8) aj0Var117.b;
                                            if (mh8Var != null) {
                                                fw9Var.x((float) (mh8Var.a * ((double) fw9Var.E1.c())));
                                                fw9Var.z((float) (mh8Var.b * ((double) fw9Var.E1.c())));
                                            }
                                            break;
                                    }
                                    return iicVar;
                                }
                            };
                            qc5Var.o0(objS3);
                        }
                        Modifier modifierE1118 = w2f.e(modifierE1117, (Function1) objS3);
                        Modifier modifier118 = z80Var.f;
                        r28 r28Var14 = ipb.a;
                        qv2Var5 = qv2Var3;
                        g9cVar2 = g9cVar;
                        r08Var3 = r08Var2;
                        qv2Var6 = qv2Var4;
                        aj0Var = aj0Var3;
                        Modifier modifier119 = modifier;
                        dx8Var = dx8VarF;
                        dz2Var2 = dz2Var;
                        Modifier modifierE1119 = modifier118.e(ipb.d(du9Var, nr4Var, g9cVar2, modifier119, null, null, null, null, null, qc5Var, 0, 1008)).e(modifierE1118);
                        iOrdinal = ((t3b) aj0Var.d).ordinal();
                        if (iOrdinal != 0) {
                            rn5VarE = in5.b;
                        } else if (iOrdinal != 1) {
                            rn5VarE = jn5.b;
                        } else if (iOrdinal != 2) {
                            rn5VarE = pn5.b;
                        } else if (iOrdinal == 3) {
                            x21.d();
                            return;
                        } else {
                            int i11115 = rn5.a;
                            rn5VarE = ood.e(z80Var.b);
                        }
                        if (dx8Var != null) {
                            kbbVar2 = null;
                        } else {
                            kbbVar2 = null;
                        }
                        bool = (Boolean) aj0Var.e;
                        bool2 = Boolean.TRUE;
                        if (rg6.d(bool, bool2)) {
                            i46 i46Var13 = rd6Var.o;
                            i46Var13.getClass();
                            t79Var = new t79(i46Var13);
                        } else {
                            t79Var = r08Var3;
                        }
                        if (rg6.d((Boolean) aj0Var.f, bool2)) {
                            n89Var = pc6Var.E;
                        } else {
                            n89Var = null;
                        }
                        if (n89Var == null) {
                            qc5Var.e0(-500120025);
                            qc5Var.q(false);
                            aj0Var2 = aj0Var;
                            t79Var = t79Var;
                            dz2Var3 = dz2Var2;
                            modifier3 = r08Var3;
                            modifier2 = modifier3;
                            z7 = false;
                            qv2Var7 = qv2Var6;
                        } else {
                            qc5Var.e0(-500066891);
                            h89 h89VarD13 = adf.d(qc5Var);
                            c9cVar2 = (c9c) g9cVar2.a.get("surfaceScreen");
                            if (c9cVar2 != null) {
                                j = j3;
                                jA = lf5.a(c9cVar2, j);
                            } else {
                                j = j3;
                                jA = qv2.e;
                            }
                            long j1119 = jA;
                            if (dz2Var2 != null) {
                                dz2Var3 = dz2Var2;
                                arrayList3 = dz2Var3.b;
                                arrayList4 = new ArrayList(kv2.d(arrayList3, 10));
                                size2 = arrayList3.size();
                                i5 = 0;
                                while (i5 < size2) {
                                    arrayList4.add(new qv2(lf5.a(((cz2) arrayList3.get(i5)).a, j)));
                                    i5++;
                                    size2 = size2;
                                    aj0Var = aj0Var;
                                }
                                aj0Var2 = aj0Var;
                                listM = arrayList4;
                                qv2Var7 = qv2Var6;
                            } else {
                                aj0Var2 = aj0Var;
                                dz2Var3 = dz2Var2;
                                qv2Var7 = qv2Var6;
                                if (qv2Var7 != null) {
                                    j2 = qv2Var7.a;
                                } else {
                                    j2 = qv2.i;
                                }
                                listM = kv2.m(new qv2(j2));
                            }
                            long jD13 = irf.d(j1119, listM);
                            modifier2 = r08Var3;
                            Modifier modifierC13 = adf.c(modifier2, n89Var.a, h89VarD13);
                            Float f13 = irf.f(n89Var.b, jD13);
                            modifierC13.getClass();
                            Modifier modifierA13 = k76.a(modifierC13, h89VarD13.a, new ilb(h89VarD13, jD13, f13));
                            z7 = false;
                            qc5Var.q(false);
                            modifier3 = modifierA13;
                        }
                        if (n89Var != null) {
                            j = j3;
                            z8 = true;
                        } else {
                            j = j3;
                            z8 = z7;
                        }
                        rn5Var = rn5VarE;
                        zI4 = qc5Var.i(rn5VarE) | qc5Var.i(aj0Var2) | qc5Var.i(dz2Var3) | qc5Var.f(j) | qc5Var.g(qv2Var5) | qc5Var.c(d) | qc5Var.g(kbbVar2) | qc5Var.c(d3) | qc5Var.g(qv2Var7) | qc5Var.h(z8);
                        objS4 = qc5Var.S();
                        if (zI4) {
                            final kbb kbbVar116 = kbbVar2;
                            final boolean z1113 = z8;
                            final qv2 qv2Var1111 = qv2Var7;
                            final dz2 dz2Var117 = dz2Var3;
                            final long j11110 = j;
                            final aj0 aj0Var117 = aj0Var2;
                            objS4 = new Function1() { // from class: i3b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj4) {
                                    cz2 cz2Var;
                                    cz2 cz2Var2;
                                    a61 a61Var = (a61) obj4;
                                    a61Var.getClass();
                                    t3b t3bVar = (t3b) aj0Var117.d;
                                    long jF = a61Var.a.f();
                                    float fC = a61Var.c();
                                    vv6 layoutDirection = a61Var.a.getLayoutDirection();
                                    rn5 rn5Var2 = rn5Var;
                                    final ko koVarF = gmf.f(rn5Var2, t3bVar, jF, fC, layoutDirection, 0.0f);
                                    dz2 dz2Var118 = dz2Var117;
                                    ko koVarA = null;
                                    final n47 n47VarC = dz2Var118 != null ? ppb.c(dz2Var118, a61Var.a.f(), j11110) : null;
                                    final qv2 qv2Var1112 = qv2Var5;
                                    if (qv2Var1112 != null) {
                                        double dC = a61Var.c();
                                        double d11 = d;
                                        ko koVarF2 = gmf.f(rn5Var2.c(d11), t3bVar, a61Var.a.f(), a61Var.c(), a61Var.a.getLayoutDirection(), (float) (dC * d11));
                                        koVarA = oo.a();
                                        koVarA.k(koVarF, koVarF2, 0);
                                    }
                                    final ko koVar = koVarA;
                                    final double d12 = -((dz2Var118 == null || (cz2Var2 = (cz2) jv2.X(dz2Var118.b)) == null) ? 1.0d : cz2Var2.b);
                                    final double d13 = 1.0d - ((dz2Var118 == null || (cz2Var = (cz2) jv2.P(dz2Var118.b)) == null) ? 0.0d : cz2Var.b);
                                    final double dIntBitsToFloat = dz2Var118 != null ? (dz2Var118.a().a - dz2Var118.b().a) * ((double) Float.intBitsToFloat((int) (a61Var.a.f() >> 32))) : 0.0d;
                                    final double dIntBitsToFloat2 = dz2Var118 != null ? ((double) Float.intBitsToFloat((int) (a61Var.a.f() & 4294967295L))) * (dz2Var118.a().b - dz2Var118.b().b) : 0.0d;
                                    final ykb ykbVar = kbbVar116;
                                    final double d14 = d3;
                                    final qv2 qv2Var1113 = qv2Var1111;
                                    final boolean z1114 = z1113;
                                    return a61Var.d(new Function1() { // from class: j3b
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj5) throws Throwable {
                                            ko koVar2;
                                            nw6 nw6Var;
                                            qv2 qv2Var1114;
                                            long j11111;
                                            float f14;
                                            nw6 nw6Var2 = (nw6) obj5;
                                            nw6Var2.getClass();
                                            si1 si1Var = nw6Var2.a;
                                            f11 f11Var = n47VarC;
                                            ko koVar3 = koVarF;
                                            if (f11Var != null) {
                                                ykb ykbVar2 = ykbVar;
                                                if (ykbVar2 != null) {
                                                    double dDoubleValue3 = ((Number) ykbVar2.getValue()).doubleValue();
                                                    double d15 = d14;
                                                    double d16 = 0.0d;
                                                    if (d15 > 0.0d) {
                                                        double d17 = dDoubleValue3 % d15;
                                                        if (d17 < 0.0d) {
                                                            d17 += d15;
                                                        }
                                                        d16 = d17 / d15;
                                                    }
                                                    double d18 = d16;
                                                    double d19 = d13;
                                                    double d110 = d12;
                                                    double dE = ksb.e(d19, d110, d18, d110);
                                                    float f15 = (float) (dIntBitsToFloat * dE);
                                                    float f16 = (float) (dIntBitsToFloat2 * dE);
                                                    b20 b20Var = si1Var.b;
                                                    long jL = b20Var.L();
                                                    b20Var.B().i();
                                                    try {
                                                        ((h9d) b20Var.a).m(koVar3, 1);
                                                        ((h9d) si1Var.b.a).z(f15, f16);
                                                        float f17 = -f15;
                                                        float f18 = -f16;
                                                        try {
                                                            j11111 = jL;
                                                            try {
                                                                f14 = f18;
                                                                try {
                                                                    pc4.F0(nw6Var2, f11Var, (((long) Float.floatToRawIntBits(f17)) << 32) | (((long) Float.floatToRawIntBits(f18)) & 4294967295L), si1Var.f(), 0.0f, null, 0, 120);
                                                                    try {
                                                                        ((h9d) si1Var.b.a).z(f17, f14);
                                                                        ch0.u(b20Var, j11111);
                                                                        koVar2 = koVar3;
                                                                    } catch (Throwable th) {
                                                                        th = th;
                                                                        j11111 = j11111;
                                                                        ch0.u(b20Var, j11111);
                                                                        throw th;
                                                                    }
                                                                } catch (Throwable th2) {
                                                                    th = th2;
                                                                    j11111 = j11111;
                                                                    try {
                                                                        ((h9d) si1Var.b.a).z(f17, f14);
                                                                        throw th;
                                                                    } catch (Throwable th3) {
                                                                        th = th3;
                                                                        ch0.u(b20Var, j11111);
                                                                        throw th;
                                                                    }
                                                                }
                                                            } catch (Throwable th4) {
                                                                th = th4;
                                                                f14 = f18;
                                                            }
                                                        } catch (Throwable th5) {
                                                            th = th5;
                                                            f14 = f18;
                                                            j11111 = jL;
                                                        }
                                                    } catch (Throwable th6) {
                                                        th = th6;
                                                        j11111 = jL;
                                                    }
                                                } else {
                                                    koVar2 = koVar3;
                                                    pc4.g0(nw6Var2, koVar2, f11Var, 0.0f, null, 60);
                                                }
                                            } else {
                                                koVar2 = koVar3;
                                                qv2 qv2Var1115 = qv2Var1113;
                                                if (qv2Var1115 != null) {
                                                    pc4.N0(nw6Var2, koVar2, qv2Var1115.a, 0.0f, null, 60);
                                                }
                                            }
                                            boolean z1115 = z1114;
                                            if (z1115) {
                                                b20 b20Var2 = si1Var.b;
                                                long jL2 = b20Var2.L();
                                                b20Var2.B().i();
                                                try {
                                                    ((h9d) b20Var2.a).m(koVar2, 1);
                                                    nw6Var2.a();
                                                    ch0.u(b20Var2, jL2);
                                                } catch (Throwable th7) {
                                                    ch0.u(b20Var2, jL2);
                                                    throw th7;
                                                }
                                            }
                                            ko koVar4 = koVar;
                                            if (koVar4 == null || (qv2Var1114 = qv2Var1112) == null) {
                                                nw6Var = nw6Var2;
                                            } else {
                                                pc4.N0(nw6Var2, koVar4, qv2Var1114.a, 0.0f, null, 60);
                                            }
                                            if (!z1115) {
                                                nw6Var = nw6Var2;
                                                nw6Var.a();
                                            }
                                            nw6Var = nw6Var2;
                                            return iic.a;
                                        }
                                    });
                                }
                            };
                            qc5Var.o0(objS4);
                        } else {
                            final kbb kbbVar117 = kbbVar2;
                            final boolean z1114 = z8;
                            final qv2 qv2Var1112 = qv2Var7;
                            final dz2 dz2Var118 = dz2Var3;
                            final long j11111 = j;
                            final aj0 aj0Var118 = aj0Var2;
                            objS4 = new Function1() { // from class: i3b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj4) {
                                    cz2 cz2Var;
                                    cz2 cz2Var2;
                                    a61 a61Var = (a61) obj4;
                                    a61Var.getClass();
                                    t3b t3bVar = (t3b) aj0Var118.d;
                                    long jF = a61Var.a.f();
                                    float fC = a61Var.c();
                                    vv6 layoutDirection = a61Var.a.getLayoutDirection();
                                    rn5 rn5Var2 = rn5Var;
                                    final ko koVarF = gmf.f(rn5Var2, t3bVar, jF, fC, layoutDirection, 0.0f);
                                    dz2 dz2Var119 = dz2Var118;
                                    ko koVarA = null;
                                    final n47 n47VarC = dz2Var119 != null ? ppb.c(dz2Var119, a61Var.a.f(), j11111) : null;
                                    final qv2 qv2Var1113 = qv2Var5;
                                    if (qv2Var1113 != null) {
                                        double dC = a61Var.c();
                                        double d11 = d;
                                        ko koVarF2 = gmf.f(rn5Var2.c(d11), t3bVar, a61Var.a.f(), a61Var.c(), a61Var.a.getLayoutDirection(), (float) (dC * d11));
                                        koVarA = oo.a();
                                        koVarA.k(koVarF, koVarF2, 0);
                                    }
                                    final ko koVar = koVarA;
                                    final double d12 = -((dz2Var119 == null || (cz2Var2 = (cz2) jv2.X(dz2Var119.b)) == null) ? 1.0d : cz2Var2.b);
                                    final double d13 = 1.0d - ((dz2Var119 == null || (cz2Var = (cz2) jv2.P(dz2Var119.b)) == null) ? 0.0d : cz2Var.b);
                                    final double dIntBitsToFloat = dz2Var119 != null ? (dz2Var119.a().a - dz2Var119.b().a) * ((double) Float.intBitsToFloat((int) (a61Var.a.f() >> 32))) : 0.0d;
                                    final double dIntBitsToFloat2 = dz2Var119 != null ? ((double) Float.intBitsToFloat((int) (a61Var.a.f() & 4294967295L))) * (dz2Var119.a().b - dz2Var119.b().b) : 0.0d;
                                    final ykb ykbVar = kbbVar117;
                                    final double d14 = d3;
                                    final qv2 qv2Var1114 = qv2Var1112;
                                    final boolean z1115 = z1114;
                                    return a61Var.d(new Function1() { // from class: j3b
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj5) throws Throwable {
                                            ko koVar2;
                                            nw6 nw6Var;
                                            qv2 qv2Var1115;
                                            long j11112;
                                            float f14;
                                            nw6 nw6Var2 = (nw6) obj5;
                                            nw6Var2.getClass();
                                            si1 si1Var = nw6Var2.a;
                                            f11 f11Var = n47VarC;
                                            ko koVar3 = koVarF;
                                            if (f11Var != null) {
                                                ykb ykbVar2 = ykbVar;
                                                if (ykbVar2 != null) {
                                                    double dDoubleValue3 = ((Number) ykbVar2.getValue()).doubleValue();
                                                    double d15 = d14;
                                                    double d16 = 0.0d;
                                                    if (d15 > 0.0d) {
                                                        double d17 = dDoubleValue3 % d15;
                                                        if (d17 < 0.0d) {
                                                            d17 += d15;
                                                        }
                                                        d16 = d17 / d15;
                                                    }
                                                    double d18 = d16;
                                                    double d19 = d13;
                                                    double d110 = d12;
                                                    double dE = ksb.e(d19, d110, d18, d110);
                                                    float f15 = (float) (dIntBitsToFloat * dE);
                                                    float f16 = (float) (dIntBitsToFloat2 * dE);
                                                    b20 b20Var = si1Var.b;
                                                    long jL = b20Var.L();
                                                    b20Var.B().i();
                                                    try {
                                                        ((h9d) b20Var.a).m(koVar3, 1);
                                                        ((h9d) si1Var.b.a).z(f15, f16);
                                                        float f17 = -f15;
                                                        float f18 = -f16;
                                                        try {
                                                            j11112 = jL;
                                                            try {
                                                                f14 = f18;
                                                                try {
                                                                    pc4.F0(nw6Var2, f11Var, (((long) Float.floatToRawIntBits(f17)) << 32) | (((long) Float.floatToRawIntBits(f18)) & 4294967295L), si1Var.f(), 0.0f, null, 0, 120);
                                                                    try {
                                                                        ((h9d) si1Var.b.a).z(f17, f14);
                                                                        ch0.u(b20Var, j11112);
                                                                        koVar2 = koVar3;
                                                                    } catch (Throwable th) {
                                                                        th = th;
                                                                        j11112 = j11112;
                                                                        ch0.u(b20Var, j11112);
                                                                        throw th;
                                                                    }
                                                                } catch (Throwable th2) {
                                                                    th = th2;
                                                                    j11112 = j11112;
                                                                    try {
                                                                        ((h9d) si1Var.b.a).z(f17, f14);
                                                                        throw th;
                                                                    } catch (Throwable th3) {
                                                                        th = th3;
                                                                        ch0.u(b20Var, j11112);
                                                                        throw th;
                                                                    }
                                                                }
                                                            } catch (Throwable th4) {
                                                                th = th4;
                                                                f14 = f18;
                                                            }
                                                        } catch (Throwable th5) {
                                                            th = th5;
                                                            f14 = f18;
                                                            j11112 = jL;
                                                        }
                                                    } catch (Throwable th6) {
                                                        th = th6;
                                                        j11112 = jL;
                                                    }
                                                } else {
                                                    koVar2 = koVar3;
                                                    pc4.g0(nw6Var2, koVar2, f11Var, 0.0f, null, 60);
                                                }
                                            } else {
                                                koVar2 = koVar3;
                                                qv2 qv2Var1116 = qv2Var1114;
                                                if (qv2Var1116 != null) {
                                                    pc4.N0(nw6Var2, koVar2, qv2Var1116.a, 0.0f, null, 60);
                                                }
                                            }
                                            boolean z1116 = z1115;
                                            if (z1116) {
                                                b20 b20Var2 = si1Var.b;
                                                long jL2 = b20Var2.L();
                                                b20Var2.B().i();
                                                try {
                                                    ((h9d) b20Var2.a).m(koVar2, 1);
                                                    nw6Var2.a();
                                                    ch0.u(b20Var2, jL2);
                                                } catch (Throwable th7) {
                                                    ch0.u(b20Var2, jL2);
                                                    throw th7;
                                                }
                                            }
                                            ko koVar4 = koVar;
                                            if (koVar4 == null || (qv2Var1115 = qv2Var1113) == null) {
                                                nw6Var = nw6Var2;
                                            } else {
                                                pc4.N0(nw6Var2, koVar4, qv2Var1115.a, 0.0f, null, 60);
                                            }
                                            if (!z1116) {
                                                nw6Var = nw6Var2;
                                                nw6Var.a();
                                            }
                                            nw6Var = nw6Var2;
                                            return iic.a;
                                        }
                                    });
                                }
                            };
                            qc5Var.o0(objS4);
                        }
                        i1f.a(qc5Var, modifierE1119.e(m8b.c).e(t79Var).e(xye.c(modifier2, (Function1) objS4)).e(modifier3));
                    } else {
                        modifier = modifierB;
                    }
                    d3 = dDoubleValue2;
                    if (z5) {
                        qc5Var.e0(-985995926);
                        dx8VarF = bpf.f(r28Var, qc5Var, 48);
                        z6 = false;
                        qc5Var.q(false);
                    } else {
                        z6 = false;
                        qc5Var.e0(-501082142);
                        qc5Var.q(false);
                        dx8VarF = null;
                    }
                    if (dx8VarF != null) {
                        qc5Var.e0(-985993083);
                        kbb kbbVarA14 = bpf.a(!dx8VarF.b, qc5Var);
                        qc5Var.q(z6);
                        kbbVar = kbbVarA14;
                    } else {
                        qc5Var.e0(-500968062);
                        qc5Var.q(z6);
                        kbbVar = null;
                    }
                    zI2 = qc5Var.i(aj0Var3);
                    objS2 = qc5Var.S();
                    if (zI2) {
                        final int i11116 = 0;
                        objS2 = new Function1() { // from class: h3b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj4) {
                                int i11117 = i11116;
                                iic iicVar = iic.a;
                                aj0 aj0Var119 = aj0Var3;
                                fw9 fw9Var = (fw9) obj4;
                                fw9Var.getClass();
                                switch (i11117) {
                                    case 0:
                                        Double d11 = (Double) aj0Var119.g;
                                        fw9Var.l((float) (d11 != null ? d11.doubleValue() : 0.0d));
                                        break;
                                    default:
                                        mh8 mh8Var = (mh8) aj0Var119.b;
                                        if (mh8Var != null) {
                                            fw9Var.x((float) (mh8Var.a * ((double) fw9Var.E1.c())));
                                            fw9Var.z((float) (mh8Var.b * ((double) fw9Var.E1.c())));
                                        }
                                        break;
                                }
                                return iicVar;
                            }
                        };
                        qc5Var.o0(objS2);
                    } else {
                        final int i11117 = 0;
                        objS2 = new Function1() { // from class: h3b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj4) {
                                int i11118 = i11117;
                                iic iicVar = iic.a;
                                aj0 aj0Var119 = aj0Var3;
                                fw9 fw9Var = (fw9) obj4;
                                fw9Var.getClass();
                                switch (i11118) {
                                    case 0:
                                        Double d11 = (Double) aj0Var119.g;
                                        fw9Var.l((float) (d11 != null ? d11.doubleValue() : 0.0d));
                                        break;
                                    default:
                                        mh8 mh8Var = (mh8) aj0Var119.b;
                                        if (mh8Var != null) {
                                            fw9Var.x((float) (mh8Var.a * ((double) fw9Var.E1.c())));
                                            fw9Var.z((float) (mh8Var.b * ((double) fw9Var.E1.c())));
                                        }
                                        break;
                                }
                                return iicVar;
                            }
                        };
                        qc5Var.o0(objS2);
                    }
                    Modifier modifierE11110 = w2f.e(r08Var2, (Function1) objS2);
                    zI3 = qc5Var.i(aj0Var3);
                    objS3 = qc5Var.S();
                    if (zI3) {
                        objS3 = new Function1() { // from class: h3b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj4) {
                                int i11118 = i7;
                                iic iicVar = iic.a;
                                aj0 aj0Var119 = aj0Var3;
                                fw9 fw9Var = (fw9) obj4;
                                fw9Var.getClass();
                                switch (i11118) {
                                    case 0:
                                        Double d11 = (Double) aj0Var119.g;
                                        fw9Var.l((float) (d11 != null ? d11.doubleValue() : 0.0d));
                                        break;
                                    default:
                                        mh8 mh8Var = (mh8) aj0Var119.b;
                                        if (mh8Var != null) {
                                            fw9Var.x((float) (mh8Var.a * ((double) fw9Var.E1.c())));
                                            fw9Var.z((float) (mh8Var.b * ((double) fw9Var.E1.c())));
                                        }
                                        break;
                                }
                                return iicVar;
                            }
                        };
                        qc5Var.o0(objS3);
                    } else {
                        objS3 = new Function1() { // from class: h3b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj4) {
                                int i11118 = i7;
                                iic iicVar = iic.a;
                                aj0 aj0Var119 = aj0Var3;
                                fw9 fw9Var = (fw9) obj4;
                                fw9Var.getClass();
                                switch (i11118) {
                                    case 0:
                                        Double d11 = (Double) aj0Var119.g;
                                        fw9Var.l((float) (d11 != null ? d11.doubleValue() : 0.0d));
                                        break;
                                    default:
                                        mh8 mh8Var = (mh8) aj0Var119.b;
                                        if (mh8Var != null) {
                                            fw9Var.x((float) (mh8Var.a * ((double) fw9Var.E1.c())));
                                            fw9Var.z((float) (mh8Var.b * ((double) fw9Var.E1.c())));
                                        }
                                        break;
                                }
                                return iicVar;
                            }
                        };
                        qc5Var.o0(objS3);
                    }
                    Modifier modifierE11111 = w2f.e(modifierE11110, (Function1) objS3);
                    Modifier modifier1110 = z80Var.f;
                    r28 r28Var15 = ipb.a;
                    qv2Var5 = qv2Var3;
                    g9cVar2 = g9cVar;
                    r08Var3 = r08Var2;
                    qv2Var6 = qv2Var4;
                    aj0Var = aj0Var3;
                    Modifier modifier1111 = modifier;
                    dx8Var = dx8VarF;
                    dz2Var2 = dz2Var;
                    Modifier modifierE11112 = modifier1110.e(ipb.d(du9Var, nr4Var, g9cVar2, modifier1111, null, null, null, null, null, qc5Var, 0, 1008)).e(modifierE11111);
                    iOrdinal = ((t3b) aj0Var.d).ordinal();
                    if (iOrdinal != 0) {
                        rn5VarE = in5.b;
                    } else if (iOrdinal != 1) {
                        rn5VarE = jn5.b;
                    } else if (iOrdinal != 2) {
                        rn5VarE = pn5.b;
                    } else if (iOrdinal == 3) {
                        x21.d();
                        return;
                    } else {
                        int i11118 = rn5.a;
                        rn5VarE = ood.e(z80Var.b);
                    }
                    if (dx8Var != null) {
                        kbbVar2 = null;
                    } else {
                        kbbVar2 = null;
                    }
                    bool = (Boolean) aj0Var.e;
                    bool2 = Boolean.TRUE;
                    if (rg6.d(bool, bool2)) {
                        i46 i46Var14 = rd6Var.o;
                        i46Var14.getClass();
                        t79Var = new t79(i46Var14);
                    } else {
                        t79Var = r08Var3;
                    }
                    if (rg6.d((Boolean) aj0Var.f, bool2)) {
                        n89Var = pc6Var.E;
                    } else {
                        n89Var = null;
                    }
                    if (n89Var == null) {
                        qc5Var.e0(-500120025);
                        qc5Var.q(false);
                        aj0Var2 = aj0Var;
                        t79Var = t79Var;
                        dz2Var3 = dz2Var2;
                        modifier3 = r08Var3;
                        modifier2 = modifier3;
                        z7 = false;
                        qv2Var7 = qv2Var6;
                    } else {
                        qc5Var.e0(-500066891);
                        h89 h89VarD14 = adf.d(qc5Var);
                        c9cVar2 = (c9c) g9cVar2.a.get("surfaceScreen");
                        if (c9cVar2 != null) {
                            j = j3;
                            jA = lf5.a(c9cVar2, j);
                        } else {
                            j = j3;
                            jA = qv2.e;
                        }
                        long j11112 = jA;
                        if (dz2Var2 != null) {
                            dz2Var3 = dz2Var2;
                            arrayList3 = dz2Var3.b;
                            arrayList4 = new ArrayList(kv2.d(arrayList3, 10));
                            size2 = arrayList3.size();
                            i5 = 0;
                            while (i5 < size2) {
                                arrayList4.add(new qv2(lf5.a(((cz2) arrayList3.get(i5)).a, j)));
                                i5++;
                                size2 = size2;
                                aj0Var = aj0Var;
                            }
                            aj0Var2 = aj0Var;
                            listM = arrayList4;
                            qv2Var7 = qv2Var6;
                        } else {
                            aj0Var2 = aj0Var;
                            dz2Var3 = dz2Var2;
                            qv2Var7 = qv2Var6;
                            if (qv2Var7 != null) {
                                j2 = qv2Var7.a;
                            } else {
                                j2 = qv2.i;
                            }
                            listM = kv2.m(new qv2(j2));
                        }
                        long jD14 = irf.d(j11112, listM);
                        modifier2 = r08Var3;
                        Modifier modifierC14 = adf.c(modifier2, n89Var.a, h89VarD14);
                        Float f14 = irf.f(n89Var.b, jD14);
                        modifierC14.getClass();
                        Modifier modifierA14 = k76.a(modifierC14, h89VarD14.a, new ilb(h89VarD14, jD14, f14));
                        z7 = false;
                        qc5Var.q(false);
                        modifier3 = modifierA14;
                    }
                    if (n89Var != null) {
                        j = j3;
                        z8 = true;
                    } else {
                        j = j3;
                        z8 = z7;
                    }
                    rn5Var = rn5VarE;
                    zI4 = qc5Var.i(rn5VarE) | qc5Var.i(aj0Var2) | qc5Var.i(dz2Var3) | qc5Var.f(j) | qc5Var.g(qv2Var5) | qc5Var.c(d) | qc5Var.g(kbbVar2) | qc5Var.c(d3) | qc5Var.g(qv2Var7) | qc5Var.h(z8);
                    objS4 = qc5Var.S();
                    if (zI4) {
                        final kbb kbbVar118 = kbbVar2;
                        final boolean z1115 = z8;
                        final qv2 qv2Var1113 = qv2Var7;
                        final dz2 dz2Var119 = dz2Var3;
                        final long j11113 = j;
                        final aj0 aj0Var119 = aj0Var2;
                        objS4 = new Function1() { // from class: i3b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj4) {
                                cz2 cz2Var;
                                cz2 cz2Var2;
                                a61 a61Var = (a61) obj4;
                                a61Var.getClass();
                                t3b t3bVar = (t3b) aj0Var119.d;
                                long jF = a61Var.a.f();
                                float fC = a61Var.c();
                                vv6 layoutDirection = a61Var.a.getLayoutDirection();
                                rn5 rn5Var2 = rn5Var;
                                final ko koVarF = gmf.f(rn5Var2, t3bVar, jF, fC, layoutDirection, 0.0f);
                                dz2 dz2Var1110 = dz2Var119;
                                ko koVarA = null;
                                final n47 n47VarC = dz2Var1110 != null ? ppb.c(dz2Var1110, a61Var.a.f(), j11113) : null;
                                final qv2 qv2Var1114 = qv2Var5;
                                if (qv2Var1114 != null) {
                                    double dC = a61Var.c();
                                    double d11 = d;
                                    ko koVarF2 = gmf.f(rn5Var2.c(d11), t3bVar, a61Var.a.f(), a61Var.c(), a61Var.a.getLayoutDirection(), (float) (dC * d11));
                                    koVarA = oo.a();
                                    koVarA.k(koVarF, koVarF2, 0);
                                }
                                final ko koVar = koVarA;
                                final double d12 = -((dz2Var1110 == null || (cz2Var2 = (cz2) jv2.X(dz2Var1110.b)) == null) ? 1.0d : cz2Var2.b);
                                final double d13 = 1.0d - ((dz2Var1110 == null || (cz2Var = (cz2) jv2.P(dz2Var1110.b)) == null) ? 0.0d : cz2Var.b);
                                final double dIntBitsToFloat = dz2Var1110 != null ? (dz2Var1110.a().a - dz2Var1110.b().a) * ((double) Float.intBitsToFloat((int) (a61Var.a.f() >> 32))) : 0.0d;
                                final double dIntBitsToFloat2 = dz2Var1110 != null ? ((double) Float.intBitsToFloat((int) (a61Var.a.f() & 4294967295L))) * (dz2Var1110.a().b - dz2Var1110.b().b) : 0.0d;
                                final ykb ykbVar = kbbVar118;
                                final double d14 = d3;
                                final qv2 qv2Var1115 = qv2Var1113;
                                final boolean z1116 = z1115;
                                return a61Var.d(new Function1() { // from class: j3b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj5) throws Throwable {
                                        ko koVar2;
                                        nw6 nw6Var;
                                        qv2 qv2Var1116;
                                        long j11114;
                                        float f15;
                                        nw6 nw6Var2 = (nw6) obj5;
                                        nw6Var2.getClass();
                                        si1 si1Var = nw6Var2.a;
                                        f11 f11Var = n47VarC;
                                        ko koVar3 = koVarF;
                                        if (f11Var != null) {
                                            ykb ykbVar2 = ykbVar;
                                            if (ykbVar2 != null) {
                                                double dDoubleValue3 = ((Number) ykbVar2.getValue()).doubleValue();
                                                double d15 = d14;
                                                double d16 = 0.0d;
                                                if (d15 > 0.0d) {
                                                    double d17 = dDoubleValue3 % d15;
                                                    if (d17 < 0.0d) {
                                                        d17 += d15;
                                                    }
                                                    d16 = d17 / d15;
                                                }
                                                double d18 = d16;
                                                double d19 = d13;
                                                double d110 = d12;
                                                double dE = ksb.e(d19, d110, d18, d110);
                                                float f16 = (float) (dIntBitsToFloat * dE);
                                                float f17 = (float) (dIntBitsToFloat2 * dE);
                                                b20 b20Var = si1Var.b;
                                                long jL = b20Var.L();
                                                b20Var.B().i();
                                                try {
                                                    ((h9d) b20Var.a).m(koVar3, 1);
                                                    ((h9d) si1Var.b.a).z(f16, f17);
                                                    float f18 = -f16;
                                                    float f19 = -f17;
                                                    try {
                                                        j11114 = jL;
                                                        try {
                                                            f15 = f19;
                                                            try {
                                                                pc4.F0(nw6Var2, f11Var, (((long) Float.floatToRawIntBits(f18)) << 32) | (((long) Float.floatToRawIntBits(f19)) & 4294967295L), si1Var.f(), 0.0f, null, 0, 120);
                                                                try {
                                                                    ((h9d) si1Var.b.a).z(f18, f15);
                                                                    ch0.u(b20Var, j11114);
                                                                    koVar2 = koVar3;
                                                                } catch (Throwable th) {
                                                                    th = th;
                                                                    j11114 = j11114;
                                                                    ch0.u(b20Var, j11114);
                                                                    throw th;
                                                                }
                                                            } catch (Throwable th2) {
                                                                th = th2;
                                                                j11114 = j11114;
                                                                try {
                                                                    ((h9d) si1Var.b.a).z(f18, f15);
                                                                    throw th;
                                                                } catch (Throwable th3) {
                                                                    th = th3;
                                                                    ch0.u(b20Var, j11114);
                                                                    throw th;
                                                                }
                                                            }
                                                        } catch (Throwable th4) {
                                                            th = th4;
                                                            f15 = f19;
                                                        }
                                                    } catch (Throwable th5) {
                                                        th = th5;
                                                        f15 = f19;
                                                        j11114 = jL;
                                                    }
                                                } catch (Throwable th6) {
                                                    th = th6;
                                                    j11114 = jL;
                                                }
                                            } else {
                                                koVar2 = koVar3;
                                                pc4.g0(nw6Var2, koVar2, f11Var, 0.0f, null, 60);
                                            }
                                        } else {
                                            koVar2 = koVar3;
                                            qv2 qv2Var1117 = qv2Var1115;
                                            if (qv2Var1117 != null) {
                                                pc4.N0(nw6Var2, koVar2, qv2Var1117.a, 0.0f, null, 60);
                                            }
                                        }
                                        boolean z1117 = z1116;
                                        if (z1117) {
                                            b20 b20Var2 = si1Var.b;
                                            long jL2 = b20Var2.L();
                                            b20Var2.B().i();
                                            try {
                                                ((h9d) b20Var2.a).m(koVar2, 1);
                                                nw6Var2.a();
                                                ch0.u(b20Var2, jL2);
                                            } catch (Throwable th7) {
                                                ch0.u(b20Var2, jL2);
                                                throw th7;
                                            }
                                        }
                                        ko koVar4 = koVar;
                                        if (koVar4 == null || (qv2Var1116 = qv2Var1114) == null) {
                                            nw6Var = nw6Var2;
                                        } else {
                                            pc4.N0(nw6Var2, koVar4, qv2Var1116.a, 0.0f, null, 60);
                                        }
                                        if (!z1117) {
                                            nw6Var = nw6Var2;
                                            nw6Var.a();
                                        }
                                        nw6Var = nw6Var2;
                                        return iic.a;
                                    }
                                });
                            }
                        };
                        qc5Var.o0(objS4);
                    } else {
                        final kbb kbbVar119 = kbbVar2;
                        final boolean z1116 = z8;
                        final qv2 qv2Var1114 = qv2Var7;
                        final dz2 dz2Var1110 = dz2Var3;
                        final long j11114 = j;
                        final aj0 aj0Var1110 = aj0Var2;
                        objS4 = new Function1() { // from class: i3b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj4) {
                                cz2 cz2Var;
                                cz2 cz2Var2;
                                a61 a61Var = (a61) obj4;
                                a61Var.getClass();
                                t3b t3bVar = (t3b) aj0Var1110.d;
                                long jF = a61Var.a.f();
                                float fC = a61Var.c();
                                vv6 layoutDirection = a61Var.a.getLayoutDirection();
                                rn5 rn5Var2 = rn5Var;
                                final ko koVarF = gmf.f(rn5Var2, t3bVar, jF, fC, layoutDirection, 0.0f);
                                dz2 dz2Var1111 = dz2Var1110;
                                ko koVarA = null;
                                final n47 n47VarC = dz2Var1111 != null ? ppb.c(dz2Var1111, a61Var.a.f(), j11114) : null;
                                final qv2 qv2Var1115 = qv2Var5;
                                if (qv2Var1115 != null) {
                                    double dC = a61Var.c();
                                    double d11 = d;
                                    ko koVarF2 = gmf.f(rn5Var2.c(d11), t3bVar, a61Var.a.f(), a61Var.c(), a61Var.a.getLayoutDirection(), (float) (dC * d11));
                                    koVarA = oo.a();
                                    koVarA.k(koVarF, koVarF2, 0);
                                }
                                final ko koVar = koVarA;
                                final double d12 = -((dz2Var1111 == null || (cz2Var2 = (cz2) jv2.X(dz2Var1111.b)) == null) ? 1.0d : cz2Var2.b);
                                final double d13 = 1.0d - ((dz2Var1111 == null || (cz2Var = (cz2) jv2.P(dz2Var1111.b)) == null) ? 0.0d : cz2Var.b);
                                final double dIntBitsToFloat = dz2Var1111 != null ? (dz2Var1111.a().a - dz2Var1111.b().a) * ((double) Float.intBitsToFloat((int) (a61Var.a.f() >> 32))) : 0.0d;
                                final double dIntBitsToFloat2 = dz2Var1111 != null ? ((double) Float.intBitsToFloat((int) (a61Var.a.f() & 4294967295L))) * (dz2Var1111.a().b - dz2Var1111.b().b) : 0.0d;
                                final ykb ykbVar = kbbVar119;
                                final double d14 = d3;
                                final qv2 qv2Var1116 = qv2Var1114;
                                final boolean z1117 = z1116;
                                return a61Var.d(new Function1() { // from class: j3b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj5) throws Throwable {
                                        ko koVar2;
                                        nw6 nw6Var;
                                        qv2 qv2Var1117;
                                        long j11115;
                                        float f15;
                                        nw6 nw6Var2 = (nw6) obj5;
                                        nw6Var2.getClass();
                                        si1 si1Var = nw6Var2.a;
                                        f11 f11Var = n47VarC;
                                        ko koVar3 = koVarF;
                                        if (f11Var != null) {
                                            ykb ykbVar2 = ykbVar;
                                            if (ykbVar2 != null) {
                                                double dDoubleValue3 = ((Number) ykbVar2.getValue()).doubleValue();
                                                double d15 = d14;
                                                double d16 = 0.0d;
                                                if (d15 > 0.0d) {
                                                    double d17 = dDoubleValue3 % d15;
                                                    if (d17 < 0.0d) {
                                                        d17 += d15;
                                                    }
                                                    d16 = d17 / d15;
                                                }
                                                double d18 = d16;
                                                double d19 = d13;
                                                double d110 = d12;
                                                double dE = ksb.e(d19, d110, d18, d110);
                                                float f16 = (float) (dIntBitsToFloat * dE);
                                                float f17 = (float) (dIntBitsToFloat2 * dE);
                                                b20 b20Var = si1Var.b;
                                                long jL = b20Var.L();
                                                b20Var.B().i();
                                                try {
                                                    ((h9d) b20Var.a).m(koVar3, 1);
                                                    ((h9d) si1Var.b.a).z(f16, f17);
                                                    float f18 = -f16;
                                                    float f19 = -f17;
                                                    try {
                                                        j11115 = jL;
                                                        try {
                                                            f15 = f19;
                                                            try {
                                                                pc4.F0(nw6Var2, f11Var, (((long) Float.floatToRawIntBits(f18)) << 32) | (((long) Float.floatToRawIntBits(f19)) & 4294967295L), si1Var.f(), 0.0f, null, 0, 120);
                                                                try {
                                                                    ((h9d) si1Var.b.a).z(f18, f15);
                                                                    ch0.u(b20Var, j11115);
                                                                    koVar2 = koVar3;
                                                                } catch (Throwable th) {
                                                                    th = th;
                                                                    j11115 = j11115;
                                                                    ch0.u(b20Var, j11115);
                                                                    throw th;
                                                                }
                                                            } catch (Throwable th2) {
                                                                th = th2;
                                                                j11115 = j11115;
                                                                try {
                                                                    ((h9d) si1Var.b.a).z(f18, f15);
                                                                    throw th;
                                                                } catch (Throwable th3) {
                                                                    th = th3;
                                                                    ch0.u(b20Var, j11115);
                                                                    throw th;
                                                                }
                                                            }
                                                        } catch (Throwable th4) {
                                                            th = th4;
                                                            f15 = f19;
                                                        }
                                                    } catch (Throwable th5) {
                                                        th = th5;
                                                        f15 = f19;
                                                        j11115 = jL;
                                                    }
                                                } catch (Throwable th6) {
                                                    th = th6;
                                                    j11115 = jL;
                                                }
                                            } else {
                                                koVar2 = koVar3;
                                                pc4.g0(nw6Var2, koVar2, f11Var, 0.0f, null, 60);
                                            }
                                        } else {
                                            koVar2 = koVar3;
                                            qv2 qv2Var1118 = qv2Var1116;
                                            if (qv2Var1118 != null) {
                                                pc4.N0(nw6Var2, koVar2, qv2Var1118.a, 0.0f, null, 60);
                                            }
                                        }
                                        boolean z1118 = z1117;
                                        if (z1118) {
                                            b20 b20Var2 = si1Var.b;
                                            long jL2 = b20Var2.L();
                                            b20Var2.B().i();
                                            try {
                                                ((h9d) b20Var2.a).m(koVar2, 1);
                                                nw6Var2.a();
                                                ch0.u(b20Var2, jL2);
                                            } catch (Throwable th7) {
                                                ch0.u(b20Var2, jL2);
                                                throw th7;
                                            }
                                        }
                                        ko koVar4 = koVar;
                                        if (koVar4 == null || (qv2Var1117 = qv2Var1115) == null) {
                                            nw6Var = nw6Var2;
                                        } else {
                                            pc4.N0(nw6Var2, koVar4, qv2Var1117.a, 0.0f, null, 60);
                                        }
                                        if (!z1118) {
                                            nw6Var = nw6Var2;
                                            nw6Var.a();
                                        }
                                        nw6Var = nw6Var2;
                                        return iic.a;
                                    }
                                });
                            }
                        };
                        qc5Var.o0(objS4);
                    }
                    i1f.a(qc5Var, modifierE11112.e(m8b.c).e(t79Var).e(xye.c(modifier2, (Function1) objS4)).e(modifier3));
                }
                modifierB = r08Var2;
                if (dz2Var == null) {
                    z4 = false;
                } else {
                    z4 = false;
                }
                z5 = z4;
                r28Var = (r28) rd6Var.d.a.get("gradient-sweep");
                if (r28Var != null) {
                    modifier = modifierB;
                    Double d11 = (Double) r28Var.c.get("period");
                    if (d11 != null) {
                    }
                    d3 = dDoubleValue2;
                    if (z5) {
                        qc5Var.e0(-985995926);
                        dx8VarF = bpf.f(r28Var, qc5Var, 48);
                        z6 = false;
                        qc5Var.q(false);
                    } else {
                        z6 = false;
                        qc5Var.e0(-501082142);
                        qc5Var.q(false);
                        dx8VarF = null;
                    }
                    if (dx8VarF != null) {
                        qc5Var.e0(-985993083);
                        kbb kbbVarA15 = bpf.a(!dx8VarF.b, qc5Var);
                        qc5Var.q(z6);
                        kbbVar = kbbVarA15;
                    } else {
                        qc5Var.e0(-500968062);
                        qc5Var.q(z6);
                        kbbVar = null;
                    }
                    zI2 = qc5Var.i(aj0Var3);
                    objS2 = qc5Var.S();
                    if (zI2) {
                        final int i11119 = 0;
                        objS2 = new Function1() { // from class: h3b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj4) {
                                int i111110 = i11119;
                                iic iicVar = iic.a;
                                aj0 aj0Var1111 = aj0Var3;
                                fw9 fw9Var = (fw9) obj4;
                                fw9Var.getClass();
                                switch (i111110) {
                                    case 0:
                                        Double d12 = (Double) aj0Var1111.g;
                                        fw9Var.l((float) (d12 != null ? d12.doubleValue() : 0.0d));
                                        break;
                                    default:
                                        mh8 mh8Var = (mh8) aj0Var1111.b;
                                        if (mh8Var != null) {
                                            fw9Var.x((float) (mh8Var.a * ((double) fw9Var.E1.c())));
                                            fw9Var.z((float) (mh8Var.b * ((double) fw9Var.E1.c())));
                                        }
                                        break;
                                }
                                return iicVar;
                            }
                        };
                        qc5Var.o0(objS2);
                    } else {
                        final int i111110 = 0;
                        objS2 = new Function1() { // from class: h3b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj4) {
                                int i111111 = i111110;
                                iic iicVar = iic.a;
                                aj0 aj0Var1111 = aj0Var3;
                                fw9 fw9Var = (fw9) obj4;
                                fw9Var.getClass();
                                switch (i111111) {
                                    case 0:
                                        Double d12 = (Double) aj0Var1111.g;
                                        fw9Var.l((float) (d12 != null ? d12.doubleValue() : 0.0d));
                                        break;
                                    default:
                                        mh8 mh8Var = (mh8) aj0Var1111.b;
                                        if (mh8Var != null) {
                                            fw9Var.x((float) (mh8Var.a * ((double) fw9Var.E1.c())));
                                            fw9Var.z((float) (mh8Var.b * ((double) fw9Var.E1.c())));
                                        }
                                        break;
                                }
                                return iicVar;
                            }
                        };
                        qc5Var.o0(objS2);
                    }
                    Modifier modifierE11113 = w2f.e(r08Var2, (Function1) objS2);
                    zI3 = qc5Var.i(aj0Var3);
                    objS3 = qc5Var.S();
                    if (zI3) {
                        objS3 = new Function1() { // from class: h3b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj4) {
                                int i111111 = i7;
                                iic iicVar = iic.a;
                                aj0 aj0Var1111 = aj0Var3;
                                fw9 fw9Var = (fw9) obj4;
                                fw9Var.getClass();
                                switch (i111111) {
                                    case 0:
                                        Double d12 = (Double) aj0Var1111.g;
                                        fw9Var.l((float) (d12 != null ? d12.doubleValue() : 0.0d));
                                        break;
                                    default:
                                        mh8 mh8Var = (mh8) aj0Var1111.b;
                                        if (mh8Var != null) {
                                            fw9Var.x((float) (mh8Var.a * ((double) fw9Var.E1.c())));
                                            fw9Var.z((float) (mh8Var.b * ((double) fw9Var.E1.c())));
                                        }
                                        break;
                                }
                                return iicVar;
                            }
                        };
                        qc5Var.o0(objS3);
                    } else {
                        objS3 = new Function1() { // from class: h3b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj4) {
                                int i111111 = i7;
                                iic iicVar = iic.a;
                                aj0 aj0Var1111 = aj0Var3;
                                fw9 fw9Var = (fw9) obj4;
                                fw9Var.getClass();
                                switch (i111111) {
                                    case 0:
                                        Double d12 = (Double) aj0Var1111.g;
                                        fw9Var.l((float) (d12 != null ? d12.doubleValue() : 0.0d));
                                        break;
                                    default:
                                        mh8 mh8Var = (mh8) aj0Var1111.b;
                                        if (mh8Var != null) {
                                            fw9Var.x((float) (mh8Var.a * ((double) fw9Var.E1.c())));
                                            fw9Var.z((float) (mh8Var.b * ((double) fw9Var.E1.c())));
                                        }
                                        break;
                                }
                                return iicVar;
                            }
                        };
                        qc5Var.o0(objS3);
                    }
                    Modifier modifierE11114 = w2f.e(modifierE11113, (Function1) objS3);
                    Modifier modifier1112 = z80Var.f;
                    r28 r28Var16 = ipb.a;
                    qv2Var5 = qv2Var3;
                    g9cVar2 = g9cVar;
                    r08Var3 = r08Var2;
                    qv2Var6 = qv2Var4;
                    aj0Var = aj0Var3;
                    Modifier modifier1113 = modifier;
                    dx8Var = dx8VarF;
                    dz2Var2 = dz2Var;
                    Modifier modifierE11115 = modifier1112.e(ipb.d(du9Var, nr4Var, g9cVar2, modifier1113, null, null, null, null, null, qc5Var, 0, 1008)).e(modifierE11114);
                    iOrdinal = ((t3b) aj0Var.d).ordinal();
                    if (iOrdinal != 0) {
                        rn5VarE = in5.b;
                    } else if (iOrdinal != 1) {
                        rn5VarE = jn5.b;
                    } else if (iOrdinal != 2) {
                        rn5VarE = pn5.b;
                    } else if (iOrdinal == 3) {
                        x21.d();
                        return;
                    } else {
                        int i111111 = rn5.a;
                        rn5VarE = ood.e(z80Var.b);
                    }
                    if (dx8Var != null) {
                        kbbVar2 = null;
                    } else {
                        kbbVar2 = null;
                    }
                    bool = (Boolean) aj0Var.e;
                    bool2 = Boolean.TRUE;
                    if (rg6.d(bool, bool2)) {
                        i46 i46Var15 = rd6Var.o;
                        i46Var15.getClass();
                        t79Var = new t79(i46Var15);
                    } else {
                        t79Var = r08Var3;
                    }
                    if (rg6.d((Boolean) aj0Var.f, bool2)) {
                        n89Var = pc6Var.E;
                    } else {
                        n89Var = null;
                    }
                    if (n89Var == null) {
                        qc5Var.e0(-500120025);
                        qc5Var.q(false);
                        aj0Var2 = aj0Var;
                        t79Var = t79Var;
                        dz2Var3 = dz2Var2;
                        modifier3 = r08Var3;
                        modifier2 = modifier3;
                        z7 = false;
                        qv2Var7 = qv2Var6;
                    } else {
                        qc5Var.e0(-500066891);
                        h89 h89VarD15 = adf.d(qc5Var);
                        c9cVar2 = (c9c) g9cVar2.a.get("surfaceScreen");
                        if (c9cVar2 != null) {
                            j = j3;
                            jA = lf5.a(c9cVar2, j);
                        } else {
                            j = j3;
                            jA = qv2.e;
                        }
                        long j11115 = jA;
                        if (dz2Var2 != null) {
                            dz2Var3 = dz2Var2;
                            arrayList3 = dz2Var3.b;
                            arrayList4 = new ArrayList(kv2.d(arrayList3, 10));
                            size2 = arrayList3.size();
                            i5 = 0;
                            while (i5 < size2) {
                                arrayList4.add(new qv2(lf5.a(((cz2) arrayList3.get(i5)).a, j)));
                                i5++;
                                size2 = size2;
                                aj0Var = aj0Var;
                            }
                            aj0Var2 = aj0Var;
                            listM = arrayList4;
                            qv2Var7 = qv2Var6;
                        } else {
                            aj0Var2 = aj0Var;
                            dz2Var3 = dz2Var2;
                            qv2Var7 = qv2Var6;
                            if (qv2Var7 != null) {
                                j2 = qv2Var7.a;
                            } else {
                                j2 = qv2.i;
                            }
                            listM = kv2.m(new qv2(j2));
                        }
                        long jD15 = irf.d(j11115, listM);
                        modifier2 = r08Var3;
                        Modifier modifierC15 = adf.c(modifier2, n89Var.a, h89VarD15);
                        Float f15 = irf.f(n89Var.b, jD15);
                        modifierC15.getClass();
                        Modifier modifierA15 = k76.a(modifierC15, h89VarD15.a, new ilb(h89VarD15, jD15, f15));
                        z7 = false;
                        qc5Var.q(false);
                        modifier3 = modifierA15;
                    }
                    if (n89Var != null) {
                        j = j3;
                        z8 = true;
                    } else {
                        j = j3;
                        z8 = z7;
                    }
                    rn5Var = rn5VarE;
                    zI4 = qc5Var.i(rn5VarE) | qc5Var.i(aj0Var2) | qc5Var.i(dz2Var3) | qc5Var.f(j) | qc5Var.g(qv2Var5) | qc5Var.c(d) | qc5Var.g(kbbVar2) | qc5Var.c(d3) | qc5Var.g(qv2Var7) | qc5Var.h(z8);
                    objS4 = qc5Var.S();
                    if (zI4) {
                        final kbb kbbVar1110 = kbbVar2;
                        final boolean z1117 = z8;
                        final qv2 qv2Var1115 = qv2Var7;
                        final dz2 dz2Var1111 = dz2Var3;
                        final long j11116 = j;
                        final aj0 aj0Var1111 = aj0Var2;
                        objS4 = new Function1() { // from class: i3b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj4) {
                                cz2 cz2Var;
                                cz2 cz2Var2;
                                a61 a61Var = (a61) obj4;
                                a61Var.getClass();
                                t3b t3bVar = (t3b) aj0Var1111.d;
                                long jF = a61Var.a.f();
                                float fC = a61Var.c();
                                vv6 layoutDirection = a61Var.a.getLayoutDirection();
                                rn5 rn5Var2 = rn5Var;
                                final ko koVarF = gmf.f(rn5Var2, t3bVar, jF, fC, layoutDirection, 0.0f);
                                dz2 dz2Var1112 = dz2Var1111;
                                ko koVarA = null;
                                final n47 n47VarC = dz2Var1112 != null ? ppb.c(dz2Var1112, a61Var.a.f(), j11116) : null;
                                final qv2 qv2Var1116 = qv2Var5;
                                if (qv2Var1116 != null) {
                                    double dC = a61Var.c();
                                    double d12 = d;
                                    ko koVarF2 = gmf.f(rn5Var2.c(d12), t3bVar, a61Var.a.f(), a61Var.c(), a61Var.a.getLayoutDirection(), (float) (dC * d12));
                                    koVarA = oo.a();
                                    koVarA.k(koVarF, koVarF2, 0);
                                }
                                final ko koVar = koVarA;
                                final double d13 = -((dz2Var1112 == null || (cz2Var2 = (cz2) jv2.X(dz2Var1112.b)) == null) ? 1.0d : cz2Var2.b);
                                final double d14 = 1.0d - ((dz2Var1112 == null || (cz2Var = (cz2) jv2.P(dz2Var1112.b)) == null) ? 0.0d : cz2Var.b);
                                final double dIntBitsToFloat = dz2Var1112 != null ? (dz2Var1112.a().a - dz2Var1112.b().a) * ((double) Float.intBitsToFloat((int) (a61Var.a.f() >> 32))) : 0.0d;
                                final double dIntBitsToFloat2 = dz2Var1112 != null ? ((double) Float.intBitsToFloat((int) (a61Var.a.f() & 4294967295L))) * (dz2Var1112.a().b - dz2Var1112.b().b) : 0.0d;
                                final ykb ykbVar = kbbVar1110;
                                final double d15 = d3;
                                final qv2 qv2Var1117 = qv2Var1115;
                                final boolean z1118 = z1117;
                                return a61Var.d(new Function1() { // from class: j3b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj5) throws Throwable {
                                        ko koVar2;
                                        nw6 nw6Var;
                                        qv2 qv2Var1118;
                                        long j11117;
                                        float f16;
                                        nw6 nw6Var2 = (nw6) obj5;
                                        nw6Var2.getClass();
                                        si1 si1Var = nw6Var2.a;
                                        f11 f11Var = n47VarC;
                                        ko koVar3 = koVarF;
                                        if (f11Var != null) {
                                            ykb ykbVar2 = ykbVar;
                                            if (ykbVar2 != null) {
                                                double dDoubleValue3 = ((Number) ykbVar2.getValue()).doubleValue();
                                                double d16 = d15;
                                                double d17 = 0.0d;
                                                if (d16 > 0.0d) {
                                                    double d18 = dDoubleValue3 % d16;
                                                    if (d18 < 0.0d) {
                                                        d18 += d16;
                                                    }
                                                    d17 = d18 / d16;
                                                }
                                                double d19 = d17;
                                                double d110 = d14;
                                                double d111 = d13;
                                                double dE = ksb.e(d110, d111, d19, d111);
                                                float f17 = (float) (dIntBitsToFloat * dE);
                                                float f18 = (float) (dIntBitsToFloat2 * dE);
                                                b20 b20Var = si1Var.b;
                                                long jL = b20Var.L();
                                                b20Var.B().i();
                                                try {
                                                    ((h9d) b20Var.a).m(koVar3, 1);
                                                    ((h9d) si1Var.b.a).z(f17, f18);
                                                    float f19 = -f17;
                                                    float f110 = -f18;
                                                    try {
                                                        j11117 = jL;
                                                        try {
                                                            f16 = f110;
                                                            try {
                                                                pc4.F0(nw6Var2, f11Var, (((long) Float.floatToRawIntBits(f19)) << 32) | (((long) Float.floatToRawIntBits(f110)) & 4294967295L), si1Var.f(), 0.0f, null, 0, 120);
                                                                try {
                                                                    ((h9d) si1Var.b.a).z(f19, f16);
                                                                    ch0.u(b20Var, j11117);
                                                                    koVar2 = koVar3;
                                                                } catch (Throwable th) {
                                                                    th = th;
                                                                    j11117 = j11117;
                                                                    ch0.u(b20Var, j11117);
                                                                    throw th;
                                                                }
                                                            } catch (Throwable th2) {
                                                                th = th2;
                                                                j11117 = j11117;
                                                                try {
                                                                    ((h9d) si1Var.b.a).z(f19, f16);
                                                                    throw th;
                                                                } catch (Throwable th3) {
                                                                    th = th3;
                                                                    ch0.u(b20Var, j11117);
                                                                    throw th;
                                                                }
                                                            }
                                                        } catch (Throwable th4) {
                                                            th = th4;
                                                            f16 = f110;
                                                        }
                                                    } catch (Throwable th5) {
                                                        th = th5;
                                                        f16 = f110;
                                                        j11117 = jL;
                                                    }
                                                } catch (Throwable th6) {
                                                    th = th6;
                                                    j11117 = jL;
                                                }
                                            } else {
                                                koVar2 = koVar3;
                                                pc4.g0(nw6Var2, koVar2, f11Var, 0.0f, null, 60);
                                            }
                                        } else {
                                            koVar2 = koVar3;
                                            qv2 qv2Var1119 = qv2Var1117;
                                            if (qv2Var1119 != null) {
                                                pc4.N0(nw6Var2, koVar2, qv2Var1119.a, 0.0f, null, 60);
                                            }
                                        }
                                        boolean z1119 = z1118;
                                        if (z1119) {
                                            b20 b20Var2 = si1Var.b;
                                            long jL2 = b20Var2.L();
                                            b20Var2.B().i();
                                            try {
                                                ((h9d) b20Var2.a).m(koVar2, 1);
                                                nw6Var2.a();
                                                ch0.u(b20Var2, jL2);
                                            } catch (Throwable th7) {
                                                ch0.u(b20Var2, jL2);
                                                throw th7;
                                            }
                                        }
                                        ko koVar4 = koVar;
                                        if (koVar4 == null || (qv2Var1118 = qv2Var1116) == null) {
                                            nw6Var = nw6Var2;
                                        } else {
                                            pc4.N0(nw6Var2, koVar4, qv2Var1118.a, 0.0f, null, 60);
                                        }
                                        if (!z1119) {
                                            nw6Var = nw6Var2;
                                            nw6Var.a();
                                        }
                                        nw6Var = nw6Var2;
                                        return iic.a;
                                    }
                                });
                            }
                        };
                        qc5Var.o0(objS4);
                    } else {
                        final kbb kbbVar1111 = kbbVar2;
                        final boolean z1118 = z8;
                        final qv2 qv2Var1116 = qv2Var7;
                        final dz2 dz2Var1112 = dz2Var3;
                        final long j11117 = j;
                        final aj0 aj0Var1112 = aj0Var2;
                        objS4 = new Function1() { // from class: i3b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj4) {
                                cz2 cz2Var;
                                cz2 cz2Var2;
                                a61 a61Var = (a61) obj4;
                                a61Var.getClass();
                                t3b t3bVar = (t3b) aj0Var1112.d;
                                long jF = a61Var.a.f();
                                float fC = a61Var.c();
                                vv6 layoutDirection = a61Var.a.getLayoutDirection();
                                rn5 rn5Var2 = rn5Var;
                                final ko koVarF = gmf.f(rn5Var2, t3bVar, jF, fC, layoutDirection, 0.0f);
                                dz2 dz2Var1113 = dz2Var1112;
                                ko koVarA = null;
                                final n47 n47VarC = dz2Var1113 != null ? ppb.c(dz2Var1113, a61Var.a.f(), j11117) : null;
                                final qv2 qv2Var1117 = qv2Var5;
                                if (qv2Var1117 != null) {
                                    double dC = a61Var.c();
                                    double d12 = d;
                                    ko koVarF2 = gmf.f(rn5Var2.c(d12), t3bVar, a61Var.a.f(), a61Var.c(), a61Var.a.getLayoutDirection(), (float) (dC * d12));
                                    koVarA = oo.a();
                                    koVarA.k(koVarF, koVarF2, 0);
                                }
                                final ko koVar = koVarA;
                                final double d13 = -((dz2Var1113 == null || (cz2Var2 = (cz2) jv2.X(dz2Var1113.b)) == null) ? 1.0d : cz2Var2.b);
                                final double d14 = 1.0d - ((dz2Var1113 == null || (cz2Var = (cz2) jv2.P(dz2Var1113.b)) == null) ? 0.0d : cz2Var.b);
                                final double dIntBitsToFloat = dz2Var1113 != null ? (dz2Var1113.a().a - dz2Var1113.b().a) * ((double) Float.intBitsToFloat((int) (a61Var.a.f() >> 32))) : 0.0d;
                                final double dIntBitsToFloat2 = dz2Var1113 != null ? ((double) Float.intBitsToFloat((int) (a61Var.a.f() & 4294967295L))) * (dz2Var1113.a().b - dz2Var1113.b().b) : 0.0d;
                                final ykb ykbVar = kbbVar1111;
                                final double d15 = d3;
                                final qv2 qv2Var1118 = qv2Var1116;
                                final boolean z1119 = z1118;
                                return a61Var.d(new Function1() { // from class: j3b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj5) throws Throwable {
                                        ko koVar2;
                                        nw6 nw6Var;
                                        qv2 qv2Var1119;
                                        long j11118;
                                        float f16;
                                        nw6 nw6Var2 = (nw6) obj5;
                                        nw6Var2.getClass();
                                        si1 si1Var = nw6Var2.a;
                                        f11 f11Var = n47VarC;
                                        ko koVar3 = koVarF;
                                        if (f11Var != null) {
                                            ykb ykbVar2 = ykbVar;
                                            if (ykbVar2 != null) {
                                                double dDoubleValue3 = ((Number) ykbVar2.getValue()).doubleValue();
                                                double d16 = d15;
                                                double d17 = 0.0d;
                                                if (d16 > 0.0d) {
                                                    double d18 = dDoubleValue3 % d16;
                                                    if (d18 < 0.0d) {
                                                        d18 += d16;
                                                    }
                                                    d17 = d18 / d16;
                                                }
                                                double d19 = d17;
                                                double d110 = d14;
                                                double d111 = d13;
                                                double dE = ksb.e(d110, d111, d19, d111);
                                                float f17 = (float) (dIntBitsToFloat * dE);
                                                float f18 = (float) (dIntBitsToFloat2 * dE);
                                                b20 b20Var = si1Var.b;
                                                long jL = b20Var.L();
                                                b20Var.B().i();
                                                try {
                                                    ((h9d) b20Var.a).m(koVar3, 1);
                                                    ((h9d) si1Var.b.a).z(f17, f18);
                                                    float f19 = -f17;
                                                    float f110 = -f18;
                                                    try {
                                                        j11118 = jL;
                                                        try {
                                                            f16 = f110;
                                                            try {
                                                                pc4.F0(nw6Var2, f11Var, (((long) Float.floatToRawIntBits(f19)) << 32) | (((long) Float.floatToRawIntBits(f110)) & 4294967295L), si1Var.f(), 0.0f, null, 0, 120);
                                                                try {
                                                                    ((h9d) si1Var.b.a).z(f19, f16);
                                                                    ch0.u(b20Var, j11118);
                                                                    koVar2 = koVar3;
                                                                } catch (Throwable th) {
                                                                    th = th;
                                                                    j11118 = j11118;
                                                                    ch0.u(b20Var, j11118);
                                                                    throw th;
                                                                }
                                                            } catch (Throwable th2) {
                                                                th = th2;
                                                                j11118 = j11118;
                                                                try {
                                                                    ((h9d) si1Var.b.a).z(f19, f16);
                                                                    throw th;
                                                                } catch (Throwable th3) {
                                                                    th = th3;
                                                                    ch0.u(b20Var, j11118);
                                                                    throw th;
                                                                }
                                                            }
                                                        } catch (Throwable th4) {
                                                            th = th4;
                                                            f16 = f110;
                                                        }
                                                    } catch (Throwable th5) {
                                                        th = th5;
                                                        f16 = f110;
                                                        j11118 = jL;
                                                    }
                                                } catch (Throwable th6) {
                                                    th = th6;
                                                    j11118 = jL;
                                                }
                                            } else {
                                                koVar2 = koVar3;
                                                pc4.g0(nw6Var2, koVar2, f11Var, 0.0f, null, 60);
                                            }
                                        } else {
                                            koVar2 = koVar3;
                                            qv2 qv2Var11110 = qv2Var1118;
                                            if (qv2Var11110 != null) {
                                                pc4.N0(nw6Var2, koVar2, qv2Var11110.a, 0.0f, null, 60);
                                            }
                                        }
                                        boolean z11110 = z1119;
                                        if (z11110) {
                                            b20 b20Var2 = si1Var.b;
                                            long jL2 = b20Var2.L();
                                            b20Var2.B().i();
                                            try {
                                                ((h9d) b20Var2.a).m(koVar2, 1);
                                                nw6Var2.a();
                                                ch0.u(b20Var2, jL2);
                                            } catch (Throwable th7) {
                                                ch0.u(b20Var2, jL2);
                                                throw th7;
                                            }
                                        }
                                        ko koVar4 = koVar;
                                        if (koVar4 == null || (qv2Var1119 = qv2Var1117) == null) {
                                            nw6Var = nw6Var2;
                                        } else {
                                            pc4.N0(nw6Var2, koVar4, qv2Var1119.a, 0.0f, null, 60);
                                        }
                                        if (!z11110) {
                                            nw6Var = nw6Var2;
                                            nw6Var.a();
                                        }
                                        nw6Var = nw6Var2;
                                        return iic.a;
                                    }
                                });
                            }
                        };
                        qc5Var.o0(objS4);
                    }
                    i1f.a(qc5Var, modifierE11115.e(m8b.c).e(t79Var).e(xye.c(modifier2, (Function1) objS4)).e(modifier3));
                } else {
                    modifier = modifierB;
                }
                d3 = dDoubleValue2;
                if (z5) {
                    qc5Var.e0(-985995926);
                    dx8VarF = bpf.f(r28Var, qc5Var, 48);
                    z6 = false;
                    qc5Var.q(false);
                } else {
                    z6 = false;
                    qc5Var.e0(-501082142);
                    qc5Var.q(false);
                    dx8VarF = null;
                }
                if (dx8VarF != null) {
                    qc5Var.e0(-985993083);
                    kbb kbbVarA16 = bpf.a(!dx8VarF.b, qc5Var);
                    qc5Var.q(z6);
                    kbbVar = kbbVarA16;
                } else {
                    qc5Var.e0(-500968062);
                    qc5Var.q(z6);
                    kbbVar = null;
                }
                zI2 = qc5Var.i(aj0Var3);
                objS2 = qc5Var.S();
                if (zI2) {
                    final int i111112 = 0;
                    objS2 = new Function1() { // from class: h3b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj4) {
                            int i111113 = i111112;
                            iic iicVar = iic.a;
                            aj0 aj0Var1113 = aj0Var3;
                            fw9 fw9Var = (fw9) obj4;
                            fw9Var.getClass();
                            switch (i111113) {
                                case 0:
                                    Double d12 = (Double) aj0Var1113.g;
                                    fw9Var.l((float) (d12 != null ? d12.doubleValue() : 0.0d));
                                    break;
                                default:
                                    mh8 mh8Var = (mh8) aj0Var1113.b;
                                    if (mh8Var != null) {
                                        fw9Var.x((float) (mh8Var.a * ((double) fw9Var.E1.c())));
                                        fw9Var.z((float) (mh8Var.b * ((double) fw9Var.E1.c())));
                                    }
                                    break;
                            }
                            return iicVar;
                        }
                    };
                    qc5Var.o0(objS2);
                } else {
                    final int i111113 = 0;
                    objS2 = new Function1() { // from class: h3b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj4) {
                            int i111114 = i111113;
                            iic iicVar = iic.a;
                            aj0 aj0Var1113 = aj0Var3;
                            fw9 fw9Var = (fw9) obj4;
                            fw9Var.getClass();
                            switch (i111114) {
                                case 0:
                                    Double d12 = (Double) aj0Var1113.g;
                                    fw9Var.l((float) (d12 != null ? d12.doubleValue() : 0.0d));
                                    break;
                                default:
                                    mh8 mh8Var = (mh8) aj0Var1113.b;
                                    if (mh8Var != null) {
                                        fw9Var.x((float) (mh8Var.a * ((double) fw9Var.E1.c())));
                                        fw9Var.z((float) (mh8Var.b * ((double) fw9Var.E1.c())));
                                    }
                                    break;
                            }
                            return iicVar;
                        }
                    };
                    qc5Var.o0(objS2);
                }
                Modifier modifierE11116 = w2f.e(r08Var2, (Function1) objS2);
                zI3 = qc5Var.i(aj0Var3);
                objS3 = qc5Var.S();
                if (zI3) {
                    objS3 = new Function1() { // from class: h3b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj4) {
                            int i111114 = i7;
                            iic iicVar = iic.a;
                            aj0 aj0Var1113 = aj0Var3;
                            fw9 fw9Var = (fw9) obj4;
                            fw9Var.getClass();
                            switch (i111114) {
                                case 0:
                                    Double d12 = (Double) aj0Var1113.g;
                                    fw9Var.l((float) (d12 != null ? d12.doubleValue() : 0.0d));
                                    break;
                                default:
                                    mh8 mh8Var = (mh8) aj0Var1113.b;
                                    if (mh8Var != null) {
                                        fw9Var.x((float) (mh8Var.a * ((double) fw9Var.E1.c())));
                                        fw9Var.z((float) (mh8Var.b * ((double) fw9Var.E1.c())));
                                    }
                                    break;
                            }
                            return iicVar;
                        }
                    };
                    qc5Var.o0(objS3);
                } else {
                    objS3 = new Function1() { // from class: h3b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj4) {
                            int i111114 = i7;
                            iic iicVar = iic.a;
                            aj0 aj0Var1113 = aj0Var3;
                            fw9 fw9Var = (fw9) obj4;
                            fw9Var.getClass();
                            switch (i111114) {
                                case 0:
                                    Double d12 = (Double) aj0Var1113.g;
                                    fw9Var.l((float) (d12 != null ? d12.doubleValue() : 0.0d));
                                    break;
                                default:
                                    mh8 mh8Var = (mh8) aj0Var1113.b;
                                    if (mh8Var != null) {
                                        fw9Var.x((float) (mh8Var.a * ((double) fw9Var.E1.c())));
                                        fw9Var.z((float) (mh8Var.b * ((double) fw9Var.E1.c())));
                                    }
                                    break;
                            }
                            return iicVar;
                        }
                    };
                    qc5Var.o0(objS3);
                }
                Modifier modifierE11117 = w2f.e(modifierE11116, (Function1) objS3);
                Modifier modifier1114 = z80Var.f;
                r28 r28Var17 = ipb.a;
                qv2Var5 = qv2Var3;
                g9cVar2 = g9cVar;
                r08Var3 = r08Var2;
                qv2Var6 = qv2Var4;
                aj0Var = aj0Var3;
                Modifier modifier1115 = modifier;
                dx8Var = dx8VarF;
                dz2Var2 = dz2Var;
                Modifier modifierE11118 = modifier1114.e(ipb.d(du9Var, nr4Var, g9cVar2, modifier1115, null, null, null, null, null, qc5Var, 0, 1008)).e(modifierE11117);
                iOrdinal = ((t3b) aj0Var.d).ordinal();
                if (iOrdinal != 0) {
                    rn5VarE = in5.b;
                } else if (iOrdinal != 1) {
                    rn5VarE = jn5.b;
                } else if (iOrdinal != 2) {
                    rn5VarE = pn5.b;
                } else if (iOrdinal == 3) {
                    x21.d();
                    return;
                } else {
                    int i111114 = rn5.a;
                    rn5VarE = ood.e(z80Var.b);
                }
                if (dx8Var != null) {
                    kbbVar2 = null;
                } else {
                    kbbVar2 = null;
                }
                bool = (Boolean) aj0Var.e;
                bool2 = Boolean.TRUE;
                if (rg6.d(bool, bool2)) {
                    i46 i46Var16 = rd6Var.o;
                    i46Var16.getClass();
                    t79Var = new t79(i46Var16);
                } else {
                    t79Var = r08Var3;
                }
                if (rg6.d((Boolean) aj0Var.f, bool2)) {
                    n89Var = pc6Var.E;
                } else {
                    n89Var = null;
                }
                if (n89Var == null) {
                    qc5Var.e0(-500120025);
                    qc5Var.q(false);
                    aj0Var2 = aj0Var;
                    t79Var = t79Var;
                    dz2Var3 = dz2Var2;
                    modifier3 = r08Var3;
                    modifier2 = modifier3;
                    z7 = false;
                    qv2Var7 = qv2Var6;
                } else {
                    qc5Var.e0(-500066891);
                    h89 h89VarD16 = adf.d(qc5Var);
                    c9cVar2 = (c9c) g9cVar2.a.get("surfaceScreen");
                    if (c9cVar2 != null) {
                        j = j3;
                        jA = lf5.a(c9cVar2, j);
                    } else {
                        j = j3;
                        jA = qv2.e;
                    }
                    long j11118 = jA;
                    if (dz2Var2 != null) {
                        dz2Var3 = dz2Var2;
                        arrayList3 = dz2Var3.b;
                        arrayList4 = new ArrayList(kv2.d(arrayList3, 10));
                        size2 = arrayList3.size();
                        i5 = 0;
                        while (i5 < size2) {
                            arrayList4.add(new qv2(lf5.a(((cz2) arrayList3.get(i5)).a, j)));
                            i5++;
                            size2 = size2;
                            aj0Var = aj0Var;
                        }
                        aj0Var2 = aj0Var;
                        listM = arrayList4;
                        qv2Var7 = qv2Var6;
                    } else {
                        aj0Var2 = aj0Var;
                        dz2Var3 = dz2Var2;
                        qv2Var7 = qv2Var6;
                        if (qv2Var7 != null) {
                            j2 = qv2Var7.a;
                        } else {
                            j2 = qv2.i;
                        }
                        listM = kv2.m(new qv2(j2));
                    }
                    long jD16 = irf.d(j11118, listM);
                    modifier2 = r08Var3;
                    Modifier modifierC16 = adf.c(modifier2, n89Var.a, h89VarD16);
                    Float f16 = irf.f(n89Var.b, jD16);
                    modifierC16.getClass();
                    Modifier modifierA16 = k76.a(modifierC16, h89VarD16.a, new ilb(h89VarD16, jD16, f16));
                    z7 = false;
                    qc5Var.q(false);
                    modifier3 = modifierA16;
                }
                if (n89Var != null) {
                    j = j3;
                    z8 = true;
                } else {
                    j = j3;
                    z8 = z7;
                }
                rn5Var = rn5VarE;
                zI4 = qc5Var.i(rn5VarE) | qc5Var.i(aj0Var2) | qc5Var.i(dz2Var3) | qc5Var.f(j) | qc5Var.g(qv2Var5) | qc5Var.c(d) | qc5Var.g(kbbVar2) | qc5Var.c(d3) | qc5Var.g(qv2Var7) | qc5Var.h(z8);
                objS4 = qc5Var.S();
                if (zI4) {
                    final kbb kbbVar1112 = kbbVar2;
                    final boolean z1119 = z8;
                    final qv2 qv2Var1117 = qv2Var7;
                    final dz2 dz2Var1113 = dz2Var3;
                    final long j11119 = j;
                    final aj0 aj0Var1113 = aj0Var2;
                    objS4 = new Function1() { // from class: i3b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj4) {
                            cz2 cz2Var;
                            cz2 cz2Var2;
                            a61 a61Var = (a61) obj4;
                            a61Var.getClass();
                            t3b t3bVar = (t3b) aj0Var1113.d;
                            long jF = a61Var.a.f();
                            float fC = a61Var.c();
                            vv6 layoutDirection = a61Var.a.getLayoutDirection();
                            rn5 rn5Var2 = rn5Var;
                            final ko koVarF = gmf.f(rn5Var2, t3bVar, jF, fC, layoutDirection, 0.0f);
                            dz2 dz2Var1114 = dz2Var1113;
                            ko koVarA = null;
                            final n47 n47VarC = dz2Var1114 != null ? ppb.c(dz2Var1114, a61Var.a.f(), j11119) : null;
                            final qv2 qv2Var1118 = qv2Var5;
                            if (qv2Var1118 != null) {
                                double dC = a61Var.c();
                                double d12 = d;
                                ko koVarF2 = gmf.f(rn5Var2.c(d12), t3bVar, a61Var.a.f(), a61Var.c(), a61Var.a.getLayoutDirection(), (float) (dC * d12));
                                koVarA = oo.a();
                                koVarA.k(koVarF, koVarF2, 0);
                            }
                            final ko koVar = koVarA;
                            final double d13 = -((dz2Var1114 == null || (cz2Var2 = (cz2) jv2.X(dz2Var1114.b)) == null) ? 1.0d : cz2Var2.b);
                            final double d14 = 1.0d - ((dz2Var1114 == null || (cz2Var = (cz2) jv2.P(dz2Var1114.b)) == null) ? 0.0d : cz2Var.b);
                            final double dIntBitsToFloat = dz2Var1114 != null ? (dz2Var1114.a().a - dz2Var1114.b().a) * ((double) Float.intBitsToFloat((int) (a61Var.a.f() >> 32))) : 0.0d;
                            final double dIntBitsToFloat2 = dz2Var1114 != null ? ((double) Float.intBitsToFloat((int) (a61Var.a.f() & 4294967295L))) * (dz2Var1114.a().b - dz2Var1114.b().b) : 0.0d;
                            final ykb ykbVar = kbbVar1112;
                            final double d15 = d3;
                            final qv2 qv2Var1119 = qv2Var1117;
                            final boolean z11110 = z1119;
                            return a61Var.d(new Function1() { // from class: j3b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj5) throws Throwable {
                                    ko koVar2;
                                    nw6 nw6Var;
                                    qv2 qv2Var11110;
                                    long j111110;
                                    float f17;
                                    nw6 nw6Var2 = (nw6) obj5;
                                    nw6Var2.getClass();
                                    si1 si1Var = nw6Var2.a;
                                    f11 f11Var = n47VarC;
                                    ko koVar3 = koVarF;
                                    if (f11Var != null) {
                                        ykb ykbVar2 = ykbVar;
                                        if (ykbVar2 != null) {
                                            double dDoubleValue3 = ((Number) ykbVar2.getValue()).doubleValue();
                                            double d16 = d15;
                                            double d17 = 0.0d;
                                            if (d16 > 0.0d) {
                                                double d18 = dDoubleValue3 % d16;
                                                if (d18 < 0.0d) {
                                                    d18 += d16;
                                                }
                                                d17 = d18 / d16;
                                            }
                                            double d19 = d17;
                                            double d110 = d14;
                                            double d111 = d13;
                                            double dE = ksb.e(d110, d111, d19, d111);
                                            float f18 = (float) (dIntBitsToFloat * dE);
                                            float f19 = (float) (dIntBitsToFloat2 * dE);
                                            b20 b20Var = si1Var.b;
                                            long jL = b20Var.L();
                                            b20Var.B().i();
                                            try {
                                                ((h9d) b20Var.a).m(koVar3, 1);
                                                ((h9d) si1Var.b.a).z(f18, f19);
                                                float f110 = -f18;
                                                float f111 = -f19;
                                                try {
                                                    j111110 = jL;
                                                    try {
                                                        f17 = f111;
                                                        try {
                                                            pc4.F0(nw6Var2, f11Var, (((long) Float.floatToRawIntBits(f110)) << 32) | (((long) Float.floatToRawIntBits(f111)) & 4294967295L), si1Var.f(), 0.0f, null, 0, 120);
                                                            try {
                                                                ((h9d) si1Var.b.a).z(f110, f17);
                                                                ch0.u(b20Var, j111110);
                                                                koVar2 = koVar3;
                                                            } catch (Throwable th) {
                                                                th = th;
                                                                j111110 = j111110;
                                                                ch0.u(b20Var, j111110);
                                                                throw th;
                                                            }
                                                        } catch (Throwable th2) {
                                                            th = th2;
                                                            j111110 = j111110;
                                                            try {
                                                                ((h9d) si1Var.b.a).z(f110, f17);
                                                                throw th;
                                                            } catch (Throwable th3) {
                                                                th = th3;
                                                                ch0.u(b20Var, j111110);
                                                                throw th;
                                                            }
                                                        }
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                        f17 = f111;
                                                    }
                                                } catch (Throwable th5) {
                                                    th = th5;
                                                    f17 = f111;
                                                    j111110 = jL;
                                                }
                                            } catch (Throwable th6) {
                                                th = th6;
                                                j111110 = jL;
                                            }
                                        } else {
                                            koVar2 = koVar3;
                                            pc4.g0(nw6Var2, koVar2, f11Var, 0.0f, null, 60);
                                        }
                                    } else {
                                        koVar2 = koVar3;
                                        qv2 qv2Var11111 = qv2Var1119;
                                        if (qv2Var11111 != null) {
                                            pc4.N0(nw6Var2, koVar2, qv2Var11111.a, 0.0f, null, 60);
                                        }
                                    }
                                    boolean z11111 = z11110;
                                    if (z11111) {
                                        b20 b20Var2 = si1Var.b;
                                        long jL2 = b20Var2.L();
                                        b20Var2.B().i();
                                        try {
                                            ((h9d) b20Var2.a).m(koVar2, 1);
                                            nw6Var2.a();
                                            ch0.u(b20Var2, jL2);
                                        } catch (Throwable th7) {
                                            ch0.u(b20Var2, jL2);
                                            throw th7;
                                        }
                                    }
                                    ko koVar4 = koVar;
                                    if (koVar4 == null || (qv2Var11110 = qv2Var1118) == null) {
                                        nw6Var = nw6Var2;
                                    } else {
                                        pc4.N0(nw6Var2, koVar4, qv2Var11110.a, 0.0f, null, 60);
                                    }
                                    if (!z11111) {
                                        nw6Var = nw6Var2;
                                        nw6Var.a();
                                    }
                                    nw6Var = nw6Var2;
                                    return iic.a;
                                }
                            });
                        }
                    };
                    qc5Var.o0(objS4);
                } else {
                    final kbb kbbVar1113 = kbbVar2;
                    final boolean z11110 = z8;
                    final qv2 qv2Var1118 = qv2Var7;
                    final dz2 dz2Var1114 = dz2Var3;
                    final long j111110 = j;
                    final aj0 aj0Var1114 = aj0Var2;
                    objS4 = new Function1() { // from class: i3b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj4) {
                            cz2 cz2Var;
                            cz2 cz2Var2;
                            a61 a61Var = (a61) obj4;
                            a61Var.getClass();
                            t3b t3bVar = (t3b) aj0Var1114.d;
                            long jF = a61Var.a.f();
                            float fC = a61Var.c();
                            vv6 layoutDirection = a61Var.a.getLayoutDirection();
                            rn5 rn5Var2 = rn5Var;
                            final ko koVarF = gmf.f(rn5Var2, t3bVar, jF, fC, layoutDirection, 0.0f);
                            dz2 dz2Var1115 = dz2Var1114;
                            ko koVarA = null;
                            final n47 n47VarC = dz2Var1115 != null ? ppb.c(dz2Var1115, a61Var.a.f(), j111110) : null;
                            final qv2 qv2Var1119 = qv2Var5;
                            if (qv2Var1119 != null) {
                                double dC = a61Var.c();
                                double d12 = d;
                                ko koVarF2 = gmf.f(rn5Var2.c(d12), t3bVar, a61Var.a.f(), a61Var.c(), a61Var.a.getLayoutDirection(), (float) (dC * d12));
                                koVarA = oo.a();
                                koVarA.k(koVarF, koVarF2, 0);
                            }
                            final ko koVar = koVarA;
                            final double d13 = -((dz2Var1115 == null || (cz2Var2 = (cz2) jv2.X(dz2Var1115.b)) == null) ? 1.0d : cz2Var2.b);
                            final double d14 = 1.0d - ((dz2Var1115 == null || (cz2Var = (cz2) jv2.P(dz2Var1115.b)) == null) ? 0.0d : cz2Var.b);
                            final double dIntBitsToFloat = dz2Var1115 != null ? (dz2Var1115.a().a - dz2Var1115.b().a) * ((double) Float.intBitsToFloat((int) (a61Var.a.f() >> 32))) : 0.0d;
                            final double dIntBitsToFloat2 = dz2Var1115 != null ? ((double) Float.intBitsToFloat((int) (a61Var.a.f() & 4294967295L))) * (dz2Var1115.a().b - dz2Var1115.b().b) : 0.0d;
                            final ykb ykbVar = kbbVar1113;
                            final double d15 = d3;
                            final qv2 qv2Var11110 = qv2Var1118;
                            final boolean z11111 = z11110;
                            return a61Var.d(new Function1() { // from class: j3b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj5) throws Throwable {
                                    ko koVar2;
                                    nw6 nw6Var;
                                    qv2 qv2Var11111;
                                    long j111111;
                                    float f17;
                                    nw6 nw6Var2 = (nw6) obj5;
                                    nw6Var2.getClass();
                                    si1 si1Var = nw6Var2.a;
                                    f11 f11Var = n47VarC;
                                    ko koVar3 = koVarF;
                                    if (f11Var != null) {
                                        ykb ykbVar2 = ykbVar;
                                        if (ykbVar2 != null) {
                                            double dDoubleValue3 = ((Number) ykbVar2.getValue()).doubleValue();
                                            double d16 = d15;
                                            double d17 = 0.0d;
                                            if (d16 > 0.0d) {
                                                double d18 = dDoubleValue3 % d16;
                                                if (d18 < 0.0d) {
                                                    d18 += d16;
                                                }
                                                d17 = d18 / d16;
                                            }
                                            double d19 = d17;
                                            double d110 = d14;
                                            double d111 = d13;
                                            double dE = ksb.e(d110, d111, d19, d111);
                                            float f18 = (float) (dIntBitsToFloat * dE);
                                            float f19 = (float) (dIntBitsToFloat2 * dE);
                                            b20 b20Var = si1Var.b;
                                            long jL = b20Var.L();
                                            b20Var.B().i();
                                            try {
                                                ((h9d) b20Var.a).m(koVar3, 1);
                                                ((h9d) si1Var.b.a).z(f18, f19);
                                                float f110 = -f18;
                                                float f111 = -f19;
                                                try {
                                                    j111111 = jL;
                                                    try {
                                                        f17 = f111;
                                                        try {
                                                            pc4.F0(nw6Var2, f11Var, (((long) Float.floatToRawIntBits(f110)) << 32) | (((long) Float.floatToRawIntBits(f111)) & 4294967295L), si1Var.f(), 0.0f, null, 0, 120);
                                                            try {
                                                                ((h9d) si1Var.b.a).z(f110, f17);
                                                                ch0.u(b20Var, j111111);
                                                                koVar2 = koVar3;
                                                            } catch (Throwable th) {
                                                                th = th;
                                                                j111111 = j111111;
                                                                ch0.u(b20Var, j111111);
                                                                throw th;
                                                            }
                                                        } catch (Throwable th2) {
                                                            th = th2;
                                                            j111111 = j111111;
                                                            try {
                                                                ((h9d) si1Var.b.a).z(f110, f17);
                                                                throw th;
                                                            } catch (Throwable th3) {
                                                                th = th3;
                                                                ch0.u(b20Var, j111111);
                                                                throw th;
                                                            }
                                                        }
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                        f17 = f111;
                                                    }
                                                } catch (Throwable th5) {
                                                    th = th5;
                                                    f17 = f111;
                                                    j111111 = jL;
                                                }
                                            } catch (Throwable th6) {
                                                th = th6;
                                                j111111 = jL;
                                            }
                                        } else {
                                            koVar2 = koVar3;
                                            pc4.g0(nw6Var2, koVar2, f11Var, 0.0f, null, 60);
                                        }
                                    } else {
                                        koVar2 = koVar3;
                                        qv2 qv2Var11112 = qv2Var11110;
                                        if (qv2Var11112 != null) {
                                            pc4.N0(nw6Var2, koVar2, qv2Var11112.a, 0.0f, null, 60);
                                        }
                                    }
                                    boolean z11112 = z11111;
                                    if (z11112) {
                                        b20 b20Var2 = si1Var.b;
                                        long jL2 = b20Var2.L();
                                        b20Var2.B().i();
                                        try {
                                            ((h9d) b20Var2.a).m(koVar2, 1);
                                            nw6Var2.a();
                                            ch0.u(b20Var2, jL2);
                                        } catch (Throwable th7) {
                                            ch0.u(b20Var2, jL2);
                                            throw th7;
                                        }
                                    }
                                    ko koVar4 = koVar;
                                    if (koVar4 == null || (qv2Var11111 = qv2Var1119) == null) {
                                        nw6Var = nw6Var2;
                                    } else {
                                        pc4.N0(nw6Var2, koVar4, qv2Var11111.a, 0.0f, null, 60);
                                    }
                                    if (!z11112) {
                                        nw6Var = nw6Var2;
                                        nw6Var.a();
                                    }
                                    nw6Var = nw6Var2;
                                    return iic.a;
                                }
                            });
                        }
                    };
                    qc5Var.o0(objS4);
                }
                i1f.a(qc5Var, modifierE11118.e(m8b.c).e(t79Var).e(xye.c(modifier2, (Function1) objS4)).e(modifier3));
            }
            qv2Var = qv2Var2;
            if (oifVar instanceof iy2) {
                iy2Var = (iy2) oifVar;
            } else {
                iy2Var = null;
            }
            if (iy2Var != null) {
                dz2Var = iy2Var.b;
            } else {
                dz2Var = null;
            }
            iffVar = (iff) aj0Var3.a;
            if (iffVar instanceof ey2) {
                g9cVar = g9cVar3;
                pc6Var = pc6Var2;
                qv2Var3 = new qv2(lf5.a(((ey2) iffVar).b, j3));
            } else {
                g9cVar = g9cVar3;
                pc6Var = pc6Var2;
                if (iffVar instanceof fy2) {
                    c9cVarN = xbf.n(bv4.d(bv4.b(((fy2) iffVar).b, nr4Var)));
                    if (c9cVarN != null) {
                        qv2Var3 = new qv2(lf5.a(c9cVarN, j3));
                    }
                } else if (iffVar != null) {
                    x21.d();
                    return;
                }
                qv2Var3 = null;
            }
            pifVar = (pif) aj0Var3.h;
            if (pifVar != null) {
                dDoubleValue = 1.0d;
            } else {
                dDoubleValue = 1.0d;
            }
            d = dDoubleValue;
            if (qv2Var == null) {
                if (dz2Var != null) {
                    arrayList = dz2Var.b;
                    if (arrayList.isEmpty()) {
                        qv2Var4 = qv2Var;
                    } else {
                        size = arrayList.size();
                        qv2Var4 = qv2Var;
                        i3 = 0;
                        while (true) {
                            if (i3 < size) {
                                Object obj4 = arrayList.get(i3);
                                i4 = i3 + 1;
                                c9cVar = ((cz2) obj4).a;
                                arrayList2 = arrayList;
                                if (c9cVar instanceof b9c) {
                                    d2 = ((b9c) c9cVar).d;
                                } else {
                                    if (!(c9cVar instanceof a9c)) {
                                        x21.d();
                                        return;
                                    }
                                    d2 = ((a9c) c9cVar).a;
                                }
                                if (d2 <= 0.0d) {
                                    arrayList = arrayList2;
                                    i3 = i4;
                                }
                            }
                        }
                    }
                    if (qv2Var3 != null) {
                        z2 = false;
                    }
                } else {
                    qv2Var4 = qv2Var;
                    if (qv2Var3 != null) {
                        z2 = false;
                    }
                }
                z2 = true;
            } else {
                if (dz2Var != null) {
                    arrayList = dz2Var.b;
                    if (arrayList.isEmpty()) {
                        qv2Var4 = qv2Var;
                    } else {
                        size = arrayList.size();
                        qv2Var4 = qv2Var;
                        i3 = 0;
                        while (true) {
                            if (i3 < size) {
                                Object obj5 = arrayList.get(i3);
                                i4 = i3 + 1;
                                c9cVar = ((cz2) obj5).a;
                                arrayList2 = arrayList;
                                if (c9cVar instanceof b9c) {
                                    d2 = ((b9c) c9cVar).d;
                                } else {
                                    if (!(c9cVar instanceof a9c)) {
                                        x21.d();
                                        return;
                                    }
                                    d2 = ((a9c) c9cVar).a;
                                }
                                if (d2 <= 0.0d) {
                                    arrayList = arrayList2;
                                    i3 = i4;
                                }
                            }
                        }
                    }
                    if (qv2Var3 != null) {
                        z2 = false;
                    }
                } else {
                    qv2Var4 = qv2Var;
                    if (qv2Var3 != null) {
                        z2 = false;
                    }
                }
                z2 = true;
            }
            list = (List) iz2Var.i.get("tap");
            r08Var = r08.b;
            j48 j48Var5 = s43.a;
            if (z) {
                qc5Var.e0(-986013501);
                qc5Var.q(false);
                r08Var2 = r08Var;
            } else {
                if (list != null) {
                    qc5Var.e0(-986011170);
                    pn5 pn5Var5 = pn5.b;
                    if ((i6 & 14) != 4) {
                        z3 = true;
                    } else {
                        z3 = true;
                    }
                    zI = z3 | qc5Var.i(list);
                    objS = qc5Var.S();
                    if (zI) {
                        objS = new x26(z80Var, list, 2);
                        qc5Var.o0(objS);
                    } else {
                        objS = new x26(z80Var, list, 2);
                        qc5Var.o0(objS);
                    }
                    Modifier modifierF5 = ppb.f(r08Var, pn5Var5, true, false, null, 0.0d, null, null, false, (ma5) objS, 480);
                    r08Var2 = r08Var;
                    qc5Var.q(false);
                    modifierB = modifierF5;
                } else {
                    r08Var2 = r08Var;
                    if (z2) {
                        qc5Var.e0(-986005046);
                        qc5Var.q(false);
                        modifierB = ppb.b(r08Var2);
                    } else {
                        qc5Var.e0(-986003901);
                        qc5Var.q(false);
                    }
                }
                if (dz2Var == null) {
                    z4 = false;
                } else {
                    z4 = false;
                }
                z5 = z4;
                r28Var = (r28) rd6Var.d.a.get("gradient-sweep");
                if (r28Var != null) {
                    modifier = modifierB;
                    Double d12 = (Double) r28Var.c.get("period");
                    if (d12 != null) {
                    }
                    d3 = dDoubleValue2;
                    if (z5) {
                        qc5Var.e0(-985995926);
                        dx8VarF = bpf.f(r28Var, qc5Var, 48);
                        z6 = false;
                        qc5Var.q(false);
                    } else {
                        z6 = false;
                        qc5Var.e0(-501082142);
                        qc5Var.q(false);
                        dx8VarF = null;
                    }
                    if (dx8VarF != null) {
                        qc5Var.e0(-985993083);
                        kbb kbbVarA17 = bpf.a(!dx8VarF.b, qc5Var);
                        qc5Var.q(z6);
                        kbbVar = kbbVarA17;
                    } else {
                        qc5Var.e0(-500968062);
                        qc5Var.q(z6);
                        kbbVar = null;
                    }
                    zI2 = qc5Var.i(aj0Var3);
                    objS2 = qc5Var.S();
                    if (zI2) {
                        final int i111115 = 0;
                        objS2 = new Function1() { // from class: h3b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj6) {
                                int i111116 = i111115;
                                iic iicVar = iic.a;
                                aj0 aj0Var1115 = aj0Var3;
                                fw9 fw9Var = (fw9) obj6;
                                fw9Var.getClass();
                                switch (i111116) {
                                    case 0:
                                        Double d13 = (Double) aj0Var1115.g;
                                        fw9Var.l((float) (d13 != null ? d13.doubleValue() : 0.0d));
                                        break;
                                    default:
                                        mh8 mh8Var = (mh8) aj0Var1115.b;
                                        if (mh8Var != null) {
                                            fw9Var.x((float) (mh8Var.a * ((double) fw9Var.E1.c())));
                                            fw9Var.z((float) (mh8Var.b * ((double) fw9Var.E1.c())));
                                        }
                                        break;
                                }
                                return iicVar;
                            }
                        };
                        qc5Var.o0(objS2);
                    } else {
                        final int i111116 = 0;
                        objS2 = new Function1() { // from class: h3b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj6) {
                                int i111117 = i111116;
                                iic iicVar = iic.a;
                                aj0 aj0Var1115 = aj0Var3;
                                fw9 fw9Var = (fw9) obj6;
                                fw9Var.getClass();
                                switch (i111117) {
                                    case 0:
                                        Double d13 = (Double) aj0Var1115.g;
                                        fw9Var.l((float) (d13 != null ? d13.doubleValue() : 0.0d));
                                        break;
                                    default:
                                        mh8 mh8Var = (mh8) aj0Var1115.b;
                                        if (mh8Var != null) {
                                            fw9Var.x((float) (mh8Var.a * ((double) fw9Var.E1.c())));
                                            fw9Var.z((float) (mh8Var.b * ((double) fw9Var.E1.c())));
                                        }
                                        break;
                                }
                                return iicVar;
                            }
                        };
                        qc5Var.o0(objS2);
                    }
                    Modifier modifierE11119 = w2f.e(r08Var2, (Function1) objS2);
                    zI3 = qc5Var.i(aj0Var3);
                    objS3 = qc5Var.S();
                    if (zI3) {
                        objS3 = new Function1() { // from class: h3b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj6) {
                                int i111117 = i7;
                                iic iicVar = iic.a;
                                aj0 aj0Var1115 = aj0Var3;
                                fw9 fw9Var = (fw9) obj6;
                                fw9Var.getClass();
                                switch (i111117) {
                                    case 0:
                                        Double d13 = (Double) aj0Var1115.g;
                                        fw9Var.l((float) (d13 != null ? d13.doubleValue() : 0.0d));
                                        break;
                                    default:
                                        mh8 mh8Var = (mh8) aj0Var1115.b;
                                        if (mh8Var != null) {
                                            fw9Var.x((float) (mh8Var.a * ((double) fw9Var.E1.c())));
                                            fw9Var.z((float) (mh8Var.b * ((double) fw9Var.E1.c())));
                                        }
                                        break;
                                }
                                return iicVar;
                            }
                        };
                        qc5Var.o0(objS3);
                    } else {
                        objS3 = new Function1() { // from class: h3b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj6) {
                                int i111117 = i7;
                                iic iicVar = iic.a;
                                aj0 aj0Var1115 = aj0Var3;
                                fw9 fw9Var = (fw9) obj6;
                                fw9Var.getClass();
                                switch (i111117) {
                                    case 0:
                                        Double d13 = (Double) aj0Var1115.g;
                                        fw9Var.l((float) (d13 != null ? d13.doubleValue() : 0.0d));
                                        break;
                                    default:
                                        mh8 mh8Var = (mh8) aj0Var1115.b;
                                        if (mh8Var != null) {
                                            fw9Var.x((float) (mh8Var.a * ((double) fw9Var.E1.c())));
                                            fw9Var.z((float) (mh8Var.b * ((double) fw9Var.E1.c())));
                                        }
                                        break;
                                }
                                return iicVar;
                            }
                        };
                        qc5Var.o0(objS3);
                    }
                    Modifier modifierE111110 = w2f.e(modifierE11119, (Function1) objS3);
                    Modifier modifier1116 = z80Var.f;
                    r28 r28Var18 = ipb.a;
                    qv2Var5 = qv2Var3;
                    g9cVar2 = g9cVar;
                    r08Var3 = r08Var2;
                    qv2Var6 = qv2Var4;
                    aj0Var = aj0Var3;
                    Modifier modifier1117 = modifier;
                    dx8Var = dx8VarF;
                    dz2Var2 = dz2Var;
                    Modifier modifierE111111 = modifier1116.e(ipb.d(du9Var, nr4Var, g9cVar2, modifier1117, null, null, null, null, null, qc5Var, 0, 1008)).e(modifierE111110);
                    iOrdinal = ((t3b) aj0Var.d).ordinal();
                    if (iOrdinal != 0) {
                        rn5VarE = in5.b;
                    } else if (iOrdinal != 1) {
                        rn5VarE = jn5.b;
                    } else if (iOrdinal != 2) {
                        rn5VarE = pn5.b;
                    } else if (iOrdinal == 3) {
                        x21.d();
                        return;
                    } else {
                        int i111117 = rn5.a;
                        rn5VarE = ood.e(z80Var.b);
                    }
                    if (dx8Var != null) {
                        kbbVar2 = null;
                    } else {
                        kbbVar2 = null;
                    }
                    bool = (Boolean) aj0Var.e;
                    bool2 = Boolean.TRUE;
                    if (rg6.d(bool, bool2)) {
                        i46 i46Var17 = rd6Var.o;
                        i46Var17.getClass();
                        t79Var = new t79(i46Var17);
                    } else {
                        t79Var = r08Var3;
                    }
                    if (rg6.d((Boolean) aj0Var.f, bool2)) {
                        n89Var = pc6Var.E;
                    } else {
                        n89Var = null;
                    }
                    if (n89Var == null) {
                        qc5Var.e0(-500120025);
                        qc5Var.q(false);
                        aj0Var2 = aj0Var;
                        t79Var = t79Var;
                        dz2Var3 = dz2Var2;
                        modifier3 = r08Var3;
                        modifier2 = modifier3;
                        z7 = false;
                        qv2Var7 = qv2Var6;
                    } else {
                        qc5Var.e0(-500066891);
                        h89 h89VarD17 = adf.d(qc5Var);
                        c9cVar2 = (c9c) g9cVar2.a.get("surfaceScreen");
                        if (c9cVar2 != null) {
                            j = j3;
                            jA = lf5.a(c9cVar2, j);
                        } else {
                            j = j3;
                            jA = qv2.e;
                        }
                        long j111111 = jA;
                        if (dz2Var2 != null) {
                            dz2Var3 = dz2Var2;
                            arrayList3 = dz2Var3.b;
                            arrayList4 = new ArrayList(kv2.d(arrayList3, 10));
                            size2 = arrayList3.size();
                            i5 = 0;
                            while (i5 < size2) {
                                arrayList4.add(new qv2(lf5.a(((cz2) arrayList3.get(i5)).a, j)));
                                i5++;
                                size2 = size2;
                                aj0Var = aj0Var;
                            }
                            aj0Var2 = aj0Var;
                            listM = arrayList4;
                            qv2Var7 = qv2Var6;
                        } else {
                            aj0Var2 = aj0Var;
                            dz2Var3 = dz2Var2;
                            qv2Var7 = qv2Var6;
                            if (qv2Var7 != null) {
                                j2 = qv2Var7.a;
                            } else {
                                j2 = qv2.i;
                            }
                            listM = kv2.m(new qv2(j2));
                        }
                        long jD17 = irf.d(j111111, listM);
                        modifier2 = r08Var3;
                        Modifier modifierC17 = adf.c(modifier2, n89Var.a, h89VarD17);
                        Float f17 = irf.f(n89Var.b, jD17);
                        modifierC17.getClass();
                        Modifier modifierA17 = k76.a(modifierC17, h89VarD17.a, new ilb(h89VarD17, jD17, f17));
                        z7 = false;
                        qc5Var.q(false);
                        modifier3 = modifierA17;
                    }
                    if (n89Var != null) {
                        j = j3;
                        z8 = true;
                    } else {
                        j = j3;
                        z8 = z7;
                    }
                    rn5Var = rn5VarE;
                    zI4 = qc5Var.i(rn5VarE) | qc5Var.i(aj0Var2) | qc5Var.i(dz2Var3) | qc5Var.f(j) | qc5Var.g(qv2Var5) | qc5Var.c(d) | qc5Var.g(kbbVar2) | qc5Var.c(d3) | qc5Var.g(qv2Var7) | qc5Var.h(z8);
                    objS4 = qc5Var.S();
                    if (zI4) {
                        final kbb kbbVar1114 = kbbVar2;
                        final boolean z11111 = z8;
                        final qv2 qv2Var1119 = qv2Var7;
                        final dz2 dz2Var1115 = dz2Var3;
                        final long j111112 = j;
                        final aj0 aj0Var1115 = aj0Var2;
                        objS4 = new Function1() { // from class: i3b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj6) {
                                cz2 cz2Var;
                                cz2 cz2Var2;
                                a61 a61Var = (a61) obj6;
                                a61Var.getClass();
                                t3b t3bVar = (t3b) aj0Var1115.d;
                                long jF = a61Var.a.f();
                                float fC = a61Var.c();
                                vv6 layoutDirection = a61Var.a.getLayoutDirection();
                                rn5 rn5Var2 = rn5Var;
                                final ko koVarF = gmf.f(rn5Var2, t3bVar, jF, fC, layoutDirection, 0.0f);
                                dz2 dz2Var1116 = dz2Var1115;
                                ko koVarA = null;
                                final n47 n47VarC = dz2Var1116 != null ? ppb.c(dz2Var1116, a61Var.a.f(), j111112) : null;
                                final qv2 qv2Var11110 = qv2Var5;
                                if (qv2Var11110 != null) {
                                    double dC = a61Var.c();
                                    double d13 = d;
                                    ko koVarF2 = gmf.f(rn5Var2.c(d13), t3bVar, a61Var.a.f(), a61Var.c(), a61Var.a.getLayoutDirection(), (float) (dC * d13));
                                    koVarA = oo.a();
                                    koVarA.k(koVarF, koVarF2, 0);
                                }
                                final ko koVar = koVarA;
                                final double d14 = -((dz2Var1116 == null || (cz2Var2 = (cz2) jv2.X(dz2Var1116.b)) == null) ? 1.0d : cz2Var2.b);
                                final double d15 = 1.0d - ((dz2Var1116 == null || (cz2Var = (cz2) jv2.P(dz2Var1116.b)) == null) ? 0.0d : cz2Var.b);
                                final double dIntBitsToFloat = dz2Var1116 != null ? (dz2Var1116.a().a - dz2Var1116.b().a) * ((double) Float.intBitsToFloat((int) (a61Var.a.f() >> 32))) : 0.0d;
                                final double dIntBitsToFloat2 = dz2Var1116 != null ? ((double) Float.intBitsToFloat((int) (a61Var.a.f() & 4294967295L))) * (dz2Var1116.a().b - dz2Var1116.b().b) : 0.0d;
                                final ykb ykbVar = kbbVar1114;
                                final double d16 = d3;
                                final qv2 qv2Var11111 = qv2Var1119;
                                final boolean z11112 = z11111;
                                return a61Var.d(new Function1() { // from class: j3b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj7) throws Throwable {
                                        ko koVar2;
                                        nw6 nw6Var;
                                        qv2 qv2Var11112;
                                        long j111113;
                                        float f18;
                                        nw6 nw6Var2 = (nw6) obj7;
                                        nw6Var2.getClass();
                                        si1 si1Var = nw6Var2.a;
                                        f11 f11Var = n47VarC;
                                        ko koVar3 = koVarF;
                                        if (f11Var != null) {
                                            ykb ykbVar2 = ykbVar;
                                            if (ykbVar2 != null) {
                                                double dDoubleValue3 = ((Number) ykbVar2.getValue()).doubleValue();
                                                double d17 = d16;
                                                double d18 = 0.0d;
                                                if (d17 > 0.0d) {
                                                    double d19 = dDoubleValue3 % d17;
                                                    if (d19 < 0.0d) {
                                                        d19 += d17;
                                                    }
                                                    d18 = d19 / d17;
                                                }
                                                double d110 = d18;
                                                double d111 = d15;
                                                double d112 = d14;
                                                double dE = ksb.e(d111, d112, d110, d112);
                                                float f19 = (float) (dIntBitsToFloat * dE);
                                                float f110 = (float) (dIntBitsToFloat2 * dE);
                                                b20 b20Var = si1Var.b;
                                                long jL = b20Var.L();
                                                b20Var.B().i();
                                                try {
                                                    ((h9d) b20Var.a).m(koVar3, 1);
                                                    ((h9d) si1Var.b.a).z(f19, f110);
                                                    float f111 = -f19;
                                                    float f112 = -f110;
                                                    try {
                                                        j111113 = jL;
                                                        try {
                                                            f18 = f112;
                                                            try {
                                                                pc4.F0(nw6Var2, f11Var, (((long) Float.floatToRawIntBits(f111)) << 32) | (((long) Float.floatToRawIntBits(f112)) & 4294967295L), si1Var.f(), 0.0f, null, 0, 120);
                                                                try {
                                                                    ((h9d) si1Var.b.a).z(f111, f18);
                                                                    ch0.u(b20Var, j111113);
                                                                    koVar2 = koVar3;
                                                                } catch (Throwable th) {
                                                                    th = th;
                                                                    j111113 = j111113;
                                                                    ch0.u(b20Var, j111113);
                                                                    throw th;
                                                                }
                                                            } catch (Throwable th2) {
                                                                th = th2;
                                                                j111113 = j111113;
                                                                try {
                                                                    ((h9d) si1Var.b.a).z(f111, f18);
                                                                    throw th;
                                                                } catch (Throwable th3) {
                                                                    th = th3;
                                                                    ch0.u(b20Var, j111113);
                                                                    throw th;
                                                                }
                                                            }
                                                        } catch (Throwable th4) {
                                                            th = th4;
                                                            f18 = f112;
                                                        }
                                                    } catch (Throwable th5) {
                                                        th = th5;
                                                        f18 = f112;
                                                        j111113 = jL;
                                                    }
                                                } catch (Throwable th6) {
                                                    th = th6;
                                                    j111113 = jL;
                                                }
                                            } else {
                                                koVar2 = koVar3;
                                                pc4.g0(nw6Var2, koVar2, f11Var, 0.0f, null, 60);
                                            }
                                        } else {
                                            koVar2 = koVar3;
                                            qv2 qv2Var11113 = qv2Var11111;
                                            if (qv2Var11113 != null) {
                                                pc4.N0(nw6Var2, koVar2, qv2Var11113.a, 0.0f, null, 60);
                                            }
                                        }
                                        boolean z11113 = z11112;
                                        if (z11113) {
                                            b20 b20Var2 = si1Var.b;
                                            long jL2 = b20Var2.L();
                                            b20Var2.B().i();
                                            try {
                                                ((h9d) b20Var2.a).m(koVar2, 1);
                                                nw6Var2.a();
                                                ch0.u(b20Var2, jL2);
                                            } catch (Throwable th7) {
                                                ch0.u(b20Var2, jL2);
                                                throw th7;
                                            }
                                        }
                                        ko koVar4 = koVar;
                                        if (koVar4 == null || (qv2Var11112 = qv2Var11110) == null) {
                                            nw6Var = nw6Var2;
                                        } else {
                                            pc4.N0(nw6Var2, koVar4, qv2Var11112.a, 0.0f, null, 60);
                                        }
                                        if (!z11113) {
                                            nw6Var = nw6Var2;
                                            nw6Var.a();
                                        }
                                        nw6Var = nw6Var2;
                                        return iic.a;
                                    }
                                });
                            }
                        };
                        qc5Var.o0(objS4);
                    } else {
                        final kbb kbbVar1115 = kbbVar2;
                        final boolean z11112 = z8;
                        final qv2 qv2Var11110 = qv2Var7;
                        final dz2 dz2Var1116 = dz2Var3;
                        final long j111113 = j;
                        final aj0 aj0Var1116 = aj0Var2;
                        objS4 = new Function1() { // from class: i3b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj6) {
                                cz2 cz2Var;
                                cz2 cz2Var2;
                                a61 a61Var = (a61) obj6;
                                a61Var.getClass();
                                t3b t3bVar = (t3b) aj0Var1116.d;
                                long jF = a61Var.a.f();
                                float fC = a61Var.c();
                                vv6 layoutDirection = a61Var.a.getLayoutDirection();
                                rn5 rn5Var2 = rn5Var;
                                final ko koVarF = gmf.f(rn5Var2, t3bVar, jF, fC, layoutDirection, 0.0f);
                                dz2 dz2Var1117 = dz2Var1116;
                                ko koVarA = null;
                                final n47 n47VarC = dz2Var1117 != null ? ppb.c(dz2Var1117, a61Var.a.f(), j111113) : null;
                                final qv2 qv2Var11111 = qv2Var5;
                                if (qv2Var11111 != null) {
                                    double dC = a61Var.c();
                                    double d13 = d;
                                    ko koVarF2 = gmf.f(rn5Var2.c(d13), t3bVar, a61Var.a.f(), a61Var.c(), a61Var.a.getLayoutDirection(), (float) (dC * d13));
                                    koVarA = oo.a();
                                    koVarA.k(koVarF, koVarF2, 0);
                                }
                                final ko koVar = koVarA;
                                final double d14 = -((dz2Var1117 == null || (cz2Var2 = (cz2) jv2.X(dz2Var1117.b)) == null) ? 1.0d : cz2Var2.b);
                                final double d15 = 1.0d - ((dz2Var1117 == null || (cz2Var = (cz2) jv2.P(dz2Var1117.b)) == null) ? 0.0d : cz2Var.b);
                                final double dIntBitsToFloat = dz2Var1117 != null ? (dz2Var1117.a().a - dz2Var1117.b().a) * ((double) Float.intBitsToFloat((int) (a61Var.a.f() >> 32))) : 0.0d;
                                final double dIntBitsToFloat2 = dz2Var1117 != null ? ((double) Float.intBitsToFloat((int) (a61Var.a.f() & 4294967295L))) * (dz2Var1117.a().b - dz2Var1117.b().b) : 0.0d;
                                final ykb ykbVar = kbbVar1115;
                                final double d16 = d3;
                                final qv2 qv2Var11112 = qv2Var11110;
                                final boolean z11113 = z11112;
                                return a61Var.d(new Function1() { // from class: j3b
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj7) throws Throwable {
                                        ko koVar2;
                                        nw6 nw6Var;
                                        qv2 qv2Var11113;
                                        long j111114;
                                        float f18;
                                        nw6 nw6Var2 = (nw6) obj7;
                                        nw6Var2.getClass();
                                        si1 si1Var = nw6Var2.a;
                                        f11 f11Var = n47VarC;
                                        ko koVar3 = koVarF;
                                        if (f11Var != null) {
                                            ykb ykbVar2 = ykbVar;
                                            if (ykbVar2 != null) {
                                                double dDoubleValue3 = ((Number) ykbVar2.getValue()).doubleValue();
                                                double d17 = d16;
                                                double d18 = 0.0d;
                                                if (d17 > 0.0d) {
                                                    double d19 = dDoubleValue3 % d17;
                                                    if (d19 < 0.0d) {
                                                        d19 += d17;
                                                    }
                                                    d18 = d19 / d17;
                                                }
                                                double d110 = d18;
                                                double d111 = d15;
                                                double d112 = d14;
                                                double dE = ksb.e(d111, d112, d110, d112);
                                                float f19 = (float) (dIntBitsToFloat * dE);
                                                float f110 = (float) (dIntBitsToFloat2 * dE);
                                                b20 b20Var = si1Var.b;
                                                long jL = b20Var.L();
                                                b20Var.B().i();
                                                try {
                                                    ((h9d) b20Var.a).m(koVar3, 1);
                                                    ((h9d) si1Var.b.a).z(f19, f110);
                                                    float f111 = -f19;
                                                    float f112 = -f110;
                                                    try {
                                                        j111114 = jL;
                                                        try {
                                                            f18 = f112;
                                                            try {
                                                                pc4.F0(nw6Var2, f11Var, (((long) Float.floatToRawIntBits(f111)) << 32) | (((long) Float.floatToRawIntBits(f112)) & 4294967295L), si1Var.f(), 0.0f, null, 0, 120);
                                                                try {
                                                                    ((h9d) si1Var.b.a).z(f111, f18);
                                                                    ch0.u(b20Var, j111114);
                                                                    koVar2 = koVar3;
                                                                } catch (Throwable th) {
                                                                    th = th;
                                                                    j111114 = j111114;
                                                                    ch0.u(b20Var, j111114);
                                                                    throw th;
                                                                }
                                                            } catch (Throwable th2) {
                                                                th = th2;
                                                                j111114 = j111114;
                                                                try {
                                                                    ((h9d) si1Var.b.a).z(f111, f18);
                                                                    throw th;
                                                                } catch (Throwable th3) {
                                                                    th = th3;
                                                                    ch0.u(b20Var, j111114);
                                                                    throw th;
                                                                }
                                                            }
                                                        } catch (Throwable th4) {
                                                            th = th4;
                                                            f18 = f112;
                                                        }
                                                    } catch (Throwable th5) {
                                                        th = th5;
                                                        f18 = f112;
                                                        j111114 = jL;
                                                    }
                                                } catch (Throwable th6) {
                                                    th = th6;
                                                    j111114 = jL;
                                                }
                                            } else {
                                                koVar2 = koVar3;
                                                pc4.g0(nw6Var2, koVar2, f11Var, 0.0f, null, 60);
                                            }
                                        } else {
                                            koVar2 = koVar3;
                                            qv2 qv2Var11114 = qv2Var11112;
                                            if (qv2Var11114 != null) {
                                                pc4.N0(nw6Var2, koVar2, qv2Var11114.a, 0.0f, null, 60);
                                            }
                                        }
                                        boolean z11114 = z11113;
                                        if (z11114) {
                                            b20 b20Var2 = si1Var.b;
                                            long jL2 = b20Var2.L();
                                            b20Var2.B().i();
                                            try {
                                                ((h9d) b20Var2.a).m(koVar2, 1);
                                                nw6Var2.a();
                                                ch0.u(b20Var2, jL2);
                                            } catch (Throwable th7) {
                                                ch0.u(b20Var2, jL2);
                                                throw th7;
                                            }
                                        }
                                        ko koVar4 = koVar;
                                        if (koVar4 == null || (qv2Var11113 = qv2Var11111) == null) {
                                            nw6Var = nw6Var2;
                                        } else {
                                            pc4.N0(nw6Var2, koVar4, qv2Var11113.a, 0.0f, null, 60);
                                        }
                                        if (!z11114) {
                                            nw6Var = nw6Var2;
                                            nw6Var.a();
                                        }
                                        nw6Var = nw6Var2;
                                        return iic.a;
                                    }
                                });
                            }
                        };
                        qc5Var.o0(objS4);
                    }
                    i1f.a(qc5Var, modifierE111111.e(m8b.c).e(t79Var).e(xye.c(modifier2, (Function1) objS4)).e(modifier3));
                } else {
                    modifier = modifierB;
                }
                d3 = dDoubleValue2;
                if (z5) {
                    qc5Var.e0(-985995926);
                    dx8VarF = bpf.f(r28Var, qc5Var, 48);
                    z6 = false;
                    qc5Var.q(false);
                } else {
                    z6 = false;
                    qc5Var.e0(-501082142);
                    qc5Var.q(false);
                    dx8VarF = null;
                }
                if (dx8VarF != null) {
                    qc5Var.e0(-985993083);
                    kbb kbbVarA18 = bpf.a(!dx8VarF.b, qc5Var);
                    qc5Var.q(z6);
                    kbbVar = kbbVarA18;
                } else {
                    qc5Var.e0(-500968062);
                    qc5Var.q(z6);
                    kbbVar = null;
                }
                zI2 = qc5Var.i(aj0Var3);
                objS2 = qc5Var.S();
                if (zI2) {
                    final int i111118 = 0;
                    objS2 = new Function1() { // from class: h3b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj6) {
                            int i111119 = i111118;
                            iic iicVar = iic.a;
                            aj0 aj0Var1117 = aj0Var3;
                            fw9 fw9Var = (fw9) obj6;
                            fw9Var.getClass();
                            switch (i111119) {
                                case 0:
                                    Double d13 = (Double) aj0Var1117.g;
                                    fw9Var.l((float) (d13 != null ? d13.doubleValue() : 0.0d));
                                    break;
                                default:
                                    mh8 mh8Var = (mh8) aj0Var1117.b;
                                    if (mh8Var != null) {
                                        fw9Var.x((float) (mh8Var.a * ((double) fw9Var.E1.c())));
                                        fw9Var.z((float) (mh8Var.b * ((double) fw9Var.E1.c())));
                                    }
                                    break;
                            }
                            return iicVar;
                        }
                    };
                    qc5Var.o0(objS2);
                } else {
                    final int i111119 = 0;
                    objS2 = new Function1() { // from class: h3b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj6) {
                            int i1111110 = i111119;
                            iic iicVar = iic.a;
                            aj0 aj0Var1117 = aj0Var3;
                            fw9 fw9Var = (fw9) obj6;
                            fw9Var.getClass();
                            switch (i1111110) {
                                case 0:
                                    Double d13 = (Double) aj0Var1117.g;
                                    fw9Var.l((float) (d13 != null ? d13.doubleValue() : 0.0d));
                                    break;
                                default:
                                    mh8 mh8Var = (mh8) aj0Var1117.b;
                                    if (mh8Var != null) {
                                        fw9Var.x((float) (mh8Var.a * ((double) fw9Var.E1.c())));
                                        fw9Var.z((float) (mh8Var.b * ((double) fw9Var.E1.c())));
                                    }
                                    break;
                            }
                            return iicVar;
                        }
                    };
                    qc5Var.o0(objS2);
                }
                Modifier modifierE111112 = w2f.e(r08Var2, (Function1) objS2);
                zI3 = qc5Var.i(aj0Var3);
                objS3 = qc5Var.S();
                if (zI3) {
                    objS3 = new Function1() { // from class: h3b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj6) {
                            int i1111110 = i7;
                            iic iicVar = iic.a;
                            aj0 aj0Var1117 = aj0Var3;
                            fw9 fw9Var = (fw9) obj6;
                            fw9Var.getClass();
                            switch (i1111110) {
                                case 0:
                                    Double d13 = (Double) aj0Var1117.g;
                                    fw9Var.l((float) (d13 != null ? d13.doubleValue() : 0.0d));
                                    break;
                                default:
                                    mh8 mh8Var = (mh8) aj0Var1117.b;
                                    if (mh8Var != null) {
                                        fw9Var.x((float) (mh8Var.a * ((double) fw9Var.E1.c())));
                                        fw9Var.z((float) (mh8Var.b * ((double) fw9Var.E1.c())));
                                    }
                                    break;
                            }
                            return iicVar;
                        }
                    };
                    qc5Var.o0(objS3);
                } else {
                    objS3 = new Function1() { // from class: h3b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj6) {
                            int i1111110 = i7;
                            iic iicVar = iic.a;
                            aj0 aj0Var1117 = aj0Var3;
                            fw9 fw9Var = (fw9) obj6;
                            fw9Var.getClass();
                            switch (i1111110) {
                                case 0:
                                    Double d13 = (Double) aj0Var1117.g;
                                    fw9Var.l((float) (d13 != null ? d13.doubleValue() : 0.0d));
                                    break;
                                default:
                                    mh8 mh8Var = (mh8) aj0Var1117.b;
                                    if (mh8Var != null) {
                                        fw9Var.x((float) (mh8Var.a * ((double) fw9Var.E1.c())));
                                        fw9Var.z((float) (mh8Var.b * ((double) fw9Var.E1.c())));
                                    }
                                    break;
                            }
                            return iicVar;
                        }
                    };
                    qc5Var.o0(objS3);
                }
                Modifier modifierE111113 = w2f.e(modifierE111112, (Function1) objS3);
                Modifier modifier1118 = z80Var.f;
                r28 r28Var19 = ipb.a;
                qv2Var5 = qv2Var3;
                g9cVar2 = g9cVar;
                r08Var3 = r08Var2;
                qv2Var6 = qv2Var4;
                aj0Var = aj0Var3;
                Modifier modifier1119 = modifier;
                dx8Var = dx8VarF;
                dz2Var2 = dz2Var;
                Modifier modifierE111114 = modifier1118.e(ipb.d(du9Var, nr4Var, g9cVar2, modifier1119, null, null, null, null, null, qc5Var, 0, 1008)).e(modifierE111113);
                iOrdinal = ((t3b) aj0Var.d).ordinal();
                if (iOrdinal != 0) {
                    rn5VarE = in5.b;
                } else if (iOrdinal != 1) {
                    rn5VarE = jn5.b;
                } else if (iOrdinal != 2) {
                    rn5VarE = pn5.b;
                } else if (iOrdinal == 3) {
                    x21.d();
                    return;
                } else {
                    int i1111110 = rn5.a;
                    rn5VarE = ood.e(z80Var.b);
                }
                if (dx8Var != null) {
                    kbbVar2 = null;
                } else {
                    kbbVar2 = null;
                }
                bool = (Boolean) aj0Var.e;
                bool2 = Boolean.TRUE;
                if (rg6.d(bool, bool2)) {
                    i46 i46Var18 = rd6Var.o;
                    i46Var18.getClass();
                    t79Var = new t79(i46Var18);
                } else {
                    t79Var = r08Var3;
                }
                if (rg6.d((Boolean) aj0Var.f, bool2)) {
                    n89Var = pc6Var.E;
                } else {
                    n89Var = null;
                }
                if (n89Var == null) {
                    qc5Var.e0(-500120025);
                    qc5Var.q(false);
                    aj0Var2 = aj0Var;
                    t79Var = t79Var;
                    dz2Var3 = dz2Var2;
                    modifier3 = r08Var3;
                    modifier2 = modifier3;
                    z7 = false;
                    qv2Var7 = qv2Var6;
                } else {
                    qc5Var.e0(-500066891);
                    h89 h89VarD18 = adf.d(qc5Var);
                    c9cVar2 = (c9c) g9cVar2.a.get("surfaceScreen");
                    if (c9cVar2 != null) {
                        j = j3;
                        jA = lf5.a(c9cVar2, j);
                    } else {
                        j = j3;
                        jA = qv2.e;
                    }
                    long j111114 = jA;
                    if (dz2Var2 != null) {
                        dz2Var3 = dz2Var2;
                        arrayList3 = dz2Var3.b;
                        arrayList4 = new ArrayList(kv2.d(arrayList3, 10));
                        size2 = arrayList3.size();
                        i5 = 0;
                        while (i5 < size2) {
                            arrayList4.add(new qv2(lf5.a(((cz2) arrayList3.get(i5)).a, j)));
                            i5++;
                            size2 = size2;
                            aj0Var = aj0Var;
                        }
                        aj0Var2 = aj0Var;
                        listM = arrayList4;
                        qv2Var7 = qv2Var6;
                    } else {
                        aj0Var2 = aj0Var;
                        dz2Var3 = dz2Var2;
                        qv2Var7 = qv2Var6;
                        if (qv2Var7 != null) {
                            j2 = qv2Var7.a;
                        } else {
                            j2 = qv2.i;
                        }
                        listM = kv2.m(new qv2(j2));
                    }
                    long jD18 = irf.d(j111114, listM);
                    modifier2 = r08Var3;
                    Modifier modifierC18 = adf.c(modifier2, n89Var.a, h89VarD18);
                    Float f18 = irf.f(n89Var.b, jD18);
                    modifierC18.getClass();
                    Modifier modifierA18 = k76.a(modifierC18, h89VarD18.a, new ilb(h89VarD18, jD18, f18));
                    z7 = false;
                    qc5Var.q(false);
                    modifier3 = modifierA18;
                }
                if (n89Var != null) {
                    j = j3;
                    z8 = true;
                } else {
                    j = j3;
                    z8 = z7;
                }
                rn5Var = rn5VarE;
                zI4 = qc5Var.i(rn5VarE) | qc5Var.i(aj0Var2) | qc5Var.i(dz2Var3) | qc5Var.f(j) | qc5Var.g(qv2Var5) | qc5Var.c(d) | qc5Var.g(kbbVar2) | qc5Var.c(d3) | qc5Var.g(qv2Var7) | qc5Var.h(z8);
                objS4 = qc5Var.S();
                if (zI4) {
                    final kbb kbbVar1116 = kbbVar2;
                    final boolean z11113 = z8;
                    final qv2 qv2Var11111 = qv2Var7;
                    final dz2 dz2Var1117 = dz2Var3;
                    final long j111115 = j;
                    final aj0 aj0Var1117 = aj0Var2;
                    objS4 = new Function1() { // from class: i3b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj6) {
                            cz2 cz2Var;
                            cz2 cz2Var2;
                            a61 a61Var = (a61) obj6;
                            a61Var.getClass();
                            t3b t3bVar = (t3b) aj0Var1117.d;
                            long jF = a61Var.a.f();
                            float fC = a61Var.c();
                            vv6 layoutDirection = a61Var.a.getLayoutDirection();
                            rn5 rn5Var2 = rn5Var;
                            final ko koVarF = gmf.f(rn5Var2, t3bVar, jF, fC, layoutDirection, 0.0f);
                            dz2 dz2Var1118 = dz2Var1117;
                            ko koVarA = null;
                            final n47 n47VarC = dz2Var1118 != null ? ppb.c(dz2Var1118, a61Var.a.f(), j111115) : null;
                            final qv2 qv2Var11112 = qv2Var5;
                            if (qv2Var11112 != null) {
                                double dC = a61Var.c();
                                double d13 = d;
                                ko koVarF2 = gmf.f(rn5Var2.c(d13), t3bVar, a61Var.a.f(), a61Var.c(), a61Var.a.getLayoutDirection(), (float) (dC * d13));
                                koVarA = oo.a();
                                koVarA.k(koVarF, koVarF2, 0);
                            }
                            final ko koVar = koVarA;
                            final double d14 = -((dz2Var1118 == null || (cz2Var2 = (cz2) jv2.X(dz2Var1118.b)) == null) ? 1.0d : cz2Var2.b);
                            final double d15 = 1.0d - ((dz2Var1118 == null || (cz2Var = (cz2) jv2.P(dz2Var1118.b)) == null) ? 0.0d : cz2Var.b);
                            final double dIntBitsToFloat = dz2Var1118 != null ? (dz2Var1118.a().a - dz2Var1118.b().a) * ((double) Float.intBitsToFloat((int) (a61Var.a.f() >> 32))) : 0.0d;
                            final double dIntBitsToFloat2 = dz2Var1118 != null ? ((double) Float.intBitsToFloat((int) (a61Var.a.f() & 4294967295L))) * (dz2Var1118.a().b - dz2Var1118.b().b) : 0.0d;
                            final ykb ykbVar = kbbVar1116;
                            final double d16 = d3;
                            final qv2 qv2Var11113 = qv2Var11111;
                            final boolean z11114 = z11113;
                            return a61Var.d(new Function1() { // from class: j3b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj7) throws Throwable {
                                    ko koVar2;
                                    nw6 nw6Var;
                                    qv2 qv2Var11114;
                                    long j111116;
                                    float f19;
                                    nw6 nw6Var2 = (nw6) obj7;
                                    nw6Var2.getClass();
                                    si1 si1Var = nw6Var2.a;
                                    f11 f11Var = n47VarC;
                                    ko koVar3 = koVarF;
                                    if (f11Var != null) {
                                        ykb ykbVar2 = ykbVar;
                                        if (ykbVar2 != null) {
                                            double dDoubleValue3 = ((Number) ykbVar2.getValue()).doubleValue();
                                            double d17 = d16;
                                            double d18 = 0.0d;
                                            if (d17 > 0.0d) {
                                                double d19 = dDoubleValue3 % d17;
                                                if (d19 < 0.0d) {
                                                    d19 += d17;
                                                }
                                                d18 = d19 / d17;
                                            }
                                            double d110 = d18;
                                            double d111 = d15;
                                            double d112 = d14;
                                            double dE = ksb.e(d111, d112, d110, d112);
                                            float f110 = (float) (dIntBitsToFloat * dE);
                                            float f111 = (float) (dIntBitsToFloat2 * dE);
                                            b20 b20Var = si1Var.b;
                                            long jL = b20Var.L();
                                            b20Var.B().i();
                                            try {
                                                ((h9d) b20Var.a).m(koVar3, 1);
                                                ((h9d) si1Var.b.a).z(f110, f111);
                                                float f112 = -f110;
                                                float f113 = -f111;
                                                try {
                                                    j111116 = jL;
                                                    try {
                                                        f19 = f113;
                                                        try {
                                                            pc4.F0(nw6Var2, f11Var, (((long) Float.floatToRawIntBits(f112)) << 32) | (((long) Float.floatToRawIntBits(f113)) & 4294967295L), si1Var.f(), 0.0f, null, 0, 120);
                                                            try {
                                                                ((h9d) si1Var.b.a).z(f112, f19);
                                                                ch0.u(b20Var, j111116);
                                                                koVar2 = koVar3;
                                                            } catch (Throwable th) {
                                                                th = th;
                                                                j111116 = j111116;
                                                                ch0.u(b20Var, j111116);
                                                                throw th;
                                                            }
                                                        } catch (Throwable th2) {
                                                            th = th2;
                                                            j111116 = j111116;
                                                            try {
                                                                ((h9d) si1Var.b.a).z(f112, f19);
                                                                throw th;
                                                            } catch (Throwable th3) {
                                                                th = th3;
                                                                ch0.u(b20Var, j111116);
                                                                throw th;
                                                            }
                                                        }
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                        f19 = f113;
                                                    }
                                                } catch (Throwable th5) {
                                                    th = th5;
                                                    f19 = f113;
                                                    j111116 = jL;
                                                }
                                            } catch (Throwable th6) {
                                                th = th6;
                                                j111116 = jL;
                                            }
                                        } else {
                                            koVar2 = koVar3;
                                            pc4.g0(nw6Var2, koVar2, f11Var, 0.0f, null, 60);
                                        }
                                    } else {
                                        koVar2 = koVar3;
                                        qv2 qv2Var11115 = qv2Var11113;
                                        if (qv2Var11115 != null) {
                                            pc4.N0(nw6Var2, koVar2, qv2Var11115.a, 0.0f, null, 60);
                                        }
                                    }
                                    boolean z11115 = z11114;
                                    if (z11115) {
                                        b20 b20Var2 = si1Var.b;
                                        long jL2 = b20Var2.L();
                                        b20Var2.B().i();
                                        try {
                                            ((h9d) b20Var2.a).m(koVar2, 1);
                                            nw6Var2.a();
                                            ch0.u(b20Var2, jL2);
                                        } catch (Throwable th7) {
                                            ch0.u(b20Var2, jL2);
                                            throw th7;
                                        }
                                    }
                                    ko koVar4 = koVar;
                                    if (koVar4 == null || (qv2Var11114 = qv2Var11112) == null) {
                                        nw6Var = nw6Var2;
                                    } else {
                                        pc4.N0(nw6Var2, koVar4, qv2Var11114.a, 0.0f, null, 60);
                                    }
                                    if (!z11115) {
                                        nw6Var = nw6Var2;
                                        nw6Var.a();
                                    }
                                    nw6Var = nw6Var2;
                                    return iic.a;
                                }
                            });
                        }
                    };
                    qc5Var.o0(objS4);
                } else {
                    final kbb kbbVar1117 = kbbVar2;
                    final boolean z11114 = z8;
                    final qv2 qv2Var11112 = qv2Var7;
                    final dz2 dz2Var1118 = dz2Var3;
                    final long j111116 = j;
                    final aj0 aj0Var1118 = aj0Var2;
                    objS4 = new Function1() { // from class: i3b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj6) {
                            cz2 cz2Var;
                            cz2 cz2Var2;
                            a61 a61Var = (a61) obj6;
                            a61Var.getClass();
                            t3b t3bVar = (t3b) aj0Var1118.d;
                            long jF = a61Var.a.f();
                            float fC = a61Var.c();
                            vv6 layoutDirection = a61Var.a.getLayoutDirection();
                            rn5 rn5Var2 = rn5Var;
                            final ko koVarF = gmf.f(rn5Var2, t3bVar, jF, fC, layoutDirection, 0.0f);
                            dz2 dz2Var1119 = dz2Var1118;
                            ko koVarA = null;
                            final n47 n47VarC = dz2Var1119 != null ? ppb.c(dz2Var1119, a61Var.a.f(), j111116) : null;
                            final qv2 qv2Var11113 = qv2Var5;
                            if (qv2Var11113 != null) {
                                double dC = a61Var.c();
                                double d13 = d;
                                ko koVarF2 = gmf.f(rn5Var2.c(d13), t3bVar, a61Var.a.f(), a61Var.c(), a61Var.a.getLayoutDirection(), (float) (dC * d13));
                                koVarA = oo.a();
                                koVarA.k(koVarF, koVarF2, 0);
                            }
                            final ko koVar = koVarA;
                            final double d14 = -((dz2Var1119 == null || (cz2Var2 = (cz2) jv2.X(dz2Var1119.b)) == null) ? 1.0d : cz2Var2.b);
                            final double d15 = 1.0d - ((dz2Var1119 == null || (cz2Var = (cz2) jv2.P(dz2Var1119.b)) == null) ? 0.0d : cz2Var.b);
                            final double dIntBitsToFloat = dz2Var1119 != null ? (dz2Var1119.a().a - dz2Var1119.b().a) * ((double) Float.intBitsToFloat((int) (a61Var.a.f() >> 32))) : 0.0d;
                            final double dIntBitsToFloat2 = dz2Var1119 != null ? ((double) Float.intBitsToFloat((int) (a61Var.a.f() & 4294967295L))) * (dz2Var1119.a().b - dz2Var1119.b().b) : 0.0d;
                            final ykb ykbVar = kbbVar1117;
                            final double d16 = d3;
                            final qv2 qv2Var11114 = qv2Var11112;
                            final boolean z11115 = z11114;
                            return a61Var.d(new Function1() { // from class: j3b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj7) throws Throwable {
                                    ko koVar2;
                                    nw6 nw6Var;
                                    qv2 qv2Var11115;
                                    long j111117;
                                    float f19;
                                    nw6 nw6Var2 = (nw6) obj7;
                                    nw6Var2.getClass();
                                    si1 si1Var = nw6Var2.a;
                                    f11 f11Var = n47VarC;
                                    ko koVar3 = koVarF;
                                    if (f11Var != null) {
                                        ykb ykbVar2 = ykbVar;
                                        if (ykbVar2 != null) {
                                            double dDoubleValue3 = ((Number) ykbVar2.getValue()).doubleValue();
                                            double d17 = d16;
                                            double d18 = 0.0d;
                                            if (d17 > 0.0d) {
                                                double d19 = dDoubleValue3 % d17;
                                                if (d19 < 0.0d) {
                                                    d19 += d17;
                                                }
                                                d18 = d19 / d17;
                                            }
                                            double d110 = d18;
                                            double d111 = d15;
                                            double d112 = d14;
                                            double dE = ksb.e(d111, d112, d110, d112);
                                            float f110 = (float) (dIntBitsToFloat * dE);
                                            float f111 = (float) (dIntBitsToFloat2 * dE);
                                            b20 b20Var = si1Var.b;
                                            long jL = b20Var.L();
                                            b20Var.B().i();
                                            try {
                                                ((h9d) b20Var.a).m(koVar3, 1);
                                                ((h9d) si1Var.b.a).z(f110, f111);
                                                float f112 = -f110;
                                                float f113 = -f111;
                                                try {
                                                    j111117 = jL;
                                                    try {
                                                        f19 = f113;
                                                        try {
                                                            pc4.F0(nw6Var2, f11Var, (((long) Float.floatToRawIntBits(f112)) << 32) | (((long) Float.floatToRawIntBits(f113)) & 4294967295L), si1Var.f(), 0.0f, null, 0, 120);
                                                            try {
                                                                ((h9d) si1Var.b.a).z(f112, f19);
                                                                ch0.u(b20Var, j111117);
                                                                koVar2 = koVar3;
                                                            } catch (Throwable th) {
                                                                th = th;
                                                                j111117 = j111117;
                                                                ch0.u(b20Var, j111117);
                                                                throw th;
                                                            }
                                                        } catch (Throwable th2) {
                                                            th = th2;
                                                            j111117 = j111117;
                                                            try {
                                                                ((h9d) si1Var.b.a).z(f112, f19);
                                                                throw th;
                                                            } catch (Throwable th3) {
                                                                th = th3;
                                                                ch0.u(b20Var, j111117);
                                                                throw th;
                                                            }
                                                        }
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                        f19 = f113;
                                                    }
                                                } catch (Throwable th5) {
                                                    th = th5;
                                                    f19 = f113;
                                                    j111117 = jL;
                                                }
                                            } catch (Throwable th6) {
                                                th = th6;
                                                j111117 = jL;
                                            }
                                        } else {
                                            koVar2 = koVar3;
                                            pc4.g0(nw6Var2, koVar2, f11Var, 0.0f, null, 60);
                                        }
                                    } else {
                                        koVar2 = koVar3;
                                        qv2 qv2Var11116 = qv2Var11114;
                                        if (qv2Var11116 != null) {
                                            pc4.N0(nw6Var2, koVar2, qv2Var11116.a, 0.0f, null, 60);
                                        }
                                    }
                                    boolean z11116 = z11115;
                                    if (z11116) {
                                        b20 b20Var2 = si1Var.b;
                                        long jL2 = b20Var2.L();
                                        b20Var2.B().i();
                                        try {
                                            ((h9d) b20Var2.a).m(koVar2, 1);
                                            nw6Var2.a();
                                            ch0.u(b20Var2, jL2);
                                        } catch (Throwable th7) {
                                            ch0.u(b20Var2, jL2);
                                            throw th7;
                                        }
                                    }
                                    ko koVar4 = koVar;
                                    if (koVar4 == null || (qv2Var11115 = qv2Var11113) == null) {
                                        nw6Var = nw6Var2;
                                    } else {
                                        pc4.N0(nw6Var2, koVar4, qv2Var11115.a, 0.0f, null, 60);
                                    }
                                    if (!z11116) {
                                        nw6Var = nw6Var2;
                                        nw6Var.a();
                                    }
                                    nw6Var = nw6Var2;
                                    return iic.a;
                                }
                            });
                        }
                    };
                    qc5Var.o0(objS4);
                }
                i1f.a(qc5Var, modifierE111114.e(m8b.c).e(t79Var).e(xye.c(modifier2, (Function1) objS4)).e(modifier3));
            }
            modifierB = r08Var2;
            if (dz2Var == null) {
                z4 = false;
            } else {
                z4 = false;
            }
            z5 = z4;
            r28Var = (r28) rd6Var.d.a.get("gradient-sweep");
            if (r28Var != null) {
                modifier = modifierB;
                Double d13 = (Double) r28Var.c.get("period");
                if (d13 != null) {
                }
                d3 = dDoubleValue2;
                if (z5) {
                    qc5Var.e0(-985995926);
                    dx8VarF = bpf.f(r28Var, qc5Var, 48);
                    z6 = false;
                    qc5Var.q(false);
                } else {
                    z6 = false;
                    qc5Var.e0(-501082142);
                    qc5Var.q(false);
                    dx8VarF = null;
                }
                if (dx8VarF != null) {
                    qc5Var.e0(-985993083);
                    kbb kbbVarA19 = bpf.a(!dx8VarF.b, qc5Var);
                    qc5Var.q(z6);
                    kbbVar = kbbVarA19;
                } else {
                    qc5Var.e0(-500968062);
                    qc5Var.q(z6);
                    kbbVar = null;
                }
                zI2 = qc5Var.i(aj0Var3);
                objS2 = qc5Var.S();
                if (zI2) {
                    final int i1111111 = 0;
                    objS2 = new Function1() { // from class: h3b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj6) {
                            int i1111112 = i1111111;
                            iic iicVar = iic.a;
                            aj0 aj0Var1119 = aj0Var3;
                            fw9 fw9Var = (fw9) obj6;
                            fw9Var.getClass();
                            switch (i1111112) {
                                case 0:
                                    Double d14 = (Double) aj0Var1119.g;
                                    fw9Var.l((float) (d14 != null ? d14.doubleValue() : 0.0d));
                                    break;
                                default:
                                    mh8 mh8Var = (mh8) aj0Var1119.b;
                                    if (mh8Var != null) {
                                        fw9Var.x((float) (mh8Var.a * ((double) fw9Var.E1.c())));
                                        fw9Var.z((float) (mh8Var.b * ((double) fw9Var.E1.c())));
                                    }
                                    break;
                            }
                            return iicVar;
                        }
                    };
                    qc5Var.o0(objS2);
                } else {
                    final int i1111112 = 0;
                    objS2 = new Function1() { // from class: h3b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj6) {
                            int i1111113 = i1111112;
                            iic iicVar = iic.a;
                            aj0 aj0Var1119 = aj0Var3;
                            fw9 fw9Var = (fw9) obj6;
                            fw9Var.getClass();
                            switch (i1111113) {
                                case 0:
                                    Double d14 = (Double) aj0Var1119.g;
                                    fw9Var.l((float) (d14 != null ? d14.doubleValue() : 0.0d));
                                    break;
                                default:
                                    mh8 mh8Var = (mh8) aj0Var1119.b;
                                    if (mh8Var != null) {
                                        fw9Var.x((float) (mh8Var.a * ((double) fw9Var.E1.c())));
                                        fw9Var.z((float) (mh8Var.b * ((double) fw9Var.E1.c())));
                                    }
                                    break;
                            }
                            return iicVar;
                        }
                    };
                    qc5Var.o0(objS2);
                }
                Modifier modifierE111115 = w2f.e(r08Var2, (Function1) objS2);
                zI3 = qc5Var.i(aj0Var3);
                objS3 = qc5Var.S();
                if (zI3) {
                    objS3 = new Function1() { // from class: h3b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj6) {
                            int i1111113 = i7;
                            iic iicVar = iic.a;
                            aj0 aj0Var1119 = aj0Var3;
                            fw9 fw9Var = (fw9) obj6;
                            fw9Var.getClass();
                            switch (i1111113) {
                                case 0:
                                    Double d14 = (Double) aj0Var1119.g;
                                    fw9Var.l((float) (d14 != null ? d14.doubleValue() : 0.0d));
                                    break;
                                default:
                                    mh8 mh8Var = (mh8) aj0Var1119.b;
                                    if (mh8Var != null) {
                                        fw9Var.x((float) (mh8Var.a * ((double) fw9Var.E1.c())));
                                        fw9Var.z((float) (mh8Var.b * ((double) fw9Var.E1.c())));
                                    }
                                    break;
                            }
                            return iicVar;
                        }
                    };
                    qc5Var.o0(objS3);
                } else {
                    objS3 = new Function1() { // from class: h3b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj6) {
                            int i1111113 = i7;
                            iic iicVar = iic.a;
                            aj0 aj0Var1119 = aj0Var3;
                            fw9 fw9Var = (fw9) obj6;
                            fw9Var.getClass();
                            switch (i1111113) {
                                case 0:
                                    Double d14 = (Double) aj0Var1119.g;
                                    fw9Var.l((float) (d14 != null ? d14.doubleValue() : 0.0d));
                                    break;
                                default:
                                    mh8 mh8Var = (mh8) aj0Var1119.b;
                                    if (mh8Var != null) {
                                        fw9Var.x((float) (mh8Var.a * ((double) fw9Var.E1.c())));
                                        fw9Var.z((float) (mh8Var.b * ((double) fw9Var.E1.c())));
                                    }
                                    break;
                            }
                            return iicVar;
                        }
                    };
                    qc5Var.o0(objS3);
                }
                Modifier modifierE111116 = w2f.e(modifierE111115, (Function1) objS3);
                Modifier modifier11110 = z80Var.f;
                r28 r28Var110 = ipb.a;
                qv2Var5 = qv2Var3;
                g9cVar2 = g9cVar;
                r08Var3 = r08Var2;
                qv2Var6 = qv2Var4;
                aj0Var = aj0Var3;
                Modifier modifier11111 = modifier;
                dx8Var = dx8VarF;
                dz2Var2 = dz2Var;
                Modifier modifierE111117 = modifier11110.e(ipb.d(du9Var, nr4Var, g9cVar2, modifier11111, null, null, null, null, null, qc5Var, 0, 1008)).e(modifierE111116);
                iOrdinal = ((t3b) aj0Var.d).ordinal();
                if (iOrdinal != 0) {
                    rn5VarE = in5.b;
                } else if (iOrdinal != 1) {
                    rn5VarE = jn5.b;
                } else if (iOrdinal != 2) {
                    rn5VarE = pn5.b;
                } else if (iOrdinal == 3) {
                    x21.d();
                    return;
                } else {
                    int i1111113 = rn5.a;
                    rn5VarE = ood.e(z80Var.b);
                }
                if (dx8Var != null) {
                    kbbVar2 = null;
                } else {
                    kbbVar2 = null;
                }
                bool = (Boolean) aj0Var.e;
                bool2 = Boolean.TRUE;
                if (rg6.d(bool, bool2)) {
                    i46 i46Var19 = rd6Var.o;
                    i46Var19.getClass();
                    t79Var = new t79(i46Var19);
                } else {
                    t79Var = r08Var3;
                }
                if (rg6.d((Boolean) aj0Var.f, bool2)) {
                    n89Var = pc6Var.E;
                } else {
                    n89Var = null;
                }
                if (n89Var == null) {
                    qc5Var.e0(-500120025);
                    qc5Var.q(false);
                    aj0Var2 = aj0Var;
                    t79Var = t79Var;
                    dz2Var3 = dz2Var2;
                    modifier3 = r08Var3;
                    modifier2 = modifier3;
                    z7 = false;
                    qv2Var7 = qv2Var6;
                } else {
                    qc5Var.e0(-500066891);
                    h89 h89VarD19 = adf.d(qc5Var);
                    c9cVar2 = (c9c) g9cVar2.a.get("surfaceScreen");
                    if (c9cVar2 != null) {
                        j = j3;
                        jA = lf5.a(c9cVar2, j);
                    } else {
                        j = j3;
                        jA = qv2.e;
                    }
                    long j111117 = jA;
                    if (dz2Var2 != null) {
                        dz2Var3 = dz2Var2;
                        arrayList3 = dz2Var3.b;
                        arrayList4 = new ArrayList(kv2.d(arrayList3, 10));
                        size2 = arrayList3.size();
                        i5 = 0;
                        while (i5 < size2) {
                            arrayList4.add(new qv2(lf5.a(((cz2) arrayList3.get(i5)).a, j)));
                            i5++;
                            size2 = size2;
                            aj0Var = aj0Var;
                        }
                        aj0Var2 = aj0Var;
                        listM = arrayList4;
                        qv2Var7 = qv2Var6;
                    } else {
                        aj0Var2 = aj0Var;
                        dz2Var3 = dz2Var2;
                        qv2Var7 = qv2Var6;
                        if (qv2Var7 != null) {
                            j2 = qv2Var7.a;
                        } else {
                            j2 = qv2.i;
                        }
                        listM = kv2.m(new qv2(j2));
                    }
                    long jD19 = irf.d(j111117, listM);
                    modifier2 = r08Var3;
                    Modifier modifierC19 = adf.c(modifier2, n89Var.a, h89VarD19);
                    Float f19 = irf.f(n89Var.b, jD19);
                    modifierC19.getClass();
                    Modifier modifierA19 = k76.a(modifierC19, h89VarD19.a, new ilb(h89VarD19, jD19, f19));
                    z7 = false;
                    qc5Var.q(false);
                    modifier3 = modifierA19;
                }
                if (n89Var != null) {
                    j = j3;
                    z8 = true;
                } else {
                    j = j3;
                    z8 = z7;
                }
                rn5Var = rn5VarE;
                zI4 = qc5Var.i(rn5VarE) | qc5Var.i(aj0Var2) | qc5Var.i(dz2Var3) | qc5Var.f(j) | qc5Var.g(qv2Var5) | qc5Var.c(d) | qc5Var.g(kbbVar2) | qc5Var.c(d3) | qc5Var.g(qv2Var7) | qc5Var.h(z8);
                objS4 = qc5Var.S();
                if (zI4) {
                    final kbb kbbVar1118 = kbbVar2;
                    final boolean z11115 = z8;
                    final qv2 qv2Var11113 = qv2Var7;
                    final dz2 dz2Var1119 = dz2Var3;
                    final long j111118 = j;
                    final aj0 aj0Var1119 = aj0Var2;
                    objS4 = new Function1() { // from class: i3b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj6) {
                            cz2 cz2Var;
                            cz2 cz2Var2;
                            a61 a61Var = (a61) obj6;
                            a61Var.getClass();
                            t3b t3bVar = (t3b) aj0Var1119.d;
                            long jF = a61Var.a.f();
                            float fC = a61Var.c();
                            vv6 layoutDirection = a61Var.a.getLayoutDirection();
                            rn5 rn5Var2 = rn5Var;
                            final ko koVarF = gmf.f(rn5Var2, t3bVar, jF, fC, layoutDirection, 0.0f);
                            dz2 dz2Var11110 = dz2Var1119;
                            ko koVarA = null;
                            final n47 n47VarC = dz2Var11110 != null ? ppb.c(dz2Var11110, a61Var.a.f(), j111118) : null;
                            final qv2 qv2Var11114 = qv2Var5;
                            if (qv2Var11114 != null) {
                                double dC = a61Var.c();
                                double d14 = d;
                                ko koVarF2 = gmf.f(rn5Var2.c(d14), t3bVar, a61Var.a.f(), a61Var.c(), a61Var.a.getLayoutDirection(), (float) (dC * d14));
                                koVarA = oo.a();
                                koVarA.k(koVarF, koVarF2, 0);
                            }
                            final ko koVar = koVarA;
                            final double d15 = -((dz2Var11110 == null || (cz2Var2 = (cz2) jv2.X(dz2Var11110.b)) == null) ? 1.0d : cz2Var2.b);
                            final double d16 = 1.0d - ((dz2Var11110 == null || (cz2Var = (cz2) jv2.P(dz2Var11110.b)) == null) ? 0.0d : cz2Var.b);
                            final double dIntBitsToFloat = dz2Var11110 != null ? (dz2Var11110.a().a - dz2Var11110.b().a) * ((double) Float.intBitsToFloat((int) (a61Var.a.f() >> 32))) : 0.0d;
                            final double dIntBitsToFloat2 = dz2Var11110 != null ? ((double) Float.intBitsToFloat((int) (a61Var.a.f() & 4294967295L))) * (dz2Var11110.a().b - dz2Var11110.b().b) : 0.0d;
                            final ykb ykbVar = kbbVar1118;
                            final double d17 = d3;
                            final qv2 qv2Var11115 = qv2Var11113;
                            final boolean z11116 = z11115;
                            return a61Var.d(new Function1() { // from class: j3b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj7) throws Throwable {
                                    ko koVar2;
                                    nw6 nw6Var;
                                    qv2 qv2Var11116;
                                    long j111119;
                                    float f110;
                                    nw6 nw6Var2 = (nw6) obj7;
                                    nw6Var2.getClass();
                                    si1 si1Var = nw6Var2.a;
                                    f11 f11Var = n47VarC;
                                    ko koVar3 = koVarF;
                                    if (f11Var != null) {
                                        ykb ykbVar2 = ykbVar;
                                        if (ykbVar2 != null) {
                                            double dDoubleValue3 = ((Number) ykbVar2.getValue()).doubleValue();
                                            double d18 = d17;
                                            double d19 = 0.0d;
                                            if (d18 > 0.0d) {
                                                double d110 = dDoubleValue3 % d18;
                                                if (d110 < 0.0d) {
                                                    d110 += d18;
                                                }
                                                d19 = d110 / d18;
                                            }
                                            double d111 = d19;
                                            double d112 = d16;
                                            double d113 = d15;
                                            double dE = ksb.e(d112, d113, d111, d113);
                                            float f111 = (float) (dIntBitsToFloat * dE);
                                            float f112 = (float) (dIntBitsToFloat2 * dE);
                                            b20 b20Var = si1Var.b;
                                            long jL = b20Var.L();
                                            b20Var.B().i();
                                            try {
                                                ((h9d) b20Var.a).m(koVar3, 1);
                                                ((h9d) si1Var.b.a).z(f111, f112);
                                                float f113 = -f111;
                                                float f114 = -f112;
                                                try {
                                                    j111119 = jL;
                                                    try {
                                                        f110 = f114;
                                                        try {
                                                            pc4.F0(nw6Var2, f11Var, (((long) Float.floatToRawIntBits(f113)) << 32) | (((long) Float.floatToRawIntBits(f114)) & 4294967295L), si1Var.f(), 0.0f, null, 0, 120);
                                                            try {
                                                                ((h9d) si1Var.b.a).z(f113, f110);
                                                                ch0.u(b20Var, j111119);
                                                                koVar2 = koVar3;
                                                            } catch (Throwable th) {
                                                                th = th;
                                                                j111119 = j111119;
                                                                ch0.u(b20Var, j111119);
                                                                throw th;
                                                            }
                                                        } catch (Throwable th2) {
                                                            th = th2;
                                                            j111119 = j111119;
                                                            try {
                                                                ((h9d) si1Var.b.a).z(f113, f110);
                                                                throw th;
                                                            } catch (Throwable th3) {
                                                                th = th3;
                                                                ch0.u(b20Var, j111119);
                                                                throw th;
                                                            }
                                                        }
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                        f110 = f114;
                                                    }
                                                } catch (Throwable th5) {
                                                    th = th5;
                                                    f110 = f114;
                                                    j111119 = jL;
                                                }
                                            } catch (Throwable th6) {
                                                th = th6;
                                                j111119 = jL;
                                            }
                                        } else {
                                            koVar2 = koVar3;
                                            pc4.g0(nw6Var2, koVar2, f11Var, 0.0f, null, 60);
                                        }
                                    } else {
                                        koVar2 = koVar3;
                                        qv2 qv2Var11117 = qv2Var11115;
                                        if (qv2Var11117 != null) {
                                            pc4.N0(nw6Var2, koVar2, qv2Var11117.a, 0.0f, null, 60);
                                        }
                                    }
                                    boolean z11117 = z11116;
                                    if (z11117) {
                                        b20 b20Var2 = si1Var.b;
                                        long jL2 = b20Var2.L();
                                        b20Var2.B().i();
                                        try {
                                            ((h9d) b20Var2.a).m(koVar2, 1);
                                            nw6Var2.a();
                                            ch0.u(b20Var2, jL2);
                                        } catch (Throwable th7) {
                                            ch0.u(b20Var2, jL2);
                                            throw th7;
                                        }
                                    }
                                    ko koVar4 = koVar;
                                    if (koVar4 == null || (qv2Var11116 = qv2Var11114) == null) {
                                        nw6Var = nw6Var2;
                                    } else {
                                        pc4.N0(nw6Var2, koVar4, qv2Var11116.a, 0.0f, null, 60);
                                    }
                                    if (!z11117) {
                                        nw6Var = nw6Var2;
                                        nw6Var.a();
                                    }
                                    nw6Var = nw6Var2;
                                    return iic.a;
                                }
                            });
                        }
                    };
                    qc5Var.o0(objS4);
                } else {
                    final kbb kbbVar1119 = kbbVar2;
                    final boolean z11116 = z8;
                    final qv2 qv2Var11114 = qv2Var7;
                    final dz2 dz2Var11110 = dz2Var3;
                    final long j111119 = j;
                    final aj0 aj0Var11110 = aj0Var2;
                    objS4 = new Function1() { // from class: i3b
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj6) {
                            cz2 cz2Var;
                            cz2 cz2Var2;
                            a61 a61Var = (a61) obj6;
                            a61Var.getClass();
                            t3b t3bVar = (t3b) aj0Var11110.d;
                            long jF = a61Var.a.f();
                            float fC = a61Var.c();
                            vv6 layoutDirection = a61Var.a.getLayoutDirection();
                            rn5 rn5Var2 = rn5Var;
                            final ko koVarF = gmf.f(rn5Var2, t3bVar, jF, fC, layoutDirection, 0.0f);
                            dz2 dz2Var11111 = dz2Var11110;
                            ko koVarA = null;
                            final n47 n47VarC = dz2Var11111 != null ? ppb.c(dz2Var11111, a61Var.a.f(), j111119) : null;
                            final qv2 qv2Var11115 = qv2Var5;
                            if (qv2Var11115 != null) {
                                double dC = a61Var.c();
                                double d14 = d;
                                ko koVarF2 = gmf.f(rn5Var2.c(d14), t3bVar, a61Var.a.f(), a61Var.c(), a61Var.a.getLayoutDirection(), (float) (dC * d14));
                                koVarA = oo.a();
                                koVarA.k(koVarF, koVarF2, 0);
                            }
                            final ko koVar = koVarA;
                            final double d15 = -((dz2Var11111 == null || (cz2Var2 = (cz2) jv2.X(dz2Var11111.b)) == null) ? 1.0d : cz2Var2.b);
                            final double d16 = 1.0d - ((dz2Var11111 == null || (cz2Var = (cz2) jv2.P(dz2Var11111.b)) == null) ? 0.0d : cz2Var.b);
                            final double dIntBitsToFloat = dz2Var11111 != null ? (dz2Var11111.a().a - dz2Var11111.b().a) * ((double) Float.intBitsToFloat((int) (a61Var.a.f() >> 32))) : 0.0d;
                            final double dIntBitsToFloat2 = dz2Var11111 != null ? ((double) Float.intBitsToFloat((int) (a61Var.a.f() & 4294967295L))) * (dz2Var11111.a().b - dz2Var11111.b().b) : 0.0d;
                            final ykb ykbVar = kbbVar1119;
                            final double d17 = d3;
                            final qv2 qv2Var11116 = qv2Var11114;
                            final boolean z11117 = z11116;
                            return a61Var.d(new Function1() { // from class: j3b
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj7) throws Throwable {
                                    ko koVar2;
                                    nw6 nw6Var;
                                    qv2 qv2Var11117;
                                    long j1111110;
                                    float f110;
                                    nw6 nw6Var2 = (nw6) obj7;
                                    nw6Var2.getClass();
                                    si1 si1Var = nw6Var2.a;
                                    f11 f11Var = n47VarC;
                                    ko koVar3 = koVarF;
                                    if (f11Var != null) {
                                        ykb ykbVar2 = ykbVar;
                                        if (ykbVar2 != null) {
                                            double dDoubleValue3 = ((Number) ykbVar2.getValue()).doubleValue();
                                            double d18 = d17;
                                            double d19 = 0.0d;
                                            if (d18 > 0.0d) {
                                                double d110 = dDoubleValue3 % d18;
                                                if (d110 < 0.0d) {
                                                    d110 += d18;
                                                }
                                                d19 = d110 / d18;
                                            }
                                            double d111 = d19;
                                            double d112 = d16;
                                            double d113 = d15;
                                            double dE = ksb.e(d112, d113, d111, d113);
                                            float f111 = (float) (dIntBitsToFloat * dE);
                                            float f112 = (float) (dIntBitsToFloat2 * dE);
                                            b20 b20Var = si1Var.b;
                                            long jL = b20Var.L();
                                            b20Var.B().i();
                                            try {
                                                ((h9d) b20Var.a).m(koVar3, 1);
                                                ((h9d) si1Var.b.a).z(f111, f112);
                                                float f113 = -f111;
                                                float f114 = -f112;
                                                try {
                                                    j1111110 = jL;
                                                    try {
                                                        f110 = f114;
                                                        try {
                                                            pc4.F0(nw6Var2, f11Var, (((long) Float.floatToRawIntBits(f113)) << 32) | (((long) Float.floatToRawIntBits(f114)) & 4294967295L), si1Var.f(), 0.0f, null, 0, 120);
                                                            try {
                                                                ((h9d) si1Var.b.a).z(f113, f110);
                                                                ch0.u(b20Var, j1111110);
                                                                koVar2 = koVar3;
                                                            } catch (Throwable th) {
                                                                th = th;
                                                                j1111110 = j1111110;
                                                                ch0.u(b20Var, j1111110);
                                                                throw th;
                                                            }
                                                        } catch (Throwable th2) {
                                                            th = th2;
                                                            j1111110 = j1111110;
                                                            try {
                                                                ((h9d) si1Var.b.a).z(f113, f110);
                                                                throw th;
                                                            } catch (Throwable th3) {
                                                                th = th3;
                                                                ch0.u(b20Var, j1111110);
                                                                throw th;
                                                            }
                                                        }
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                        f110 = f114;
                                                    }
                                                } catch (Throwable th5) {
                                                    th = th5;
                                                    f110 = f114;
                                                    j1111110 = jL;
                                                }
                                            } catch (Throwable th6) {
                                                th = th6;
                                                j1111110 = jL;
                                            }
                                        } else {
                                            koVar2 = koVar3;
                                            pc4.g0(nw6Var2, koVar2, f11Var, 0.0f, null, 60);
                                        }
                                    } else {
                                        koVar2 = koVar3;
                                        qv2 qv2Var11118 = qv2Var11116;
                                        if (qv2Var11118 != null) {
                                            pc4.N0(nw6Var2, koVar2, qv2Var11118.a, 0.0f, null, 60);
                                        }
                                    }
                                    boolean z11118 = z11117;
                                    if (z11118) {
                                        b20 b20Var2 = si1Var.b;
                                        long jL2 = b20Var2.L();
                                        b20Var2.B().i();
                                        try {
                                            ((h9d) b20Var2.a).m(koVar2, 1);
                                            nw6Var2.a();
                                            ch0.u(b20Var2, jL2);
                                        } catch (Throwable th7) {
                                            ch0.u(b20Var2, jL2);
                                            throw th7;
                                        }
                                    }
                                    ko koVar4 = koVar;
                                    if (koVar4 == null || (qv2Var11117 = qv2Var11115) == null) {
                                        nw6Var = nw6Var2;
                                    } else {
                                        pc4.N0(nw6Var2, koVar4, qv2Var11117.a, 0.0f, null, 60);
                                    }
                                    if (!z11118) {
                                        nw6Var = nw6Var2;
                                        nw6Var.a();
                                    }
                                    nw6Var = nw6Var2;
                                    return iic.a;
                                }
                            });
                        }
                    };
                    qc5Var.o0(objS4);
                }
                i1f.a(qc5Var, modifierE111117.e(m8b.c).e(t79Var).e(xye.c(modifier2, (Function1) objS4)).e(modifier3));
            } else {
                modifier = modifierB;
            }
            d3 = dDoubleValue2;
            if (z5) {
                qc5Var.e0(-985995926);
                dx8VarF = bpf.f(r28Var, qc5Var, 48);
                z6 = false;
                qc5Var.q(false);
            } else {
                z6 = false;
                qc5Var.e0(-501082142);
                qc5Var.q(false);
                dx8VarF = null;
            }
            if (dx8VarF != null) {
                qc5Var.e0(-985993083);
                kbb kbbVarA110 = bpf.a(!dx8VarF.b, qc5Var);
                qc5Var.q(z6);
                kbbVar = kbbVarA110;
            } else {
                qc5Var.e0(-500968062);
                qc5Var.q(z6);
                kbbVar = null;
            }
            zI2 = qc5Var.i(aj0Var3);
            objS2 = qc5Var.S();
            if (zI2) {
                final int i1111114 = 0;
                objS2 = new Function1() { // from class: h3b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj6) {
                        int i1111115 = i1111114;
                        iic iicVar = iic.a;
                        aj0 aj0Var11111 = aj0Var3;
                        fw9 fw9Var = (fw9) obj6;
                        fw9Var.getClass();
                        switch (i1111115) {
                            case 0:
                                Double d14 = (Double) aj0Var11111.g;
                                fw9Var.l((float) (d14 != null ? d14.doubleValue() : 0.0d));
                                break;
                            default:
                                mh8 mh8Var = (mh8) aj0Var11111.b;
                                if (mh8Var != null) {
                                    fw9Var.x((float) (mh8Var.a * ((double) fw9Var.E1.c())));
                                    fw9Var.z((float) (mh8Var.b * ((double) fw9Var.E1.c())));
                                }
                                break;
                        }
                        return iicVar;
                    }
                };
                qc5Var.o0(objS2);
            } else {
                final int i1111115 = 0;
                objS2 = new Function1() { // from class: h3b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj6) {
                        int i1111116 = i1111115;
                        iic iicVar = iic.a;
                        aj0 aj0Var11111 = aj0Var3;
                        fw9 fw9Var = (fw9) obj6;
                        fw9Var.getClass();
                        switch (i1111116) {
                            case 0:
                                Double d14 = (Double) aj0Var11111.g;
                                fw9Var.l((float) (d14 != null ? d14.doubleValue() : 0.0d));
                                break;
                            default:
                                mh8 mh8Var = (mh8) aj0Var11111.b;
                                if (mh8Var != null) {
                                    fw9Var.x((float) (mh8Var.a * ((double) fw9Var.E1.c())));
                                    fw9Var.z((float) (mh8Var.b * ((double) fw9Var.E1.c())));
                                }
                                break;
                        }
                        return iicVar;
                    }
                };
                qc5Var.o0(objS2);
            }
            Modifier modifierE111118 = w2f.e(r08Var2, (Function1) objS2);
            zI3 = qc5Var.i(aj0Var3);
            objS3 = qc5Var.S();
            if (zI3) {
                objS3 = new Function1() { // from class: h3b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj6) {
                        int i1111116 = i7;
                        iic iicVar = iic.a;
                        aj0 aj0Var11111 = aj0Var3;
                        fw9 fw9Var = (fw9) obj6;
                        fw9Var.getClass();
                        switch (i1111116) {
                            case 0:
                                Double d14 = (Double) aj0Var11111.g;
                                fw9Var.l((float) (d14 != null ? d14.doubleValue() : 0.0d));
                                break;
                            default:
                                mh8 mh8Var = (mh8) aj0Var11111.b;
                                if (mh8Var != null) {
                                    fw9Var.x((float) (mh8Var.a * ((double) fw9Var.E1.c())));
                                    fw9Var.z((float) (mh8Var.b * ((double) fw9Var.E1.c())));
                                }
                                break;
                        }
                        return iicVar;
                    }
                };
                qc5Var.o0(objS3);
            } else {
                objS3 = new Function1() { // from class: h3b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj6) {
                        int i1111116 = i7;
                        iic iicVar = iic.a;
                        aj0 aj0Var11111 = aj0Var3;
                        fw9 fw9Var = (fw9) obj6;
                        fw9Var.getClass();
                        switch (i1111116) {
                            case 0:
                                Double d14 = (Double) aj0Var11111.g;
                                fw9Var.l((float) (d14 != null ? d14.doubleValue() : 0.0d));
                                break;
                            default:
                                mh8 mh8Var = (mh8) aj0Var11111.b;
                                if (mh8Var != null) {
                                    fw9Var.x((float) (mh8Var.a * ((double) fw9Var.E1.c())));
                                    fw9Var.z((float) (mh8Var.b * ((double) fw9Var.E1.c())));
                                }
                                break;
                        }
                        return iicVar;
                    }
                };
                qc5Var.o0(objS3);
            }
            Modifier modifierE111119 = w2f.e(modifierE111118, (Function1) objS3);
            Modifier modifier11112 = z80Var.f;
            r28 r28Var111 = ipb.a;
            qv2Var5 = qv2Var3;
            g9cVar2 = g9cVar;
            r08Var3 = r08Var2;
            qv2Var6 = qv2Var4;
            aj0Var = aj0Var3;
            Modifier modifier11113 = modifier;
            dx8Var = dx8VarF;
            dz2Var2 = dz2Var;
            Modifier modifierE1111110 = modifier11112.e(ipb.d(du9Var, nr4Var, g9cVar2, modifier11113, null, null, null, null, null, qc5Var, 0, 1008)).e(modifierE111119);
            iOrdinal = ((t3b) aj0Var.d).ordinal();
            if (iOrdinal != 0) {
                rn5VarE = in5.b;
            } else if (iOrdinal != 1) {
                rn5VarE = jn5.b;
            } else if (iOrdinal != 2) {
                rn5VarE = pn5.b;
            } else if (iOrdinal == 3) {
                x21.d();
                return;
            } else {
                int i1111116 = rn5.a;
                rn5VarE = ood.e(z80Var.b);
            }
            if (dx8Var != null) {
                kbbVar2 = null;
            } else {
                kbbVar2 = null;
            }
            bool = (Boolean) aj0Var.e;
            bool2 = Boolean.TRUE;
            if (rg6.d(bool, bool2)) {
                i46 i46Var110 = rd6Var.o;
                i46Var110.getClass();
                t79Var = new t79(i46Var110);
            } else {
                t79Var = r08Var3;
            }
            if (rg6.d((Boolean) aj0Var.f, bool2)) {
                n89Var = pc6Var.E;
            } else {
                n89Var = null;
            }
            if (n89Var == null) {
                qc5Var.e0(-500120025);
                qc5Var.q(false);
                aj0Var2 = aj0Var;
                t79Var = t79Var;
                dz2Var3 = dz2Var2;
                modifier3 = r08Var3;
                modifier2 = modifier3;
                z7 = false;
                qv2Var7 = qv2Var6;
            } else {
                qc5Var.e0(-500066891);
                h89 h89VarD110 = adf.d(qc5Var);
                c9cVar2 = (c9c) g9cVar2.a.get("surfaceScreen");
                if (c9cVar2 != null) {
                    j = j3;
                    jA = lf5.a(c9cVar2, j);
                } else {
                    j = j3;
                    jA = qv2.e;
                }
                long j1111110 = jA;
                if (dz2Var2 != null) {
                    dz2Var3 = dz2Var2;
                    arrayList3 = dz2Var3.b;
                    arrayList4 = new ArrayList(kv2.d(arrayList3, 10));
                    size2 = arrayList3.size();
                    i5 = 0;
                    while (i5 < size2) {
                        arrayList4.add(new qv2(lf5.a(((cz2) arrayList3.get(i5)).a, j)));
                        i5++;
                        size2 = size2;
                        aj0Var = aj0Var;
                    }
                    aj0Var2 = aj0Var;
                    listM = arrayList4;
                    qv2Var7 = qv2Var6;
                } else {
                    aj0Var2 = aj0Var;
                    dz2Var3 = dz2Var2;
                    qv2Var7 = qv2Var6;
                    if (qv2Var7 != null) {
                        j2 = qv2Var7.a;
                    } else {
                        j2 = qv2.i;
                    }
                    listM = kv2.m(new qv2(j2));
                }
                long jD110 = irf.d(j1111110, listM);
                modifier2 = r08Var3;
                Modifier modifierC110 = adf.c(modifier2, n89Var.a, h89VarD110);
                Float f110 = irf.f(n89Var.b, jD110);
                modifierC110.getClass();
                Modifier modifierA110 = k76.a(modifierC110, h89VarD110.a, new ilb(h89VarD110, jD110, f110));
                z7 = false;
                qc5Var.q(false);
                modifier3 = modifierA110;
            }
            if (n89Var != null) {
                j = j3;
                z8 = true;
            } else {
                j = j3;
                z8 = z7;
            }
            rn5Var = rn5VarE;
            zI4 = qc5Var.i(rn5VarE) | qc5Var.i(aj0Var2) | qc5Var.i(dz2Var3) | qc5Var.f(j) | qc5Var.g(qv2Var5) | qc5Var.c(d) | qc5Var.g(kbbVar2) | qc5Var.c(d3) | qc5Var.g(qv2Var7) | qc5Var.h(z8);
            objS4 = qc5Var.S();
            if (zI4) {
                final kbb kbbVar11110 = kbbVar2;
                final boolean z11117 = z8;
                final qv2 qv2Var11115 = qv2Var7;
                final dz2 dz2Var11111 = dz2Var3;
                final long j1111111 = j;
                final aj0 aj0Var11111 = aj0Var2;
                objS4 = new Function1() { // from class: i3b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj6) {
                        cz2 cz2Var;
                        cz2 cz2Var2;
                        a61 a61Var = (a61) obj6;
                        a61Var.getClass();
                        t3b t3bVar = (t3b) aj0Var11111.d;
                        long jF = a61Var.a.f();
                        float fC = a61Var.c();
                        vv6 layoutDirection = a61Var.a.getLayoutDirection();
                        rn5 rn5Var2 = rn5Var;
                        final ko koVarF = gmf.f(rn5Var2, t3bVar, jF, fC, layoutDirection, 0.0f);
                        dz2 dz2Var11112 = dz2Var11111;
                        ko koVarA = null;
                        final n47 n47VarC = dz2Var11112 != null ? ppb.c(dz2Var11112, a61Var.a.f(), j1111111) : null;
                        final qv2 qv2Var11116 = qv2Var5;
                        if (qv2Var11116 != null) {
                            double dC = a61Var.c();
                            double d14 = d;
                            ko koVarF2 = gmf.f(rn5Var2.c(d14), t3bVar, a61Var.a.f(), a61Var.c(), a61Var.a.getLayoutDirection(), (float) (dC * d14));
                            koVarA = oo.a();
                            koVarA.k(koVarF, koVarF2, 0);
                        }
                        final ko koVar = koVarA;
                        final double d15 = -((dz2Var11112 == null || (cz2Var2 = (cz2) jv2.X(dz2Var11112.b)) == null) ? 1.0d : cz2Var2.b);
                        final double d16 = 1.0d - ((dz2Var11112 == null || (cz2Var = (cz2) jv2.P(dz2Var11112.b)) == null) ? 0.0d : cz2Var.b);
                        final double dIntBitsToFloat = dz2Var11112 != null ? (dz2Var11112.a().a - dz2Var11112.b().a) * ((double) Float.intBitsToFloat((int) (a61Var.a.f() >> 32))) : 0.0d;
                        final double dIntBitsToFloat2 = dz2Var11112 != null ? ((double) Float.intBitsToFloat((int) (a61Var.a.f() & 4294967295L))) * (dz2Var11112.a().b - dz2Var11112.b().b) : 0.0d;
                        final ykb ykbVar = kbbVar11110;
                        final double d17 = d3;
                        final qv2 qv2Var11117 = qv2Var11115;
                        final boolean z11118 = z11117;
                        return a61Var.d(new Function1() { // from class: j3b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj7) throws Throwable {
                                ko koVar2;
                                nw6 nw6Var;
                                qv2 qv2Var11118;
                                long j1111112;
                                float f111;
                                nw6 nw6Var2 = (nw6) obj7;
                                nw6Var2.getClass();
                                si1 si1Var = nw6Var2.a;
                                f11 f11Var = n47VarC;
                                ko koVar3 = koVarF;
                                if (f11Var != null) {
                                    ykb ykbVar2 = ykbVar;
                                    if (ykbVar2 != null) {
                                        double dDoubleValue3 = ((Number) ykbVar2.getValue()).doubleValue();
                                        double d18 = d17;
                                        double d19 = 0.0d;
                                        if (d18 > 0.0d) {
                                            double d110 = dDoubleValue3 % d18;
                                            if (d110 < 0.0d) {
                                                d110 += d18;
                                            }
                                            d19 = d110 / d18;
                                        }
                                        double d111 = d19;
                                        double d112 = d16;
                                        double d113 = d15;
                                        double dE = ksb.e(d112, d113, d111, d113);
                                        float f112 = (float) (dIntBitsToFloat * dE);
                                        float f113 = (float) (dIntBitsToFloat2 * dE);
                                        b20 b20Var = si1Var.b;
                                        long jL = b20Var.L();
                                        b20Var.B().i();
                                        try {
                                            ((h9d) b20Var.a).m(koVar3, 1);
                                            ((h9d) si1Var.b.a).z(f112, f113);
                                            float f114 = -f112;
                                            float f115 = -f113;
                                            try {
                                                j1111112 = jL;
                                                try {
                                                    f111 = f115;
                                                    try {
                                                        pc4.F0(nw6Var2, f11Var, (((long) Float.floatToRawIntBits(f114)) << 32) | (((long) Float.floatToRawIntBits(f115)) & 4294967295L), si1Var.f(), 0.0f, null, 0, 120);
                                                        try {
                                                            ((h9d) si1Var.b.a).z(f114, f111);
                                                            ch0.u(b20Var, j1111112);
                                                            koVar2 = koVar3;
                                                        } catch (Throwable th) {
                                                            th = th;
                                                            j1111112 = j1111112;
                                                            ch0.u(b20Var, j1111112);
                                                            throw th;
                                                        }
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                        j1111112 = j1111112;
                                                        try {
                                                            ((h9d) si1Var.b.a).z(f114, f111);
                                                            throw th;
                                                        } catch (Throwable th3) {
                                                            th = th3;
                                                            ch0.u(b20Var, j1111112);
                                                            throw th;
                                                        }
                                                    }
                                                } catch (Throwable th4) {
                                                    th = th4;
                                                    f111 = f115;
                                                }
                                            } catch (Throwable th5) {
                                                th = th5;
                                                f111 = f115;
                                                j1111112 = jL;
                                            }
                                        } catch (Throwable th6) {
                                            th = th6;
                                            j1111112 = jL;
                                        }
                                    } else {
                                        koVar2 = koVar3;
                                        pc4.g0(nw6Var2, koVar2, f11Var, 0.0f, null, 60);
                                    }
                                } else {
                                    koVar2 = koVar3;
                                    qv2 qv2Var11119 = qv2Var11117;
                                    if (qv2Var11119 != null) {
                                        pc4.N0(nw6Var2, koVar2, qv2Var11119.a, 0.0f, null, 60);
                                    }
                                }
                                boolean z11119 = z11118;
                                if (z11119) {
                                    b20 b20Var2 = si1Var.b;
                                    long jL2 = b20Var2.L();
                                    b20Var2.B().i();
                                    try {
                                        ((h9d) b20Var2.a).m(koVar2, 1);
                                        nw6Var2.a();
                                        ch0.u(b20Var2, jL2);
                                    } catch (Throwable th7) {
                                        ch0.u(b20Var2, jL2);
                                        throw th7;
                                    }
                                }
                                ko koVar4 = koVar;
                                if (koVar4 == null || (qv2Var11118 = qv2Var11116) == null) {
                                    nw6Var = nw6Var2;
                                } else {
                                    pc4.N0(nw6Var2, koVar4, qv2Var11118.a, 0.0f, null, 60);
                                }
                                if (!z11119) {
                                    nw6Var = nw6Var2;
                                    nw6Var.a();
                                }
                                nw6Var = nw6Var2;
                                return iic.a;
                            }
                        });
                    }
                };
                qc5Var.o0(objS4);
            } else {
                final kbb kbbVar11111 = kbbVar2;
                final boolean z11118 = z8;
                final qv2 qv2Var11116 = qv2Var7;
                final dz2 dz2Var11112 = dz2Var3;
                final long j1111112 = j;
                final aj0 aj0Var11112 = aj0Var2;
                objS4 = new Function1() { // from class: i3b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj6) {
                        cz2 cz2Var;
                        cz2 cz2Var2;
                        a61 a61Var = (a61) obj6;
                        a61Var.getClass();
                        t3b t3bVar = (t3b) aj0Var11112.d;
                        long jF = a61Var.a.f();
                        float fC = a61Var.c();
                        vv6 layoutDirection = a61Var.a.getLayoutDirection();
                        rn5 rn5Var2 = rn5Var;
                        final ko koVarF = gmf.f(rn5Var2, t3bVar, jF, fC, layoutDirection, 0.0f);
                        dz2 dz2Var11113 = dz2Var11112;
                        ko koVarA = null;
                        final n47 n47VarC = dz2Var11113 != null ? ppb.c(dz2Var11113, a61Var.a.f(), j1111112) : null;
                        final qv2 qv2Var11117 = qv2Var5;
                        if (qv2Var11117 != null) {
                            double dC = a61Var.c();
                            double d14 = d;
                            ko koVarF2 = gmf.f(rn5Var2.c(d14), t3bVar, a61Var.a.f(), a61Var.c(), a61Var.a.getLayoutDirection(), (float) (dC * d14));
                            koVarA = oo.a();
                            koVarA.k(koVarF, koVarF2, 0);
                        }
                        final ko koVar = koVarA;
                        final double d15 = -((dz2Var11113 == null || (cz2Var2 = (cz2) jv2.X(dz2Var11113.b)) == null) ? 1.0d : cz2Var2.b);
                        final double d16 = 1.0d - ((dz2Var11113 == null || (cz2Var = (cz2) jv2.P(dz2Var11113.b)) == null) ? 0.0d : cz2Var.b);
                        final double dIntBitsToFloat = dz2Var11113 != null ? (dz2Var11113.a().a - dz2Var11113.b().a) * ((double) Float.intBitsToFloat((int) (a61Var.a.f() >> 32))) : 0.0d;
                        final double dIntBitsToFloat2 = dz2Var11113 != null ? ((double) Float.intBitsToFloat((int) (a61Var.a.f() & 4294967295L))) * (dz2Var11113.a().b - dz2Var11113.b().b) : 0.0d;
                        final ykb ykbVar = kbbVar11111;
                        final double d17 = d3;
                        final qv2 qv2Var11118 = qv2Var11116;
                        final boolean z11119 = z11118;
                        return a61Var.d(new Function1() { // from class: j3b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj7) throws Throwable {
                                ko koVar2;
                                nw6 nw6Var;
                                qv2 qv2Var11119;
                                long j1111113;
                                float f111;
                                nw6 nw6Var2 = (nw6) obj7;
                                nw6Var2.getClass();
                                si1 si1Var = nw6Var2.a;
                                f11 f11Var = n47VarC;
                                ko koVar3 = koVarF;
                                if (f11Var != null) {
                                    ykb ykbVar2 = ykbVar;
                                    if (ykbVar2 != null) {
                                        double dDoubleValue3 = ((Number) ykbVar2.getValue()).doubleValue();
                                        double d18 = d17;
                                        double d19 = 0.0d;
                                        if (d18 > 0.0d) {
                                            double d110 = dDoubleValue3 % d18;
                                            if (d110 < 0.0d) {
                                                d110 += d18;
                                            }
                                            d19 = d110 / d18;
                                        }
                                        double d111 = d19;
                                        double d112 = d16;
                                        double d113 = d15;
                                        double dE = ksb.e(d112, d113, d111, d113);
                                        float f112 = (float) (dIntBitsToFloat * dE);
                                        float f113 = (float) (dIntBitsToFloat2 * dE);
                                        b20 b20Var = si1Var.b;
                                        long jL = b20Var.L();
                                        b20Var.B().i();
                                        try {
                                            ((h9d) b20Var.a).m(koVar3, 1);
                                            ((h9d) si1Var.b.a).z(f112, f113);
                                            float f114 = -f112;
                                            float f115 = -f113;
                                            try {
                                                j1111113 = jL;
                                                try {
                                                    f111 = f115;
                                                    try {
                                                        pc4.F0(nw6Var2, f11Var, (((long) Float.floatToRawIntBits(f114)) << 32) | (((long) Float.floatToRawIntBits(f115)) & 4294967295L), si1Var.f(), 0.0f, null, 0, 120);
                                                        try {
                                                            ((h9d) si1Var.b.a).z(f114, f111);
                                                            ch0.u(b20Var, j1111113);
                                                            koVar2 = koVar3;
                                                        } catch (Throwable th) {
                                                            th = th;
                                                            j1111113 = j1111113;
                                                            ch0.u(b20Var, j1111113);
                                                            throw th;
                                                        }
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                        j1111113 = j1111113;
                                                        try {
                                                            ((h9d) si1Var.b.a).z(f114, f111);
                                                            throw th;
                                                        } catch (Throwable th3) {
                                                            th = th3;
                                                            ch0.u(b20Var, j1111113);
                                                            throw th;
                                                        }
                                                    }
                                                } catch (Throwable th4) {
                                                    th = th4;
                                                    f111 = f115;
                                                }
                                            } catch (Throwable th5) {
                                                th = th5;
                                                f111 = f115;
                                                j1111113 = jL;
                                            }
                                        } catch (Throwable th6) {
                                            th = th6;
                                            j1111113 = jL;
                                        }
                                    } else {
                                        koVar2 = koVar3;
                                        pc4.g0(nw6Var2, koVar2, f11Var, 0.0f, null, 60);
                                    }
                                } else {
                                    koVar2 = koVar3;
                                    qv2 qv2Var111110 = qv2Var11118;
                                    if (qv2Var111110 != null) {
                                        pc4.N0(nw6Var2, koVar2, qv2Var111110.a, 0.0f, null, 60);
                                    }
                                }
                                boolean z111110 = z11119;
                                if (z111110) {
                                    b20 b20Var2 = si1Var.b;
                                    long jL2 = b20Var2.L();
                                    b20Var2.B().i();
                                    try {
                                        ((h9d) b20Var2.a).m(koVar2, 1);
                                        nw6Var2.a();
                                        ch0.u(b20Var2, jL2);
                                    } catch (Throwable th7) {
                                        ch0.u(b20Var2, jL2);
                                        throw th7;
                                    }
                                }
                                ko koVar4 = koVar;
                                if (koVar4 == null || (qv2Var11119 = qv2Var11117) == null) {
                                    nw6Var = nw6Var2;
                                } else {
                                    pc4.N0(nw6Var2, koVar4, qv2Var11119.a, 0.0f, null, 60);
                                }
                                if (!z111110) {
                                    nw6Var = nw6Var2;
                                    nw6Var.a();
                                }
                                nw6Var = nw6Var2;
                                return iic.a;
                            }
                        });
                    }
                };
                qc5Var.o0(objS4);
            }
            i1f.a(qc5Var, modifierE1111110.e(m8b.c).e(t79Var).e(xye.c(modifier2, (Function1) objS4)).e(modifier3));
        } else {
            qc5Var.Y();
        }
        sm9 sm9VarU = qc5Var.u();
        if (sm9VarU != null) {
            sm9VarU.d = new og5(z80Var, i, 28);
        }
    }

    public static final SerialDescriptor b(SerialDescriptor serialDescriptor, z71 z71Var) {
        SerialDescriptor serialDescriptorB;
        KSerializer kSerializerB;
        serialDescriptor.getClass();
        z71Var.getClass();
        if (!rg6.d(serialDescriptor.a(), hva.d)) {
            return serialDescriptor.isInline() ? b(serialDescriptor.i(0), z71Var) : serialDescriptor;
        }
        vp6 vp6VarC = sjf.c(serialDescriptor);
        SerialDescriptor descriptor = null;
        if (vp6VarC != null && (kSerializerB = z71Var.b(vp6VarC, bn4.a)) != null) {
            descriptor = kSerializerB.getDescriptor();
        }
        return (descriptor == null || (serialDescriptorB = b(descriptor, z71Var)) == null) ? serialDescriptor : serialDescriptorB;
    }

    public static final long c(int i, int i2, b8b b8bVar, gaa gaaVar, b8b b8bVar2) {
        int i3;
        int i4;
        if (!rg6.d(b8bVar, b8b.c)) {
            i = h(b8bVar.a, gaaVar);
            i2 = h(b8bVar.b, gaaVar);
        }
        k74 k74Var = b8bVar2.a;
        k74 k74Var2 = b8bVar2.b;
        if ((k74Var instanceof i74) && i != Integer.MIN_VALUE && i != Integer.MAX_VALUE && i > (i4 = ((i74) k74Var).a)) {
            i = i4;
        }
        if ((k74Var2 instanceof i74) && i2 != Integer.MIN_VALUE && i2 != Integer.MAX_VALUE && i2 > (i3 = ((i74) k74Var2).a)) {
            i2 = i3;
        }
        return (((long) i2) & 4294967295L) | (((long) i) << 32);
    }

    public static final double d(int i, int i2, int i3, int i4, gaa gaaVar, b8b b8bVar) {
        double dMax;
        double d = i;
        double d2 = ((double) i3) / d;
        double d3 = i2;
        double d4 = ((double) i4) / d3;
        int iOrdinal = gaaVar.ordinal();
        if (iOrdinal == 0) {
            dMax = Math.max(d2, d4);
        } else {
            if (iOrdinal != 1) {
                x21.d();
                return 0.0d;
            }
            dMax = Math.min(d2, d4);
        }
        k74 k74Var = b8bVar.a;
        if (k74Var instanceof i74) {
            double d5 = ((double) ((i74) k74Var).a) / d;
            if (dMax > d5) {
                dMax = d5;
            }
        }
        k74 k74Var2 = b8bVar.b;
        if (k74Var2 instanceof i74) {
            double d6 = ((double) ((i74) k74Var2).a) / d3;
            if (dMax > d6) {
                return d6;
            }
        }
        return dMax;
    }

    public static void e(Context context, h20 h20Var) {
        h20Var.getClass();
        NotificationManager notificationManager = (NotificationManager) context.getSystemService(NotificationManager.class);
        if (notificationManager == null) {
            return;
        }
        NotificationChannel notificationChannel = new NotificationChannel("messages", r5d.c.b(h20Var), 4);
        NotificationChannel notificationChannel2 = new NotificationChannel("calls", r5d.a.b(h20Var), 2);
        notificationChannel2.setSound(null, null);
        notificationChannel2.enableVibration(false);
        notificationChannel2.setShowBadge(false);
        NotificationChannel notificationChannel3 = new NotificationChannel("focus", r5d.b.b(h20Var), 2);
        notificationChannel3.setSound(null, null);
        notificationChannel3.enableVibration(false);
        notificationChannel3.setShowBadge(false);
        NotificationChannel notificationChannel4 = new NotificationChannel("task_progress", r5d.e.b(h20Var), 4);
        notificationChannel4.setSound(null, null);
        notificationChannel4.enableVibration(false);
        notificationChannel4.setShowBadge(false);
        Iterator it = kv2.n(notificationChannel, notificationChannel2, notificationChannel3, notificationChannel4, new NotificationChannel("system", r5d.d.b(h20Var), 3)).iterator();
        while (it.hasNext()) {
            notificationManager.createNotificationChannel((NotificationChannel) it.next());
        }
    }

    public static final ko f(rn5 rn5Var, t3b t3bVar, long j, float f, vv6 vv6Var, float f2) {
        ko koVarA;
        float f3 = f2 * 2.0f;
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32)) - f3;
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (j & 4294967295L)) - f3)) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32);
        int iOrdinal = t3bVar.ordinal();
        if (iOrdinal == 1) {
            koVarA = oo.a();
            ko.a(koVarA, lq3.g(d8b.c(jFloatToRawIntBits) / 2.0f, zye.f(jFloatToRawIntBits)));
        } else if (iOrdinal != 2) {
            koVarA = rn5Var.f(jFloatToRawIntBits, f, vv6Var);
        } else {
            koVarA = oo.a();
            ko.a(koVarA, lq3.h(0L, jFloatToRawIntBits));
        }
        if (f2 == 0.0f) {
            return koVarA;
        }
        koVarA.n((((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L));
        return koVarA;
    }

    public static final p2d g(ym6 ym6Var, SerialDescriptor serialDescriptor) {
        serialDescriptor.getClass();
        twe tweVarA = serialDescriptor.a();
        if (tweVarA instanceof n59) {
            return p2d.POLY_OBJ;
        }
        boolean zD = rg6.d(tweVarA, cpb.e);
        p2d p2dVar = p2d.LIST;
        if (zD) {
            return p2dVar;
        }
        if (!rg6.d(tweVarA, cpb.f)) {
            return p2d.OBJ;
        }
        SerialDescriptor serialDescriptorB = b(serialDescriptor.i(0), ym6Var.b);
        twe tweVarA2 = serialDescriptorB.a();
        if ((tweVarA2 instanceof q99) || rg6.d(tweVarA2, iva.d)) {
            return p2d.MAP;
        }
        if (ym6Var.a.d) {
            return p2dVar;
        }
        throw e0f.b(serialDescriptorB);
    }

    public static int h(k74 k74Var, gaa gaaVar) {
        if (k74Var instanceof i74) {
            return ((i74) k74Var).a;
        }
        int iOrdinal = gaaVar.ordinal();
        if (iOrdinal == 0) {
            return Integer.MIN_VALUE;
        }
        if (iOrdinal == 1) {
            return Integer.MAX_VALUE;
        }
        x21.d();
        return 0;
    }
}
