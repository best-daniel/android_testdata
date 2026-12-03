package defpackage;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class i6e extends AbstractSet {
    public final /* synthetic */ int a;
    public final /* synthetic */ px2 b;

    public /* synthetic */ i6e(px2 px2Var, int i) {
        this.a = i;
        this.b = px2Var;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final void clear() {
        int i = this.a;
        px2 px2Var = this.b;
        switch (i) {
            case 0:
                px2Var.clear();
                break;
            default:
                px2Var.clear();
                break;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        int i = this.a;
        px2 px2Var = this.b;
        switch (i) {
            case 0:
                Map mapP = px2Var.p();
                if (mapP != null) {
                    return mapP.entrySet().contains(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    int iT = px2Var.t(entry.getKey());
                    if (iT != -1 && knf.e(px2Var.o()[iT], entry.getValue())) {
                        return true;
                    }
                }
                return false;
            default:
                return px2Var.containsKey(obj);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        int i = this.a;
        px2 px2Var = this.b;
        switch (i) {
            case 0:
                Map mapP = px2Var.p();
                return mapP != null ? mapP.entrySet().iterator() : new w2e(px2Var, 1);
            default:
                Map mapP2 = px2Var.p();
                return mapP2 != null ? mapP2.keySet().iterator() : new w2e(px2Var, 0);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int i = this.a;
        px2 px2Var = this.b;
        switch (i) {
            case 0:
                Map mapP = px2Var.p();
                if (mapP != null) {
                    return mapP.entrySet().remove(obj);
                }
                if (obj instanceof Map.Entry) {
                    Map.Entry entry = (Map.Entry) obj;
                    if (!px2Var.r()) {
                        int iS = px2Var.s();
                        Object key = entry.getKey();
                        Object value = entry.getValue();
                        Object obj2 = px2Var.b;
                        Objects.requireNonNull(obj2);
                        int iT = yof.t(key, value, iS, obj2, px2Var.m(), px2Var.n(), px2Var.o());
                        if (iT != -1) {
                            px2Var.q(iT, iS);
                            px2Var.g--;
                            px2Var.f += 32;
                            return true;
                        }
                    }
                }
                return false;
            default:
                Map mapP2 = px2Var.p();
                if (mapP2 != null) {
                    return mapP2.keySet().remove(obj);
                }
                return px2Var.v(obj) != px2.z1;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        int i = this.a;
        px2 px2Var = this.b;
        switch (i) {
            case 0:
                break;
        }
        return px2Var.size();
    }
}
