package defpackage;

import java.security.GeneralSecurityException;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class au6 {
    public static final CopyOnWriteArrayList a = new CopyOnWriteArrayList();

    public static ln a(String str) throws GeneralSecurityException {
        boolean zStartsWith;
        for (ln lnVar : a) {
            synchronized (lnVar) {
                zStartsWith = str.toLowerCase(Locale.US).startsWith("android-keystore://");
            }
            if (zStartsWith) {
                return lnVar;
            }
        }
        throw new GeneralSecurityException(ch0.i("No KMS client does support: ", str));
    }
}
