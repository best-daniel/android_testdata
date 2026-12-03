package defpackage;

import java.util.EnumMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class fv9 {
    public final String a;
    public final byte[] b;
    public EnumMap c;

    public fv9(byte[] bArr, String str) {
        System.currentTimeMillis();
        this.a = str;
        this.b = bArr;
        this.c = null;
    }

    public final void a(mv9 mv9Var, Object obj) {
        EnumMap enumMap = this.c;
        if (enumMap == null) {
            enumMap = new EnumMap(mv9.class);
            this.c = enumMap;
        }
        enumMap.put(mv9Var, obj);
    }

    public final String toString() {
        return this.a;
    }
}
