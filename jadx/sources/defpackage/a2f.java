package defpackage;

import android.text.Spanned;
import androidx.compose.ui.Modifier;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlinx.serialization.internal.InlineClassDescriptor;
import kotlinx.serialization.json.b;
import kotlinx.serialization.json.c;
import kotlinx.serialization.json.d;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a2f {
    public static wr6 a(c9c c9cVar, boolean z) {
        b9c b9cVar;
        if (!(c9cVar instanceof b9c)) {
            if (c9cVar instanceof a9c) {
                return z ? new wr6(1.0d, 1.0d, 1.0d, ((a9c) c9cVar).a) : new wr6(0.0d, 0.0d, 0.0d, ((a9c) c9cVar).a);
            }
            x21.d();
            return null;
        }
        b9c b9cVar2 = (b9c) c9cVar;
        if (z && (b9cVar = b9cVar2.e) != null) {
            b9cVar2 = b9cVar;
        }
        return new wr6(b9cVar2.a, b9cVar2.b, b9cVar2.c, b9cVar2.d);
    }

    public static final Modifier b(Modifier modifier, d55 d55Var) {
        return modifier.e(new e55(d55Var));
    }

    public static int c(int i, int i2, boolean z) {
        int i3 = z ? ((i2 - i) + 360) % 360 : (i2 + i) % 360;
        if (s9f.n(2, "CameraOrientationUtil")) {
            StringBuilder sbN = ch0.n("getRelativeImageRotation: destRotationDegrees=", i, ", sourceRotationDegrees=", i2, ", isOppositeFacing=");
            sbN.append(z);
            sbN.append(", result=");
            sbN.append(i3);
            s9f.g("CameraOrientationUtil", sbN.toString());
        }
        return i3;
    }

    public static final boolean d(Spanned spanned, Class cls) {
        return spanned.nextSpanTransition(-1, spanned.length(), cls) != spanned.length();
    }

    public static boolean e(vr6 vr6Var, wr6 wr6Var) {
        wr6Var.getClass();
        wr6 wr6Var2 = vr6Var.a;
        double d = wr6Var2.d;
        if (d < 0.6d || !xr6.m.a(Double.valueOf(vr6Var.b.d))) {
            return false;
        }
        double d2 = 1.0d - d;
        wr6 wr6Var3 = new wr6((wr6Var2.a * d) + (wr6Var.a * d2), (wr6Var.b * d2) + (wr6Var2.b * d), (d2 * wr6Var.c) + (wr6Var2.c * d), 1.0d);
        wr6 wr6VarB = vr6Var.e.b(wr6Var3);
        wr6 wr6VarB2 = vr6Var.f.b(wr6Var3);
        wr6 wr6VarB3 = vr6Var.g.b(wr6Var3);
        return d2f.b(wr6VarB, wr6Var3) >= 4.5d && d2f.b(wr6VarB2, wr6Var3) >= 3.0d && d2f.b(vr6Var.h.b(wr6VarB3), wr6VarB3) >= 4.5d;
    }

    public static Double f(c cVar, String str) {
        b bVar = cVar != null ? (b) cVar.get(str) : null;
        d dVar = bVar instanceof d ? (d) bVar : null;
        if (dVar != null) {
            if (dVar.c()) {
                dVar = null;
            }
            if (dVar != null) {
                InlineClassDescriptor inlineClassDescriptor = tn6.a;
                return yob.h(dVar.a());
            }
        }
        return null;
    }

    public static vr6 g(Map map, g9c g9cVar, boolean z) {
        wr6 wr6VarH;
        wr6 wr6VarH2;
        wr6 wr6VarH3;
        wr6 wr6VarH4;
        wr6 wr6VarH5;
        wr6 wr6VarH6;
        wr6 wr6VarH7;
        wr6 wr6VarH8;
        wr6 wr6VarH9 = h(map, g9cVar, z, "card.background");
        if (wr6VarH9 == null || (wr6VarH = h(map, g9cVar, z, "dim")) == null || (wr6VarH2 = h(map, g9cVar, z, "icon.tile")) == null || (wr6VarH3 = h(map, g9cVar, z, "icon.tint")) == null || (wr6VarH4 = h(map, g9cVar, z, "colors.text_primary")) == null || (wr6VarH5 = h(map, g9cVar, z, "colors.text_secondary")) == null || (wr6VarH6 = h(map, g9cVar, z, "colors.accent")) == null || (wr6VarH7 = h(map, g9cVar, z, "colors.text_inverse")) == null || (wr6VarH8 = h(map, g9cVar, z, "colors.code_box")) == null) {
            return null;
        }
        return new vr6(wr6VarH9, wr6VarH, wr6VarH2, wr6VarH3, wr6VarH4, wr6VarH5, wr6VarH6, wr6VarH7, wr6VarH8);
    }

    public static final wr6 h(Map map, g9c g9cVar, boolean z, String str) {
        String str2 = (String) jq7.e(str, map);
        c9c c9cVarN = zob.t(str2, "@", false) ? (c9c) g9cVar.a.get(str2.substring(1)) : xbf.n(str2);
        if (c9cVarN == null) {
            return null;
        }
        ut2 ut2Var = xr6.k;
        return a(c9cVarN, z);
    }

    public static final r28 i(y28 y28Var, c cVar, String str) {
        LinkedHashMap linkedHashMap = y28Var.a;
        ut2 ut2Var = xr6.k;
        String strK = k(cVar, str);
        if (strK == null) {
            strK = (String) jq7.e(str, xr6.o);
        }
        return (r28) linkedHashMap.get(strK);
    }

    public static int j(int i) {
        if (i == 0) {
            return 0;
        }
        if (i == 1) {
            return 90;
        }
        if (i == 2) {
            return 180;
        }
        if (i == 3) {
            return 270;
        }
        oq3.n(oe9.j(i, "Unsupported surface rotation: "));
        return 0;
    }

    public static String k(c cVar, String str) {
        b bVar = cVar != null ? (b) cVar.get(str) : null;
        d dVar = bVar instanceof d ? (d) bVar : null;
        if (dVar != null) {
            if (!dVar.c()) {
                dVar = null;
            }
            if (dVar != null) {
                return dVar.a();
            }
        }
        return null;
    }
}
