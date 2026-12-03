package com.stytch.sdk.ui.b2b.data;

import com.stytch.sdk.b2b.network.models.IB2BAuthDataWithMFA;
import defpackage.rg6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class HandleStepUpAuthentication implements B2BUIAction {
    public static final int $stable = 8;
    private final IB2BAuthDataWithMFA response;

    public HandleStepUpAuthentication(IB2BAuthDataWithMFA iB2BAuthDataWithMFA) {
        iB2BAuthDataWithMFA.getClass();
        this.response = iB2BAuthDataWithMFA;
    }

    public static /* synthetic */ HandleStepUpAuthentication copy$default(HandleStepUpAuthentication handleStepUpAuthentication, IB2BAuthDataWithMFA iB2BAuthDataWithMFA, int i, Object obj) {
        if ((i & 1) != 0) {
            iB2BAuthDataWithMFA = handleStepUpAuthentication.response;
        }
        return handleStepUpAuthentication.copy(iB2BAuthDataWithMFA);
    }

    public final IB2BAuthDataWithMFA component1() {
        return this.response;
    }

    public final HandleStepUpAuthentication copy(IB2BAuthDataWithMFA iB2BAuthDataWithMFA) {
        iB2BAuthDataWithMFA.getClass();
        return new HandleStepUpAuthentication(iB2BAuthDataWithMFA);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof HandleStepUpAuthentication) && rg6.d(this.response, ((HandleStepUpAuthentication) obj).response);
    }

    public final IB2BAuthDataWithMFA getResponse() {
        return this.response;
    }

    public int hashCode() {
        return this.response.hashCode();
    }

    public String toString() {
        return "HandleStepUpAuthentication(response=" + this.response + ")";
    }
}
