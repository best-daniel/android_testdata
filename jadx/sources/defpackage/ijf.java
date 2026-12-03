package defpackage;

import android.os.Bundle;
import androidx.compose.runtime.g;
import java.util.Arrays;
import java.util.LinkedHashMap;
import kotlinx.serialization.json.b;
import kotlinx.serialization.json.c;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ijf {
    public static final yk6 a = new yk6();
    public static final sm6 b;
    public static final tm6 c;

    static {
        int i = 9;
        b = new sm6(i);
        c = new tm6(i);
    }

    public static double a(double d, double d2, double d3) {
        double d4 = 1.0d - d3;
        double d5 = 3.0d * d4;
        double d6 = d4 * d5 * d3 * d;
        return (d3 * d3 * d3) + (d5 * d3 * d3 * d2) + d6;
    }

    public static double b(double d, double d2, double d3, double d4, double d5) {
        double d6;
        if (d5 <= 0.0d) {
            return 0.0d;
        }
        if (d5 >= 1.0d) {
            return 1.0d;
        }
        double d7 = d5;
        for (int i = 0; i < 8; i++) {
            d6 = d7;
            double dA = a(d, d3, d7) - d5;
            double d8 = 1.0d - d6;
            double d9 = 3.0d * d6 * d6;
            double dE = ksb.e(1.0d, d3, d9, ksb.e(d3, d, 6.0d * d8 * d6, 3.0d * d8 * d8 * d));
            if (Math.abs(dA) < 1.0E-6d || Math.abs(dE) < 1.0E-6d) {
                return a(d2, d4, pj1.b(d6, 0.0d, 1.0d));
            }
            d7 = d6 - (dA / dE);
        }
        d6 = d7;
        return a(d2, d4, pj1.b(d6, 0.0d, 1.0d));
    }

    public static final l9a c(si3 si3Var) {
        l9a l9aVar;
        v9a v9aVar = (v9a) si3Var.a(a);
        Bundle bundle = null;
        if (v9aVar == null) {
            oq3.n("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
            return null;
        }
        ptc ptcVar = (ptc) si3Var.a(b);
        if (ptcVar == null) {
            oq3.n("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
            return null;
        }
        Bundle bundle2 = (Bundle) si3Var.a(c);
        String str = (String) si3Var.a(pm7.e);
        if (str == null) {
            oq3.n("CreationExtras must have a value by `VIEW_MODEL_KEY`");
            return null;
        }
        r9a r9aVarB = v9aVar.getSavedStateRegistry().b("androidx.lifecycle.internal.SavedStateHandlesProvider");
        o9a o9aVar = r9aVarB instanceof o9a ? (o9a) r9aVarB : null;
        if (o9aVar == null) {
            oq3.j("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
            return null;
        }
        LinkedHashMap linkedHashMap = g(ptcVar).a;
        l9a l9aVar2 = (l9a) linkedHashMap.get(str);
        if (l9aVar2 != null) {
            return l9aVar2;
        }
        o9aVar.b();
        Bundle bundle3 = o9aVar.c;
        if (bundle3 != null && bundle3.containsKey(str)) {
            Bundle bundle4 = bundle3.getBundle(str);
            if (bundle4 == null) {
                bundle4 = jze.e((lr8[]) Arrays.copyOf(new lr8[0], 0));
            }
            bundle3.remove(str);
            if (bundle3.isEmpty()) {
                o9aVar.c = null;
            }
            bundle = bundle4;
        }
        if (bundle != null) {
            bundle2 = bundle;
        }
        if (bundle2 == null) {
            l9aVar = new l9a();
        } else {
            ClassLoader classLoader = l9a.class.getClassLoader();
            classLoader.getClass();
            bundle2.setClassLoader(classLoader);
            go7 go7Var = new go7(bundle2.size());
            for (String str2 : bundle2.keySet()) {
                str2.getClass();
                go7Var.put(str2, bundle2.get(str2));
            }
            l9aVar = new l9a(go7Var.b());
        }
        linkedHashMap.put(str, l9aVar);
        return l9aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Object d(c63 c63Var, g gVar) {
        if (!((t08) c63Var).a.B1) {
            o86.b("Cannot read CompositionLocal because the Modifier node is not currently attached.");
        }
        gx8 gx8Var = (gx8) anf.j(c63Var).P1;
        gx8Var.getClass();
        return kjf.f(gx8Var, gVar);
    }

    public static final void e(v9a v9aVar) {
        h27 h27Var = ((c37) v9aVar.getLifecycle()).d;
        if (h27Var != h27.b && h27Var != h27.c) {
            oq3.n("Failed requirement.");
        } else if (v9aVar.getSavedStateRegistry().b("androidx.lifecycle.internal.SavedStateHandlesProvider") == null) {
            o9a o9aVar = new o9a(v9aVar.getSavedStateRegistry(), (ptc) v9aVar);
            v9aVar.getSavedStateRegistry().c("androidx.lifecycle.internal.SavedStateHandlesProvider", o9aVar);
            v9aVar.getLifecycle().a(new en9(o9aVar, 5));
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:101:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:91:0x018a  */
    /* JADX WARN: Code duplicated, block: B:92:0x018f  */
    /* JADX WARN: Code duplicated, block: B:95:0x019c  */
    /* JADX WARN: Code duplicated, block: B:98:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:99:0x01a5  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static w28 f(b bVar) {
        b bVar2;
        String strK;
        jjf u28Var;
        b bVar3;
        Double dI;
        Double dI2;
        Double dI3;
        b bVar4;
        Double dI4;
        Double dI5;
        Double dI6;
        Double dI7;
        Double dI8;
        b bVar5;
        String strK2;
        b bVar6;
        Double dI9;
        b bVar7;
        c cVarJ;
        boolean zBooleanValue;
        boolean z;
        b bVar8;
        Boolean boolH;
        b bVar9;
        Double dI10;
        Double dI11;
        Double dI12;
        Double dI13;
        bVar.getClass();
        c cVarJ2 = frf.j(bVar);
        if (cVarJ2 != null && (bVar2 = (b) cVarJ2.get("type")) != null && (strK = frf.k(bVar2)) != null) {
            switch (strK.hashCode()) {
                case -895679987:
                    if (strK.equals("spring") && (bVar3 = (b) cVarJ2.get("response")) != null && (dI = frf.i(bVar3)) != null) {
                        double dDoubleValue = dI.doubleValue();
                        b bVar10 = (b) cVarJ2.get("damping");
                        if (bVar10 != null && (dI2 = frf.i(bVar10)) != null) {
                            double dDoubleValue2 = dI2.doubleValue();
                            b bVar11 = (b) cVarJ2.get("blend_duration");
                            u28Var = new u28(dDoubleValue, dDoubleValue2, (bVar11 == null || (dI3 = frf.i(bVar11)) == null) ? 0.0d : dI3.doubleValue());
                            bVar7 = (b) cVarJ2.get("repeat");
                            if (bVar7 != null) {
                                cVarJ = frf.j(bVar7);
                            } else {
                                cVarJ = null;
                            }
                            b bVar12 = (b) cVarJ2.get("delay");
                            Double dI14 = bVar12 != null ? frf.i(bVar12) : null;
                            zBooleanValue = false;
                            if (cVarJ != null) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (cVarJ != null && (bVar8 = (b) cVarJ.get("autoreverse")) != null && (boolH = frf.h(bVar8)) != null) {
                                zBooleanValue = boolH.booleanValue();
                            }
                            return new w28(u28Var, dI14, z, zBooleanValue);
                        }
                    }
                    break;
                case -187927366:
                    if (strK.equals("timing_curve") && (bVar4 = (b) cVarJ2.get("c1x")) != null && (dI4 = frf.i(bVar4)) != null) {
                        double dDoubleValue3 = dI4.doubleValue();
                        b bVar13 = (b) cVarJ2.get("c1y");
                        if (bVar13 != null && (dI5 = frf.i(bVar13)) != null) {
                            double dDoubleValue4 = dI5.doubleValue();
                            b bVar14 = (b) cVarJ2.get("c2x");
                            if (bVar14 != null && (dI6 = frf.i(bVar14)) != null) {
                                double dDoubleValue5 = dI6.doubleValue();
                                b bVar15 = (b) cVarJ2.get("c2y");
                                if (bVar15 != null && (dI7 = frf.i(bVar15)) != null) {
                                    double dDoubleValue6 = dI7.doubleValue();
                                    b bVar16 = (b) cVarJ2.get("duration");
                                    if (bVar16 != null && (dI8 = frf.i(bVar16)) != null) {
                                        u28Var = new v28(dDoubleValue3, dDoubleValue4, dDoubleValue5, dDoubleValue6, dI8.doubleValue());
                                        bVar7 = (b) cVarJ2.get("repeat");
                                        if (bVar7 != null) {
                                            cVarJ = frf.j(bVar7);
                                        } else {
                                            cVarJ = null;
                                        }
                                        b bVar17 = (b) cVarJ2.get("delay");
                                        if (bVar17 != null) {
                                        }
                                        zBooleanValue = false;
                                        if (cVarJ != null) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        if (cVarJ != null) {
                                            zBooleanValue = boolH.booleanValue();
                                        }
                                        return new w28(u28Var, dI14, z, zBooleanValue);
                                    }
                                }
                            }
                        }
                    }
                    break;
                case 3105774:
                    if (strK.equals("ease") && (bVar5 = (b) cVarJ2.get("kind")) != null && (strK2 = frf.k(bVar5)) != null && (bVar6 = (b) cVarJ2.get("duration")) != null && (dI9 = frf.i(bVar6)) != null) {
                        u28Var = new s28(dI9.doubleValue(), strK2);
                        bVar7 = (b) cVarJ2.get("repeat");
                        if (bVar7 != null) {
                            cVarJ = frf.j(bVar7);
                        } else {
                            cVarJ = null;
                        }
                        b bVar18 = (b) cVarJ2.get("delay");
                        if (bVar18 != null) {
                        }
                        zBooleanValue = false;
                        if (cVarJ != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (cVarJ != null) {
                            zBooleanValue = boolH.booleanValue();
                        }
                        return new w28(u28Var, dI14, z, zBooleanValue);
                    }
                    break;
                case 406338542:
                    if (strK.equals("interpolating_spring") && (bVar9 = (b) cVarJ2.get("mass")) != null && (dI10 = frf.i(bVar9)) != null) {
                        double dDoubleValue7 = dI10.doubleValue();
                        b bVar19 = (b) cVarJ2.get("stiffness");
                        if (bVar19 != null && (dI11 = frf.i(bVar19)) != null) {
                            double dDoubleValue8 = dI11.doubleValue();
                            b bVar20 = (b) cVarJ2.get("damping");
                            if (bVar20 != null && (dI12 = frf.i(bVar20)) != null) {
                                double dDoubleValue9 = dI12.doubleValue();
                                b bVar21 = (b) cVarJ2.get("initial_velocity");
                                if (bVar21 != null && (dI13 = frf.i(bVar21)) != null) {
                                    u28Var = new t28(dDoubleValue7, dDoubleValue8, dDoubleValue9, dI13.doubleValue());
                                    bVar7 = (b) cVarJ2.get("repeat");
                                    if (bVar7 != null) {
                                        cVarJ = frf.j(bVar7);
                                    } else {
                                        cVarJ = null;
                                    }
                                    b bVar110 = (b) cVarJ2.get("delay");
                                    if (bVar110 != null) {
                                    }
                                    zBooleanValue = false;
                                    if (cVarJ != null) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (cVarJ != null) {
                                        zBooleanValue = boolH.booleanValue();
                                    }
                                    return new w28(u28Var, dI14, z, zBooleanValue);
                                }
                            }
                        }
                    }
                    break;
            }
        }
        return null;
    }

    public static final p9a g(ptc ptcVar) {
        pm7 pm7VarA = ir6.a(ptcVar, new mx3(1), 4);
        return (p9a) ((ny7) pm7VarA.a).x(yo9.a(p9a.class), "androidx.lifecycle.internal.SavedStateHandlesVM");
    }

    public static boolean h(byte b2) {
        return b2 > -65;
    }

    public static double i(double d, double d2, double d3) {
        double dSqrt = Math.sqrt(d2 / d);
        double dSqrt2 = d3 / (Math.sqrt(d2 * d) * 2.0d);
        if (dSqrt2 >= 1.0d) {
            dSqrt2 -= Math.sqrt((dSqrt2 * dSqrt2) - 1.0d);
        }
        double d4 = dSqrt2 * dSqrt;
        if (d4 <= 0.0d) {
            return Double.POSITIVE_INFINITY;
        }
        return Math.log(1000.0d) / d4;
    }

    public static double j(double d, double d2, double d3, double d4, double d5) {
        double dExp;
        if (d5 <= 0.0d) {
            return 0.0d;
        }
        double dSqrt = Math.sqrt(d2 / d);
        double dSqrt2 = d3 / (Math.sqrt(d2 * d) * 2.0d);
        if (dSqrt2 < 1.0d) {
            double dSqrt3 = Math.sqrt(1.0d - (dSqrt2 * dSqrt2)) * dSqrt;
            double d6 = dSqrt3 * d5;
            dExp = ((Math.sin(d6) * ((((dSqrt2 * dSqrt) * (-1.0d)) + d4) / dSqrt3)) + (Math.cos(d6) * (-1.0d))) * Math.exp((-dSqrt2) * dSqrt * d5);
        } else if (dSqrt2 == 1.0d) {
            dExp = ((((dSqrt * (-1.0d)) + d4) * d5) - 1.0d) * Math.exp((-dSqrt) * d5);
        } else {
            double dSqrt4 = Math.sqrt((dSqrt2 * dSqrt2) - 1.0d);
            double d7 = -dSqrt;
            double d8 = (dSqrt2 - dSqrt4) * d7;
            double d9 = (dSqrt2 + dSqrt4) * d7;
            double d10 = (d4 - (d9 * (-1.0d))) / (d8 - d9);
            dExp = (Math.exp(d9 * d5) * ((-1.0d) - d10)) + (Math.exp(d8 * d5) * d10);
        }
        return 1.0d + dExp;
    }
}
