package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class g79 {
    public final List a;
    public final List[] b;
    public int c;
    public int d;
    public boolean e;
    public final /* synthetic */ h79 f;

    public g79(h79 h79Var, List list) {
        this.f = h79Var;
        this.a = list;
        this.b = new List[list.size()];
        if (list.isEmpty()) {
            r86.a("NestedPrefetchController shouldn't be created with no states");
        }
    }
}
