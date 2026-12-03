package com.stytch.sdk.common.dfp;

import android.app.Activity;
import android.content.Context;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import defpackage.bb5;
import defpackage.fv3;
import defpackage.ii1;
import defpackage.iic;
import defpackage.jf3;
import defpackage.ji1;
import defpackage.kq3;
import defpackage.kxe;
import defpackage.mwc;
import defpackage.oq3;
import defpackage.px3;
import defpackage.q84;
import defpackage.ut3;
import defpackage.utb;
import defpackage.wye;
import defpackage.xh3;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class DFPProviderImpl implements DFPProvider {
    public static final String STATIC_UNABLE_TO_ACCESS_WEBVIEW = "cf147d0c-2948-4187-8f82-1c41d087284a";
    public static final String STATIC_UNABLE_TO_LOAD_BINARY = "9b595d97-f845-4de6-b0ef-014905bc92dc";
    private final WebviewActivityProvider activityProvider;
    private ii1 continuation;
    private com.stytch.dfp.DFP dfp;
    private final DFPType dfpType;
    private final String dfppaDomain;
    private final String publicToken;
    private final DFPProviderImpl$stytchDfpInterface$1 stytchDfpInterface;
    private WebView webview;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.stytch.sdk.common.dfp.DFPProviderImpl$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.common.dfp.DFPProviderImpl$1", f = "DFPProvider.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends utb implements bb5 {
        final /* synthetic */ Context $context;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Context context, jf3<? super AnonymousClass1> jf3Var) {
            super(2, jf3Var);
            this.$context = context;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return DFPProviderImpl.this.new AnonymousClass1(this.$context, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((AnonymousClass1) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            com.stytch.dfp.DFP dfp = null;
            if (this.label != 0) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(obj);
            DFPProviderImpl dFPProviderImpl = DFPProviderImpl.this;
            try {
                dfp = new com.stytch.dfp.DFP(this.$context, DFPProviderImpl.this.publicToken, DFPProviderImpl.this.dfppaDomain);
            } catch (NoClassDefFoundError | UnsatisfiedLinkError unused) {
            }
            dFPProviderImpl.dfp = dfp;
            return iic.a;
        }
    }

    public DFPProviderImpl(xh3 xh3Var, Context context, String str, String str2, DFPType dFPType, WebviewActivityProvider webviewActivityProvider) {
        xh3Var.getClass();
        context.getClass();
        str.getClass();
        str2.getClass();
        dFPType.getClass();
        this.publicToken = str;
        this.dfppaDomain = str2;
        this.dfpType = dFPType;
        this.activityProvider = webviewActivityProvider;
        if (dFPType == DFPType.Native) {
            fv3 fv3Var = q84.a;
            wye.e(xh3Var, ut3.c, null, new AnonymousClass1(context, null), 2);
        }
        this.stytchDfpInterface = new DFPProviderImpl$stytchDfpInterface$1(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final WebView createWebView(Context context) {
        WebView webView = new WebView(context);
        webView.setWebViewClient(new WebViewClient() { // from class: com.stytch.sdk.common.dfp.DFPProviderImpl.createWebView.1
            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView webView2, String str) {
                webView2.getClass();
                str.getClass();
                webView2.evaluateJavascript(px3.j("fetchTelemetryId('", DFPProviderImpl.this.publicToken, "', 'https://", DFPProviderImpl.this.dfppaDomain, "/submit');"), null);
            }
        });
        webView.getSettings().setJavaScriptEnabled(true);
        webView.getSettings().setDatabaseEnabled(true);
        webView.getSettings().setDomStorageEnabled(true);
        webView.addJavascriptInterface(this.stytchDfpInterface, "StytchDFP");
        webView.loadUrl("file:///android_asset/dfp.html");
        return webView;
    }

    @Override // com.stytch.sdk.common.dfp.DFPProvider
    public Object getTelemetryId(jf3<? super String> jf3Var) {
        final Activity currentActivity$sdk_release;
        final ji1 ji1Var = new ji1(1, kxe.j(jf3Var));
        ji1Var.u();
        if (this.dfpType == DFPType.Native) {
            com.stytch.dfp.DFP dfp = this.dfp;
            if (dfp != null) {
                dfp.getTelemetryId(new Function1() { // from class: com.stytch.sdk.common.dfp.DFPProviderImpl$getTelemetryId$2$1
                    public final void invoke(String str) {
                        str.getClass();
                        ji1Var.resumeWith(str);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((String) obj);
                        return iic.a;
                    }
                });
            } else {
                ji1Var.resumeWith(STATIC_UNABLE_TO_LOAD_BINARY);
            }
        } else {
            this.continuation = ji1Var;
            WebviewActivityProvider webviewActivityProvider = this.activityProvider;
            if (webviewActivityProvider == null || (currentActivity$sdk_release = webviewActivityProvider.getCurrentActivity$sdk_release()) == null) {
                ji1Var.resumeWith(STATIC_UNABLE_TO_ACCESS_WEBVIEW);
            } else {
                currentActivity$sdk_release.runOnUiThread(new Runnable() { // from class: com.stytch.sdk.common.dfp.DFPProviderImpl$getTelemetryId$2$3$1
                    @Override // java.lang.Runnable
                    public final void run() {
                        DFPProviderImpl dFPProviderImpl = this.this$0;
                        dFPProviderImpl.webview = dFPProviderImpl.createWebView(currentActivity$sdk_release);
                        currentActivity$sdk_release.addContentView(this.this$0.webview, new ViewGroup.LayoutParams(0, 0));
                    }
                });
            }
        }
        return ji1Var.s();
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    private static /* synthetic */ void getStytchDfpInterface$annotations() {
    }

    public /* synthetic */ DFPProviderImpl(xh3 xh3Var, Context context, String str, String str2, DFPType dFPType, WebviewActivityProvider webviewActivityProvider, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(xh3Var, context, str, str2, dFPType, (i & 32) != 0 ? null : webviewActivityProvider);
    }
}
