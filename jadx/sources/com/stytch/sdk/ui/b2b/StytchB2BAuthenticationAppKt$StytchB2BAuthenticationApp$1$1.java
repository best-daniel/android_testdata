package com.stytch.sdk.ui.b2b;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.stytch.sdk.ui.b2b.navigation.Route;
import defpackage.ba8;
import defpackage.bb5;
import defpackage.bxe;
import defpackage.ea8;
import defpackage.ha8;
import defpackage.hh3;
import defpackage.i98;
import defpackage.iic;
import defpackage.jf3;
import defpackage.jq7;
import defpackage.kq3;
import defpackage.kq7;
import defpackage.lb8;
import defpackage.mwc;
import defpackage.oa8;
import defpackage.oq3;
import defpackage.pa8;
import defpackage.qa8;
import defpackage.s16;
import defpackage.u59;
import defpackage.utb;
import defpackage.x21;
import defpackage.xh3;
import defpackage.ykf;
import defpackage.yo9;
import defpackage.z98;
import defpackage.zid;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
@kq3(c = "com.stytch.sdk.ui.b2b.StytchB2BAuthenticationAppKt$StytchB2BAuthenticationApp$1$1", f = "StytchB2BAuthenticationApp.kt", l = {}, m = "invokeSuspend")
public final class StytchB2BAuthenticationAppKt$StytchB2BAuthenticationApp$1$1 extends utb implements bb5 {
    final /* synthetic */ ha8 $navController;
    final /* synthetic */ RootAppState $rootAppState;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StytchB2BAuthenticationAppKt$StytchB2BAuthenticationApp$1$1(RootAppState rootAppState, ha8 ha8Var, jf3<? super StytchB2BAuthenticationAppKt$StytchB2BAuthenticationApp$1$1> jf3Var) {
        super(2, jf3Var);
        this.$rootAppState = rootAppState;
        this.$navController = ha8Var;
    }

    private static final iic invokeSuspend$lambda$2$lambda$1(ha8 ha8Var, qa8 qa8Var) {
        int i = ea8.B1;
        int i2 = ykf.e(ha8Var.f()).f;
        qa8Var.getClass();
        qa8Var.b = i2;
        qa8Var.c = false;
        u59 u59Var = new u59();
        invokeSuspend$lambda$2$lambda$1$lambda$0(u59Var);
        qa8Var.c = u59Var.a;
        qa8Var.d = u59Var.b;
        return iic.a;
    }

    private static final iic invokeSuspend$lambda$2$lambda$1$lambda$0(u59 u59Var) {
        u59Var.b = false;
        u59Var.a = true;
        return iic.a;
    }

    @Override // defpackage.rp0
    public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
        return new StytchB2BAuthenticationAppKt$StytchB2BAuthenticationApp$1$1(this.$rootAppState, this.$navController, jf3Var);
    }

    @Override // defpackage.bb5
    public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
        return ((StytchB2BAuthenticationAppKt$StytchB2BAuthenticationApp$1$1) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
    }

    @Override // defpackage.rp0
    public final Object invokeSuspend(Object obj) {
        String strE;
        if (this.label != 0) {
            oq3.j("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        mwc.g(obj);
        Route currentRoute = this.$rootAppState.getCurrentRoute();
        if (currentRoute != null) {
            ha8 ha8Var = this.$navController;
            ha8Var.getClass();
            qa8 qa8Var = new qa8();
            invokeSuspend$lambda$2$lambda$1(ha8Var, qa8Var);
            oa8 oa8Var = qa8Var.a;
            oa8Var.a = false;
            oa8Var.b = false;
            int i = qa8Var.b;
            boolean z = qa8Var.c;
            boolean z2 = qa8Var.d;
            oa8Var.c = i;
            oa8Var.d = z;
            oa8Var.e = z2;
            pa8 pa8VarA = oa8Var.a();
            ba8 ba8VarD = ha8.d(ha8Var.f(), zid.d(bxe.j(yo9.a(currentRoute.getClass()))), true, null);
            if (ba8VarD != null) {
                Map mapP = jq7.p(ba8VarD.e);
                LinkedHashMap linkedHashMap = new LinkedHashMap(kq7.d(mapP.size()));
                for (Map.Entry entry : mapP.entrySet()) {
                    linkedHashMap.put(entry.getKey(), ((i98) entry.getValue()).a);
                }
                strE = zid.e(currentRoute, linkedHashMap);
            } else {
                lb8.u("Destination with route ", yo9.a(currentRoute.getClass()).g(), " cannot be found in navigation graph ", ha8Var.c);
                strE = null;
            }
            if (ha8Var.c == null) {
                s16.i(46, strE, ". Navigation graph has not been set for NavController ", ha8Var, "Cannot navigate to ");
                return null;
            }
            ea8 ea8VarH = ha8Var.h(ha8Var.g);
            z98 z98VarN = ea8VarH.n(strE, true, ea8VarH);
            if (z98VarN == null) {
                x21.k(ha8Var.c, hh3.r("Navigation destination that matches route ", strE, " cannot be found in the navigation graph "));
                return null;
            }
            ba8 ba8Var = z98VarN.a;
            Bundle bundleA = ba8Var.a(z98VarN.b);
            if (bundleA == null) {
                bundleA = new Bundle();
            }
            Intent intent = new Intent();
            int i2 = ba8.Y;
            String str = ba8Var.g;
            Uri uri = Uri.parse(str != null ? "android-app://androidx.navigation/".concat(str) : "");
            uri.getClass();
            intent.setDataAndType(uri, null);
            intent.setAction(null);
            bundleA.putParcelable("android-support-nav:controller:deepLinkIntent", intent);
            ha8Var.j(ba8Var, bundleA, pa8VarA);
        }
        return iic.a;
    }
}
