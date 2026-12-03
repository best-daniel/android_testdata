package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import androidx.compose.runtime.Composer;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h33 implements eb5 {
    public final /* synthetic */ int a;

    public /* synthetic */ h33(int i) {
        this.a = i;
    }

    @Override // defpackage.eb5
    public final Object m(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        int i = this.a;
        iic iicVar = iic.a;
        switch (i) {
            case 0:
                c2c c2cVar = (c2c) obj;
                r1c r1cVar = (r1c) obj2;
                ma5 ma5Var = (ma5) obj3;
                Composer composer = (Composer) obj4;
                int iIntValue = ((Integer) obj5).intValue();
                int i2 = (iIntValue & 6) == 0 ? iIntValue | ((iIntValue & 8) == 0 ? ((qc5) composer).g(c2cVar) : ((qc5) composer).i(c2cVar) ? 4 : 2) : iIntValue;
                if ((iIntValue & 48) == 0) {
                    i2 |= (iIntValue & 64) == 0 ? ((qc5) composer).g(r1cVar) : ((qc5) composer).i(r1cVar) ? 32 : 16;
                }
                if ((iIntValue & 384) == 0) {
                    i2 |= ((qc5) composer).i(ma5Var) ? 256 : 128;
                }
                qc5 qc5Var = (qc5) composer;
                if (!qc5Var.V(i2 & 1, (i2 & 1171) != 1170)) {
                    qc5Var.Y();
                } else {
                    cw3.c(c2cVar, r1cVar, ma5Var, qc5Var, i2 & 1022);
                }
                break;
            case 1:
                c2c c2cVar2 = (c2c) obj;
                r1c r1cVar2 = (r1c) obj2;
                ma5 ma5Var2 = (ma5) obj3;
                Composer composer2 = (Composer) obj4;
                int iIntValue2 = ((Integer) obj5).intValue();
                int i3 = (iIntValue2 & 6) == 0 ? iIntValue2 | ((iIntValue2 & 8) == 0 ? ((qc5) composer2).g(c2cVar2) : ((qc5) composer2).i(c2cVar2) ? 4 : 2) : iIntValue2;
                if ((iIntValue2 & 48) == 0) {
                    i3 |= (iIntValue2 & 64) == 0 ? ((qc5) composer2).g(r1cVar2) : ((qc5) composer2).i(r1cVar2) ? 32 : 16;
                }
                if ((iIntValue2 & 384) == 0) {
                    i3 |= ((qc5) composer2).i(ma5Var2) ? 256 : 128;
                }
                qc5 qc5Var2 = (qc5) composer2;
                if (!qc5Var2.V(i3 & 1, (i3 & 1171) != 1170)) {
                    qc5Var2.Y();
                } else {
                    cw3.c(c2cVar2, r1cVar2, ma5Var2, qc5Var2, i3 & 1022);
                }
                break;
            default:
                boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                long j = ((p5c) obj5).a;
                String string = ((CharSequence) obj4).subSequence(p5c.f(j), p5c.e(j)).toString();
                Intent intentPutExtra = new Intent().setAction("android.intent.action.PROCESS_TEXT").setType("text/plain").putExtra("android.intent.extra.PROCESS_TEXT_READONLY", zBooleanValue);
                ActivityInfo activityInfo = ((ResolveInfo) obj2).activityInfo;
                Intent className = intentPutExtra.setClassName(activityInfo.packageName, activityInfo.name);
                className.putExtra("android.intent.extra.PROCESS_TEXT", string);
                ((Context) obj).startActivity(className);
                break;
        }
        return iicVar;
    }
}
