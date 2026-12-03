package defpackage;

import android.net.Uri;
import androidx.compose.runtime.Composer;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class be2 implements bb5 {
    public final /* synthetic */ double X;
    public final /* synthetic */ int Y;
    public final /* synthetic */ int a;
    public final /* synthetic */ Comparable b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ be2(String str, double d, boolean z, g9c g9cVar, ol5 ol5Var, y28 y28Var, ma5 ma5Var, int i) {
        this.a = 2;
        this.b = str;
        this.X = d;
        this.c = z;
        this.d = g9cVar;
        this.e = ol5Var;
        this.f = y28Var;
        this.g = ma5Var;
        this.Y = i;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        iic iicVar = iic.a;
        int i2 = this.Y;
        Object obj3 = this.g;
        Object obj4 = this.f;
        Object obj5 = this.e;
        Object obj6 = this.d;
        Comparable comparable = this.b;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                int iH = bc3.h(i2 | 1);
                nwd.k((Uri) comparable, this.c, (kd2) obj6, (l5d) obj5, (ld2) obj4, (r28) obj3, this.X, (Composer) obj, iH);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iH2 = bc3.h(i2 | 1);
                nwd.k((Uri) comparable, this.c, (kd2) obj6, (l5d) obj5, (ld2) obj4, (r28) obj3, this.X, (Composer) obj, iH2);
                break;
            default:
                ((Integer) obj2).getClass();
                int iH3 = bc3.h(i2 | 1);
                e72.g((String) comparable, this.X, this.c, (g9c) obj6, (ol5) obj5, (y28) obj4, (ma5) obj3, (Composer) obj, iH3);
                break;
        }
        return iicVar;
    }

    public /* synthetic */ be2(Uri uri, boolean z, kd2 kd2Var, l5d l5dVar, ld2 ld2Var, r28 r28Var, double d, int i, int i2) {
        this.a = i2;
        this.b = uri;
        this.c = z;
        this.d = kd2Var;
        this.e = l5dVar;
        this.f = ld2Var;
        this.g = r28Var;
        this.X = d;
        this.Y = i;
    }
}
