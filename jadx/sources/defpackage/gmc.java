package defpackage;

import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class gmc implements WildcardType {
    public final Type a;
    public final Type b;

    public gmc(Type[] typeArr, Type[] typeArr2) {
        if (typeArr2.length > 1) {
            g8a.b();
            throw null;
        }
        if (typeArr.length != 1) {
            g8a.b();
            throw null;
        }
        if (typeArr2.length != 1) {
            typeArr[0].getClass();
            lmc.b(typeArr[0]);
            this.b = null;
            this.a = lmc.a(typeArr[0]);
            return;
        }
        typeArr2[0].getClass();
        lmc.b(typeArr2[0]);
        if (typeArr[0] != Object.class) {
            g8a.b();
            throw null;
        }
        this.b = lmc.a(typeArr2[0]);
        this.a = Object.class;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof WildcardType) && idf.e(this, (WildcardType) obj);
    }

    @Override // java.lang.reflect.WildcardType
    public final Type[] getLowerBounds() {
        Type type = this.b;
        return type != null ? new Type[]{type} : lmc.b;
    }

    @Override // java.lang.reflect.WildcardType
    public final Type[] getUpperBounds() {
        return new Type[]{this.a};
    }

    public final int hashCode() {
        Type type = this.b;
        return (this.a.hashCode() + 31) ^ (type != null ? type.hashCode() + 31 : 1);
    }

    public final String toString() {
        Type type = this.b;
        if (type != null) {
            return "? super " + lmc.k(type);
        }
        Type type2 = this.a;
        if (type2 == Object.class) {
            return "?";
        }
        return "? extends " + lmc.k(type2);
    }
}
