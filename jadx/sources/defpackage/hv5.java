package defpackage;

import android.content.Intent;
import android.os.Message;
import android.view.View;
import android.webkit.ConsoleMessage;
import android.webkit.GeolocationPermissions;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class hv5 extends WebChromeClient {
    public final /* synthetic */ jv5 a;

    public hv5(jv5 jv5Var) {
        this.a = jv5Var;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        consoleMessage.getClass();
        return !this.a.k;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onCreateWindow(WebView webView, boolean z, boolean z2, Message message) {
        webView.getClass();
        return false;
    }

    @Override // android.webkit.WebChromeClient
    public final void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        callback.getClass();
        callback.invoke(str, false, false);
    }

    @Override // android.webkit.WebChromeClient
    public final void onHideCustomView() {
        this.a.e(av5.a);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        webView.getClass();
        jsResult.getClass();
        jsResult.cancel();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsBeforeUnload(WebView webView, String str, String str2, JsResult jsResult) {
        webView.getClass();
        jsResult.getClass();
        jsResult.cancel();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
        webView.getClass();
        jsResult.getClass();
        jsResult.cancel();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        webView.getClass();
        jsPromptResult.getClass();
        jsPromptResult.cancel();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final void onPermissionRequest(PermissionRequest permissionRequest) {
        permissionRequest.getClass();
        permissionRequest.deny();
    }

    @Override // android.webkit.WebChromeClient
    public final void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        view.getClass();
        customViewCallback.getClass();
        jv5 jv5Var = this.a;
        if (jv5Var.t || !jv5Var.c) {
            customViewCallback.onCustomViewHidden();
        } else {
            view.setImportantForAutofill(8);
            jv5Var.e.invoke(new zu5(view, new pk(0, customViewCallback, WebChromeClient.CustomViewCallback.class, "onCustomViewHidden", "onCustomViewHidden()V", 0, 12)));
        }
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onShowFileChooser(WebView webView, ValueCallback valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        webView.getClass();
        valueCallback.getClass();
        fileChooserParams.getClass();
        jv5 jv5Var = this.a;
        if (jv5Var.t || !jv5Var.a.e) {
            valueCallback.onReceiveValue(null);
            return true;
        }
        ValueCallback valueCallback2 = jv5Var.p;
        if (valueCallback2 != null) {
            valueCallback2.onReceiveValue(null);
        }
        jv5Var.p = null;
        boolean z = fileChooserParams.getMode() == 1;
        if (!z && fileChooserParams.getMode() != 0) {
            valueCallback.onReceiveValue(null);
            return true;
        }
        jv5Var.p = valueCallback;
        Intent intentCreateIntent = fileChooserParams.createIntent();
        if (z) {
            intentCreateIntent.putExtra("android.intent.extra.ALLOW_MULTIPLE", true);
        }
        bb5 bb5Var = jv5Var.d;
        intentCreateIntent.getClass();
        bb5Var.invoke(intentCreateIntent, new zv3(6, jv5Var, valueCallback));
        return true;
    }
}
