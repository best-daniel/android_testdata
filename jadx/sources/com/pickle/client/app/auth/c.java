package com.pickle.client.app.auth;

import android.content.Intent;
import androidx.activity.result.ActivityResult;
import com.stytch.sdk.common.ConstantsKt;
import defpackage.ji1;
import defpackage.mwc;
import defpackage.ob;
import defpackage.of8;
import defpackage.oo9;
import defpackage.rg6;
import defpackage.xb;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class c implements ob {
    public final /* synthetic */ oo9 a;
    public final /* synthetic */ ji1 b;

    public c(oo9 oo9Var, ji1 ji1Var) {
        this.a = oo9Var;
        this.b = ji1Var;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x006f  */
    @Override // defpackage.ob
    public final void b(Object obj) {
        Throwable th;
        ActivityResult activityResult = (ActivityResult) obj;
        activityResult.getClass();
        int i = activityResult.a;
        Intent intent = activityResult.b;
        Object obj2 = this.a.a;
        if (obj2 == null) {
            rg6.l("launcher");
            throw null;
        }
        ((xb) obj2).b();
        ji1 ji1Var = this.b;
        if (ji1Var.t() instanceof of8) {
            String stringExtra = intent != null ? intent.getStringExtra(ConstantsKt.PREFERENCES_NAME_SESSION_JWT) : null;
            if (i == -1 && stringExtra != null && stringExtra.length() != 0) {
                ji1Var.resumeWith(stringExtra);
                return;
            }
            if (i == -1) {
                th = GoogleSignInFailure.Failed.b;
            } else {
                String stringExtra2 = intent != null ? intent.getStringExtra("error") : null;
                if (stringExtra2 == null) {
                    th = GoogleSignInFailure.Cancelled.b;
                } else {
                    int iHashCode = stringExtra2.hashCode();
                    if (iHashCode != -1281977283) {
                        if (iHashCode == -665462704 && stringExtra2.equals("unavailable")) {
                            th = GoogleSignInFailure.Unavailable.b;
                        } else {
                            th = GoogleSignInFailure.Cancelled.b;
                        }
                    } else if (stringExtra2.equals("failed")) {
                        th = GoogleSignInFailure.Failed.b;
                    } else {
                        th = GoogleSignInFailure.Cancelled.b;
                    }
                }
            }
            ji1Var.resumeWith(mwc.e(th));
        }
    }
}
