package defpackage;

import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class emc implements GenericArrayType {
    public final Type a;

    public emc(Type type) {
        this.a = lmc.a(type);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof GenericArrayType) && idf.e(this, (GenericArrayType) obj);
    }

    @Override // java.lang.reflect.GenericArrayType
    public final Type getGenericComponentType() {
        return this.a;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return lmc.k(this.a) + "[]";
    }
}
