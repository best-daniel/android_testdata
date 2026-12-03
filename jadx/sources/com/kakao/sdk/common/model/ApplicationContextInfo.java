package com.kakao.sdk.common.model;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Build;
import android.provider.Settings;
import defpackage.ksb;
import defpackage.nmc;
import defpackage.oe9;
import defpackage.tn6;
import defpackage.zq1;
import java.security.MessageDigest;
import java.util.LinkedHashMap;
import java.util.regex.Pattern;
import kotlinx.serialization.json.c;
import kotlinx.serialization.json.d;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class ApplicationContextInfo implements ApplicationInfo, ContextInfo {
    private final String mAppVer;
    private final Context mApplicationContext;
    private final String mClientId;
    private final String mCustomScheme;
    private final c mExtras;
    private final String mKaHeader;
    private final String mKeyHash;
    private final byte[] mSalt;
    private final SharedPreferences mSharedPreferences;

    public ApplicationContextInfo(Context context, String str, String str2, String str3, SdkIdentifier sdkIdentifier) {
        byte[] bytes;
        str3.getClass();
        this.mClientId = str;
        this.mCustomScheme = str2;
        this.mKaHeader = nmc.a(context, str3, sdkIdentifier);
        this.mKeyHash = nmc.b(context);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        d dVarC = tn6.c(context.getPackageName());
        dVarC.getClass();
        d dVarC2 = tn6.c(nmc.b(context));
        dVarC2.getClass();
        d dVarC3 = tn6.c(nmc.a(context, str3, null));
        dVarC3.getClass();
        this.mExtras = new c(linkedHashMap);
        SharedPreferences sharedPreferences = context.getSharedPreferences(str, 0);
        sharedPreferences.getClass();
        this.mSharedPreferences = sharedPreferences;
        String str4 = Build.VERSION.SDK_INT >= 33 ? context.getPackageManager().getPackageInfo(context.getPackageName(), PackageManager.PackageInfoFlags.of(0L)).versionName : context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        this.mAppVer = str4 == null ? "" : str4;
        try {
            String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
            string.getClass();
            Pattern patternCompile = Pattern.compile("[0\\s]");
            patternCompile.getClass();
            String strReplaceAll = patternCompile.matcher(string).replaceAll("");
            strReplaceAll.getClass();
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.reset();
            byte[] bytes2 = "SDK-".concat(strReplaceAll).getBytes(zq1.a);
            bytes2.getClass();
            messageDigest.update(bytes2);
            bytes = messageDigest.digest();
            bytes.getClass();
        } catch (Exception unused) {
            bytes = oe9.m("xxxx", Build.PRODUCT, "a23456789012345bcdefg").getBytes(zq1.a);
            bytes.getClass();
        }
        this.mSalt = bytes;
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        this.mApplicationContext = applicationContext;
    }

    @Override // com.kakao.sdk.common.model.ContextInfo
    public final String a() {
        return this.mKaHeader;
    }

    @Override // com.kakao.sdk.common.model.ApplicationInfo
    public final String b() {
        return this.mClientId;
    }

    @Override // com.kakao.sdk.common.model.ApplicationInfo
    public final String c() {
        return ksb.p(this.mCustomScheme, "://oauth");
    }

    @Override // com.kakao.sdk.common.model.ContextInfo
    public final String d() {
        return this.mKeyHash;
    }

    public final Context e() {
        return this.mApplicationContext;
    }

    public final byte[] f() {
        return this.mSalt;
    }

    public final SharedPreferences g() {
        return this.mSharedPreferences;
    }
}
