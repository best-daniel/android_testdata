package defpackage;

import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gi3 {
    public final Bundle a;
    public final Bundle b;
    public final pz0 c;

    public gi3(Bundle bundle, Bundle bundle2, pz0 pz0Var, boolean z) {
        this.a = bundle;
        this.b = bundle2;
        this.c = pz0Var;
        bundle.putBoolean("androidx.credentials.BUNDLE_KEY_IS_AUTO_SELECT_ALLOWED", false);
        bundle.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", z);
        bundle2.putBoolean("androidx.credentials.BUNDLE_KEY_IS_AUTO_SELECT_ALLOWED", false);
    }
}
