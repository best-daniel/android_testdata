package com.stytch.sdk.consumer.passkeys;

import android.app.Activity;
import android.os.CancellationSignal;
import androidx.credentials.exceptions.CreateCredentialProviderConfigurationException;
import com.stytch.sdk.common.StytchDispatchers;
import com.stytch.sdk.consumer.network.models.WebAuthnAuthenticateStartData;
import com.stytch.sdk.consumer.network.models.WebAuthnRegisterStartData;
import defpackage.ae5;
import defpackage.ag9;
import defpackage.bb5;
import defpackage.ee5;
import defpackage.g81;
import defpackage.hi3;
import defpackage.i43;
import defpackage.iic;
import defpackage.jf3;
import defpackage.ji1;
import defpackage.k6;
import defpackage.kf3;
import defpackage.kq3;
import defpackage.kv2;
import defpackage.kxe;
import defpackage.mwc;
import defpackage.nh5;
import defpackage.ni3;
import defpackage.oh3;
import defpackage.oi3;
import defpackage.oq3;
import defpackage.ui3;
import defpackage.utb;
import defpackage.wi3;
import defpackage.wye;
import defpackage.xh3;
import defpackage.yi3;
import defpackage.zd5;
import defpackage.zh3;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class PasskeysProviderImpl implements PasskeysProvider {

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.passkeys.PasskeysProviderImpl$createPublicKeyCredential$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.passkeys.PasskeysProviderImpl", f = "PasskeysImpl.kt", l = {63}, m = "createPublicKeyCredential")
    public static final class AnonymousClass1 extends kf3 {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(jf3<? super AnonymousClass1> jf3Var) {
            super(jf3Var);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PasskeysProviderImpl.this.createPublicKeyCredential(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.passkeys.PasskeysProviderImpl$createPublicKeyCredential$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.passkeys.PasskeysProviderImpl$createPublicKeyCredential$2", f = "PasskeysImpl.kt", l = {64}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends utb implements bb5 {
        final /* synthetic */ Activity $activity;
        final /* synthetic */ ni3 $createPublicKeyCredentialRequest;
        final /* synthetic */ ui3 $credentialManager;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(ui3 ui3Var, Activity activity, ni3 ni3Var, jf3<? super AnonymousClass2> jf3Var) {
            super(2, jf3Var);
            this.$credentialManager = ui3Var;
            this.$activity = activity;
            this.$createPublicKeyCredentialRequest = ni3Var;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return new AnonymousClass2(this.$credentialManager, this.$activity, this.$createPublicKeyCredentialRequest, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super hi3> jf3Var) {
            return ((AnonymousClass2) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    mwc.g(obj);
                    return obj;
                }
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(obj);
            ui3 ui3Var = this.$credentialManager;
            Activity activity = this.$activity;
            ni3 ni3Var = this.$createPublicKeyCredentialRequest;
            this.label = 1;
            ui3Var.getClass();
            ji1 ji1Var = new ji1(1, kxe.j(this));
            ji1Var.u();
            CancellationSignal cancellationSignal = new CancellationSignal();
            ji1Var.w(new i43(cancellationSignal, 2));
            k6 k6Var = new k6(ji1Var, 1);
            g81 g81Var = new g81(0);
            activity.getClass();
            ni3Var.getClass();
            yi3 yi3VarE = nh5.e(new nh5(((wi3) ui3Var).b, 1));
            if (yi3VarE == null) {
                k6Var.a(new CreateCredentialProviderConfigurationException("createCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", "androidx.credentials.TYPE_CREATE_CREDENTIAL_PROVIDER_CONFIGURATION_EXCEPTION"));
            } else {
                yi3VarE.onCreateCredential(activity, ni3Var, cancellationSignal, g81Var, k6Var);
            }
            Object objS = ji1Var.s();
            zh3 zh3Var = zh3.a;
            return objS == zh3Var ? zh3Var : objS;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.passkeys.PasskeysProviderImpl$getPublicKeyCredential$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.passkeys.PasskeysProviderImpl", f = "PasskeysImpl.kt", l = {83}, m = "getPublicKeyCredential")
    public static final class C01641 extends kf3 {
        int label;
        /* synthetic */ Object result;

        public C01641(jf3<? super C01641> jf3Var) {
            super(jf3Var);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PasskeysProviderImpl.this.getPublicKeyCredential(null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.passkeys.PasskeysProviderImpl$getPublicKeyCredential$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.passkeys.PasskeysProviderImpl$getPublicKeyCredential$2", f = "PasskeysImpl.kt", l = {84}, m = "invokeSuspend")
    public static final class C01652 extends utb implements bb5 {
        final /* synthetic */ Activity $activity;
        final /* synthetic */ ui3 $credentialManager;
        final /* synthetic */ ee5 $getPublicKeyCredentialOption;
        final /* synthetic */ Passkeys.PasskeyCredentialOptions $options;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C01652(ui3 ui3Var, Activity activity, ee5 ee5Var, Passkeys.PasskeyCredentialOptions passkeyCredentialOptions, jf3<? super C01652> jf3Var) {
            super(2, jf3Var);
            this.$credentialManager = ui3Var;
            this.$activity = activity;
            this.$getPublicKeyCredentialOption = ee5Var;
            this.$options = passkeyCredentialOptions;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return new C01652(this.$credentialManager, this.$activity, this.$getPublicKeyCredentialOption, this.$options, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super ae5> jf3Var) {
            return ((C01652) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    mwc.g(obj);
                    return obj;
                }
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(obj);
            ui3 ui3Var = this.$credentialManager;
            Activity activity = this.$activity;
            zd5 zd5Var = new zd5(kv2.m(this.$getPublicKeyCredentialOption), this.$options.getPreferImmediatelyAvailableCredentials());
            this.label = 1;
            ui3Var.getClass();
            Object objB = ui3.b(ui3Var, activity, zd5Var, this);
            zh3 zh3Var = zh3.a;
            return objB == zh3Var ? zh3Var : objB;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.stytch.sdk.consumer.passkeys.PasskeysProvider
    public Object createPublicKeyCredential(WebAuthnRegisterStartData webAuthnRegisterStartData, Passkeys.PasskeyCredentialOptions passkeyCredentialOptions, Activity activity, StytchDispatchers stytchDispatchers, jf3<? super oi3> jf3Var) {
        AnonymousClass1 anonymousClass1;
        if (jf3Var instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) jf3Var;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(jf3Var);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(jf3Var);
        }
        Object objG = anonymousClass1.result;
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            mwc.g(objG);
            ni3 ni3Var = new ni3(webAuthnRegisterStartData.getPublicKeyCredentialCreationOptions(), passkeyCredentialOptions.getPreferImmediatelyAvailableCredentials());
            activity.getClass();
            wi3 wi3Var = new wi3(activity);
            oh3 ui = stytchDispatchers.getUi();
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(wi3Var, activity, ni3Var, null);
            anonymousClass1.label = 1;
            objG = wye.g(ui, anonymousClass2, anonymousClass1);
            zh3 zh3Var = zh3.a;
            if (objG == zh3Var) {
                return zh3Var;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(objG);
        }
        objG.getClass();
        return (oi3) objG;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.stytch.sdk.consumer.passkeys.PasskeysProvider
    public Object getPublicKeyCredential(WebAuthnAuthenticateStartData webAuthnAuthenticateStartData, Passkeys.PasskeyCredentialOptions passkeyCredentialOptions, Activity activity, StytchDispatchers stytchDispatchers, jf3<? super ag9> jf3Var) {
        C01641 c01641;
        if (jf3Var instanceof C01641) {
            c01641 = (C01641) jf3Var;
            int i = c01641.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01641.label = i - Integer.MIN_VALUE;
            } else {
                c01641 = new C01641(jf3Var);
            }
        } else {
            c01641 = new C01641(jf3Var);
        }
        Object objG = c01641.result;
        int i2 = c01641.label;
        if (i2 == 0) {
            mwc.g(objG);
            ee5 ee5Var = new ee5(webAuthnAuthenticateStartData.getPublicKeyCredentialRequestOptions());
            activity.getClass();
            wi3 wi3Var = new wi3(activity);
            oh3 ui = stytchDispatchers.getUi();
            C01652 c01652 = new C01652(wi3Var, activity, ee5Var, passkeyCredentialOptions, null);
            c01641.label = 1;
            objG = wye.g(ui, c01652, c01641);
            zh3 zh3Var = zh3.a;
            if (objG == zh3Var) {
                return zh3Var;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(objG);
        }
        return (ag9) ((ae5) objG).a;
    }
}
