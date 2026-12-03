package com.stytch.sdk.ui.b2b;

import com.stytch.sdk.ui.b2b.data.AuthenticationResult;
import com.stytch.sdk.ui.b2b.data.StytchB2BUIConfig;
import defpackage.a37;
import defpackage.dc;
import defpackage.du3;
import defpackage.ob;
import defpackage.rg6;
import defpackage.xb;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
final class StytchB2BAuthImpl implements du3, StytchB2BAuth {
    public static final Companion Companion = new Companion(null);
    private static final String REGISTRY_KEY = "STYTCH_AUTHENTICATION_REGISTRY_KEY";
    private final Function1 onAuthenticated;
    private final dc registry;
    private xb resultLauncher;

    public StytchB2BAuthImpl(dc dcVar, a37 a37Var, Function1 function1) {
        dcVar.getClass();
        a37Var.getClass();
        function1.getClass();
        this.registry = dcVar;
        this.onAuthenticated = function1;
        a37Var.getLifecycle().a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$0(StytchB2BAuthImpl stytchB2BAuthImpl, AuthenticationResult authenticationResult) {
        authenticationResult.getClass();
        stytchB2BAuthImpl.onAuthenticated.invoke(authenticationResult);
    }

    @Override // com.stytch.sdk.ui.b2b.StytchB2BAuth
    public void authenticate(StytchB2BUIConfig stytchB2BUIConfig) {
        stytchB2BUIConfig.getClass();
        xb xbVar = this.resultLauncher;
        if (xbVar != null) {
            xbVar.a(stytchB2BUIConfig, null);
        } else {
            rg6.l("resultLauncher");
            throw null;
        }
    }

    @Override // defpackage.du3
    public void onCreate(a37 a37Var) {
        a37Var.getClass();
        this.resultLauncher = this.registry.c(REGISTRY_KEY, new StytchB2BAuthenticationContract(), new ob() { // from class: com.stytch.sdk.ui.b2b.a
            @Override // defpackage.ob
            public final void b(Object obj) {
                StytchB2BAuthImpl.onCreate$lambda$0(this.a, (AuthenticationResult) obj);
            }
        });
    }

    @Override // defpackage.du3
    public void onDestroy(a37 a37Var) {
        a37Var.getClass();
    }

    @Override // defpackage.du3
    public void onPause(a37 a37Var) {
        a37Var.getClass();
    }

    @Override // defpackage.du3
    public void onResume(a37 a37Var) {
        a37Var.getClass();
    }

    @Override // defpackage.du3
    public void onStart(a37 a37Var) {
        a37Var.getClass();
    }

    @Override // defpackage.du3
    public void onStop(a37 a37Var) {
        a37Var.getClass();
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
