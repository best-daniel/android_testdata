package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class d57 implements Map.Entry {
    public Object X;
    public int Y;
    public d57 a;
    public d57 b;
    public d57 c;
    public d57 d;
    public d57 e;
    public final Object f;
    public final int g;

    public d57(d57 d57Var, Object obj, int i, d57 d57Var2, d57 d57Var3) {
        this.a = d57Var;
        this.f = obj;
        this.g = i;
        this.Y = 1;
        this.d = d57Var2;
        this.e = d57Var3;
        d57Var3.d = this;
        d57Var2.e = this;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object obj2 = this.f;
            if (obj2 != null ? obj2.equals(entry.getKey()) : entry.getKey() == null) {
                Object obj3 = this.X;
                if (obj3 == null) {
                    if (entry.getValue() == null) {
                        return true;
                    }
                } else if (obj3.equals(entry.getValue())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.X;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object obj = this.f;
        int iHashCode = obj == null ? 0 : obj.hashCode();
        Object obj2 = this.X;
        return iHashCode ^ (obj2 != null ? obj2.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        Object obj2 = this.X;
        this.X = obj;
        return obj2;
    }

    public final String toString() {
        return this.f + "=" + this.X;
    }

    public d57() {
        this.f = null;
        this.g = -1;
        this.e = this;
        this.d = this;
    }
}
