package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class efe {
    public final boolean a;
    public final List b;
    public final Collection c;
    public final Collection d;
    public final int e;
    public final kfe f;
    public final boolean g;
    public final boolean h;

    public efe(List list, Collection collection, Collection collection2, kfe kfeVar, boolean z, boolean z2, boolean z3, int i) {
        this.b = list;
        crf.l(collection, "drainedSubstreams");
        this.c = collection;
        this.f = kfeVar;
        this.d = collection2;
        this.g = z;
        this.a = z2;
        this.h = z3;
        this.e = i;
        crf.o("passThrough should imply buffer is null", !z2 || list == null);
        crf.o("passThrough should imply winningSubstream != null", (z2 && kfeVar == null) ? false : true);
        crf.o("passThrough should imply winningSubstream is drained", !z2 || (collection.size() == 1 && collection.contains(kfeVar)) || (collection.size() == 0 && kfeVar.b));
        crf.o("cancelled should imply committed", (z && kfeVar == null) ? false : true);
    }

    public final efe a(kfe kfeVar) {
        List list;
        crf.o("Already passThrough", !this.a);
        boolean z = kfeVar.b;
        Collection collectionUnmodifiableCollection = this.c;
        if (!z) {
            if (collectionUnmodifiableCollection.isEmpty()) {
                collectionUnmodifiableCollection = Collections.singletonList(kfeVar);
            } else {
                ArrayList arrayList = new ArrayList(collectionUnmodifiableCollection);
                arrayList.add(kfeVar);
                collectionUnmodifiableCollection = Collections.unmodifiableCollection(arrayList);
            }
        }
        Collection collection = collectionUnmodifiableCollection;
        kfe kfeVar2 = this.f;
        boolean z2 = kfeVar2 != null;
        if (z2) {
            crf.o("Another RPC attempt has already committed", kfeVar2 == kfeVar);
            list = null;
        } else {
            list = this.b;
        }
        return new efe(list, collection, this.d, kfeVar2, this.g, z2, this.h, this.e);
    }

    public final efe b(kfe kfeVar) {
        Collection collectionUnmodifiableCollection;
        boolean z = this.h;
        crf.o("hedging frozen", !z);
        kfe kfeVar2 = this.f;
        crf.o("already committed", kfeVar2 == null);
        Collection collection = this.d;
        if (collection == null) {
            collectionUnmodifiableCollection = Collections.singleton(kfeVar);
        } else {
            ArrayList arrayList = new ArrayList(collection);
            arrayList.add(kfeVar);
            collectionUnmodifiableCollection = Collections.unmodifiableCollection(arrayList);
        }
        return new efe(this.b, this.c, collectionUnmodifiableCollection, kfeVar2, this.g, this.a, z, this.e + 1);
    }
}
