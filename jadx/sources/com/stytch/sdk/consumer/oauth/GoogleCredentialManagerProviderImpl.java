package com.stytch.sdk.consumer.oauth;

import android.app.Activity;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import com.google.android.libraries.identity.googleid.GoogleIdTokenParsingException;
import com.stytch.sdk.common.StytchDispatchers;
import defpackage.ae5;
import defpackage.bb5;
import defpackage.ce5;
import defpackage.dh5;
import defpackage.iic;
import defpackage.jf3;
import defpackage.jv2;
import defpackage.kq3;
import defpackage.mwc;
import defpackage.oq3;
import defpackage.ui3;
import defpackage.utb;
import defpackage.wi3;
import defpackage.wye;
import defpackage.xh3;
import defpackage.zd5;
import defpackage.zh3;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class GoogleCredentialManagerProviderImpl implements GoogleCredentialManagerProvider {
    public static final int $stable = 0;

    /* JADX INFO: renamed from: com.stytch.sdk.consumer.oauth.GoogleCredentialManagerProviderImpl$getSignInWithGoogleCredential$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.consumer.oauth.GoogleCredentialManagerProviderImpl$getSignInWithGoogleCredential$2", f = "GoogleOneTapImpl.kt", l = {66}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends utb implements bb5 {
        final /* synthetic */ Activity $activity;
        final /* synthetic */ ui3 $credentialManager;
        final /* synthetic */ zd5 $request;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(ui3 ui3Var, Activity activity, zd5 zd5Var, jf3<? super AnonymousClass2> jf3Var) {
            super(2, jf3Var);
            this.$credentialManager = ui3Var;
            this.$activity = activity;
            this.$request = zd5Var;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return new AnonymousClass2(this.$credentialManager, this.$activity, this.$request, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super ae5> jf3Var) {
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
            zd5 zd5Var = this.$request;
            this.label = 1;
            ui3Var.getClass();
            Object objB = ui3.b(ui3Var, activity, zd5Var, this);
            zh3 zh3Var = zh3.a;
            return objB == zh3Var ? zh3Var : objB;
        }
    }

    @Override // com.stytch.sdk.consumer.oauth.GoogleCredentialManagerProvider
    public dh5 createTokenCredential(Bundle bundle) throws GoogleIdTokenParsingException {
        bundle.getClass();
        try {
            String string = bundle.getString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_ID");
            String string2 = bundle.getString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_ID_TOKEN");
            String string3 = bundle.getString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_DISPLAY_NAME");
            String string4 = bundle.getString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_FAMILY_NAME");
            String string5 = bundle.getString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_GIVEN_NAME");
            Uri uri = Build.VERSION.SDK_INT >= 33 ? (Uri) bundle.getParcelable("com.google.android.libraries.identity.googleid.BUNDLE_KEY_PROFILE_PICTURE_URI", Uri.class) : (Uri) bundle.getParcelable("com.google.android.libraries.identity.googleid.BUNDLE_KEY_PROFILE_PICTURE_URI");
            String string6 = bundle.getString("com.google.android.libraries.identity.googleid.BUNDLE_KEY_PHONE_NUMBER");
            string.getClass();
            string2.getClass();
            return new dh5(string, string2, string3, string4, string5, uri, string6);
        } catch (Exception e) {
            throw new GoogleIdTokenParsingException(e);
        }
    }

    @Override // com.stytch.sdk.consumer.oauth.GoogleCredentialManagerProvider
    public Object getSignInWithGoogleCredential(Activity activity, StytchDispatchers stytchDispatchers, String str, boolean z, String str2, jf3<? super ae5> jf3Var) {
        activity.getClass();
        wi3 wi3Var = new wi3(activity);
        str.getClass();
        if (str.length() <= 0) {
            oq3.n("serverClientId should not be empty");
            return null;
        }
        ce5 ce5Var = new ce5(str, str2, z);
        ArrayList arrayList = new ArrayList();
        arrayList.add(ce5Var);
        return wye.g(stytchDispatchers.getUi(), new AnonymousClass2(wi3Var, activity, new zd5(jv2.v0(arrayList), true), null), jf3Var);
    }
}
