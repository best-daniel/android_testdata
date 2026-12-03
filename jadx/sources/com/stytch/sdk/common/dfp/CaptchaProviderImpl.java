package com.stytch.sdk.common.dfp;

import android.app.Application;
import com.google.android.recaptcha.Recaptcha;
import com.google.android.recaptcha.RecaptchaAction;
import com.google.android.recaptcha.RecaptchaClient;
import defpackage.bb5;
import defpackage.fv3;
import defpackage.gv9;
import defpackage.iic;
import defpackage.in7;
import defpackage.jf3;
import defpackage.kf3;
import defpackage.kq3;
import defpackage.mwc;
import defpackage.oq3;
import defpackage.q84;
import defpackage.rg6;
import defpackage.sob;
import defpackage.utb;
import defpackage.wye;
import defpackage.xh3;
import defpackage.zh3;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class CaptchaProviderImpl implements CaptchaProvider {
    public static final int $stable = 8;
    private RecaptchaClient recaptchaClient;

    /* JADX INFO: renamed from: com.stytch.sdk.common.dfp.CaptchaProviderImpl$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.common.dfp.CaptchaProviderImpl$1", f = "CaptchaProvider.kt", l = {30}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends utb implements bb5 {
        final /* synthetic */ Application $application;
        final /* synthetic */ String $siteKey;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Application application, String str, jf3<? super AnonymousClass1> jf3Var) {
            super(2, jf3Var);
            this.$application = application;
            this.$siteKey = str;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return CaptchaProviderImpl.this.new AnonymousClass1(this.$application, this.$siteKey, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((AnonymousClass1) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            CaptchaProviderImpl captchaProviderImpl;
            int i = this.label;
            if (i == 0) {
                mwc.g(obj);
                CaptchaProviderImpl captchaProviderImpl2 = CaptchaProviderImpl.this;
                Recaptcha recaptcha = Recaptcha.INSTANCE;
                Application application = this.$application;
                String str = this.$siteKey;
                this.L$0 = captchaProviderImpl2;
                this.label = 1;
                Object objFetchClient = recaptcha.fetchClient(application, str, this);
                zh3 zh3Var = zh3.a;
                if (objFetchClient == zh3Var) {
                    return zh3Var;
                }
                obj = objFetchClient;
                captchaProviderImpl = captchaProviderImpl2;
            } else {
                if (i != 1) {
                    oq3.j("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                captchaProviderImpl = (CaptchaProviderImpl) this.L$0;
                mwc.g(obj);
            }
            captchaProviderImpl.recaptchaClient = (RecaptchaClient) obj;
            return iic.a;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.common.dfp.CaptchaProviderImpl$executeRecaptcha$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.common.dfp.CaptchaProviderImpl", f = "CaptchaProvider.kt", l = {37}, m = "executeRecaptcha")
    public static final class C01381 extends kf3 {
        int label;
        /* synthetic */ Object result;

        public C01381(jf3<? super C01381> jf3Var) {
            super(jf3Var);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CaptchaProviderImpl.this.executeRecaptcha(this);
        }
    }

    public CaptchaProviderImpl(Application application, xh3 xh3Var, String str) {
        application.getClass();
        xh3Var.getClass();
        if (str == null || sob.K(str)) {
            return;
        }
        fv3 fv3Var = q84.a;
        wye.e(xh3Var, in7.a, null, new AnonymousClass1(application, str, null), 2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.stytch.sdk.common.dfp.CaptchaProvider
    public Object executeRecaptcha(jf3<? super String> jf3Var) {
        C01381 c01381;
        Object objMo8executegIAlus;
        if (jf3Var instanceof C01381) {
            c01381 = (C01381) jf3Var;
            int i = c01381.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01381.label = i - Integer.MIN_VALUE;
            } else {
                c01381 = new C01381(jf3Var);
            }
        } else {
            c01381 = new C01381(jf3Var);
        }
        Object obj = c01381.result;
        int i2 = c01381.label;
        if (i2 == 0) {
            mwc.g(obj);
            if (!getCaptchaIsConfigured()) {
                return "";
            }
            RecaptchaClient recaptchaClient = this.recaptchaClient;
            if (recaptchaClient == null) {
                rg6.l("recaptchaClient");
                throw null;
            }
            RecaptchaAction recaptchaAction = RecaptchaAction.LOGIN;
            c01381.label = 1;
            objMo8executegIAlus = recaptchaClient.mo8executegIAlus(recaptchaAction, c01381);
            zh3 zh3Var = zh3.a;
            if (objMo8executegIAlus == zh3Var) {
                return zh3Var;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(obj);
            objMo8executegIAlus = ((gv9) obj).a;
        }
        return (String) (gv9.a(objMo8executegIAlus) == null ? objMo8executegIAlus : "");
    }

    @Override // com.stytch.sdk.common.dfp.CaptchaProvider
    public boolean getCaptchaIsConfigured() {
        return this.recaptchaClient != null;
    }
}
