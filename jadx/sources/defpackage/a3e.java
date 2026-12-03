package defpackage;

import java.net.SocketAddress;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class a3e {
    public static final nf d;
    public static final nf e;
    public static final nf f;
    public static final nf g;
    public final List a;
    public final r1e b;
    public final int c;

    static {
        int i = 8;
        d = new nf("io.grpc.EquivalentAddressGroup.ATTR_AUTHORITY_OVERRIDE", i);
        e = new nf("io.grpc.EquivalentAddressGroup.LOCALITY", i);
        f = new nf("io.grpc.EquivalentAddressGroup.BACKEND_SERVICE", i);
        g = new nf("io.grpc.EquivalentAddressGroup.ATTR_WEIGHT", i);
    }

    public a3e(List list, r1e r1eVar) {
        crf.c("addrs is empty", !list.isEmpty());
        List listUnmodifiableList = Collections.unmodifiableList(new ArrayList(list));
        this.a = listUnmodifiableList;
        crf.l(r1eVar, "attrs");
        this.b = r1eVar;
        this.c = listUnmodifiableList.hashCode();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a3e) {
            a3e a3eVar = (a3e) obj;
            List list = this.a;
            int size = list.size();
            List list2 = a3eVar.a;
            if (size == list2.size()) {
                for (int i = 0; i < list.size(); i++) {
                    if (((SocketAddress) list.get(i)).equals(list2.get(i))) {
                    }
                }
                if (this.b.equals(a3eVar.b)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.c;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.a);
        String strValueOf2 = String.valueOf(this.b);
        StringBuilder sb = new StringBuilder(strValueOf.length() + 2 + strValueOf2.length() + 1);
        sb.append('[');
        sb.append(strValueOf);
        sb.append('/');
        sb.append(strValueOf2);
        sb.append(']');
        return sb.toString();
    }
}
