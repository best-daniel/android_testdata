package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class gca {
    public final String a;
    public final String b;
    public final String c;
    public final List d;
    public final String e;

    public gca(String str, String str2, Map map, String str3) {
        str.getClass();
        str2.getClass();
        map.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry entry : map.entrySet()) {
            arrayList.add(new lr8(entry.getKey(), entry.getValue()));
        }
        List listM0 = jv2.m0(arrayList, kdf.d(new aaa(19), new aaa(20)));
        this.d = listM0;
        this.e = jv2.V(jv2.f0(listM0, new lr8("_language", this.c)), "&", ksb.p(this.b, "?"), null, new aaa(21), 28);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof gca)) {
            return false;
        }
        gca gcaVar = (gca) obj;
        return rg6.d(this.a, gcaVar.a) && this.e.equals(gcaVar.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + (this.a.hashCode() * 31);
    }
}
