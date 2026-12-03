package com.linecorp.linesdk.auth.internal;

import android.net.Uri;
import android.os.AsyncTask;
import android.text.TextUtils;
import com.linecorp.linesdk.LineAccessToken;
import com.linecorp.linesdk.LineApiError;
import com.linecorp.linesdk.LineCredential;
import com.linecorp.linesdk.LineIdToken;
import com.linecorp.linesdk.LineProfile;
import com.linecorp.linesdk.auth.LineLoginResult;
import com.linecorp.linesdk.internal.pkce.PKCECode;
import com.stytch.sdk.common.ConstantsKt;
import com.stytch.sdk.common.pkcePairManager.PKCEPairManagerImplKt;
import defpackage.c96;
import defpackage.djf;
import defpackage.eba;
import defpackage.fl8;
import defpackage.g8a;
import defpackage.i0e;
import defpackage.jh6;
import defpackage.lb8;
import defpackage.rz0;
import defpackage.tyb;
import defpackage.u37;
import defpackage.x23;
import defpackage.xb6;
import defpackage.y37;
import java.util.Collections;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class b extends AsyncTask {
    public final /* synthetic */ d a;

    public b(d dVar) {
        this.a = dVar;
    }

    public final void a(LineIdToken lineIdToken, String str) {
        d dVar = this.a;
        u37 u37VarA = dVar.c.a();
        if (!u37VarA.d()) {
            StringBuilder sb = new StringBuilder("Failed to get OpenId Discovery Document.  Response Code: ");
            sb.append(u37VarA.a);
            LineApiError lineApiError = u37VarA.c;
            sb.append(" Error Data: ");
            sb.append(lineApiError);
            throw new RuntimeException(sb.toString());
        }
        String str2 = ((fl8) u37VarA.c()).a;
        String str3 = dVar.b.a;
        String str4 = dVar.h.d;
        String str5 = lineIdToken.b;
        Date date = lineIdToken.f;
        if (!str2.equals(str5)) {
            i0e.l("OpenId issuer does not match.", str2, str5);
            throw null;
        }
        String str6 = lineIdToken.c;
        if (str != null && !str.equals(str6)) {
            i0e.l("OpenId subject does not match.", str, str6);
            throw null;
        }
        String str7 = lineIdToken.d;
        if (!str3.equals(str7)) {
            i0e.l("OpenId audience does not match.", str3, str7);
            throw null;
        }
        String str8 = lineIdToken.X;
        if (!(str4 == null && str8 == null) && (str4 == null || !str4.equals(str8))) {
            i0e.l("OpenId nonce does not match.", str4, str8);
            throw null;
        }
        Date date2 = new Date();
        Date date3 = lineIdToken.e;
        if (date.getTime() > date2.getTime() + 300000) {
            lb8.x(date, "OpenId issuedAt is after current time: ");
        } else {
            if (date3.getTime() >= date2.getTime() - 300000) {
                return;
            }
            lb8.x(date3, "OpenId expiresAt is before current time: ");
        }
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        LineProfile lineProfile;
        String str;
        rz0 rz0Var = ((rz0[]) objArr)[0];
        if (TextUtils.isEmpty(rz0Var.a)) {
            g8a.r("requestToken is null. Please check result by isSuccess before.");
            return null;
        }
        String str2 = rz0Var.a;
        d dVar = this.a;
        LineAuthenticationStatus lineAuthenticationStatus = dVar.h;
        PKCECode pKCECode = lineAuthenticationStatus.a;
        String str3 = lineAuthenticationStatus.b;
        if (TextUtils.isEmpty(str2) || pKCECode == null || TextUtils.isEmpty(str3)) {
            return LineLoginResult.b("Requested data is missing.");
        }
        y37 y37Var = dVar.c;
        String str4 = dVar.b.a;
        Uri uriE = djf.e(y37Var.a, "oauth2/v2.1", ConstantsKt.QUERY_TOKEN);
        LinkedHashMap linkedHashMapC = djf.c("grant_type", "authorization_code", "code", str2, "redirect_uri", str3, "client_id", str4, PKCEPairManagerImplKt.PREFERENCES_CODE_VERIFIER, pKCECode.a, "id_token_key_type", "JWK", "client_version", "LINE SDK Android v5.13.0");
        c96 c96Var = y37Var.b;
        Map map = Collections.EMPTY_MAP;
        u37 u37VarD = c96Var.D(uriE, linkedHashMapC, y37Var.c);
        if (!u37VarD.d()) {
            return LineLoginResult.a(u37VarD.a, u37VarD.c);
        }
        jh6 jh6Var = (jh6) u37VarD.c();
        xb6 xb6Var = jh6Var.a;
        List list = jh6Var.b;
        if (list.contains(eba.c)) {
            tyb tybVar = dVar.d;
            u37 u37VarL = tybVar.b.l(djf.e(tybVar.a, "v2", "profile"), tyb.a(xb6Var), Collections.EMPTY_MAP, tyb.c);
            if (!u37VarL.d()) {
                return LineLoginResult.a(u37VarL.a, u37VarL.c);
            }
            lineProfile = (LineProfile) u37VarL.c();
            str = lineProfile.a;
        } else {
            lineProfile = null;
            str = null;
        }
        try {
            dVar.f.U(xb6Var);
            LineIdToken lineIdToken = jh6Var.c;
            if (lineIdToken != null) {
                try {
                    a(lineIdToken, str);
                } catch (Exception e) {
                    return LineLoginResult.b(e.getMessage());
                }
            }
            x23 x23Var = new x23();
            x23Var.b = lineAuthenticationStatus.d;
            x23Var.c = lineProfile;
            x23Var.d = lineIdToken;
            if (TextUtils.isEmpty(rz0Var.a)) {
                g8a.r("requestToken is null. Please check result by isSuccess before.");
                return null;
            }
            x23Var.e = rz0Var.b;
            x23Var.f = new LineCredential(new LineAccessToken(xb6Var.b, xb6Var.a, xb6Var.c), list);
            return new LineLoginResult(x23Var);
        } catch (Exception e2) {
            return LineLoginResult.b(e2.getMessage() != null ? e2.getMessage() : e2.toString());
        }
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        d dVar = this.a;
        dVar.h.e = 4;
        dVar.a.a((LineLoginResult) obj);
    }
}
