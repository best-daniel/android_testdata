package com.stytch.sdk.ui.shared.theme;

import androidx.compose.runtime.g;
import com.stytch.sdk.common.network.models.BootstrapData;
import com.stytch.sdk.ui.b2b.data.StytchB2BProductConfig;
import com.stytch.sdk.ui.b2c.data.StytchProductConfig;
import com.stytch.sdk.ui.shared.data.StytchTheme;
import defpackage.nf4;
import defpackage.vo2;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class CompositionLocalProvidersKt {
    private static final g LocalStytchTheme = new nf4(1, new vo2(9));
    private static final g LocalStytchTypography = new nf4(1, new vo2(10));
    private static final g LocalStytchProductConfig = new nf4(1, new vo2(11));
    private static final g LocalStytchB2BProductConfig = new nf4(1, new vo2(12));
    private static final g LocalStytchBootstrapData = new nf4(1, new vo2(13));

    /* JADX INFO: Access modifiers changed from: private */
    public static final StytchB2BProductConfig LocalStytchB2BProductConfig$lambda$3() {
        return new StytchB2BProductConfig(null, null, null, null, null, null, null, null, false, false, null, null, null, 8191, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final BootstrapData LocalStytchBootstrapData$lambda$4() {
        return new BootstrapData(false, null, null, null, false, false, false, false, null, false, false, null, null, null, null, 32767, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final StytchProductConfig LocalStytchProductConfig$lambda$2() {
        return new StytchProductConfig(null, null, null, null, null, null, null, null, null, 511, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final StytchTheme LocalStytchTheme$lambda$0() {
        return StytchTheme.Companion.defaultLightTheme();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final StytchTypography LocalStytchTypography$lambda$1() {
        return new StytchTypography(null, null, null, null, null, null, 63, null);
    }

    public static final g getLocalStytchB2BProductConfig() {
        return LocalStytchB2BProductConfig;
    }

    public static final g getLocalStytchBootstrapData() {
        return LocalStytchBootstrapData;
    }

    public static final g getLocalStytchProductConfig() {
        return LocalStytchProductConfig;
    }

    public static final g getLocalStytchTheme() {
        return LocalStytchTheme;
    }

    public static final g getLocalStytchTypography() {
        return LocalStytchTypography;
    }
}
