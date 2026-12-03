package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class be5 {
    public final /* synthetic */ int a;
    public ArrayList b;
    public String c;

    public final String toString() {
        switch (this.a) {
            case 0:
                StringBuilder sb = new StringBuilder("GetFriendsResponse{friends=");
                sb.append(this.b);
                sb.append(", nextPageRequestToken='");
                return ch0.l(sb, this.c, "'}");
            default:
                StringBuilder sb2 = new StringBuilder("GetFriendsResponse{groups=");
                sb2.append(this.b);
                sb2.append(", nextPageRequestToken='");
                return ch0.l(sb2, this.c, "'}");
        }
    }
}
