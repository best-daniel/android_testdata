package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class hha {
    public final LinkedHashMap a;
    public final ArrayList b;

    public hha(LinkedHashMap linkedHashMap, ArrayList arrayList) {
        this.a = linkedHashMap;
        this.b = arrayList;
    }

    public final ArrayList a(String str) {
        Collection collection = (List) this.a.get(str);
        if (collection == null) {
            collection = bn4.a;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.b;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            gha ghaVar = (gha) obj;
            ov2.A(arrayList, jv2.e0(kv2.m(ghaVar.a), ghaVar.b));
        }
        return jv2.e0(collection, arrayList);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hha)) {
            return false;
        }
        hha hhaVar = (hha) obj;
        return this.a.equals(hhaVar.a) && this.b.equals(hhaVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ScreenStackLayout(tabRuns=" + this.a + ", groups=" + this.b + ")";
    }
}
