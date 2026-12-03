package defpackage;

import com.dokar.quickjs.QuickJsException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ffc {
    public final ArrayList a = new ArrayList();
    public final LinkedHashMap b = new LinkedHashMap();

    public final void a(Object obj, gq6 gq6Var, hfc hfcVar) throws QuickJsException {
        if (gq6Var.equals(hfcVar)) {
            return;
        }
        ArrayList arrayList = this.a;
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            throw hh3.h(it);
        }
        Iterator it2 = arrayList.iterator();
        if (it2.hasNext()) {
            throw hh3.h(it2);
        }
        throw new QuickJsException("No such type converter to convert '" + gq6Var + "' to '" + hfcVar + "'");
    }
}
