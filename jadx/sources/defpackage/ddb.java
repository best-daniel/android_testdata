package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ddb {
    public final ArrayList a;
    public final List b;
    public final boolean c;

    public ddb(ArrayList arrayList, List list, boolean z) {
        this.a = arrayList;
        this.b = list;
        this.c = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ddb)) {
            return false;
        }
        ddb ddbVar = (ddb) obj;
        return this.a.equals(ddbVar.a) && this.b.equals(ddbVar.b) && this.c == ddbVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + ch0.b(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SocialFriendsSnapshot(users=");
        sb.append(this.a);
        sb.append(", birthdays=");
        sb.append(this.b);
        sb.append(", rewardGranted=");
        return hh3.m(sb, this.c, ")");
    }
}
