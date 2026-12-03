package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class dvb implements wwb {
    public final ArrayList a;

    public dvb(ArrayList arrayList) {
        this.a = arrayList;
    }

    @Override // defpackage.wwb
    public final String a() {
        return "bgm_library";
    }

    @Override // defpackage.wwb
    public final Map b() {
        ArrayList arrayList = this.a;
        ArrayList arrayList2 = new ArrayList(kv2.d(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            arrayList2.add(((vr0) obj).a());
        }
        Map mapSingletonMap = Collections.singletonMap("tracks", new cp6(arrayList2));
        mapSingletonMap.getClass();
        return mapSingletonMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof dvb) && this.a.equals(((dvb) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "BgmLibrary(tracks=" + this.a + ")";
    }
}
