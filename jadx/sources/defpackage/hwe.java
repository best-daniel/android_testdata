package defpackage;

import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import kotlinx.serialization.internal.InlineClassDescriptor;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.b;
import kotlinx.serialization.json.c;
import kotlinx.serialization.json.d;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class hwe {
    public static final ee a = new ee("CLOSED", 6);

    public static final ta6 a(long j, long j2) {
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        return new ta6(i, i2, ((int) (j2 >> 32)) + i, ((int) (j2 & 4294967295L)) + i2);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0063 A[LOOP:0: B:4:0x000d->B:35:0x0063, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:43:0x0066 A[EDGE_INSN: B:43:0x0066->B:36:0x0066 BREAK  A[LOOP:0: B:4:0x000d->B:35:0x0063], SYNTHETIC] */
    public static final vta b(lw6 lw6Var, boolean z) {
        t08 t08Var = (t08) lw6Var.T1.g;
        r14 r14Var = null;
        if ((t08Var.d & 8) != 0) {
            loop0: while (t08Var != null) {
                if ((t08Var.c & 8) == 0) {
                    if ((t08Var.d & 8) != 0) {
                        break;
                        break;
                    }
                    t08Var = t08Var.f;
                } else {
                    t08 t08VarF = t08Var;
                    d78 d78Var = null;
                    while (t08VarF != null) {
                        if (t08VarF instanceof tta) {
                            r14Var = t08VarF;
                            break loop0;
                        }
                        if ((t08VarF.c & 8) != 0 && (t08VarF instanceof u14)) {
                            int i = 0;
                            for (t08 t08Var2 = ((u14) t08VarF).D1; t08Var2 != null; t08Var2 = t08Var2.f) {
                                if ((t08Var2.c & 8) != 0) {
                                    i++;
                                    if (i == 1) {
                                        t08VarF = t08Var2;
                                    } else {
                                        if (d78Var == null) {
                                            d78Var = new d78(new t08[16]);
                                        }
                                        if (t08VarF != null) {
                                            d78Var.b(t08VarF);
                                            t08VarF = null;
                                        }
                                        d78Var.b(t08Var2);
                                    }
                                }
                            }
                            if (i == 1) {
                            }
                        }
                        t08VarF = anf.f(d78Var);
                    }
                    if ((t08Var.d & 8) != 0) {
                        break;
                    }
                    t08Var = t08Var.f;
                }
            }
        }
        r14Var.getClass();
        t08 t08Var3 = ((t08) ((tta) r14Var)).a;
        qta qtaVarY = lw6Var.y();
        if (qtaVarY == null) {
            qtaVarY = new qta();
        }
        return new vta(t08Var3, z, lw6Var, qtaVarY);
    }

    public static final Object c(gra graVar, long j, bb5 bb5Var) {
        Unsafe unsafe;
        long j2;
        while (true) {
            gra graVar2 = graVar;
            while (true) {
                if (graVar2.d >= j && !graVar2.d()) {
                    return graVar2;
                }
                Object objectVolatile = b50.a.getObjectVolatile(graVar2, o63.a);
                ee eeVar = a;
                if (objectVolatile == eeVar) {
                    return eeVar;
                }
                graVar = (gra) ((o63) objectVolatile);
                if (graVar != null) {
                    break;
                }
                gra graVar3 = (gra) bb5Var.invoke(Long.valueOf(graVar2.d + 1), graVar2);
                do {
                    unsafe = b50.a;
                    j2 = o63.a;
                    if (unsafe.compareAndSwapObject(graVar2, j2, (Object) null, graVar3)) {
                        if (graVar2.d()) {
                            graVar2.e();
                        }
                        graVar2 = graVar3;
                        break;
                    }
                } while (unsafe.getObjectVolatile(graVar2, j2) == null);
            }
        }
    }

    public static String d(double d) {
        if (d == Math.floor(d) && Math.abs(d) < 1.0E15d) {
            return String.valueOf((long) d);
        }
        if (Double.isNaN(d)) {
            return "nan";
        }
        if (Double.isInfinite(d)) {
            return d > 0.0d ? "inf" : "-inf";
        }
        if (d == 0.0d) {
            return 1.0d / d < 0.0d ? "-0.0" : "0.0";
        }
        double dAbs = Math.abs(d);
        BigDecimal bigDecimal = new BigDecimal(dAbs);
        for (int i = 1; i < 18; i++) {
            BigDecimal bigDecimalRound = bigDecimal.round(new MathContext(i, RoundingMode.HALF_EVEN));
            if (bigDecimalRound.doubleValue() == dAbs) {
                bigDecimal = bigDecimalRound.stripTrailingZeros();
                bigDecimal.getClass();
                break;
            }
        }
        String string = bigDecimal.unscaledValue().toString();
        string.getClass();
        int length = string.length() - bigDecimal.scale();
        int i2 = length - 1;
        String str = d < 0.0d ? "-" : "";
        if (dAbs >= 1.0E-4d && dAbs <= 9.007199254740992E15d) {
            return str.concat(length <= 0 ? oe9.m("0.", zob.o(-length, "0"), string) : length >= string.length() ? oe9.m(string, zob.o(length - string.length(), "0"), ".0") : oe9.m(string.substring(0, length), ".", string.substring(length)));
        }
        if (string.length() != 1) {
            if (string.length() == 0) {
                g8a.j("Char sequence is empty.");
                return null;
            }
            string = (string.charAt(0) + ".").concat(string.substring(1));
        }
        return px3.j(str, string, "e", i2 >= 0 ? "+" : "-", sob.Q(2, String.valueOf(Math.abs(i2))));
    }

    public static at0 e(b bVar) {
        if (bVar instanceof d) {
            if (!(bVar instanceof JsonNull)) {
                d dVar = (d) bVar;
                if (dVar.c()) {
                    String strA = dVar.a();
                    return zob.t(strA, "bind:", false) ? new xs0(sob.S(strA, "bind:")) : new zs0(strA);
                }
                InlineClassDescriptor inlineClassDescriptor = tn6.a;
                Double dH = yob.h(dVar.a());
                if (dH != null) {
                    if (Math.abs(dH.doubleValue()) > Double.MAX_VALUE) {
                        dH = null;
                    }
                    if (dH != null) {
                        return new ys0(dH.doubleValue());
                    }
                }
            }
        } else if (bVar instanceof c) {
            c cVar = (c) bVar;
            if (rg6.d(da6.l(cVar, "kind"), "device")) {
                return new xs0(da6.l(cVar, "path"));
            }
        }
        return null;
    }

    public static final ta6 f(fn9 fn9Var) {
        return new ta6(Math.round(fn9Var.a), Math.round(fn9Var.b), Math.round(fn9Var.c), Math.round(fn9Var.d));
    }
}
