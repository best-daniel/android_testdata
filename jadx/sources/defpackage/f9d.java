package defpackage;

import android.content.Context;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class f9d {
    public static final jn a = new jn("GoogleSignInCommon", new String[0]);

    public static void a(Context context) {
        h9d.D(context).E();
        Set set = i7d.b;
        synchronized (set) {
        }
        Iterator it = set.iterator();
        if (!it.hasNext()) {
            ch5.a();
        } else {
            ((i7d) it.next()).getClass();
            s16.e();
        }
    }
}
