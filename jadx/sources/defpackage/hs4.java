package defpackage;

import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hs4 implements afc, Cloneable {
    public static final hs4 c;
    public List a;
    public List b;

    static {
        hs4 hs4Var = new hs4();
        List list = Collections.EMPTY_LIST;
        hs4Var.a = list;
        hs4Var.b = list;
        c = hs4Var;
    }

    public static boolean e(Class cls) {
        if (Enum.class.isAssignableFrom(cls) || (cls.getModifiers() & 8) != 0) {
            return false;
        }
        return cls.isAnonymousClass() || cls.isLocalClass();
    }

    @Override // defpackage.afc
    public final zec b(v7 v7Var, jfc jfcVar) {
        boolean z;
        boolean z2;
        boolean zE = e(jfcVar.a);
        if (zE) {
            z = true;
        } else {
            d(true);
            z = false;
        }
        if (zE) {
            z2 = true;
        } else {
            d(false);
            z2 = false;
        }
        if (z || z2) {
            return new gs4(this, z2, z, v7Var, jfcVar);
        }
        return null;
    }

    public final Object clone() {
        try {
            return (hs4) super.clone();
        } catch (CloneNotSupportedException e) {
            oq3.h(e);
            return null;
        }
    }

    public final void d(boolean z) {
        Iterator it = (z ? this.a : this.b).iterator();
        if (it.hasNext()) {
            throw hh3.h(it);
        }
    }
}
