package com.pickle.client.app.auth;

import android.content.Context;
import android.util.Log;
import com.kakao.sdk.common.model.ApplicationContextInfo;
import com.kakao.sdk.common.model.ApprovalType;
import com.kakao.sdk.common.model.SdkIdentifier;
import com.kakao.sdk.common.model.ServerHosts;
import com.kakao.sdk.user.AppLifecycleObserver;
import defpackage.bk7;
import defpackage.bka;
import defpackage.hj7;
import defpackage.mvd;
import defpackage.na9;
import defpackage.nq6;
import defpackage.rg6;
import defpackage.v27;
import defpackage.xub;
import defpackage.zwa;
import okhttp3.MediaType;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class h {
    public static volatile String d;
    public final bk7 a;
    public final hj7 b;
    public final boolean c;

    static {
        MediaType mediaType = hj7.h;
    }

    public h(Context context, zwa zwaVar, bk7 bk7Var, hj7 hj7Var) {
        zwaVar.getClass();
        this.a = bk7Var;
        this.b = hj7Var;
        String strA = g.a(zwaVar);
        if (strA == null) {
            this.c = false;
            return;
        }
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        if (!rg6.d(d, strA)) {
            ApplicationContextInfo applicationContextInfo = nq6.a;
            String strConcat = "kakao".concat(strA);
            ServerHosts serverHosts = new ServerHosts();
            ApprovalType approvalType = new ApprovalType();
            SdkIdentifier sdkIdentifier = new SdkIdentifier();
            nq6.b = serverHosts;
            nq6.c = false;
            nq6.d = approvalType;
            nq6.a = new ApplicationContextInfo(applicationContext, strA, strConcat, (String) nq6.e.getValue(), sdkIdentifier);
            try {
                AppLifecycleObserver.Companion companion = AppLifecycleObserver.Companion;
                Object objInvoke = AppLifecycleObserver.class.getDeclaredMethod("getInstance", null).invoke(AppLifecycleObserver.class, null);
                objInvoke.getClass();
                na9.X.f.a((v27) objInvoke);
            } catch (Exception e) {
                xub xubVar = bka.d;
                mvd.d("Failed to register AppLifecycleObserver " + e);
            }
            d = strA;
            Log.i("KakaoSignInFlow", "kakao_sdk_init");
        }
        this.c = true;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0075, code lost:
    
        if (r11 == r8) goto L34;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(android.app.Activity r10, defpackage.kf3 r11) throws com.pickle.client.app.auth.IdentitySignInFailure.Unavailable, com.pickle.client.app.auth.IdentitySignInFailure.Cancelled, com.pickle.client.app.auth.IdentitySignInFailure.Failed {
        /*
            Method dump skipped, instruction units count: 224
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pickle.client.app.auth.h.a(android.app.Activity, kf3):java.lang.Object");
    }
}
