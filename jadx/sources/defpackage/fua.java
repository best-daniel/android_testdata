package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class fua {
    public static final Comparator[] a;
    public static final zta b;

    static {
        Comparator[] comparatorArr = new Comparator[2];
        int i = 0;
        while (i < 2) {
            comparatorArr[i] = new rd0(new rd0(i == 0 ? p55.e : p55.c), 8);
            i++;
        }
        a = comparatorArr;
        b = zta.D1;
    }

    public static final void a(vta vtaVar, ArrayList arrayList, fi fiVar, fi fiVar2, o58 o58Var) {
        qta qtaVar = vtaVar.d;
        Object objG = qtaVar.a.g(aua.n);
        if (objG == null) {
            objG = Boolean.FALSE;
        }
        boolean zBooleanValue = ((Boolean) objG).booleanValue();
        if ((zBooleanValue || ((Boolean) fiVar2.invoke(vtaVar)).booleanValue()) && ((Boolean) fiVar.invoke(vtaVar)).booleanValue()) {
            arrayList.add(vtaVar);
        }
        if (zBooleanValue) {
            o58Var.i(vtaVar.f, b(vtaVar, fiVar, fiVar2, vta.j(7, vtaVar)));
            return;
        }
        List listJ = vta.j(7, vtaVar);
        int size = listJ.size();
        for (int i = 0; i < size; i++) {
            a((vta) listJ.get(i), arrayList, fiVar, fiVar2, o58Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00d5  */
    public static final ArrayList b(vta vtaVar, fi fiVar, fi fiVar2, List list) {
        int i;
        o58 o58Var = oa6.a;
        o58 o58Var2 = new o58();
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            a((vta) list.get(i2), arrayList, fiVar, fiVar2, o58Var2);
        }
        int i3 = 1;
        char c = vtaVar.c.N1 == vv6.b ? (char) 1 : (char) 0;
        ArrayList arrayList2 = new ArrayList(arrayList.size() / 2);
        int size2 = arrayList.size() - 1;
        if (size2 >= 0) {
            int i4 = 0;
            while (true) {
                vta vtaVar2 = (vta) arrayList.get(i4);
                if (i4 == 0) {
                    i = i3;
                    arrayList2.add(new lr8(vtaVar2.h(), kv2.p(vtaVar2)));
                    break;
                }
                float f = vtaVar2.h().b;
                float f2 = vtaVar2.h().d;
                int i5 = f >= f2 ? i3 : 0;
                int size3 = arrayList2.size() - i3;
                if (size3 >= 0) {
                    int i6 = 0;
                    while (true) {
                        fn9 fn9Var = (fn9) ((lr8) arrayList2.get(i6)).a;
                        float f3 = fn9Var.b;
                        i = i3;
                        float f4 = fn9Var.d;
                        int i7 = f3 >= f4 ? i : 0;
                        if (i5 == 0 && i7 == 0 && Math.max(f, f3) < Math.min(f2, f4)) {
                            arrayList2.set(i6, new lr8(new fn9(Math.max(fn9Var.a, 0.0f), Math.max(fn9Var.b, f), Math.min(fn9Var.c, Float.POSITIVE_INFINITY), Math.min(f4, f2)), ((lr8) arrayList2.get(i6)).b));
                            ((List) ((lr8) arrayList2.get(i6)).b).add(vtaVar2);
                            break;
                        }
                        if (i6 != size3) {
                            i6++;
                            i3 = i;
                        }
                    }
                } else {
                    i = i3;
                }
                arrayList2.add(new lr8(vtaVar2.h(), kv2.p(vtaVar2)));
                break;
                if (i4 == size2) {
                    break;
                }
                i4++;
                i3 = i;
            }
        }
        nv2.y(arrayList2, p55.f);
        ArrayList arrayList3 = new ArrayList();
        Comparator comparator = a[c ^ 1];
        int size4 = arrayList2.size();
        for (int i8 = 0; i8 < size4; i8++) {
            lr8 lr8Var = (lr8) arrayList2.get(i8);
            nv2.y((List) lr8Var.b, comparator);
            arrayList3.addAll((Collection) lr8Var.b);
        }
        nv2.y(arrayList3, new vx2(b, 4));
        int size5 = 0;
        while (size5 <= arrayList3.size() - 1) {
            List list2 = (List) o58Var2.b(((vta) arrayList3.get(size5)).f);
            if (list2 != null) {
                if (((Boolean) fiVar2.invoke(arrayList3.get(size5))).booleanValue()) {
                    size5++;
                } else {
                    arrayList3.remove(size5);
                }
                arrayList3.addAll(size5, list2);
                size5 += list2.size();
            } else {
                size5++;
            }
        }
        return arrayList3;
    }
}
