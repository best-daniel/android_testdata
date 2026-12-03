package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class gnf {
    public static final float A;
    public static final zv2 B;
    public static final zv2 C;
    public static volatile z23 D;
    public static gff a;
    public static final zv2 b = zv2.C1;
    public static final float c = 1.0f;
    public static final zv2 d;
    public static final float e;
    public static final zv2 f;
    public static final float g;
    public static final zv2 h;
    public static final float i;
    public static final zv2 j;
    public static final float k;
    public static final zv2 l;
    public static final zv2 m;
    public static final l3b n;
    public static final float o;
    public static final zv2 p;
    public static final float q;
    public static final zv2 r;
    public static final zv2 s;
    public static final float t;
    public static final float u;
    public static final float v;
    public static final l3b w;
    public static final float x;
    public static final zv2 y;
    public static final zv2 z;

    static {
        zv2 zv2Var = zv2.g;
        d = zv2Var;
        e = 0.38f;
        f = zv2Var;
        g = 0.12f;
        h = zv2Var;
        i = 0.38f;
        zv2 zv2Var2 = zv2.E1;
        j = zv2Var2;
        k = 0.38f;
        l = zv2Var2;
        m = zv2Var;
        l3b l3bVar = l3b.d;
        n = l3bVar;
        o = 28.0f;
        p = zv2.d;
        q = 24.0f;
        r = zv2.e;
        s = zv2.y1;
        t = 40.0f;
        u = 32.0f;
        v = 2.0f;
        w = l3bVar;
        x = 52.0f;
        zv2 zv2Var3 = zv2.Y;
        y = zv2Var3;
        z = zv2Var3;
        A = 16.0f;
        B = zv2Var2;
        C = zv2Var2;
    }

    public static final void a(nm8 nm8Var, int i2, Object obj) {
        nm8Var.i[(nm8Var.j - nm8Var.e[nm8Var.f - 1].c) + i2] = obj;
    }

    public static final void b(nm8 nm8Var, int i2, Object obj, int i3, Object obj2) {
        int i4 = nm8Var.j - nm8Var.e[nm8Var.f - 1].c;
        Object[] objArr = nm8Var.i;
        objArr[i2 + i4] = obj;
        objArr[i4 + i3] = obj2;
    }

    public static void c(int i2, Object[] objArr) {
        for (int i3 = 0; i3 < i2; i3++) {
            if (objArr[i3] == null) {
                s16.u(oe9.j(i3, "at index "));
                return;
            }
        }
    }
}
