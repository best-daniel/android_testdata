package com.stytch.sdk.common.sso;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import defpackage.rg6;
import defpackage.zr2;
import kotlin.UninitializedPropertyAccessException;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class SSOManagerActivity extends Activity {
    private static final String KEY_AUTHORIZATION_STARTED = "authStarted";
    public static final String URI_KEY = "uri";
    private boolean authorizationStarted;
    private Uri desiredUri;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    private final void authorizationCanceled() {
        Intent intent = new Intent();
        intent.putExtra(SSOError.SSO_EXCEPTION, SSOError.UserCanceled.INSTANCE);
        setResult(0, intent);
    }

    private final void authorizationComplete(Uri uri) {
        Intent intent = new Intent();
        intent.setData(uri);
        setResult(-1, intent);
    }

    private final Intent generateIntentForUri(Browser browser, Uri uri) {
        Intent intent = browser.getSupportsCustomTabs() ? (Intent) new zr2(4).q().b : new Intent("android.intent.action.VIEW");
        intent.setPackage(browser.getPackageName());
        intent.setData(uri);
        return intent;
    }

    private final void hydrateState(Bundle bundle) {
        if (bundle == null) {
            finish();
            return;
        }
        this.authorizationStarted = bundle.getBoolean(KEY_AUTHORIZATION_STARTED, false);
        String string = bundle.getString(URI_KEY);
        if (string != null) {
            this.desiredUri = Uri.parse(string);
        }
    }

    private final void noBrowserFound() {
        Intent intent = new Intent();
        intent.putExtra(SSOError.SSO_EXCEPTION, SSOError.NoBrowserFound.INSTANCE);
        setResult(0, intent);
    }

    private final void noUriFound() {
        Intent intent = new Intent();
        intent.putExtra(SSOError.SSO_EXCEPTION, SSOError.NoURIFound.INSTANCE);
        setResult(0, intent);
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            hydrateState(getIntent().getExtras());
        } else {
            hydrateState(bundle);
        }
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.authorizationStarted) {
            Uri data = getIntent().getData();
            if (data != null) {
                authorizationComplete(data);
            } else {
                authorizationCanceled();
            }
            finish();
            return;
        }
        try {
            Browser bestBrowser = BrowserSelector.INSTANCE.getBestBrowser(this);
            if (bestBrowser == null) {
                throw new ActivityNotFoundException();
            }
            Uri uri = this.desiredUri;
            if (uri == null) {
                rg6.l("desiredUri");
                throw null;
            }
            startActivity(generateIntentForUri(bestBrowser, uri));
            this.authorizationStarted = true;
        } catch (ActivityNotFoundException unused) {
            noBrowserFound();
            finish();
        } catch (UninitializedPropertyAccessException unused2) {
            noUriFound();
            finish();
        }
    }

    @Override // android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        bundle.getClass();
        super.onSaveInstanceState(bundle);
        bundle.putBoolean(KEY_AUTHORIZATION_STARTED, this.authorizationStarted);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final Intent createBaseIntent$sdk_release(Context context) {
            context.getClass();
            return new Intent(context, (Class<?>) SSOManagerActivity.class);
        }

        public final Intent createResponseHandlingIntent$sdk_release(Context context, Uri uri) {
            context.getClass();
            Intent intentCreateBaseIntent$sdk_release = createBaseIntent$sdk_release(context);
            intentCreateBaseIntent$sdk_release.setData(uri);
            intentCreateBaseIntent$sdk_release.addFlags(603979776);
            return intentCreateBaseIntent$sdk_release;
        }

        private Companion() {
        }
    }
}
