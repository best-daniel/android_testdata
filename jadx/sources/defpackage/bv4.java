package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.a;
import kotlinx.serialization.json.b;
import kotlinx.serialization.json.c;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class bv4 {
    public static final Set a = x40.O(new Integer[]{9, 10, 11, 12, 13, 32, 133, 160, 5760, 8192, 8193, 8194, 8195, 8196, 8197, 8198, 8199, 8200, 8201, 8202, 8203, 8232, 8233, 8239, 8287, 12288});
    public static final Set b = x40.O(new String[]{"<", "<=", ">", ">="});

    public static b a(b bVar, long j) {
        a aVarG = frf.g(bVar);
        if (aVarG != null) {
            if (j < 0 || j >= aVarG.a.size()) {
                return null;
            }
            return aVarG.get((int) j);
        }
        String strK = frf.k(bVar);
        if (strK != null && j >= 0 && j < strK.codePointCount(0, strK.length())) {
            return tn6.c(new String(new int[]{strK.codePointAt(strK.offsetByCodePoints(0, (int) j))}, 0, 1));
        }
        return null;
    }

    public static b b(az2 az2Var, av4 av4Var) {
        az2Var.getClass();
        av4Var.getClass();
        if (az2Var instanceof xy2) {
            return ((xy2) az2Var).a;
        }
        boolean z = false;
        int i = 0;
        int i2 = 0;
        z = false;
        z = false;
        boolean z2 = false;
        z = false;
        if (az2Var instanceof zy2) {
            ArrayList arrayList = ((zy2) az2Var).a;
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    if (((lv8) obj) instanceof fv8) {
                        ArrayList arrayList2 = new ArrayList(kv2.d(arrayList, 10));
                        int size2 = arrayList.size();
                        while (i < size2) {
                            Object obj2 = arrayList.get(i);
                            i++;
                            lv8 jv8Var = (lv8) obj2;
                            if (jv8Var instanceof fv8) {
                                jv8Var = new jv8(b(((fv8) jv8Var).a, av4Var));
                            }
                            arrayList2.add(jv8Var);
                        }
                        return av4Var.a(arrayList2);
                    }
                }
            }
            return av4Var.a(arrayList);
        }
        if (az2Var instanceof yy2) {
            return tn6.a(Boolean.valueOf(!e(b(((yy2) az2Var).a, av4Var))));
        }
        if (az2Var instanceof sy2) {
            sy2 sy2Var = (sy2) az2Var;
            return b(e(b(sy2Var.a, av4Var)) ? sy2Var.b : sy2Var.c, av4Var);
        }
        if (az2Var instanceof ty2) {
            StringBuilder sb = new StringBuilder();
            ArrayList arrayList3 = ((ty2) az2Var).a;
            int size3 = arrayList3.size();
            while (i2 < size3) {
                Object obj3 = arrayList3.get(i2);
                i2++;
                wy2 wy2Var = (wy2) obj3;
                if (wy2Var instanceof vy2) {
                    sb.append(((vy2) wy2Var).a);
                } else {
                    if (!(wy2Var instanceof uy2)) {
                        x21.d();
                        return null;
                    }
                    sb.append(d(b(((uy2) wy2Var).a, av4Var)));
                }
            }
            return tn6.c(sb.toString());
        }
        if (!(az2Var instanceof ry2)) {
            x21.d();
            return null;
        }
        ry2 ry2Var = (ry2) az2Var;
        String str = ry2Var.a;
        az2 az2Var2 = ry2Var.b;
        az2 az2Var3 = ry2Var.c;
        int iHashCode = str.hashCode();
        if (iHashCode != 1216) {
            if (iHashCode != 2016) {
                if (iHashCode == 3968 && str.equals("||")) {
                    return tn6.a(Boolean.valueOf(e(b(az2Var2, av4Var)) || e(b(az2Var3, av4Var))));
                }
            } else if (str.equals("??")) {
                b bVarB = b(az2Var2, av4Var);
                return bVarB instanceof JsonNull ? b(az2Var3, av4Var) : bVarB;
            }
        } else if (str.equals("&&")) {
            if (e(b(az2Var2, av4Var)) && e(b(az2Var3, av4Var))) {
                z = true;
            }
            return tn6.a(Boolean.valueOf(z));
        }
        b bVarB2 = b(az2Var2, av4Var);
        b bVarB3 = b(az2Var3, av4Var);
        int iHashCode2 = str.hashCode();
        if (iHashCode2 != 1084) {
            if (iHashCode2 != 1952) {
                if (iHashCode2 == 3365 && str.equals("in")) {
                    a aVarG = frf.g(bVarB3);
                    if (aVarG != null) {
                        List list = aVarG.a;
                        if (!list.isEmpty()) {
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                if (f(bVarB2, (b) it.next())) {
                                    z2 = true;
                                    break;
                                }
                            }
                        }
                    }
                    return tn6.a(Boolean.valueOf(z2));
                }
            } else if (str.equals("==")) {
                return tn6.a(Boolean.valueOf(f(bVarB2, bVarB3)));
            }
        } else if (str.equals("!=")) {
            return tn6.a(Boolean.valueOf(!f(bVarB2, bVarB3)));
        }
        if (str.equals("+") && (frf.k(bVarB2) != null || frf.k(bVarB3) != null)) {
            return tn6.c(d(bVarB2) + d(bVarB3));
        }
        Double dI = frf.i(bVarB2);
        Double dI2 = frf.i(bVarB3);
        if (dI == null || dI2 == null) {
            return b.contains(str) ? tn6.a(Boolean.FALSE) : JsonNull.INSTANCE;
        }
        int iHashCode3 = str.hashCode();
        if (iHashCode3 != 37) {
            if (iHashCode3 != 45) {
                if (iHashCode3 != 47) {
                    if (iHashCode3 != 60) {
                        if (iHashCode3 != 62) {
                            if (iHashCode3 != 1921) {
                                if (iHashCode3 != 1983) {
                                    if (iHashCode3 != 42) {
                                        if (iHashCode3 == 43 && str.equals("+")) {
                                            return tn6.b(Double.valueOf(dI2.doubleValue() + dI.doubleValue()));
                                        }
                                    } else if (str.equals("*")) {
                                        return tn6.b(Double.valueOf(dI2.doubleValue() * dI.doubleValue()));
                                    }
                                } else if (str.equals(">=")) {
                                    return tn6.a(Boolean.valueOf(dI.doubleValue() >= dI2.doubleValue()));
                                }
                            } else if (str.equals("<=")) {
                                return tn6.a(Boolean.valueOf(dI.doubleValue() <= dI2.doubleValue()));
                            }
                        } else if (str.equals(">")) {
                            return tn6.a(Boolean.valueOf(dI.doubleValue() > dI2.doubleValue()));
                        }
                    } else if (str.equals("<")) {
                        return tn6.a(Boolean.valueOf(dI.doubleValue() < dI2.doubleValue()));
                    }
                } else if (str.equals("/")) {
                    return rg6.b(0.0d, dI2) ? JsonNull.INSTANCE : tn6.b(Double.valueOf(dI.doubleValue() / dI2.doubleValue()));
                }
            } else if (str.equals("-")) {
                return tn6.b(Double.valueOf(dI.doubleValue() - dI2.doubleValue()));
            }
        } else if (str.equals("%")) {
            if (rg6.b(0.0d, dI2) || Math.abs(dI2.doubleValue()) > Double.MAX_VALUE) {
                return JsonNull.INSTANCE;
            }
            double dDoubleValue = dI.doubleValue() / dI2.doubleValue();
            if (Math.abs(dDoubleValue) <= Double.MAX_VALUE) {
                return tn6.b(Double.valueOf(dI.doubleValue() - (dI2.doubleValue() * (dDoubleValue < 0.0d ? Math.ceil(dDoubleValue) : Math.floor(dDoubleValue)))));
            }
            return JsonNull.INSTANCE;
        }
        return JsonNull.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0051  */
    public static b c(ArrayList arrayList, b bVar, int i) {
        Set set;
        Long lValueOf;
        bVar.getClass();
        int size = arrayList.size();
        while (i < size) {
            lv8 lv8Var = (lv8) arrayList.get(i);
            if (lv8Var instanceof fv8) {
                return JsonNull.INSTANCE;
            }
            Object gv8Var = null;
            if (lv8Var instanceof jv8) {
                b bVar2 = ((jv8) lv8Var).a;
                Double dI = frf.i(bVar2);
                if (dI != null) {
                    double dDoubleValue = dI.doubleValue();
                    if (Math.abs(dDoubleValue) > Double.MAX_VALUE || dDoubleValue != Math.rint(dDoubleValue) || Math.abs(dDoubleValue) >= 1.0E15d) {
                        lValueOf = null;
                    } else {
                        lValueOf = Long.valueOf((long) dDoubleValue);
                    }
                } else {
                    lValueOf = null;
                }
                if (frf.j(bVar) != null) {
                    String strK = frf.k(bVar2);
                    if (strK != null) {
                        gv8Var = new hv8(strK);
                    } else if (lValueOf != null) {
                        gv8Var = new hv8(String.valueOf(lValueOf.longValue()));
                    }
                } else if ((frf.g(bVar) != null || frf.k(bVar) != null) && lValueOf != null) {
                    gv8Var = new gv8(lValueOf.longValue());
                }
                if (gv8Var == null) {
                    return JsonNull.INSTANCE;
                }
                if (gv8Var instanceof hv8) {
                    c cVarJ = frf.j(bVar);
                    if (cVarJ == null || (bVar = (b) cVarJ.get(((hv8) gv8Var).a)) == null) {
                        return JsonNull.INSTANCE;
                    }
                } else {
                    if (!(gv8Var instanceof gv8)) {
                        return JsonNull.INSTANCE;
                    }
                    bVar = a(bVar, ((gv8) gv8Var).a);
                    if (bVar == null) {
                        return JsonNull.INSTANCE;
                    }
                }
            } else if (lv8Var instanceof gv8) {
                bVar = a(bVar, ((gv8) lv8Var).a);
                if (bVar == null) {
                    return JsonNull.INSTANCE;
                }
            } else {
                if (!(lv8Var instanceof hv8)) {
                    x21.d();
                    return null;
                }
                String str = ((hv8) lv8Var).a;
                a aVarG = frf.g(bVar);
                String strK2 = frf.k(bVar);
                if (!rg6.d(str, "length") || aVarG == null) {
                    int i2 = 0;
                    if (rg6.d(str, "length") && strK2 != null) {
                        bVar = tn6.b(Double.valueOf(strK2.codePointCount(0, strK2.length())));
                    } else if (rg6.d(str, "line_count") && strK2 != null) {
                        int i3 = 0;
                        while (i2 < strK2.length()) {
                            if (strK2.charAt(i2) == '\n') {
                                i3++;
                            }
                            i2++;
                        }
                        bVar = tn6.b(Double.valueOf(i3 + 1));
                    } else if (!rg6.d(str, "trim") || strK2 == null) {
                        c cVarJ2 = frf.j(bVar);
                        if (cVarJ2 == null || (bVar = (b) cVarJ2.get(str)) == null) {
                            return JsonNull.INSTANCE;
                        }
                    } else {
                        int[] array = strK2.codePoints().toArray();
                        int length = array.length;
                        while (true) {
                            set = a;
                            if (i2 >= length || !set.contains(Integer.valueOf(array[i2]))) {
                                break;
                            }
                            i2++;
                        }
                        while (length > i2 && set.contains(Integer.valueOf(array[length - 1]))) {
                            length--;
                        }
                        bVar = tn6.c(new String(array, i2, length - i2));
                    }
                } else {
                    bVar = tn6.b(Double.valueOf(aVarG.a.size()));
                }
            }
            i++;
        }
        return bVar;
    }

    public static String d(b bVar) {
        bVar.getClass();
        String strK = frf.k(bVar);
        if (strK != null) {
            return strK;
        }
        Double dI = frf.i(bVar);
        if (dI == null) {
            Boolean boolH = frf.h(bVar);
            if (boolH != null) {
                return boolH.booleanValue() ? "true" : "false";
            }
            return "";
        }
        double dDoubleValue = dI.doubleValue();
        if (Math.abs(dDoubleValue) <= Double.MAX_VALUE && dDoubleValue == Math.rint(dDoubleValue) && Math.abs(dDoubleValue) < 1.0E15d) {
            return String.valueOf((long) dDoubleValue);
        }
        if (Double.isNaN(dDoubleValue)) {
            return "nan";
        }
        if (Double.isInfinite(dDoubleValue)) {
            return dDoubleValue > 0.0d ? "inf" : "-inf";
        }
        if (dDoubleValue == 0.0d) {
            return 1.0d / dDoubleValue < 0.0d ? "-0.0" : "0.0";
        }
        String strSubstring = "";
        for (int i = 1; i < 18; i++) {
            strSubstring = String.format(Locale.ROOT, qq6.f(i - 1, "%.", "e"), Arrays.copyOf(new Object[]{Double.valueOf(dDoubleValue)}, 1));
            if (Double.parseDouble(strSubstring) == dDoubleValue) {
                break;
            }
        }
        boolean zT = zob.t(strSubstring, "-", false);
        if (zT) {
            strSubstring = strSubstring.substring(1);
        }
        String strD0 = sob.d0(strSubstring, 'e');
        int i2 = Integer.parseInt(sob.a0('e', strSubstring, strSubstring));
        String strM0 = sob.m0(zob.q(strD0, ".", ""), '0');
        if (strM0.length() == 0) {
            strM0 = "0";
        }
        String str = zT ? "-" : "";
        if (i2 >= -4 && i2 < 16) {
            if (i2 < 0) {
                return ch0.j(str, "0.", zob.o((-i2) - 1, "0"), strM0);
            }
            int i3 = i2 + 1;
            return ch0.j(str, strM0.length() >= i3 ? strM0.substring(0, i3) : ch0.i(strM0, zob.o(i3 - strM0.length(), "0")), ".", strM0.length() > i3 ? strM0.substring(i3) : "0");
        }
        String strSubstring2 = strM0.substring(0, 1);
        String strSubstring3 = strM0.substring(1);
        String str2 = String.format(Locale.ROOT, "%+03d", Arrays.copyOf(new Object[]{Integer.valueOf(i2)}, 1));
        if (strSubstring3.length() == 0) {
            return ch0.j(str, strSubstring2, "e", str2);
        }
        StringBuilder sbO = ch0.o(str, strSubstring2, ".", strSubstring3, "e");
        sbO.append(str2);
        return sbO.toString();
    }

    public static boolean e(b bVar) {
        bVar.getClass();
        return rg6.d(frf.h(bVar), Boolean.TRUE);
    }

    public static boolean f(b bVar, b bVar2) {
        bVar.getClass();
        bVar2.getClass();
        boolean z = bVar instanceof JsonNull;
        boolean z2 = bVar2 instanceof JsonNull;
        if (z || z2) {
            return z && z2;
        }
        Boolean boolH = frf.h(bVar);
        Boolean boolH2 = frf.h(bVar2);
        if (boolH != null || boolH2 != null) {
            return (boolH == null || boolH2 == null || !boolH.equals(boolH2)) ? false : true;
        }
        Double dI = frf.i(bVar);
        Double dI2 = frf.i(bVar2);
        if (dI != null && dI2 != null) {
            return rg6.c(dI, dI2);
        }
        String strK = frf.k(bVar);
        String strK2 = frf.k(bVar2);
        if (strK == null || strK2 == null) {
            return false;
        }
        return strK.equals(strK2);
    }
}
