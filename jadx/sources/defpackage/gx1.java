package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class gx1 implements e48 {
    public final /* synthetic */ float a;
    public final /* synthetic */ ds0 b;

    public gx1(float f, ds0 ds0Var) {
        this.a = f;
        this.b = ds0Var;
    }

    @Override // defpackage.e48
    public final ks7 a(ls7 ls7Var, ArrayList arrayList, long j) {
        Integer num;
        List list = (List) arrayList.get(0);
        List<fs7> list2 = (List) arrayList.get(1);
        List list3 = (List) arrayList.get(2);
        long jA = bd3.a(j, 0, 0, 0, 0, 10);
        ArrayList arrayList2 = new ArrayList(kv2.d(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList2.add(((fs7) it.next()).z(jA));
        }
        ArrayList arrayList3 = new ArrayList(kv2.d(list3, 10));
        Iterator it2 = list3.iterator();
        while (it2.hasNext()) {
            arrayList3.add(((fs7) it2.next()).z(jA));
        }
        ArrayList arrayListE0 = jv2.e0(arrayList2, arrayList3);
        Iterator it3 = arrayListE0.iterator();
        if (it3.hasNext()) {
            Integer numValueOf = Integer.valueOf(((p09) it3.next()).a);
            while (it3.hasNext()) {
                Integer numValueOf2 = Integer.valueOf(((p09) it3.next()).a);
                if (numValueOf.compareTo(numValueOf2) < 0) {
                    numValueOf = numValueOf2;
                }
            }
            num = numValueOf;
        } else {
            num = null;
        }
        int iD = pj1.d(num != null ? num.intValue() : 0, bd3.j(j), bd3.h(j));
        Iterator it4 = jv2.n0(arrayListE0, list.size()).iterator();
        int i = 0;
        while (it4.hasNext()) {
            i += ((p09) it4.next()).b;
        }
        ArrayList arrayList4 = new ArrayList(kv2.d(list2, 10));
        for (fs7 fs7Var : list2) {
            if (!((iD >= 0) & (i >= 0))) {
                q86.a("width and height must be >= 0");
            }
            arrayList4.add(fs7Var.z(dd3.h(iD, iD, i, i)));
        }
        int iZ0 = ls7Var.z0(this.a);
        int size = arrayListE0.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayListE0.get(i3);
            i3++;
            i2 += ((p09) obj).b;
        }
        int size2 = arrayListE0.size() - 1;
        return ls7Var.w(iD, pj1.d(((size2 >= 0 ? size2 : 0) * iZ0) + i2, bd3.i(j), bd3.g(j)), cn4.a, new ny0(arrayListE0, this.b, iD, ls7Var, iZ0, arrayList4));
    }
}
