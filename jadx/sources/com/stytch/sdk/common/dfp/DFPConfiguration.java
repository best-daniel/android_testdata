package com.stytch.sdk.common.dfp;

import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import com.stytch.sdk.common.network.models.DFPProtectedAuthMode;
import defpackage.ksb;
import defpackage.rg6;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@JacocoExcludeGenerated
public final class DFPConfiguration {
    public static final int $stable = 0;
    private final CaptchaProvider captchaProvider;
    private final boolean dfpProtectedAuthEnabled;
    private final DFPProtectedAuthMode dfpProtectedAuthMode;
    private final DFPProvider dfpProvider;

    public DFPConfiguration(DFPProvider dFPProvider, CaptchaProvider captchaProvider, boolean z, DFPProtectedAuthMode dFPProtectedAuthMode) {
        dFPProvider.getClass();
        captchaProvider.getClass();
        dFPProtectedAuthMode.getClass();
        this.dfpProvider = dFPProvider;
        this.captchaProvider = captchaProvider;
        this.dfpProtectedAuthEnabled = z;
        this.dfpProtectedAuthMode = dFPProtectedAuthMode;
    }

    public static /* synthetic */ DFPConfiguration copy$default(DFPConfiguration dFPConfiguration, DFPProvider dFPProvider, CaptchaProvider captchaProvider, boolean z, DFPProtectedAuthMode dFPProtectedAuthMode, int i, Object obj) {
        if ((i & 1) != 0) {
            dFPProvider = dFPConfiguration.dfpProvider;
        }
        if ((i & 2) != 0) {
            captchaProvider = dFPConfiguration.captchaProvider;
        }
        if ((i & 4) != 0) {
            z = dFPConfiguration.dfpProtectedAuthEnabled;
        }
        if ((i & 8) != 0) {
            dFPProtectedAuthMode = dFPConfiguration.dfpProtectedAuthMode;
        }
        return dFPConfiguration.copy(dFPProvider, captchaProvider, z, dFPProtectedAuthMode);
    }

    public final DFPProvider component1() {
        return this.dfpProvider;
    }

    public final CaptchaProvider component2() {
        return this.captchaProvider;
    }

    public final boolean component3() {
        return this.dfpProtectedAuthEnabled;
    }

    public final DFPProtectedAuthMode component4() {
        return this.dfpProtectedAuthMode;
    }

    public final DFPConfiguration copy(DFPProvider dFPProvider, CaptchaProvider captchaProvider, boolean z, DFPProtectedAuthMode dFPProtectedAuthMode) {
        dFPProvider.getClass();
        captchaProvider.getClass();
        dFPProtectedAuthMode.getClass();
        return new DFPConfiguration(dFPProvider, captchaProvider, z, dFPProtectedAuthMode);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DFPConfiguration)) {
            return false;
        }
        DFPConfiguration dFPConfiguration = (DFPConfiguration) obj;
        return rg6.d(this.dfpProvider, dFPConfiguration.dfpProvider) && rg6.d(this.captchaProvider, dFPConfiguration.captchaProvider) && this.dfpProtectedAuthEnabled == dFPConfiguration.dfpProtectedAuthEnabled && this.dfpProtectedAuthMode == dFPConfiguration.dfpProtectedAuthMode;
    }

    public final CaptchaProvider getCaptchaProvider() {
        return this.captchaProvider;
    }

    public final boolean getDfpProtectedAuthEnabled() {
        return this.dfpProtectedAuthEnabled;
    }

    public final DFPProtectedAuthMode getDfpProtectedAuthMode() {
        return this.dfpProtectedAuthMode;
    }

    public final DFPProvider getDfpProvider() {
        return this.dfpProvider;
    }

    public int hashCode() {
        return this.dfpProtectedAuthMode.hashCode() + ksb.i((this.captchaProvider.hashCode() + (this.dfpProvider.hashCode() * 31)) * 31, 31, this.dfpProtectedAuthEnabled);
    }

    public String toString() {
        return "DFPConfiguration(dfpProvider=" + this.dfpProvider + ", captchaProvider=" + this.captchaProvider + ", dfpProtectedAuthEnabled=" + this.dfpProtectedAuthEnabled + ", dfpProtectedAuthMode=" + this.dfpProtectedAuthMode + ")";
    }
}
