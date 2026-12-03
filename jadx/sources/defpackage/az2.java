package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class az2 {
    public final void a(LinkedHashSet linkedHashSet) {
        if ((this instanceof xy2) || (this instanceof zy2)) {
            return;
        }
        if (this instanceof yy2) {
            ((yy2) this).a.a(linkedHashSet);
            return;
        }
        if (this instanceof ry2) {
            ry2 ry2Var = (ry2) this;
            linkedHashSet.add(ry2Var.a);
            ry2Var.b.a(linkedHashSet);
            ry2Var.c.a(linkedHashSet);
            return;
        }
        if (this instanceof sy2) {
            sy2 sy2Var = (sy2) this;
            sy2Var.a.a(linkedHashSet);
            sy2Var.b.a(linkedHashSet);
            sy2Var.c.a(linkedHashSet);
            return;
        }
        if (!(this instanceof ty2)) {
            x21.d();
            return;
        }
        ArrayList arrayList = ((ty2) this).a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            wy2 wy2Var = (wy2) obj;
            if (wy2Var instanceof uy2) {
                ((uy2) wy2Var).a.a(linkedHashSet);
            }
        }
    }

    public final void b(LinkedHashSet linkedHashSet) {
        if (this instanceof xy2) {
            return;
        }
        int i = 0;
        if (this instanceof zy2) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = ((zy2) this).a;
            int size = arrayList2.size();
            while (i < size) {
                Object obj = arrayList2.get(i);
                i++;
                lv8 lv8Var = (lv8) obj;
                if (lv8Var instanceof fv8) {
                    ((fv8) lv8Var).a.b(linkedHashSet);
                    break;
                }
                arrayList.add(lv8Var);
            }
            if (arrayList.isEmpty()) {
                return;
            }
            linkedHashSet.add(arrayList);
            return;
        }
        if (this instanceof yy2) {
            ((yy2) this).a.b(linkedHashSet);
            return;
        }
        if (this instanceof ry2) {
            ry2 ry2Var = (ry2) this;
            ry2Var.b.b(linkedHashSet);
            ry2Var.c.b(linkedHashSet);
            return;
        }
        if (this instanceof sy2) {
            sy2 sy2Var = (sy2) this;
            sy2Var.a.b(linkedHashSet);
            sy2Var.b.b(linkedHashSet);
            sy2Var.c.b(linkedHashSet);
            return;
        }
        if (!(this instanceof ty2)) {
            x21.d();
            return;
        }
        ArrayList arrayList3 = ((ty2) this).a;
        int size2 = arrayList3.size();
        while (i < size2) {
            Object obj2 = arrayList3.get(i);
            i++;
            wy2 wy2Var = (wy2) obj2;
            if (wy2Var instanceof uy2) {
                ((uy2) wy2Var).a.b(linkedHashSet);
            }
        }
    }
}
