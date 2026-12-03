package defpackage;

import com.google.gson.JsonIOException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class fo1 implements vg8 {
    public static final fo1 A1;
    public static final fo1 X;
    public static final fo1 Y;
    public static final fo1 Z;
    public static final fo1 c;
    public static final fo1 d;
    public static final fo1 e;
    public static final fo1 f;
    public static final fo1 g;
    public static final fo1 y1;
    public static final fo1 z1;
    public final /* synthetic */ int a;
    public String b;

    static {
        int i = 0;
        c = new fo1("TINK", i);
        d = new fo1("CRUNCHY", i);
        e = new fo1("NO_PREFIX", i);
        int i2 = 1;
        f = new fo1("TINK", i2);
        g = new fo1("CRUNCHY", i2);
        X = new fo1("LEGACY", i2);
        Y = new fo1("NO_PREFIX", i2);
        int i3 = 2;
        Z = new fo1("TINK", i3);
        y1 = new fo1("CRUNCHY", i3);
        z1 = new fo1("LEGACY", i3);
        A1 = new fo1("NO_PREFIX", i3);
    }

    public /* synthetic */ fo1(String str, int i) {
        this.a = i;
        this.b = str;
    }

    @Override // defpackage.vg8
    public Object s() {
        throw new JsonIOException(this.b);
    }

    public String toString() {
        switch (this.a) {
            case 0:
                return this.b;
            case 1:
                return this.b;
            case 2:
                return this.b;
            default:
                return super.toString();
        }
    }
}
