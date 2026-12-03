package com.stytch.sdk.common.dfp;

import android.app.Activity;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import defpackage.b2;
import defpackage.ii1;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class DFPProviderImpl$stytchDfpInterface$1 {
    final /* synthetic */ DFPProviderImpl this$0;

    public DFPProviderImpl$stytchDfpInterface$1(DFPProviderImpl dFPProviderImpl) {
        this.this$0 = dFPProviderImpl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void reportTelemetryId$lambda$2$lambda$1$lambda$0(WebView webView) {
        ViewParent parent = webView.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(webView);
        }
    }

    @JavascriptInterface
    public final void reportTelemetryId(String str) {
        ii1 ii1Var;
        Activity currentActivity$sdk_release;
        WebView webView;
        str.getClass();
        WebviewActivityProvider webviewActivityProvider = this.this$0.activityProvider;
        if (webviewActivityProvider != null && (currentActivity$sdk_release = webviewActivityProvider.getCurrentActivity$sdk_release()) != null && (webView = this.this$0.webview) != null) {
            currentActivity$sdk_release.runOnUiThread(new b2(webView, 23));
        }
        this.this$0.webview = null;
        ii1 ii1Var2 = this.this$0.continuation;
        if (ii1Var2 != null && ii1Var2.isActive() && (ii1Var = this.this$0.continuation) != null) {
            ii1Var.g(null, str);
        }
        this.this$0.continuation = null;
    }
}
