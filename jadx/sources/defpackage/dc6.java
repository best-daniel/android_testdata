package defpackage;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class dc6 extends hv2 {
    public final ta8 q;

    public dc6(Class cls) {
        super(true);
        this.q = new ta8(cls);
    }

    @Override // defpackage.wa8
    public final Object a(String str, Bundle bundle) {
        Object objD = qq6.d(str, str, bundle);
        if (objD instanceof List) {
            return (List) objD;
        }
        return null;
    }

    @Override // defpackage.wa8
    public final String b() {
        return "List<" + this.q.r.getName() + "}>";
    }

    @Override // defpackage.wa8
    public final Object c(Object obj, String str) {
        List list = (List) obj;
        ta8 ta8Var = this.q;
        return list != null ? jv2.e0(list, kv2.m(ta8Var.d(str))) : kv2.m(ta8Var.d(str));
    }

    @Override // defpackage.wa8
    public final Object d(String str) {
        return kv2.m(this.q.d(str));
    }

    @Override // defpackage.wa8
    public final void e(Bundle bundle, String str, Object obj) {
        List list = (List) obj;
        str.getClass();
        bundle.putSerializable(str, list != null ? new ArrayList(list) : null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dc6)) {
            return false;
        }
        return this.q.equals(((dc6) obj).q);
    }

    @Override // defpackage.hv2
    public final Object g() {
        return bn4.a;
    }

    @Override // defpackage.hv2
    public final List h(Object obj) {
        List list = (List) obj;
        if (list == null) {
            return bn4.a;
        }
        ArrayList arrayList = new ArrayList(kv2.d(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((Enum) it.next()).toString());
        }
        return arrayList;
    }

    public final int hashCode() {
        return this.q.q.hashCode();
    }
}
