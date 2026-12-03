package defpackage;

import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class fge extends nje {
    public final Uri a;

    public fge(Uri uri) {
        uri.getClass();
        this.a = uri;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof fge) && rg6.d(this.a, ((fge) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        Uri uri = this.a;
        StringBuilder sb = new StringBuilder(String.valueOf(uri).length() + 14);
        sb.append("ImageUri(uri=");
        sb.append(uri);
        sb.append(')');
        return sb.toString();
    }
}
