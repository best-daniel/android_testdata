package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ce8 {
    public static final zd8 a;
    public static final zd8 b;

    static {
        zd8 zd8Var = null;
        try {
            zd8Var = (zd8) Class.forName("com.google.crypto.tink.shaded.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
        }
        a = zd8Var;
        b = new zd8();
    }
}
