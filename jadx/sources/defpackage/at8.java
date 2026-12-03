package defpackage;

import java.util.Date;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class at8 extends mv6 implements bb5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ kt8 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ at8(kt8 kt8Var, int i) {
        super(2);
        this.a = i;
        this.b = kt8Var;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        iic iicVar = iic.a;
        kt8 kt8Var = this.b;
        switch (i) {
            case 0:
                Map map = (Map) obj;
                Map map2 = (Map) obj2;
                map.getClass();
                map2.getClass();
                if (!map.equals(map2)) {
                    LinkedHashSet linkedHashSetG = q2b.g(map.keySet(), map2.keySet());
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    for (Object obj3 : linkedHashSetG) {
                        if (!rg6.d(map.get(obj3), map2.get(obj3))) {
                            Object obj4 = map.get(obj3);
                            if (obj4 == null) {
                                obj4 = "";
                            }
                            linkedHashMap.put(obj3, obj4);
                        }
                    }
                    if (!linkedHashMap.isEmpty()) {
                        kt8Var.d.p(new lt8(kt8Var, linkedHashMap, map2), kt8Var.c);
                    }
                }
                break;
            case 1:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                if (zBooleanValue != ((Boolean) obj2).booleanValue()) {
                    kt8Var.d.p(new mt8(kt8Var), kt8Var.c);
                    if (zBooleanValue) {
                        kt8Var.q.h(Long.valueOf(new Date().getTime()), kt8.x[11]);
                    }
                }
                break;
            case 2:
                if (!rg6.d((String) obj, (String) obj2)) {
                    kt8Var.d.p(new ot8(kt8Var), kt8Var.c);
                }
                break;
            case 3:
                if (!rg6.d((String) obj, (String) obj2)) {
                    kt8Var.d.p(new pt8(kt8Var), kt8Var.c);
                }
                break;
            case 4:
                if (!rg6.d((xt8) obj, (xt8) obj2)) {
                    kt8Var.d.p(new qt8(kt8Var), kt8Var.c);
                }
                break;
            default:
                zs8 zs8Var = (zs8) obj;
                zs8 zs8Var2 = (zs8) obj2;
                zs8Var.getClass();
                zs8Var2.getClass();
                if (zs8Var != zs8Var2) {
                    kt8Var.d.p(new rt8(kt8Var, zs8Var, zs8Var2), kt8Var.c);
                }
                break;
        }
        return iicVar;
    }
}
