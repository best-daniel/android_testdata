package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public interface e48 {
    ks7 a(ls7 ls7Var, ArrayList arrayList, long j);

    default int b(ig6 ig6Var, ArrayList arrayList, int i) {
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            List list = (List) arrayList.get(i2);
            ArrayList arrayList3 = new ArrayList(list.size());
            int size2 = list.size();
            for (int i3 = 0; i3 < size2; i3++) {
                arrayList3.add(new tt3((fs7) list.get(i3), jg6.a, ng6.a, 0));
            }
            arrayList2.add(arrayList3);
        }
        return a(new xg6(ig6Var, ig6Var.getLayoutDirection()), arrayList2, dd3.b(0, 0, 0, i, 7)).getWidth();
    }

    default int c(ig6 ig6Var, ArrayList arrayList, int i) {
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            List list = (List) arrayList.get(i2);
            ArrayList arrayList3 = new ArrayList(list.size());
            int size2 = list.size();
            for (int i3 = 0; i3 < size2; i3++) {
                arrayList3.add(new tt3((fs7) list.get(i3), jg6.a, ng6.b, 0));
            }
            arrayList2.add(arrayList3);
        }
        return a(new xg6(ig6Var, ig6Var.getLayoutDirection()), arrayList2, dd3.b(0, i, 0, 0, 13)).getHeight();
    }

    default int d(ig6 ig6Var, ArrayList arrayList, int i) {
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            List list = (List) arrayList.get(i2);
            ArrayList arrayList3 = new ArrayList(list.size());
            int size2 = list.size();
            for (int i3 = 0; i3 < size2; i3++) {
                arrayList3.add(new tt3((fs7) list.get(i3), jg6.b, ng6.b, 0));
            }
            arrayList2.add(arrayList3);
        }
        return a(new xg6(ig6Var, ig6Var.getLayoutDirection()), arrayList2, dd3.b(0, i, 0, 0, 13)).getHeight();
    }

    default int e(ig6 ig6Var, ArrayList arrayList, int i) {
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            List list = (List) arrayList.get(i2);
            ArrayList arrayList3 = new ArrayList(list.size());
            int size2 = list.size();
            for (int i3 = 0; i3 < size2; i3++) {
                arrayList3.add(new tt3((fs7) list.get(i3), jg6.b, ng6.a, 0));
            }
            arrayList2.add(arrayList3);
        }
        return a(new xg6(ig6Var, ig6Var.getLayoutDirection()), arrayList2, dd3.b(0, 0, 0, i, 7)).getWidth();
    }
}
