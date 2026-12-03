package defpackage;

import java.util.AbstractMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class bae extends n6e {
    public final /* synthetic */ uae X;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bae(uae uaeVar) {
        super(4);
        this.X = uaeVar;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        pbe pbeVar = this.X.Y;
        return new AbstractMap.SimpleImmutableEntry(pbeVar.c.y1.get(i), pbeVar.d.get(i));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.X.Y.d.size();
    }
}
