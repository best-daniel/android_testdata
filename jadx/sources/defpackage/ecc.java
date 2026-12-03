package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class ecc implements x25 {
    public final /* synthetic */ fcc a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ boolean d;

    public ecc(fcc fccVar, String str, String str2, boolean z) {
        this.a = fccVar;
        this.b = str;
        this.c = str2;
        this.d = z;
    }

    @Override // defpackage.x25
    public final Object emit(Object obj, jf3 jf3Var) {
        String string;
        iic iicVar = iic.a;
        String str = (String) obj;
        if (str.length() != 0) {
            fcc fccVar = this.a;
            String str2 = this.b;
            String str3 = this.c;
            kp9 kp9Var = fcc.h;
            synchronized (fccVar.d) {
                try {
                    if (!rg6.d(fccVar.e, str2) || !rg6.d(fccVar.f, str3)) {
                        fccVar.e = str2;
                        fccVar.f = str3;
                        fccVar.g = new StringBuilder();
                    }
                    fccVar.g.append(str);
                    string = fccVar.g.toString();
                } catch (Throwable th) {
                    throw th;
                }
            }
            e21 e21Var = this.a.b;
            if (e21Var != null) {
                String str4 = this.b;
                if (sob.A(string, '<') || sob.A(string, '[')) {
                    string = fcc.i.f(fcc.h.f(string, ""), "");
                }
                e21Var.invoke(str4, !sob.z(string, "  ", false) ? sob.k0(string).toString() : sob.k0(fcc.j.f(string, " ")).toString(), Boolean.valueOf(this.d));
            }
        }
        return iicVar;
    }
}
