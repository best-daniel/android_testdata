package defpackage;

import androidx.compose.runtime.Composer;
import androidx.compose.ui.Modifier;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class am implements bb5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Modifier b;
    public final /* synthetic */ int c;

    public /* synthetic */ am(Modifier modifier, int i, int i2) {
        this.a = 0;
        this.b = modifier;
        this.c = i2;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        iic iicVar = iic.a;
        int i2 = this.c;
        Modifier modifier = this.b;
        Composer composer = (Composer) obj;
        Integer num = (Integer) obj2;
        switch (i) {
            case 0:
                num.getClass();
                cm.b(modifier, composer, bc3.h(1), i2);
                break;
            case 1:
                num.getClass();
                yv0.a(modifier, composer, bc3.h(i2 | 1));
                break;
            default:
                num.intValue();
                my0.a(modifier, composer, bc3.h(i2 | 1));
                break;
        }
        return iicVar;
    }

    public /* synthetic */ am(Modifier modifier, int i, int i2, byte b) {
        this.a = i2;
        this.b = modifier;
        this.c = i;
    }
}
