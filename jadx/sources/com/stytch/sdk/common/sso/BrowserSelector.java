package com.stytch.sdk.common.sso;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import defpackage.bn4;
import defpackage.jv2;
import defpackage.rg6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class BrowserSelector {
    public static final int $stable;
    private static final Intent BROWSER_INTENT;
    private static final String HTTP = "http";
    private static final String HTTPS = "https";
    public static final BrowserSelector INSTANCE = new BrowserSelector();
    private static List<Browser> allBrowsers = bn4.a;

    static {
        Intent intent = new Intent();
        intent.setAction("android.intent.action.VIEW");
        intent.addCategory("android.intent.category.BROWSABLE");
        intent.setData(Uri.parse("http://test.test/test"));
        BROWSER_INTENT = intent;
        $stable = 8;
    }

    private BrowserSelector() {
    }

    private final List<Browser> getAllBrowsers(Context context) {
        ActivityInfo activityInfo;
        List<Browser> arrayList = allBrowsers;
        if (arrayList.isEmpty()) {
            arrayList = new ArrayList<>();
            PackageManager packageManager = context.getPackageManager();
            Intent intent = BROWSER_INTENT;
            ResolveInfo resolveInfoResolveActivity = packageManager.resolveActivity(intent, 0);
            String str = (resolveInfoResolveActivity == null || (activityInfo = resolveInfoResolveActivity.activityInfo) == null) ? null : activityInfo.packageName;
            List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, 131136);
            listQueryIntentActivities.getClass();
            for (ResolveInfo resolveInfo : listQueryIntentActivities) {
                BrowserSelector browserSelector = INSTANCE;
                IntentFilter intentFilter = resolveInfo.filter;
                intentFilter.getClass();
                if (browserSelector.isRealBrowser(intentFilter)) {
                    try {
                        String str2 = packageManager.getPackageInfo(resolveInfo.activityInfo.packageName, 0).packageName;
                        str2.getClass();
                        String str3 = resolveInfo.activityInfo.packageName;
                        str3.getClass();
                        Browser browser = new Browser(str2, browserSelector.supportsCustomTabs(packageManager, str3));
                        if (rg6.d(resolveInfo.activityInfo.packageName, str)) {
                            arrayList.add(0, browser);
                        } else {
                            arrayList.add(browser);
                        }
                    } catch (PackageManager.NameNotFoundException unused) {
                    }
                }
            }
            allBrowsers = arrayList;
        }
        return arrayList;
    }

    private final boolean isRealBrowser(IntentFilter intentFilter) {
        if (!intentFilter.hasAction("android.intent.action.VIEW") || !intentFilter.hasCategory("android.intent.category.BROWSABLE") || intentFilter.schemesIterator() == null || intentFilter.authoritiesIterator() != null) {
            return false;
        }
        Iterator<String> itSchemesIterator = intentFilter.schemesIterator();
        itSchemesIterator.getClass();
        return supportsHttpAndHttps(itSchemesIterator);
    }

    private final boolean supportsCustomTabs(PackageManager packageManager, String str) {
        Intent intent = new Intent();
        intent.setAction("android.support.customtabs.action.CustomTabsService");
        intent.setPackage(str);
        return packageManager.resolveService(intent, 0) != null;
    }

    private final boolean supportsHttpAndHttps(Iterator<String> it) {
        boolean z = false;
        boolean z2 = false;
        while (it.hasNext()) {
            String next = it.next();
            if (!z || !z2) {
                z = z || rg6.d(next, HTTP);
                z2 = z2 || rg6.d(next, HTTPS);
            }
        }
        return z && z2;
    }

    public final Browser getBestBrowser(Context context) {
        Object next;
        context.getClass();
        Iterator<T> it = getAllBrowsers(context).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!((Browser) next).getSupportsCustomTabs());
        Browser browser = (Browser) next;
        return browser == null ? (Browser) jv2.P(allBrowsers) : browser;
    }
}
