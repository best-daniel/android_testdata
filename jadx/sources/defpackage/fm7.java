package defpackage;

import androidx.compose.runtime.Composer;
import com.stytch.sdk.ui.b2b.screens.mfaEnrollmentSelection.MFAEnrollmentSelectionKt;
import com.stytch.sdk.ui.b2b.screens.recoveryCodesSave.RecoveryCodesSaveScreenKt;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class fm7 implements bb5 {
    public final /* synthetic */ int a;
    public final /* synthetic */ List b;
    public final /* synthetic */ Function1 c;
    public final /* synthetic */ int d;

    public /* synthetic */ fm7(List list, Function1 function1, int i, int i2) {
        this.a = i2;
        this.b = list;
        this.c = function1;
        this.d = i;
    }

    @Override // defpackage.bb5
    public final Object invoke(Object obj, Object obj2) {
        int i = this.a;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        switch (i) {
            case 0:
                return MFAEnrollmentSelectionKt.MFAEnrollmentSelectionScreenComposable$lambda$8(this.b, this.c, this.d, composer, iIntValue);
            default:
                return RecoveryCodesSaveScreenKt.RecoveryCodesSaveScreenComposable$lambda$17(this.b, this.c, this.d, composer, iIntValue);
        }
    }
}
