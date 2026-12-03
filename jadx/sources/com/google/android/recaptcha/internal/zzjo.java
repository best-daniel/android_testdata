package com.google.android.recaptcha.internal;

import android.net.Uri;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import defpackage.i13;
import defpackage.x24;
import java.io.ByteArrayInputStream;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzjo extends WebViewClient {
    final /* synthetic */ zzkg zza;

    public zzjo(zzkg zzkgVar) {
        this.zza = zzkgVar;
    }

    @Override // android.webkit.WebViewClient
    public final void onLoadResource(WebView webView, String str) {
        System.currentTimeMillis();
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        long jZza = this.zza.zzg.zza(TimeUnit.MICROSECONDS);
        int i = zzbz.zza;
        zzbz.zza(zzca.zzg.zza(), jZza);
    }

    @Override // android.webkit.WebViewClient
    @x24
    public final void onReceivedError(WebView webView, int i, String str, String str2) {
        super.onReceivedError(webView, i, str, str2);
        zzbp zzbpVar = zzbp.zzc;
        zzbo zzboVar = (zzbo) this.zza.zzc.get(Integer.valueOf(i));
        if (zzboVar == null) {
            zzboVar = zzbo.zzM;
        }
        zzbr zzbrVar = new zzbr(zzbpVar, zzboVar, null);
        this.zza.zzA().hashCode();
        zzbrVar.getMessage();
        ((i13) this.zza.zzA()).g0(zzbrVar);
    }

    @Override // android.webkit.WebViewClient
    @x24
    public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        zzkg zzkgVar = this.zza;
        Uri uri = Uri.parse(str);
        zzkg.zzp(zzkgVar);
        uri.getClass();
        if (!zzgo.zzc(uri) || zzkg.zzp(this.zza).zza(uri)) {
            return super.shouldInterceptRequest(webView, str);
        }
        zzbr zzbrVar = new zzbr(zzbp.zzb, zzbo.zzQ, null);
        this.zza.zzA().hashCode();
        uri.toString();
        ((i13) this.zza.zzA()).g0(zzbrVar);
        return new WebResourceResponse("text/plain", "UTF-8", new ByteArrayInputStream(new byte[0]));
    }
}
