package defpackage;

import android.net.Uri;
import android.telecom.PhoneAccountHandle;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class a71 {
    public final String a;
    public final Uri b;
    public PhoneAccountHandle c;

    public a71(Uri uri, String str) {
        this.a = str;
        this.b = uri;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof a71)) {
            return false;
        }
        a71 a71Var = (a71) obj;
        return this.a.equals(a71Var.a) && this.b.equals(a71Var.b);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, 2, 1, 2);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CallAttributes(displayName=[");
        sb.append((Object) this.a);
        sb.append("], address=[");
        sb.append(this.b);
        sb.append("], direction=[");
        sb.append("Outgoing");
        sb.append("], callType=[");
        sb.append("Audio");
        sb.append("], capabilities=[");
        StringBuilder sb2 = new StringBuilder("[");
        String str = tmc.a;
        if (pmc.c(2, 2)) {
            sb2.append("SetInactive");
        }
        if (pmc.c(4, 2)) {
            sb2.append(", Stream");
        }
        if (pmc.c(8, 2)) {
            sb2.append(", Transfer");
        }
        sb2.append("])");
        sb.append(sb2.toString());
        sb.append("])");
        return sb.toString();
    }
}
