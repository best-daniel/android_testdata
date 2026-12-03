package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class hm2 implements sm2 {
    public final List a;
    public final mh2 b;
    public final Map c;
    public final Map d;
    public final String e;

    public hm2(List list, mh2 mh2Var, Map map, Map map2, String str) {
        map.getClass();
        map2.getClass();
        this.a = list;
        this.b = mh2Var;
        this.c = map;
        this.d = map2;
        this.e = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hm2)) {
            return false;
        }
        hm2 hm2Var = (hm2) obj;
        return this.a.equals(hm2Var.a) && rg6.d(this.b, hm2Var.b) && rg6.d(this.c, hm2Var.c) && rg6.d(this.d, hm2Var.d) && rg6.d(this.e, hm2Var.e);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        mh2 mh2Var = this.b;
        int iJ = ksb.j(this.d, ksb.j(this.c, (iHashCode + (mh2Var == null ? 0 : mh2Var.hashCode())) * 31, 31), 31);
        String str = this.e;
        return iJ + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AssistantBubble(blocks=");
        sb.append(this.a);
        sb.append(", reply=");
        sb.append(this.b);
        sb.append(", inlineImages=");
        sb.append(this.c);
        sb.append(", imageMeta=");
        sb.append(this.d);
        sb.append(", disclosure=");
        return ch0.l(sb, this.e, ")");
    }
}
