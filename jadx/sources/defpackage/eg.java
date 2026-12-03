package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class eg {
    public final eg a(String str, String str2) {
        if (!(this instanceof ag)) {
            return this;
        }
        kd9 kd9Var = ((ag) this).a;
        String str3 = kd9Var.b;
        if (str3 != null) {
            str = str3;
        }
        String str4 = kd9Var.c;
        if (str4 != null) {
            str2 = str4;
        }
        return new ag(new kd9(kd9Var.a, str, str2));
    }
}
