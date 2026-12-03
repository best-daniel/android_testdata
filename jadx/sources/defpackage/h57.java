package defpackage;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class h57 implements Map.Entry {
    public Object X;
    public int Y;
    public h57 a;
    public h57 b;
    public h57 c;
    public h57 d;
    public h57 e;
    public final Object f;
    public final boolean g;

    public h57(boolean z, h57 h57Var, Object obj, h57 h57Var2, h57 h57Var3) {
        this.a = h57Var;
        this.f = obj;
        this.g = z;
        this.Y = 1;
        this.d = h57Var2;
        this.e = h57Var3;
        h57Var3.d = this;
        h57Var2.e = this;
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
        if (obj == null && !this.g) {
            s16.u("value == null");
            return null;
        }
        Object obj2 = this.X;
        this.X = obj;
        return obj2;
    }

    public final String toString() {
        return this.f + "=" + this.X;
    }

    public h57(boolean z) {
        this.f = null;
        this.g = z;
        this.e = this;
        this.d = this;
    }
}
