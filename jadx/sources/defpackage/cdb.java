package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@kva
public final class cdb {
    public static final bdb Companion = new bdb();
    public static final ex6[] d;
    public final List a;
    public final List b;
    public final Boolean c;

    static {
        osa osaVar = new osa(14);
        d17 d17Var = d17.a;
        d = new ex6[]{tob.c(d17Var, osaVar), tob.c(d17Var, new osa(15)), null};
    }

    public /* synthetic */ cdb(int i, List list, List list2, Boolean bool) {
        this.a = (i & 1) == 0 ? bn4.a : list;
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = list2;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = bool;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cdb)) {
            return false;
        }
        cdb cdbVar = (cdb) obj;
        return rg6.d(this.a, cdbVar.a) && rg6.d(this.b, cdbVar.b) && rg6.d(this.c, cdbVar.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        List list = this.b;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Boolean bool = this.c;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        return "SocialFriendsResponse(friends=" + this.a + ", birthdaysThisWeek=" + this.b + ", friendsRewardGranted=" + this.c + ")";
    }
}
