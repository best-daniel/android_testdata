package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class g9e {
    public ArrayList a = new ArrayList();
    public volatile l2e b = l2e.d;

    public final void a(l2e l2eVar) {
        crf.l(l2eVar, "newState");
        if (this.b == l2eVar || this.b == l2e.e) {
            return;
        }
        this.b = l2eVar;
        if (this.a.isEmpty()) {
            return;
        }
        ArrayList arrayList = this.a;
        this.a = new ArrayList();
        if (arrayList.size() <= 0) {
            return;
        }
        arrayList.get(0).getClass();
        lb8.a();
    }
}
