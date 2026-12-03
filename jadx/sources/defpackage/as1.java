package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class as1 implements bb5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ File b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Modifier d;
    public final /* synthetic */ ma5 e;
    public final /* synthetic */ int f;

    public /* synthetic */ as1(File file, boolean z, Modifier modifier, ma5 ma5Var, int i, int i2) {
        this.a = i2;
        this.b = file;
        this.c = z;
        this.d = modifier;
        this.e = ma5Var;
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
                wsd.e(this.b, this.c, this.d, this.e, (Composer) obj, iH);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iH2 = bc3.h(i2 | 1);
                wsd.h(this.b, this.c, this.d, this.e, (Composer) obj, iH2);
                break;
            default:
                ((Integer) obj2).getClass();
                int iH3 = bc3.h(i2 | 1);
                wsd.e(this.b, this.c, this.d, this.e, (Composer) obj, iH3);
                break;
        }
        return iicVar;
    }
}
