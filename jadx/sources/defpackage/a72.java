package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class a72 implements js7 {
    public final /* synthetic */ double a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ p52 c;
    public final /* synthetic */ List d;

    public a72(double d, boolean z, p52 p52Var, List list) {
        this.a = d;
        this.b = z;
        this.c = p52Var;
        this.d = list;
    }

    @Override // defpackage.js7
    public final ks7 d(ls7 ls7Var, List list, long j) {
        Integer numValueOf;
        boolean z = this.c.g;
        list.getClass();
        int iH = bd3.h(j);
        int iC = (int) (this.a * ((double) ls7Var.c()));
        int size = list.size();
        Iterator it = list.iterator();
        if (it.hasNext()) {
            numValueOf = Integer.valueOf(((fs7) it.next()).u(Integer.MAX_VALUE));
            while (it.hasNext()) {
                Integer numValueOf2 = Integer.valueOf(((fs7) it.next()).u(Integer.MAX_VALUE));
                if (numValueOf.compareTo(numValueOf2) < 0) {
                    numValueOf = numValueOf2;
                }
            }
        } else {
            numValueOf = null;
        }
        int iIntValue = numValueOf != null ? numValueOf.intValue() : 0;
        int i = size - 1;
        int i2 = iC * i;
        int i3 = (iH - i2) / (size < 1 ? 1 : size);
        if (i3 < 0) {
            i3 = 0;
        }
        boolean z2 = this.b && size > 0 && iIntValue <= i3;
        if (!z2 || !z) {
            if (z2) {
                iIntValue = i3;
            } else {
                iIntValue = z ? Math.min(iIntValue, iH) : iH;
            }
        }
        ArrayList arrayList = new ArrayList(kv2.d(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            fs7 fs7Var = (fs7) it2.next();
            if (iIntValue < 0) {
                q86.a("width must be >= 0");
            }
            boolean z3 = z2;
            arrayList.add(fs7Var.z(dd3.h(iIntValue, iIntValue, 0, Integer.MAX_VALUE)));
            z2 = z3;
        }
        boolean z4 = z2;
        cn4 cn4Var = cn4.a;
        if (!z4) {
            int size2 = arrayList.size();
            int i4 = 0;
            int i5 = 0;
            while (i5 < size2) {
                Object obj = arrayList.get(i5);
                i5++;
                i4 += ((p09) obj).b;
            }
            return ls7Var.w(iIntValue, ((i >= 0 ? i : 0) * iC) + i4, cn4Var, new lv1(this.d, arrayList, iC, 2));
        }
        if (z) {
            iH = (size * iIntValue) + i2;
        }
        Iterator it3 = arrayList.iterator();
        if (!it3.hasNext()) {
            g8a.t();
            return null;
        }
        int i6 = ((p09) it3.next()).b;
        while (it3.hasNext()) {
            int i7 = ((p09) it3.next()).b;
            if (i6 < i7) {
                i6 = i7;
            }
        }
        return ls7Var.w(iH, i6, cn4Var, new jx1(arrayList, iIntValue, iC, 1));
    }
}
