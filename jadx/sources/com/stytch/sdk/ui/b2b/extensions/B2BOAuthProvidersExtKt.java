package com.stytch.sdk.ui.b2b.extensions;

import androidx.compose.runtime.Composer;
import com.stytch.sdk.R;
import com.stytch.sdk.ui.b2b.data.B2BOAuthProviders;
import defpackage.ih1;
import defpackage.ir8;
import defpackage.pof;
import defpackage.qc5;
import defpackage.x21;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class B2BOAuthProvidersExtKt {

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[B2BOAuthProviders.values().length];
            try {
                iArr[B2BOAuthProviders.GOOGLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[B2BOAuthProviders.MICROSOFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[B2BOAuthProviders.GITHUB.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[B2BOAuthProviders.SLACK.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[B2BOAuthProviders.HUBSPOT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final ir8 toPainterResource(B2BOAuthProviders b2BOAuthProviders, Composer composer, int i) {
        ir8 ir8VarD;
        b2BOAuthProviders.getClass();
        qc5 qc5Var = (qc5) composer;
        qc5Var.e0(-590700266);
        int i2 = WhenMappings.$EnumSwitchMapping$0[b2BOAuthProviders.ordinal()];
        if (i2 == 1) {
            qc5Var.e0(164411117);
            ir8VarD = pof.d(qc5Var, R.drawable.google);
            qc5Var.q(false);
        } else if (i2 == 2) {
            qc5Var.e0(164413648);
            ir8VarD = pof.d(qc5Var, R.drawable.microsoft);
            qc5Var.q(false);
        } else if (i2 == 3) {
            qc5Var.e0(164416173);
            ir8VarD = pof.d(qc5Var, R.drawable.github);
            qc5Var.q(false);
        } else if (i2 == 4) {
            qc5Var.e0(164418572);
            ir8VarD = pof.d(qc5Var, R.drawable.slack);
            qc5Var.q(false);
        } else {
            if (i2 != 5) {
                throw ih1.n(qc5Var, 164409883, false);
            }
            qc5Var.e0(164421006);
            ir8VarD = pof.d(qc5Var, R.drawable.hubspot);
            qc5Var.q(false);
        }
        qc5Var.q(false);
        return ir8VarD;
    }

    public static final String toTitle(B2BOAuthProviders b2BOAuthProviders) {
        b2BOAuthProviders.getClass();
        int i = WhenMappings.$EnumSwitchMapping$0[b2BOAuthProviders.ordinal()];
        if (i == 1) {
            return "Google";
        }
        if (i == 2) {
            return "Microsoft";
        }
        if (i == 3) {
            return "Github";
        }
        if (i == 4) {
            return "Slack";
        }
        if (i == 5) {
            return "Hubspot";
        }
        x21.d();
        return null;
    }
}
