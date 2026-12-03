package defpackage;

import com.stytch.sdk.ui.b2b.screens.recoveryCodesSave.RecoveryCodesSaveScreenKt;
import com.stytch.sdk.ui.b2b.screens.totpEnrollment.TOTPEnrollmentScreenKt;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class dn9 implements ma5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ gt2 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ y68 d;

    public /* synthetic */ dn9(gt2 gt2Var, String str, y68 y68Var, int i) {
        this.a = i;
        this.b = gt2Var;
        this.c = str;
        this.d = y68Var;
    }

    @Override // defpackage.ma5
    public final Object invoke() {
        int i = this.a;
        y68 y68Var = this.d;
        String str = this.c;
        gt2 gt2Var = this.b;
        switch (i) {
            case 0:
                return RecoveryCodesSaveScreenKt.RecoveryCodesSaveScreenComposable$lambda$16$lambda$13$lambda$12$lambda$11(gt2Var, str, y68Var);
            default:
                return TOTPEnrollmentScreenKt.TOTPEnrollmentScreenComposable$lambda$18$lambda$13$lambda$12(gt2Var, str, y68Var);
        }
    }
}
