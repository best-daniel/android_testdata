package defpackage;

import android.util.SparseArray;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ea9 {
    public static final SparseArray a = new SparseArray();
    public static final HashMap b;

    static {
        HashMap map = new HashMap();
        b = map;
        map.put(ba9.a, 0);
        map.put(ba9.b, 1);
        map.put(ba9.c, 2);
        for (ba9 ba9Var : map.keySet()) {
            a.append(((Integer) b.get(ba9Var)).intValue(), ba9Var);
        }
    }

    public static int a(ba9 ba9Var) {
        Integer num = (Integer) b.get(ba9Var);
        if (num != null) {
            return num.intValue();
        }
        lb8.y(ba9Var, "PriorityMapping is missing known Priority value ");
        return 0;
    }

    public static ba9 b(int i) {
        ba9 ba9Var = (ba9) a.get(i);
        if (ba9Var != null) {
            return ba9Var;
        }
        oq3.n(oe9.j(i, "Unknown Priority for value "));
        return null;
    }
}
