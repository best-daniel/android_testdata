package defpackage;

import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class cwb implements wwb {
    public final String a;
    public final String b;

    public cwb(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    @Override // defpackage.wwb
    public final String a() {
        return "profile_link_update";
    }

    @Override // defpackage.wwb
    public final Map b() {
        Map mapSingletonMap = Collections.singletonMap("value", new ip6(this.b));
        mapSingletonMap.getClass();
        return mapSingletonMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cwb)) {
            return false;
        }
        cwb cwbVar = (cwb) obj;
        return this.a.equals(cwbVar.a) && this.b.equals(cwbVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return px3.j("ProfileLinkUpdate(linkKind=", this.a, ", value=", this.b, ")");
    }
}
