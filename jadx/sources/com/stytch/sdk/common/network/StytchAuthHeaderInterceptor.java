package com.stytch.sdk.common.network;

import com.stytch.sdk.common.DeviceInfo;
import defpackage.ma5;
import defpackage.np0;
import defpackage.oq3;
import defpackage.zq1;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class StytchAuthHeaderInterceptor implements Interceptor {
    public static final int $stable = 8;
    private DeviceInfo deviceInfo;
    private final ma5 getSessionToken;
    private String publicToken;

    public StytchAuthHeaderInterceptor(DeviceInfo deviceInfo, String str, ma5 ma5Var) {
        deviceInfo.getClass();
        str.getClass();
        ma5Var.getClass();
        this.deviceInfo = deviceInfo;
        this.publicToken = str;
        this.getSessionToken = ma5Var;
    }

    public final DeviceInfo getDeviceInfo() {
        return this.deviceInfo;
    }

    public final ma5 getGetSessionToken() {
        return this.getSessionToken;
    }

    public final String getPublicToken() {
        return this.publicToken;
    }

    @Override // okhttp3.Interceptor
    public Response intercept(Interceptor.Chain chain) {
        chain.getClass();
        String str = (String) this.getSessionToken.invoke();
        if (str == null || str.length() == 0) {
            str = this.publicToken;
        }
        String str2 = this.publicToken + ":" + str;
        Charset charset = zq1.a;
        byte[] bytes = str2.getBytes(charset);
        bytes.getClass();
        try {
            String str3 = new String(np0.a(bytes), "US-ASCII");
            byte[] bytes2 = InfoHeaderModel.Companion.fromDeviceInfo(this.deviceInfo).getJson().getBytes(charset);
            bytes2.getClass();
            try {
                String str4 = new String(np0.a(bytes2), "US-ASCII");
                Request.Builder builderA = chain.a().a();
                builderA.c.a("Content-Type", "application/json");
                builderA.c.a("Authorization", "Basic ".concat(str3));
                builderA.c.a("X-SDK-Client", str4);
                return chain.b(new Request(builderA));
            } catch (UnsupportedEncodingException e) {
                oq3.h(e);
                return null;
            }
        } catch (UnsupportedEncodingException e2) {
            oq3.h(e2);
            return null;
        }
    }

    public final void setDeviceInfo(DeviceInfo deviceInfo) {
        deviceInfo.getClass();
        this.deviceInfo = deviceInfo;
    }

    public final void setPublicToken(String str) {
        str.getClass();
        this.publicToken = str;
    }
}
