package defpackage;

import androidx.compose.runtime.g;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class fx8 extends jx8 {
    public gx8 g;

    @Override // defpackage.jx8, java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsKey(Object obj) {
        if (obj instanceof g) {
            return super.containsKey((g) obj);
        }
        return false;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final /* bridge */ boolean containsValue(Object obj) {
        if (obj instanceof qnc) {
            return super.containsValue((qnc) obj);
        }
        return false;
    }

    @Override // defpackage.jx8
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final gx8 b() {
        eec eecVar = this.c;
        gx8 gx8Var = this.g;
        if (eecVar != gx8Var.a) {
            this.b = new jr6();
            gx8Var = new gx8(this.c, this.f);
        }
        this.g = gx8Var;
        return gx8Var;
    }

    @Override // defpackage.jx8, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object get(Object obj) {
        if (obj instanceof g) {
            return (qnc) super.get((g) obj);
        }
        return null;
    }

    @Override // java.util.Map
    public final /* bridge */ Object getOrDefault(Object obj, Object obj2) {
        return !(obj instanceof g) ? obj2 : (qnc) super.getOrDefault((g) obj, (qnc) obj2);
    }

    @Override // defpackage.jx8, java.util.AbstractMap, java.util.Map
    public final /* bridge */ Object remove(Object obj) {
        if (obj instanceof g) {
            return (qnc) super.remove((g) obj);
        }
        return null;
    }
}
