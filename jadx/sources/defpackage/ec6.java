package defpackage;

import android.os.Bundle;
import io.jsonwebtoken.JwtParser;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ec6 extends wa8 {
    public final Class q;
    public final Class r;

    public ec6(Class cls) {
        super(true);
        this.q = cls;
        if (!Serializable.class.isAssignableFrom(cls)) {
            s16.k(cls, " does not implement Serializable.");
            throw null;
        }
        if (cls.isEnum()) {
            this.r = cls;
        } else {
            s16.k(cls, " is not an Enum type.");
            throw null;
        }
    }

    @Override // defpackage.wa8
    public final Object a(String str, Bundle bundle) {
        Object objD = qq6.d(str, str, bundle);
        if (objD instanceof Serializable) {
            return (Serializable) objD;
        }
        return null;
    }

    @Override // defpackage.wa8
    public final String b() {
        return this.r.getName();
    }

    @Override // defpackage.wa8
    public final Object d(String str) {
        Object obj = null;
        if (str.equals("null")) {
            return null;
        }
        Class cls = this.r;
        Object[] enumConstants = cls.getEnumConstants();
        enumConstants.getClass();
        for (Object obj2 : enumConstants) {
            Enum r5 = (Enum) obj2;
            r5.getClass();
            if (zob.l(r5.name(), str, true)) {
                obj = obj2;
                break;
            }
        }
        Enum r1 = (Enum) obj;
        if (r1 != null) {
            return r1;
        }
        StringBuilder sbR = hh3.r("Enum value ", str, " not found for type ");
        sbR.append(cls.getName());
        sbR.append(JwtParser.SEPARATOR_CHAR);
        throw new IllegalArgumentException(sbR.toString());
    }

    @Override // defpackage.wa8
    public final void e(Bundle bundle, String str, Object obj) {
        str.getClass();
        bundle.putSerializable(str, (Serializable) this.q.cast((Serializable) obj));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ec6)) {
            return false;
        }
        return this.q.equals(((ec6) obj).q);
    }

    public final int hashCode() {
        return this.q.hashCode();
    }
}
