package defpackage;

import android.net.Uri;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class gre {
    public final Uri a;

    public gre(Uri uri) {
        this.a = uri;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof gre)) {
            return false;
        }
        Uri uri = ((gre) obj).a;
        Uri uri2 = this.a;
        if (uri2 == null) {
            return uri == null;
        }
        return uri2.equals(uri);
    }

    public final int hashCode() {
        Uri uri = this.a;
        return (uri == null ? 0 : uri.hashCode()) ^ 1000003;
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.a);
        return hh3.j(new StringBuilder(strValueOf.length() + 35), "FetchResolvedPhotoUriResponse{uri=", strValueOf, '}');
    }
}
