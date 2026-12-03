package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i75 implements bb5 {
    public final /* synthetic */ Object X;
    public final /* synthetic */ int a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ i6c c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Modifier e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    public /* synthetic */ i75(bz2 bz2Var, nr4 nr4Var, i6c i6cVar, long j, Integer num, Modifier modifier, int i) {
        this.f = bz2Var;
        this.g = nr4Var;
        this.c = i6cVar;
        this.d = j;
        this.X = num;
        this.e = modifier;
        this.b = i;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        iic iicVar = iic.a;
        Object obj3 = this.X;
        Object obj4 = this.g;
        Object obj5 = this.f;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                int iH = bc3.h(this.b | 1);
                iq7.a((bz2) obj5, (nr4) obj4, this.c, this.d, (Integer) obj3, this.e, (Composer) obj, iH);
                break;
            default:
                ((Integer) obj2).getClass();
                int iH2 = bc3.h(1);
                m1c.b((String) obj5, this.b, this.c, this.d, (String) obj4, (fs0) obj3, this.e, (Composer) obj, iH2);
                break;
        }
        return iicVar;
    }

    public /* synthetic */ i75(String str, int i, i6c i6cVar, long j, String str2, fs0 fs0Var, Modifier modifier, int i2) {
        this.f = str;
        this.b = i;
        this.c = i6cVar;
        this.d = j;
        this.g = str2;
        this.X = fs0Var;
        this.e = modifier;
    }
}
