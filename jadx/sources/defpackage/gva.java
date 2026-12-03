package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class gva implements SerialDescriptor, j61 {
    public final String a;
    public final twe b;
    public final int c;
    public final List d;
    public final HashSet e;
    public final String[] f;
    public final SerialDescriptor[] g;
    public final List[] h;
    public final boolean[] i;
    public final Map j;
    public final SerialDescriptor[] k;
    public final xub l;

    public gva(String str, twe tweVar, int i, List list, ns2 ns2Var) {
        this.a = str;
        this.b = tweVar;
        this.c = i;
        this.d = ns2Var.b;
        ArrayList arrayList = ns2Var.c;
        this.e = jv2.t0(arrayList);
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        this.f = strArr;
        this.g = qcf.b(ns2Var.e);
        this.h = (List[]) ns2Var.f.toArray(new List[0]);
        this.i = jv2.p0(ns2Var.g);
        strArr.getClass();
        z40 z40Var = new z40(new b1(strArr, 11), 2);
        ArrayList arrayList2 = new ArrayList(kv2.d(z40Var, 10));
        Iterator it = z40Var.iterator();
        while (true) {
            ne4 ne4Var = (ne4) it;
            if (!ne4Var.b.hasNext()) {
                this.j = jq7.o(arrayList2);
                this.k = qcf.b(list);
                this.l = new xub(new eda(this, 7));
                return;
            }
            j76 j76Var = (j76) ne4Var.next();
            arrayList2.add(new lr8(j76Var.b, Integer.valueOf(j76Var.a)));
        }
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final twe a() {
        return this.b;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final String b() {
        return this.a;
    }

    @Override // defpackage.j61
    public final Set c() {
        return this.e;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final int e(String str) {
        str.getClass();
        Integer num = (Integer) this.j.get(str);
        if (num != null) {
            return num.intValue();
        }
        return -3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof gva) {
            SerialDescriptor serialDescriptor = (SerialDescriptor) obj;
            if (this.a.equals(serialDescriptor.b()) && Arrays.equals(this.k, ((gva) obj).k)) {
                int iF = serialDescriptor.f();
                int i = this.c;
                if (i == iF) {
                    for (int i2 = 0; i2 < i; i2++) {
                        SerialDescriptor[] serialDescriptorArr = this.g;
                        if (rg6.d(serialDescriptorArr[i2].b(), serialDescriptor.i(i2).b()) && rg6.d(serialDescriptorArr[i2].a(), serialDescriptor.i(i2).a())) {
                        }
                    }
                    return true;
                }
            }
        }
        return false;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final int f() {
        return this.c;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final String g(int i) {
        return this.f[i];
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final List getAnnotations() {
        return this.d;
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final List h(int i) {
        return this.h[i];
    }

    public final int hashCode() {
        return ((Number) this.l.getValue()).intValue();
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final SerialDescriptor i(int i) {
        return this.g[i];
    }

    @Override // kotlinx.serialization.descriptors.SerialDescriptor
    public final boolean j(int i) {
        return this.i[i];
    }

    public final String toString() {
        return bqf.i(this);
    }
}
