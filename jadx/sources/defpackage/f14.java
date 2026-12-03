package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class f14 {
    public static final Set h = x40.O(new String[]{"accessibility_label", "icon_asset", "id", "route"});
    public final ArrayList a;
    public final String b;
    public final boolean c;
    public final List d;
    public final boolean e;
    public final LinkedHashSet f;
    public final LinkedHashSet g;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v10, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r9v8, types: [bn4] */
    /* JADX WARN: Type inference failed for: r9v9, types: [java.lang.Iterable] */
    public f14(ArrayList arrayList, String str, boolean z, List list, boolean z2) {
        ?? arrayList2;
        this.a = arrayList;
        this.b = str;
        this.c = z;
        this.d = list;
        this.e = z2;
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            e14 e14Var = (e14) obj;
            if (e14Var.g || (!this.c && e14Var.h)) {
                arrayList3.add(obj);
            }
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int size2 = arrayList3.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj2 = arrayList3.get(i3);
            i3++;
            linkedHashSet.add(((e14) obj2).a);
        }
        this.f = linkedHashSet;
        ArrayList arrayList4 = this.a;
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        int size3 = arrayList4.size();
        while (i < size3) {
            Object obj3 = arrayList4.get(i);
            i++;
            az2 az2Var = ((e14) obj3).i;
            if (az2Var != null) {
                LinkedHashSet linkedHashSet3 = new LinkedHashSet();
                az2Var.b(linkedHashSet3);
                arrayList2 = new ArrayList();
                Iterator it = linkedHashSet3.iterator();
                while (it.hasNext()) {
                    Object objP = jv2.P((List) it.next());
                    hv8 hv8Var = objP instanceof hv8 ? (hv8) objP : null;
                    String str2 = hv8Var != null ? hv8Var.a : null;
                    if (str2 != null) {
                        arrayList2.add(str2);
                    }
                }
            } else {
                arrayList2 = bn4.a;
            }
            ov2.A(linkedHashSet2, arrayList2);
        }
        this.g = linkedHashSet2;
    }
}
