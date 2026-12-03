package com.linecorp.linesdk.api;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.linecorp.linesdk.ManifestParser;
import defpackage.ao4;
import defpackage.b20;
import defpackage.c47;
import defpackage.i6;
import defpackage.nh0;
import defpackage.oq3;
import defpackage.q37;
import defpackage.t37;
import defpackage.tyb;
import defpackage.y37;
import java.lang.reflect.Proxy;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public class LineApiClientBuilder {
    private Uri apiBaseUri;
    private final String channelId;
    private final Context context;
    private boolean isEncryptorPreparationDisabled;
    private boolean isTokenAutoRefreshDisabled;
    private Uri openidDiscoveryDocumentUrl;

    public LineApiClientBuilder(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            oq3.n("channel id is empty");
            throw null;
        }
        this.context = context.getApplicationContext();
        this.channelId = str;
        LineEnvConfig c47Var = new ManifestParser().parse(context);
        c47Var = c47Var == null ? new c47() : c47Var;
        this.openidDiscoveryDocumentUrl = Uri.parse(c47Var.getOpenIdDiscoveryDocumentUrl());
        this.apiBaseUri = Uri.parse(c47Var.getApiServerBaseUri());
    }

    @Deprecated
    public LineApiClientBuilder apiBaseUri(Uri uri) {
        if (uri != null) {
            this.apiBaseUri = uri;
        }
        return this;
    }

    public q37 build() {
        if (!this.isEncryptorPreparationDisabled) {
            Context context = this.context;
            if (!ao4.b) {
                ao4.b = true;
                Executors.newSingleThreadExecutor().execute(new i6(context.getApplicationContext(), 9));
            }
        }
        t37 t37Var = new t37(this.channelId, new y37(this.context, this.openidDiscoveryDocumentUrl, this.apiBaseUri), new tyb(this.context, this.apiBaseUri), new b20(this.context, this.channelId));
        return this.isTokenAutoRefreshDisabled ? t37Var : (q37) Proxy.newProxyInstance(t37.class.getClassLoader(), new Class[]{q37.class}, new nh0(t37Var));
    }

    public LineApiClientBuilder disableEncryptorPreparation() {
        this.isEncryptorPreparationDisabled = true;
        return this;
    }

    public LineApiClientBuilder disableTokenAutoRefresh() {
        this.isTokenAutoRefreshDisabled = true;
        return this;
    }

    @Deprecated
    public LineApiClientBuilder openidDiscoveryDocumentUrl(Uri uri) {
        if (uri != null) {
            this.openidDiscoveryDocumentUrl = uri;
        }
        return this;
    }
}
