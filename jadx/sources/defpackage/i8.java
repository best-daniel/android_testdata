package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlinx.serialization.KSerializer;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class i8 {
    public static j8 a(k8 k8Var) {
        String strConcat;
        k8Var.getClass();
        String str = k8Var.a;
        Long l = k8Var.b;
        int i = k8Var.c;
        u7 u7Var = k8Var.d;
        if (u7Var instanceof s7) {
            strConcat = "flow:".concat(((s7) u7Var).a);
        } else {
            if (!u7Var.equals(t7.a)) {
                x21.d();
                return null;
            }
            strConcat = "session";
        }
        ij8 ij8Var = jj8.Companion;
        gj8 gj8Var = k8Var.e;
        ij8Var.getClass();
        String str2 = gj8Var.a;
        boolean z = gj8Var.b;
        String str3 = gj8Var.c;
        String str4 = gj8Var.d;
        boolean z2 = gj8Var.e;
        boolean z3 = gj8Var.f;
        String str5 = gj8Var.g;
        String str6 = gj8Var.h;
        String str7 = gj8Var.i;
        boolean z4 = gj8Var.j;
        String str8 = gj8Var.k;
        String str9 = gj8Var.l;
        boolean z5 = gj8Var.m;
        boolean z6 = gj8Var.n;
        boolean z7 = gj8Var.o;
        boolean z8 = gj8Var.p;
        boolean z9 = gj8Var.q;
        boolean z10 = gj8Var.s;
        boolean z11 = gj8Var.t;
        String str10 = gj8Var.u;
        List list = gj8Var.v;
        ArrayList arrayList = new ArrayList(kv2.d(list, 10));
        for (Iterator it = list.iterator(); it.hasNext(); it = it) {
            arrayList.add(new y88((String) it.next()));
        }
        return new j8(str, l, i, strConcat, new jj8(str2, z, str3, str4, z2, z3, str5, str6, str7, z4, str8, str9, z5, z6, z7, z8, z9, z10, z11, str10, arrayList), k8Var.f, k8Var.g);
    }

    public final KSerializer serializer() {
        return h8.a;
    }
}
