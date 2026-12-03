package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ce5 extends xi3 {
    public final String f;
    public final String g;
    public final boolean h;

    public ce5(String str, String str2, boolean z) {
        super("com.google.android.libraries.identity.googleid.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL", rad.c(str, str2, z), rad.c(str, str2, z), true, z, fn4.a, 500);
        this.f = str;
        this.g = str2;
        this.h = z;
        if (str.length() > 0) {
            return;
        }
        oq3.n("serverClientId should not be empty");
        throw null;
    }
}
