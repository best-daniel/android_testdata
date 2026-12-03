package com.stytch.sdk.ui.b2c.screens;

import androidx.compose.runtime.Composer;
import androidx.fragment.app.g;
import com.stytch.sdk.ui.b2c.data.ApplicationUIState;
import com.stytch.sdk.ui.b2c.data.OAuthProvider;
import com.stytch.sdk.ui.b2c.data.StytchProductConfig;
import defpackage.bb5;
import defpackage.bc3;
import defpackage.cua;
import defpackage.eua;
import defpackage.iic;
import defpackage.ma5;
import defpackage.obb;
import defpackage.q58;
import defpackage.wye;
import defpackage.xh3;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class MainScreenKt {

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[TabTypes.values().length];
            try {
                iArr[TabTypes.EMAIL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TabTypes.SMS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TabTypes.WHATSAPP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[ProductComponent.values().length];
            try {
                iArr2[ProductComponent.BUTTONS.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[ProductComponent.BIOMETRICS.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[ProductComponent.DIVIDER.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[ProductComponent.INPUTS.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 34031. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    public static final void MainScreenComposable(com.stytch.sdk.ui.b2c.data.ApplicationUIState r59, defpackage.bb5 r60, kotlin.jvm.functions.Function1 r61, kotlin.jvm.functions.Function1 r62, kotlin.jvm.functions.Function1 r63, kotlin.jvm.functions.Function1 r64, kotlin.jvm.functions.Function1 r65, kotlin.jvm.functions.Function1 r66, defpackage.ma5 r67, java.util.List<? extends com.stytch.sdk.ui.b2c.screens.ProductComponent> r68, java.util.List<? extends com.stytch.sdk.ui.b2c.screens.TabTypes> r69, androidx.compose.runtime.Composer r70, int r71, int r72) {
        /*
            Method dump skipped, instruction units count: 3403
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.stytch.sdk.ui.b2c.screens.MainScreenKt.MainScreenComposable(com.stytch.sdk.ui.b2c.data.ApplicationUIState, bb5, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, ma5, java.util.List, java.util.List, androidx.compose.runtime.Composer, int, int):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int MainScreenComposable$lambda$2(q58 q58Var) {
        return ((obb) q58Var).k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic MainScreenComposable$lambda$22$lambda$21$lambda$11$lambda$10$lambda$9(bb5 bb5Var, OAuthProvider oAuthProvider, StytchProductConfig stytchProductConfig) {
        bb5Var.invoke(oAuthProvider, stytchProductConfig);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic MainScreenComposable$lambda$22$lambda$21$lambda$11$lambda$8$lambda$7(String str, eua euaVar) {
        euaVar.getClass();
        cua.c(str, euaVar);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic MainScreenComposable$lambda$22$lambda$21$lambda$14$lambda$13(String str, eua euaVar) {
        euaVar.getClass();
        cua.c(str, euaVar);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic MainScreenComposable$lambda$22$lambda$21$lambda$16$lambda$15(Function1 function1, StytchProductConfig stytchProductConfig) {
        function1.invoke(stytchProductConfig);
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic MainScreenComposable$lambda$22$lambda$21$lambda$18$lambda$17(Function1 function1, StytchProductConfig stytchProductConfig) {
        function1.invoke(stytchProductConfig.getOtpOptions());
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic MainScreenComposable$lambda$22$lambda$21$lambda$20$lambda$19(Function1 function1, StytchProductConfig stytchProductConfig) {
        function1.invoke(stytchProductConfig.getOtpOptions());
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic MainScreenComposable$lambda$22$lambda$6$lambda$5(ma5 ma5Var) {
        ma5Var.invoke();
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final iic MainScreenComposable$lambda$23(ApplicationUIState applicationUIState, bb5 bb5Var, Function1 function1, Function1 function2, Function1 function3, Function1 function4, Function1 function5, Function1 function6, ma5 ma5Var, List list, List list2, int i, int i2, Composer composer, int i3) {
        MainScreenComposable(applicationUIState, bb5Var, function1, function2, function3, function4, function5, function6, ma5Var, list, list2, composer, bc3.h(i | 1), bc3.h(i2));
        return iic.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void MainScreenComposable$lambda$3(q58 q58Var, int i) {
        ((obb) q58Var).m(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void MainScreenComposable$loginWithBiometrics(xh3 xh3Var, g gVar) {
        wye.e(xh3Var, null, null, new MainScreenKt$MainScreenComposable$loginWithBiometrics$1(gVar, null), 3);
    }
}
