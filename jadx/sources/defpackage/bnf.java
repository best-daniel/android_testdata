package defpackage;

import android.view.View;
import java.util.ArrayList;
import java.util.Map;
import kotlinx.serialization.json.d;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class bnf {
    public static final oa4 a = new oa4();

    public static d a(boolean z) {
        return tn6.a(Boolean.valueOf(z));
    }

    public static Boolean b(String str, Map map) {
        String strA;
        Object obj = map.get(str);
        d dVar = obj instanceof d ? (d) obj : null;
        if (dVar != null) {
            if (dVar.c()) {
                dVar = null;
            }
            if (dVar != null && (strA = dVar.a()) != null) {
                return sob.h0(strA);
            }
        }
        return null;
    }

    public static nk8 c(nk8 nk8Var, u7 u7Var, ArrayList arrayList, boolean z) {
        nk8Var.getClass();
        boolean zD = rg6.d(u7Var, new s7("suspended"));
        nk8 nk8Var2 = nk8.SUSPENDED;
        if (zD) {
            return nk8Var2;
        }
        dy6 dy6Var = nk8.b;
        int i = 0;
        if (nk8Var == nk8Var2) {
            if (u7Var instanceof s7) {
                dy6Var.getClass();
                return c(nk8.c, u7Var, arrayList, false);
            }
        } else if (!z) {
            if (nk8Var == nk8.REGION_CLOSED && rg6.d(u7Var, new s7("guide"))) {
                return nk8.LOCATION_ACCESS;
            }
            ArrayList arrayList2 = new ArrayList(arrayList);
            s7 s7Var = u7Var instanceof s7 ? (s7) u7Var : null;
            if (s7Var != null) {
                String str = s7Var.a;
                dy6Var.getClass();
                nk8 nk8VarG = dy6.g(str);
                if (nk8VarG != null) {
                    arrayList2.add(nk8VarG);
                }
            }
            int size = arrayList2.size();
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                nk8 nk8Var3 = (nk8) obj;
                if (nk8Var3.ordinal() > nk8Var.ordinal()) {
                    nk8Var = nk8Var3;
                }
            }
            return nk8Var;
        }
        return nk8Var;
    }

    public static final View d(r14 r14Var) {
        if (!((t08) r14Var).a.B1) {
            o86.b("Cannot get View because the Modifier node is not currently attached.");
        }
        return (View) ow6.a(anf.j(r14Var));
    }

    public static String e(String str, Map map) {
        Object obj = map.get(str);
        d dVar = obj instanceof d ? (d) obj : null;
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

    public static byte f(Boolean bool) {
        if (bool != null) {
            return !bool.booleanValue() ? (byte) 0 : (byte) 1;
        }
        return (byte) -1;
    }

    public static Boolean g(byte b) {
        if (b == 0) {
            return Boolean.FALSE;
        }
        if (b != 1) {
            return null;
        }
        return Boolean.TRUE;
    }
}
