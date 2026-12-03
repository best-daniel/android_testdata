package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class b6e {
    public static b6e e;
    public final Object a = new Object();
    public final HashSet b = new HashSet();
    public k5e[] c = new k5e[5];
    public int d;

    public static synchronized b6e a() {
        b6e b6eVar;
        b6eVar = e;
        if (b6eVar == null) {
            b6eVar = new b6e();
            e = b6eVar;
        }
        return b6eVar;
    }

    public final k5e b(String str, String str2, String str3, ArrayList arrayList, ArrayList arrayList2) {
        k5e k5eVar;
        crf.c("missing metric name", !tpf.d(str));
        synchronized (this.a) {
            try {
                HashSet hashSet = this.b;
                if (hashSet.contains(str)) {
                    StringBuilder sb = new StringBuilder(str.length() + 32);
                    sb.append("Metric with name ");
                    sb.append(str);
                    sb.append(" already exists");
                    throw new IllegalStateException(sb.toString());
                }
                int i = this.d;
                int i2 = i + 1;
                k5e[] k5eVarArr = this.c;
                if (i2 == k5eVarArr.length) {
                    this.c = (k5e[]) Arrays.copyOf(k5eVarArr, k5eVarArr.length + 5);
                }
                k5eVar = new k5e(i, str, arrayList, arrayList2);
                this.c[i] = k5eVar;
                hashSet.add(str);
                this.d++;
            } catch (Throwable th) {
                throw th;
            }
        }
        return k5eVar;
    }
}
