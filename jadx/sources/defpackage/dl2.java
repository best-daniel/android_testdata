package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class dl2 {
    public final m92 a;
    public final w02 b;
    public final int c;

    public dl2(m92 m92Var, w02 w02Var, int i) {
        this.a = m92Var;
        this.b = w02Var;
        this.c = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dl2)) {
            return false;
        }
        dl2 dl2Var = (dl2) obj;
        return this.a.equals(dl2Var.a) && rg6.d(this.b, dl2Var.b) && this.c == dl2Var.c;
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        w02 w02Var = this.b;
        return Integer.hashCode(this.c) + ((iHashCode + (w02Var == null ? 0 : w02Var.hashCode())) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ChatRoomListEntry(info=");
        sb.append(this.a);
        sb.append(", lastEntry=");
        sb.append(this.b);
        sb.append(", unreadCount=");
        return ch0.h(this.c, ")", sb);
    }
}
