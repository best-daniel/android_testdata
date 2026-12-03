package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class gu2 {
    public static ArrayList a(cy2 cy2Var) {
        Object obj;
        f14 f14Var = cy2Var.e;
        if (f14Var == null) {
            return b(cy2Var);
        }
        ArrayList arrayList = f14Var.a;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        do {
            if (i2 >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i2);
            i2++;
        } while (!((e14) obj).a.equals(f14Var.b));
        e14 e14Var = (e14) obj;
        List listV = x40.v(new String[]{e14Var != null ? e14Var.b : null, fsd.c(cy2Var) ? "drawer" : null});
        ArrayList arrayList2 = new ArrayList(kv2.d(listV, 10));
        ArrayList arrayList3 = (ArrayList) listV;
        int size2 = arrayList3.size();
        while (i < size2) {
            Object obj2 = arrayList3.get(i);
            i++;
            arrayList2.add(new mq4((String) obj2));
        }
        List list = fg3.a;
        ArrayList arrayList4 = new ArrayList(kv2.d(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList4.add(new lq4((String) it.next()));
        }
        return jv2.e0(arrayList2, arrayList4);
    }

    public static ArrayList b(cy2 cy2Var) {
        Collection<mz2> collectionValues = cy2Var.i.values();
        ArrayList arrayList = new ArrayList();
        for (mz2 mz2Var : collectionValues) {
            String str = mz2Var.a;
            lz2 lz2Var = mz2Var.b;
            ov2.A(arrayList, x40.v(new String[]{str, lz2Var != null ? lz2Var.b : null}));
        }
        ArrayList arrayListE0 = jv2.e0(arrayList, kv2.o(cy2Var.j));
        qq4 qq4Var = h2b.c;
        ArrayList arrayList2 = new ArrayList(kv2.d(qq4Var, 10));
        x2 x2Var = new x2(qq4Var, 0);
        while (x2Var.hasNext()) {
            arrayList2.add(((h2b) x2Var.next()).a);
        }
        List listV0 = jv2.v0(jv2.z0(jv2.e0(arrayListE0, arrayList2)));
        ArrayList arrayList3 = new ArrayList(kv2.d(listV0, 10));
        Iterator it = listV0.iterator();
        while (it.hasNext()) {
            arrayList3.add(new lq4((String) it.next()));
        }
        return arrayList3;
    }

    public static String c(lka lkaVar, v8 v8Var) {
        String strD;
        if (lkaVar instanceof jka) {
            strD = ((jka) lkaVar).a.a;
        } else if (rg6.d(lkaVar, kka.a)) {
            strD = v8Var.d.d("login.user_id");
        } else {
            if (!rg6.d(lkaVar, ika.a)) {
                x21.d();
                return null;
            }
            strD = null;
        }
        if (strD != null) {
            return strD;
        }
        LinkedHashMap linkedHashMap = w10.g2;
        return null;
    }
}
