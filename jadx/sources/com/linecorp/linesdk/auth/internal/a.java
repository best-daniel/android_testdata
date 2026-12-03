package com.linecorp.linesdk.auth.internal;

import android.R;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import com.linecorp.linesdk.auth.LineAuthenticationConfig;
import com.linecorp.linesdk.auth.LineAuthenticationParams;
import com.linecorp.linesdk.internal.pkce.PKCECode;
import com.stytch.sdk.common.pkcePairManager.PKCEPairManagerImplKt;
import defpackage.a47;
import defpackage.djf;
import defpackage.eba;
import defpackage.m30;
import defpackage.nob;
import defpackage.oq3;
import defpackage.pz0;
import defpackage.s7b;
import defpackage.w37;
import defpackage.yn7;
import defpackage.z37;
import defpackage.zr2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class a {
    public final LineAuthenticationStatus a;

    public a(LineAuthenticationStatus lineAuthenticationStatus) {
        this.a = lineAuthenticationStatus;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x015e  */
    /* JADX WARN: Code duplicated, block: B:45:0x0189  */
    /* JADX WARN: Code duplicated, block: B:47:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:51:0x01ad A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:52:0x01af  */
    /* JADX WARN: Code duplicated, block: B:53:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:56:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:60:0x01a3 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:56:0x01ef, please report this as an issue */
    public final m30 a(Context context, LineAuthenticationConfig lineAuthenticationConfig, PKCECode pKCECode, LineAuthenticationParams lineAuthenticationParams) {
        String str;
        Bundle extras;
        ArrayList arrayList;
        int size;
        s7b s7bVar;
        Intent intent;
        String strA = nob.a(16);
        LineAuthenticationStatus lineAuthenticationStatus = this.a;
        lineAuthenticationStatus.c = strA;
        List list = lineAuthenticationParams.a;
        String strA2 = lineAuthenticationParams.b;
        if (list.contains(eba.d)) {
            if (TextUtils.isEmpty(strA2)) {
                strA2 = nob.a(16);
            }
            str = strA2;
        } else {
            str = null;
        }
        lineAuthenticationStatus.d = str;
        String str2 = "intent://result#Intent;package=" + context.getPackageName() + ";scheme=lineauth;end";
        LinkedHashMap linkedHashMapC = djf.c("response_type", "code", "client_id", lineAuthenticationConfig.a, "state", strA, PKCEPairManagerImplKt.PREFERENCES_CODE_CHALLENGE, pKCECode.b, "code_challenge_method", "S256", "redirect_uri", str2, "sdk_ver", "5.13.0", "scope", (list == null || list.isEmpty()) ? null : TextUtils.join(" ", eba.a(list)));
        if (!TextUtils.isEmpty(str)) {
            linkedHashMapC.put("nonce", str);
        }
        z37 z37Var = lineAuthenticationParams.c;
        if (z37Var != null) {
            linkedHashMapC.put("bot_prompt", z37Var.name().toLowerCase());
        }
        String str3 = lineAuthenticationParams.e;
        if (str3 != null) {
            linkedHashMapC.put("prompt_bot_id", str3);
        }
        Uri.Builder builderBuildUpon = Uri.parse("/oauth2/v2.1/authorize/consent").buildUpon();
        djf.b(builderBuildUpon, linkedHashMapC);
        LinkedHashMap linkedHashMapC2 = djf.c("returnUri", builderBuildUpon.build().toString(), "loginChannelId", lineAuthenticationConfig.a);
        Locale locale = lineAuthenticationParams.d;
        if (locale != null) {
            linkedHashMapC2.put("ui_locales", locale.toString());
        }
        Uri uri = lineAuthenticationConfig.d;
        Uri.Builder builderBuildUpon2 = uri.buildUpon();
        if (lineAuthenticationParams.f == a47.a) {
            if (uri.getFragment() != null) {
                oq3.h("Multiple fragment is not yet supported. Require review or report to developer.");
                return null;
            }
            builderBuildUpon2.encodedFragment("/qr");
        }
        djf.b(builderBuildUpon2, linkedHashMapC2);
        Uri uriBuild = builderBuildUpon2.build();
        boolean z = lineAuthenticationConfig.e;
        zr2 zr2Var = new zr2(4);
        ((yn7) zr2Var.c).b = Integer.valueOf(context.getColor(R.color.white) | (-16777216));
        pz0 pz0VarQ = zr2Var.q();
        Intent data = ((Intent) pz0VarQ.b).setData(uriBuild);
        Bundle bundle = (Bundle) pz0VarQ.c;
        w37 w37VarA = w37.a(context);
        if (z || w37VarA == null) {
            List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(new Intent("android.intent.action.VIEW", Uri.parse("https://")), 0);
            extras = data.getExtras();
            arrayList = new ArrayList(listQueryIntentActivities.size());
            for (ResolveInfo resolveInfo : listQueryIntentActivities) {
                intent = new Intent("android.intent.action.VIEW");
                intent.setData(uriBuild);
                intent.setPackage(resolveInfo.activityInfo.packageName);
                if (extras != null) {
                    intent.putExtras(extras);
                }
                arrayList.add(intent);
            }
            size = arrayList.size();
            if (size != 0) {
                throw new ActivityNotFoundException("Activity for LINE log-in is not found. uri=" + uriBuild);
            }
            if (size == 1) {
                s7bVar = new s7b((Intent) arrayList.get(0), bundle, false);
            } else {
                Intent intentCreateChooser = Intent.createChooser((Intent) arrayList.remove(0), null);
                intentCreateChooser.putExtra("android.intent.extra.INITIAL_INTENTS", (Parcelable[]) arrayList.toArray(new Parcelable[arrayList.size()]));
                s7bVar = new s7b(intentCreateChooser, bundle, false);
            }
        } else {
            Intent intent2 = new Intent("android.intent.action.VIEW");
            intent2.setData(uriBuild);
            intent2.setPackage("jp.naver.line.android");
            if (intent2.resolveActivity(context.getPackageManager()) != null) {
                s7bVar = new s7b(intent2, bundle, true);
            } else {
                List<ResolveInfo> listQueryIntentActivities2 = context.getPackageManager().queryIntentActivities(new Intent("android.intent.action.VIEW", Uri.parse("https://")), 0);
                extras = data.getExtras();
                arrayList = new ArrayList(listQueryIntentActivities2.size());
                while (r0.hasNext()) {
                    intent = new Intent("android.intent.action.VIEW");
                    intent.setData(uriBuild);
                    intent.setPackage(resolveInfo.activityInfo.packageName);
                    if (extras != null) {
                        intent.putExtras(extras);
                    }
                    arrayList.add(intent);
                }
                size = arrayList.size();
                if (size != 0) {
                    throw new ActivityNotFoundException("Activity for LINE log-in is not found. uri=" + uriBuild);
                }
                if (size == 1) {
                    s7bVar = new s7b((Intent) arrayList.get(0), bundle, false);
                } else {
                    Intent intentCreateChooser2 = Intent.createChooser((Intent) arrayList.remove(0), null);
                    intentCreateChooser2.putExtra("android.intent.extra.INITIAL_INTENTS", (Parcelable[]) arrayList.toArray(new Parcelable[arrayList.size()]));
                    s7bVar = new s7b(intentCreateChooser2, bundle, false);
                }
            }
        }
        return new m30((Intent) s7bVar.c, (Bundle) s7bVar.d, str2, s7bVar.b, 3);
    }
}
