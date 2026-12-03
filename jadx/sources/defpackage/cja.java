package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class cja implements np8 {
    public final int a;
    public final List b;
    public Float c = null;
    public Float d = null;
    public gia e = null;
    public gia f = null;

    public cja(int i, ArrayList arrayList) {
        this.a = i;
        this.b = arrayList;
    }

    @Override // defpackage.np8
    public final boolean v() {
        return this.b.contains(this);
    }
}
