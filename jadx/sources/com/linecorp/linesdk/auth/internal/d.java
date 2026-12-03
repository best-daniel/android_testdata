package com.linecorp.linesdk.auth.internal;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.linecorp.linesdk.LineApiError;
import com.linecorp.linesdk.auth.LineAuthenticationConfig;
import com.linecorp.linesdk.auth.LineAuthenticationParams;
import com.linecorp.linesdk.auth.LineLoginResult;
import defpackage.b20;
import defpackage.rz0;
import defpackage.tyb;
import defpackage.v37;
import defpackage.y37;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class d {
    public static Intent i;
    public final LineAuthenticationActivity a;
    public final LineAuthenticationConfig b;
    public final y37 c;
    public final tyb d;
    public final a e;
    public final b20 f;
    public final LineAuthenticationParams g;
    public final LineAuthenticationStatus h;

    public d(LineAuthenticationActivity lineAuthenticationActivity, LineAuthenticationConfig lineAuthenticationConfig, LineAuthenticationStatus lineAuthenticationStatus, LineAuthenticationParams lineAuthenticationParams) {
        Context applicationContext = lineAuthenticationActivity.getApplicationContext();
        Uri uri = lineAuthenticationConfig.b;
        Uri uri2 = lineAuthenticationConfig.c;
        y37 y37Var = new y37(applicationContext, uri, uri2);
        tyb tybVar = new tyb(lineAuthenticationActivity.getApplicationContext(), uri2);
        a aVar = new a(lineAuthenticationStatus);
        b20 b20Var = new b20(lineAuthenticationActivity.getApplicationContext(), lineAuthenticationConfig.a);
        this.a = lineAuthenticationActivity;
        this.b = lineAuthenticationConfig;
        this.c = y37Var;
        this.d = tybVar;
        this.e = aVar;
        this.f = b20Var;
        this.h = lineAuthenticationStatus;
        this.g = lineAuthenticationParams;
    }

    public final void a(Intent intent) {
        rz0 rz0Var;
        LineLoginResult lineLoginResultA;
        LineAuthenticationStatus lineAuthenticationStatus = this.h;
        lineAuthenticationStatus.e = 3;
        Uri data = intent.getData();
        if (data == null) {
            rz0Var = new rz0(null, null, null, null, "Illegal redirection from external application.");
        } else {
            String str = this.e.a.c;
            String queryParameter = data.getQueryParameter("state");
            if (str == null || !str.equals(queryParameter)) {
                rz0Var = new rz0(null, null, null, null, "Illegal parameter value of 'state'.");
            } else {
                String queryParameter2 = data.getQueryParameter("code");
                String queryParameter3 = data.getQueryParameter("friendship_status_changed");
                rz0Var = !TextUtils.isEmpty(queryParameter2) ? new rz0(queryParameter2, !TextUtils.isEmpty(queryParameter3) ? Boolean.valueOf(Boolean.parseBoolean(queryParameter3)) : null, null, null, null) : new rz0(null, null, data.getQueryParameter("error"), data.getQueryParameter("error_description"), null);
            }
        }
        String str2 = rz0Var.a;
        if (!TextUtils.isEmpty(str2)) {
            new b(this).execute(rz0Var);
            return;
        }
        lineAuthenticationStatus.e = 4;
        if ("ACCESS_DENIED".equalsIgnoreCase(rz0Var.c)) {
            lineLoginResultA = LineLoginResult.a(v37.b, LineApiError.d);
        } else if (TextUtils.isEmpty(rz0Var.e) && TextUtils.isEmpty(str2)) {
            lineLoginResultA = LineLoginResult.a(v37.e, rz0Var.a());
        } else {
            lineLoginResultA = LineLoginResult.a(v37.f, rz0Var.a());
        }
        this.a.a(lineLoginResultA);
    }
}
