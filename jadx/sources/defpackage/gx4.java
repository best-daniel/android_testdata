package defpackage;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gx4 extends p8a {
    public final HashMap e = new HashMap();

    @Override // defpackage.p8a
    public final m8a a(Object obj) {
        return (m8a) this.e.get(obj);
    }

    @Override // defpackage.p8a
    public final Object c(Object obj) {
        Object objC = super.c(obj);
        this.e.remove(obj);
        return objC;
    }
}
