package defpackage;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class d56 {
    public final String a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final long f;
    public final int g;
    public final boolean h;
    public final ArrayList i;
    public final c56 j;
    public boolean k;

    public d56(String str, float f, float f2, float f3, float f4, long j, int i, boolean z, int i2) {
        str = (i2 & 1) != 0 ? "" : str;
        long j2 = (i2 & 32) != 0 ? qv2.j : j;
        int i3 = (i2 & 64) != 0 ? 5 : i;
        boolean z2 = (i2 & 128) != 0 ? false : z;
        this.a = str;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
        this.f = j2;
        this.g = i3;
        this.h = z2;
        ArrayList arrayList = new ArrayList();
        this.i = arrayList;
        c56 c56Var = new c56(null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, 1023);
        this.j = c56Var;
        arrayList.add(c56Var);
    }

    public static void a(d56 d56Var, ArrayList arrayList, rgb rgbVar) {
        if (d56Var.k) {
            o86.b("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
        }
        ((c56) ih1.f(1, d56Var.i)).j.add(new noc("", arrayList, 0, rgbVar, 1.0f, null, 1.0f, 1.0f, 0, 2, 1.0f, 0.0f, 1.0f, 0.0f));
    }

    public final e56 b() {
        if (this.k) {
            o86.b("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
        }
        while (true) {
            ArrayList arrayList = this.i;
            if (arrayList.size() <= 1) {
                c56 c56Var = this.j;
                e56 e56Var = new e56(this.a, this.b, this.c, this.d, this.e, new joc(c56Var.a, c56Var.b, c56Var.c, c56Var.d, c56Var.e, c56Var.f, c56Var.g, c56Var.h, c56Var.i, c56Var.j), this.f, this.g, this.h);
                this.k = true;
                return e56Var;
            }
            if (this.k) {
                o86.b("ImageVector.Builder is single use, create a new instance to create a new ImageVector");
            }
            c56 c56Var2 = (c56) arrayList.remove(arrayList.size() - 1);
            ((c56) ih1.f(1, arrayList)).j.add(new joc(c56Var2.a, c56Var2.b, c56Var2.c, c56Var2.d, c56Var2.e, c56Var2.f, c56Var2.g, c56Var2.h, c56Var2.i, c56Var2.j));
        }
    }
}
