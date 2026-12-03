package defpackage;

import java.util.Date;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class hi6 {
    public static Date a(go6 go6Var, String str) {
        i57 i57Var = go6Var.a;
        if (i57Var.containsKey(str)) {
            return new Date(((sn6) i57Var.get(str)).a() * 1000);
        }
        return null;
    }
}
