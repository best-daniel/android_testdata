package defpackage;

import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ge9 implements lva {
    public final String a;
    public final f51 b;
    public final c51 c;
    public final vq6 d;
    public final io8 e;
    public final Integer f;

    public ge9(String str, c51 c51Var, vq6 vq6Var, io8 io8Var, Integer num) {
        this.a = str;
        this.b = kmc.b(str);
        this.c = c51Var;
        this.d = vq6Var;
        this.e = io8Var;
        this.f = num;
    }

    public static ge9 a(String str, c51 c51Var, vq6 vq6Var, io8 io8Var, Integer num) throws GeneralSecurityException {
        if (io8Var == io8.RAW) {
            if (num != null) {
                s16.m("Keys with output prefix type raw should not have an id requirement.");
                return null;
            }
        } else if (num == null) {
            s16.m("Keys with output prefix type different from raw should have an id requirement.");
            return null;
        }
        return new ge9(str, c51Var, vq6Var, io8Var, num);
    }
}
