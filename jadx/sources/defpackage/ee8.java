package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ee8 {
    public static final be8 a;
    public static final be8 b;

    static {
        ne9 ne9Var = ne9.c;
        be8 be8Var = null;
        try {
            be8Var = (be8) Class.forName("androidx.datastore.preferences.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = be8Var;
        b = new be8();
    }
}
