package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class dle {
    public static final dle a = new dle();

    public final boolean equals(Object obj) {
        return obj == this || (obj instanceof dle);
    }

    public final int hashCode() {
        return 385623362 * 1000003;
    }

    public final String toString() {
        int length = String.valueOf(false).length();
        StringBuilder sb = new StringBuilder(length + 47 + "null".length() + 26 + "null".length() + 1);
        sb.append("AppCheckResult{appCheckEnabled=false, appCheckToken=null, appCheckTokenFetchError=null}");
        return sb.toString();
    }
}
