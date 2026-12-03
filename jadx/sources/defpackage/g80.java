package defpackage;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class g80 {
    public static final f80 h = new f80(0);
    public final uf5 a;
    public final yn7 b;
    public List e;
    public int g;
    public final CopyOnWriteArrayList d = new CopyOnWriteArrayList();
    public List f = Collections.EMPTY_LIST;
    public final f80 c = h;

    public g80(uf5 uf5Var, yn7 yn7Var) {
        this.a = uf5Var;
        this.b = yn7Var;
    }

    public final void a() {
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            zmd zmdVar = ((k57) it.next()).a;
        }
    }
}
