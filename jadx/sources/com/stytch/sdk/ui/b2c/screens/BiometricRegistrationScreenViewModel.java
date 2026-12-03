package com.stytch.sdk.ui.b2c.screens;

import androidx.fragment.app.g;
import com.stytch.sdk.consumer.StytchClient;
import com.stytch.sdk.ui.b2c.data.ApplicationUIState;
import defpackage.bb5;
import defpackage.c4b;
import defpackage.e31;
import defpackage.etc;
import defpackage.hmf;
import defpackage.iic;
import defpackage.jf3;
import defpackage.kq3;
import defpackage.ktc;
import defpackage.l9a;
import defpackage.nof;
import defpackage.qj1;
import defpackage.rt0;
import defpackage.si3;
import defpackage.utb;
import defpackage.v68;
import defpackage.wye;
import defpackage.xh3;
import defpackage.yo9;
import defpackage.z3b;
import defpackage.zkb;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class BiometricRegistrationScreenViewModel extends etc {
    private final v68 _eventFlow;
    private final z3b eventFlow;
    private final l9a savedStateHandle;
    private final StytchClient stytchClient;
    private final zkb uiState;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.stytch.sdk.ui.b2c.screens.BiometricRegistrationScreenViewModel$registerBiometrics$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.ui.b2c.screens.BiometricRegistrationScreenViewModel$registerBiometrics$1", f = "BiometricRegistrationScreenViewModel.kt", l = {30, 33}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends utb implements bb5 {
        final /* synthetic */ g $context;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(g gVar, jf3<? super AnonymousClass1> jf3Var) {
            super(2, jf3Var);
            this.$context = gVar;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return BiometricRegistrationScreenViewModel.this.new AnonymousClass1(this.$context, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((AnonymousClass1) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0051, code lost:
        
            if (r0.emit(r2, r12) == r3) goto L15;
         */
        @Override // defpackage.rp0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                r12 = this;
                int r0 = r12.label
                r1 = 2
                r2 = 1
                zh3 r3 = defpackage.zh3.a
                if (r0 == 0) goto L1b
                if (r0 == r2) goto L17
                if (r0 != r1) goto L10
                defpackage.mwc.g(r13)
                goto L54
            L10:
                java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                defpackage.oq3.j(r12)
                r12 = 0
                return r12
            L17:
                defpackage.mwc.g(r13)
                goto L3e
            L1b:
                defpackage.mwc.g(r13)
                com.stytch.sdk.ui.b2c.screens.BiometricRegistrationScreenViewModel r13 = com.stytch.sdk.ui.b2c.screens.BiometricRegistrationScreenViewModel.this
                com.stytch.sdk.ui.b2c.screens.BiometricRegistrationScreenViewModel.access$getStytchClient$p(r13)
                com.stytch.sdk.consumer.biometrics.Biometrics r13 = com.stytch.sdk.consumer.StytchClient.getBiometrics()
                com.stytch.sdk.consumer.biometrics.Biometrics$RegisterParameters r4 = new com.stytch.sdk.consumer.biometrics.Biometrics$RegisterParameters
                androidx.fragment.app.g r5 = r12.$context
                r10 = 30
                r11 = 0
                r6 = 0
                r7 = 0
                r8 = 0
                r9 = 0
                r4.<init>(r5, r6, r7, r8, r9, r10, r11)
                r12.label = r2
                java.lang.Object r13 = r13.register(r4, r12)
                if (r13 != r3) goto L3e
                goto L53
            L3e:
                com.stytch.sdk.common.StytchResult r13 = (com.stytch.sdk.common.StytchResult) r13
                com.stytch.sdk.ui.b2c.screens.BiometricRegistrationScreenViewModel r0 = com.stytch.sdk.ui.b2c.screens.BiometricRegistrationScreenViewModel.this
                v68 r0 = com.stytch.sdk.ui.b2c.screens.BiometricRegistrationScreenViewModel.access$get_eventFlow$p(r0)
                com.stytch.sdk.ui.b2c.data.EventState$Authenticated r2 = new com.stytch.sdk.ui.b2c.data.EventState$Authenticated
                r2.<init>(r13)
                r12.label = r1
                java.lang.Object r12 = r0.emit(r2, r12)
                if (r12 != r3) goto L54
            L53:
                return r3
            L54:
                iic r12 = defpackage.iic.a
                return r12
            */
            throw new UnsupportedOperationException("Method not decompiled: com.stytch.sdk.ui.b2c.screens.BiometricRegistrationScreenViewModel.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public BiometricRegistrationScreenViewModel(l9a l9aVar, StytchClient stytchClient) {
        l9aVar.getClass();
        stytchClient.getClass();
        this.savedStateHandle = l9aVar;
        this.stytchClient = stytchClient;
        this.uiState = l9aVar.a(ApplicationUIState.SAVED_STATE_KEY, new ApplicationUIState(null, null, null, null, false, false, null, false, 255, null));
        c4b c4bVarB = hmf.b(0, 0, null, 7);
        this._eventFlow = c4bVarB;
        this.eventFlow = qj1.b(c4bVarB);
    }

    public final z3b getEventFlow() {
        return this.eventFlow;
    }

    public final zkb getUiState() {
        return this.uiState;
    }

    public final void registerBiometrics(g gVar) {
        gVar.getClass();
        wye.e(nof.c(this), null, null, new AnonymousClass1(gVar, null), 3);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final BiometricRegistrationScreenViewModel factory$lambda$1$lambda$0(l9a l9aVar, si3 si3Var) {
            si3Var.getClass();
            return new BiometricRegistrationScreenViewModel(l9aVar, StytchClient.INSTANCE);
        }

        public final ktc factory(l9a l9aVar) {
            l9aVar.getClass();
            e31 e31Var = new e31(2);
            e31Var.b(yo9.a(BiometricRegistrationScreenViewModel.class), new rt0(l9aVar, 0));
            return e31Var.c();
        }

        private Companion() {
        }
    }
}
