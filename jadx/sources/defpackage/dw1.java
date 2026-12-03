package defpackage;

import androidx.compose.runtime.Composer;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class dw1 implements bb5 {
    public final /* synthetic */ bb5 A1;
    public final /* synthetic */ int X;
    public final /* synthetic */ int Y;
    public final /* synthetic */ Object Z;
    public final /* synthetic */ int a = 1;
    public final /* synthetic */ g9c b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ double e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ Object y1;
    public final /* synthetic */ Object z1;

    public /* synthetic */ dw1(mh2 mh2Var, boolean z, String str, Boolean bool, String str2, g9c g9cVar, a73 a73Var, double d, boolean z2, String str3, int i, int i2) {
        this.Z = mh2Var;
        this.f = z;
        this.c = str;
        this.z1 = bool;
        this.d = str2;
        this.b = g9cVar;
        this.A1 = a73Var;
        this.e = d;
        this.g = z2;
        this.y1 = str3;
        this.X = i;
        this.Y = i2;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        iic iicVar = iic.a;
        int i2 = this.X;
        Object obj3 = this.z1;
        Object obj4 = this.y1;
        Object obj5 = this.Z;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                int iH = bc3.h(i2 | 1);
                mx1.j((mh2) obj5, this.f, this.c, (Boolean) obj3, this.d, this.b, (a73) this.A1, this.e, this.g, (String) obj4, (Composer) obj, iH, this.Y);
                break;
            default:
                ((Integer) obj2).getClass();
                int iH2 = bc3.h(i2 | 1);
                sxd.d(this.b, (r28) obj5, (r28) obj4, this.c, (ma5) obj3, this.d, this.e, this.f, this.g, this.A1, (Composer) obj, iH2, this.Y);
                break;
        }
        return iicVar;
    }

    public /* synthetic */ dw1(g9c g9cVar, r28 r28Var, r28 r28Var2, String str, ma5 ma5Var, String str2, double d, boolean z, boolean z2, bb5 bb5Var, int i, int i2) {
        this.b = g9cVar;
        this.Z = r28Var;
        this.y1 = r28Var2;
        this.c = str;
        this.z1 = ma5Var;
        this.d = str2;
        this.e = d;
        this.f = z;
        this.g = z2;
        this.A1 = bb5Var;
        this.X = i;
        this.Y = i2;
    }
}
