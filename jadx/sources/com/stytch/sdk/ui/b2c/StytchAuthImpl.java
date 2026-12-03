package com.stytch.sdk.ui.b2c;

import com.stytch.sdk.common.StytchResult;
import com.stytch.sdk.ui.b2c.data.StytchUIConfig;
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
final class StytchAuthImpl implements du3, StytchAuth {
    public static final Companion Companion = new Companion(null);
    private static final String REGISTRY_KEY = "STYTCH_AUTHENTICATION_REGISTRY_KEY";
    private final Function1 onAuthenticated;
    private final dc registry;
    private xb resultLauncher;

    public StytchAuthImpl(dc dcVar, a37 a37Var, Function1 function1) {
        dcVar.getClass();
        a37Var.getClass();
        function1.getClass();
        this.registry = dcVar;
        this.onAuthenticated = function1;
        a37Var.getLifecycle().a(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$0(StytchAuthImpl stytchAuthImpl, StytchResult stytchResult) {
        stytchResult.getClass();
        stytchAuthImpl.onAuthenticated.invoke(stytchResult);
    }

    @Override // com.stytch.sdk.ui.b2c.StytchAuth
    public void authenticate(StytchUIConfig stytchUIConfig) {
        stytchUIConfig.getClass();
        xb xbVar = this.resultLauncher;
        if (xbVar != null) {
            xbVar.a(stytchUIConfig, null);
        } else {
            rg6.l("resultLauncher");
            throw null;
        }
    }

    @Override // defpackage.du3
    public void onCreate(a37 a37Var) {
        a37Var.getClass();
        this.resultLauncher = this.registry.c(REGISTRY_KEY, new StytchAuthenticationContract(), new ob() { // from class: com.stytch.sdk.ui.b2c.b
            @Override // defpackage.ob
            public final void b(Object obj) {
                StytchAuthImpl.onCreate$lambda$0(this.a, (StytchResult) obj);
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
