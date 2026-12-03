package defpackage;

import androidx.compose.runtime.Composer;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class hu1 implements bb5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ v1b c;
    public final /* synthetic */ tc6 d;
    public final /* synthetic */ Map e;
    public final /* synthetic */ int f;

    public /* synthetic */ hu1(String str, v1b v1bVar, tc6 tc6Var, Map map, int i, int i2) {
        this.a = i2;
        this.b = str;
        this.c = v1bVar;
        this.d = tc6Var;
        this.e = map;
        this.f = i;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        iic iicVar = iic.a;
        int i2 = this.f;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                int iH = bc3.h(i2 | 1);
                v5f.b(this.b, this.c, this.d, this.e, (Composer) obj, iH);
                break;
            default:
                ((Integer) obj2).getClass();
                int iH2 = bc3.h(i2 | 1);
                i1a.f(this.b, this.c, this.d, this.e, (Composer) obj, iH2);
                break;
        }
        return iicVar;
    }
}
