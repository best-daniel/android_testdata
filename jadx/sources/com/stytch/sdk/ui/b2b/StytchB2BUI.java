package com.stytch.sdk.ui.b2b;

import com.stytch.sdk.b2b.StytchB2BClient;
import com.stytch.sdk.common.network.models.BootstrapData;
import com.stytch.sdk.ui.b2b.data.StytchB2BProductConfig;
import com.stytch.sdk.ui.b2b.data.StytchB2BUIConfig;
import com.stytch.sdk.ui.shared.data.StytchStyles;
import defpackage.g23;
import defpackage.oq3;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class StytchB2BUI {
    public static final int $stable = 8;
    private final g23 activity;
    private final StytchB2BAuthHandler authHandler;
    private final StytchB2BProductConfig productConfig;
    private final StytchStyles styles;

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Builder {
        public static final int $stable = 8;
        private g23 activity;
        private Function1 onAuthenticated;
        private StytchB2BProductConfig productConfig;
        private StytchStyles styles;

        public final Builder activity(g23 g23Var) {
            g23Var.getClass();
            this.activity = g23Var;
            return this;
        }

        public final StytchB2BUI build() {
            return new StytchB2BUI(this.activity, this.styles, this.productConfig, this.onAuthenticated, null);
        }

        public final Builder onAuthenticated(Function1 function1) {
            function1.getClass();
            this.onAuthenticated = function1;
            return this;
        }

        public final Builder productConfig(StytchB2BProductConfig stytchB2BProductConfig) {
            stytchB2BProductConfig.getClass();
            this.productConfig = stytchB2BProductConfig;
            return this;
        }

        public final Builder styles(StytchStyles stytchStyles) {
            stytchStyles.getClass();
            this.styles = stytchStyles;
            return this;
        }
    }

    private StytchB2BUI(g23 g23Var, StytchStyles stytchStyles, StytchB2BProductConfig stytchB2BProductConfig, Function1 function1) {
        if (g23Var == null) {
            oq3.n("Missing required activity");
            throw null;
        }
        if (function1 == null) {
            oq3.n("Missing required authentication result handler");
            throw null;
        }
        this.activity = g23Var;
        this.styles = stytchStyles == null ? new StytchStyles(null, null, 3, null) : stytchStyles;
        this.productConfig = stytchB2BProductConfig == null ? new StytchB2BProductConfig(null, null, null, null, null, null, null, null, false, false, null, null, null, 8191, null) : stytchB2BProductConfig;
        this.authHandler = new StytchB2BAuthHandler(g23Var, function1);
    }

    public final void authenticate() {
        this.authHandler.authenticate(new StytchB2BUIConfig(this.productConfig, this.styles, getBootstrapData$sdk_release()));
    }

    public final BootstrapData getBootstrapData$sdk_release() {
        return StytchB2BClient.INSTANCE.getConfigurationManager$sdk_release().getBootstrapData$sdk_release();
    }

    public /* synthetic */ StytchB2BUI(g23 g23Var, StytchStyles stytchStyles, StytchB2BProductConfig stytchB2BProductConfig, Function1 function1, DefaultConstructorMarker defaultConstructorMarker) {
        this(g23Var, stytchStyles, stytchB2BProductConfig, function1);
    }
}
