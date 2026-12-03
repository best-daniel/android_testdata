package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class eba {
    public static final HashMap b = new HashMap();
    public static final eba c = new eba("profile");
    public static final eba d;
    public final String a;

    static {
        new eba("friends");
        new eba("groups");
        new eba("message.write");
        d = new eba("openid");
        new eba("email");
        new eba("phone");
        new eba("gender");
        new eba("birthdate");
        new eba("address");
        new eba("real_name");
        new eba("onetime.share");
        new eba("openchat.term.agreement.status");
        new eba("openchat.create.join");
        new eba("openchat.info");
        new eba("openchatplug.managament");
        new eba("openchatplug.info");
        new eba("openchatplug.profile");
        new eba("openchatplug.send.message");
        new eba("openchatplug.receive.message.and.event");
    }

    public eba(String str) {
        this.a = str;
        b.put(str, this);
    }

    public static ArrayList a(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((eba) it.next()).a);
        }
        return arrayList;
    }

    public static ArrayList b(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            eba ebaVar = (eba) b.get(str);
            if (ebaVar != null) {
                arrayList.add(ebaVar);
            } else {
                arrayList.add(new eba(str));
            }
        }
        return arrayList;
    }

    public static List c(String str) {
        return TextUtils.isEmpty(str) ? Collections.EMPTY_LIST : b(Arrays.asList(str.split(" ")));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || eba.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((eba) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return ch0.l(new StringBuilder("Scope{code='"), this.a, "'}");
    }
}
