package defpackage;

import android.util.ArrayMap;
import java.util.Collections;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class h68 extends wm8 {
    public static h68 j() {
        return new h68(new TreeMap(wm8.b));
    }

    public static h68 k(s63 s63Var) {
        TreeMap treeMap = new TreeMap(wm8.b);
        for (ai0 ai0Var : s63Var.b()) {
            Set<r63> setE = s63Var.e(ai0Var);
            ArrayMap arrayMap = new ArrayMap();
            for (r63 r63Var : setE) {
                arrayMap.put(r63Var, s63Var.g(ai0Var, r63Var));
            }
            treeMap.put(ai0Var, arrayMap);
        }
        return new h68(treeMap);
    }

    public final void l(ai0 ai0Var, r63 r63Var, Object obj) {
        r63 r63Var2;
        TreeMap treeMap = this.a;
        Map map = (Map) treeMap.get(ai0Var);
        if (map == null) {
            ArrayMap arrayMap = new ArrayMap();
            treeMap.put(ai0Var, arrayMap);
            arrayMap.put(r63Var, obj);
            return;
        }
        r63 r63Var3 = (r63) Collections.min(map.keySet());
        if (Objects.equals(map.get(r63Var3), obj) || r63Var3 != (r63Var2 = r63.c) || r63Var != r63Var2) {
            map.put(r63Var, obj);
            return;
        }
        StringBuilder sb = new StringBuilder("Option values conflicts: ");
        sb.append(ai0Var.a);
        sb.append(", existing value (");
        sb.append(r63Var3);
        Object obj2 = map.get(r63Var3);
        sb.append(")=");
        sb.append(obj2);
        sb.append(", conflicting (");
        sb.append(r63Var);
        sb.append(")=");
        sb.append(obj);
        throw new IllegalArgumentException(sb.toString());
    }

    public final void n(ai0 ai0Var, Object obj) {
        l(ai0Var, r63.d, obj);
    }

    public final void q(ai0 ai0Var) {
        this.a.remove(ai0Var);
    }
}
