package defpackage;

import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c3 extends r3 implements Serializable {
    public final transient Map d;
    public transient int e;

    public c3(Map map) {
        crf.f(map.isEmpty());
        this.d = map;
    }

    @Override // defpackage.r3
    public Map b() {
        return new g3(this, this.d, 0);
    }

    @Override // defpackage.r3
    public Set c() {
        return new h3(this, this.d);
    }

    public final void d() {
        Map map = this.d;
        Iterator it = map.values().iterator();
        while (it.hasNext()) {
            ((Collection) it.next()).clear();
        }
        map.clear();
        this.e = 0;
    }

    public abstract Collection e();

    public final boolean f(Object obj, Object obj2) {
        Map map = this.d;
        Collection collection = (Collection) map.get(obj);
        if (collection != null) {
            if (!collection.add(obj2)) {
                return false;
            }
            this.e++;
            return true;
        }
        Collection collectionE = e();
        if (!collectionE.add(obj2)) {
            oq3.h("New Collection violated the Collection spec");
            return false;
        }
        this.e++;
        map.put(obj, collectionE);
        return true;
    }
}
