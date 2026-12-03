package com.stytch.sdk.ui.b2b.extensions;

import androidx.compose.runtime.Composer;
import com.stytch.sdk.R;
import com.stytch.sdk.b2b.network.models.SSOActiveConnection;
import defpackage.ir8;
import defpackage.pof;
import defpackage.qc5;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class SSOActiveConnectionExtKt {
    /* JADX WARN: Code duplicated, block: B:23:0x0071  */
    public static final ir8 toPainterResource(SSOActiveConnection sSOActiveConnection, Composer composer, int i) {
        ir8 ir8VarD;
        sSOActiveConnection.getClass();
        qc5 qc5Var = (qc5) composer;
        qc5Var.e0(144402838);
        String identityProvider = sSOActiveConnection.getIdentityProvider();
        if (identityProvider == null) {
            qc5Var.e0(164417706);
            ir8VarD = pof.d(qc5Var, R.drawable.sso);
            qc5Var.q(false);
        } else {
            int iHashCode = identityProvider.hashCode();
            if (iHashCode != -840795647) {
                if (iHashCode != -728341829) {
                    if (iHashCode == 3413321 && identityProvider.equals("okta")) {
                        qc5Var.e0(164415979);
                        ir8VarD = pof.d(qc5Var, R.drawable.okta);
                        qc5Var.q(false);
                    } else {
                        qc5Var.e0(164417706);
                        ir8VarD = pof.d(qc5Var, R.drawable.sso);
                        qc5Var.q(false);
                    }
                } else if (identityProvider.equals("microsoft-entra")) {
                    qc5Var.e0(164414032);
                    ir8VarD = pof.d(qc5Var, R.drawable.microsoft);
                    qc5Var.q(false);
                } else {
                    qc5Var.e0(164417706);
                    ir8VarD = pof.d(qc5Var, R.drawable.sso);
                    qc5Var.q(false);
                }
            } else if (identityProvider.equals("google-workspace")) {
                qc5Var.e0(164411821);
                ir8VarD = pof.d(qc5Var, R.drawable.google);
                qc5Var.q(false);
            } else {
                qc5Var.e0(164417706);
                ir8VarD = pof.d(qc5Var, R.drawable.sso);
                qc5Var.q(false);
            }
        }
        qc5Var.q(false);
        return ir8VarD;
    }
}
