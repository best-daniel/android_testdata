package com.google.android.recaptcha.internal;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.os.Build;
import defpackage.fn4;
import defpackage.jq7;
import defpackage.lr8;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class zzbs {
    public zzbs() {
        new ConcurrentHashMap();
        zzb();
    }

    public static final Set zza(Context context) {
        try {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Object systemService = context.getSystemService("connectivity");
            systemService.getClass();
            ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
            if (networkCapabilities != null && networkCapabilities.hasTransport(1)) {
                linkedHashSet.add(zzrs.TRANSPORT_WIFI);
            }
            if (networkCapabilities != null && networkCapabilities.hasTransport(0)) {
                linkedHashSet.add(zzrs.TRANSPORT_CELLULAR);
            }
            if (networkCapabilities != null && networkCapabilities.hasTransport(4)) {
                linkedHashSet.add(zzrs.TRANSPORT_VPN);
            }
            if (networkCapabilities != null && networkCapabilities.hasTransport(3)) {
                linkedHashSet.add(zzrs.TRANSPORT_ETHERNET);
            }
            if (networkCapabilities != null && networkCapabilities.hasCapability(16)) {
                linkedHashSet.add(zzrs.NET_CAPABILITY_VALIDATED);
            }
            return linkedHashSet;
        } catch (Exception unused) {
            return fn4.a;
        }
    }

    private static final Map zzb() {
        LinkedHashMap linkedHashMapI = jq7.i(new lr8(0, zzrs.NET_CAPABILITY_MMS), new lr8(1, zzrs.NET_CAPABILITY_SUPL), new lr8(2, zzrs.NET_CAPABILITY_DUN), new lr8(3, zzrs.NET_CAPABILITY_FOTA), new lr8(4, zzrs.NET_CAPABILITY_IMS), new lr8(5, zzrs.NET_CAPABILITY_CBS), new lr8(6, zzrs.NET_CAPABILITY_WIFI_P2P), new lr8(7, zzrs.NET_CAPABILITY_IA), new lr8(8, zzrs.NET_CAPABILITY_RCS), new lr8(9, zzrs.NET_CAPABILITY_XCAP), new lr8(10, zzrs.NET_CAPABILITY_EIMS), new lr8(11, zzrs.NET_CAPABILITY_NOT_METERED), new lr8(12, zzrs.NET_CAPABILITY_INTERNET), new lr8(13, zzrs.NET_CAPABILITY_NOT_RESTRICTED), new lr8(14, zzrs.NET_CAPABILITY_TRUSTED), new lr8(15, zzrs.NET_CAPABILITY_NOT_VPN));
        linkedHashMapI.put(17, zzrs.NET_CAPABILITY_CAPTIVE_PORTAL);
        linkedHashMapI.put(16, zzrs.NET_CAPABILITY_VALIDATED);
        linkedHashMapI.put(18, zzrs.NET_CAPABILITY_NOT_ROAMING);
        linkedHashMapI.put(19, zzrs.NET_CAPABILITY_FOREGROUND);
        linkedHashMapI.put(20, zzrs.NET_CAPABILITY_NOT_CONGESTED);
        linkedHashMapI.put(21, zzrs.NET_CAPABILITY_NOT_SUSPENDED);
        linkedHashMapI.put(23, zzrs.NET_CAPABILITY_MCX);
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            linkedHashMapI.put(25, zzrs.NET_CAPABILITY_TEMPORARILY_NOT_METERED);
        }
        if (i >= 31) {
            linkedHashMapI.put(32, zzrs.NET_CAPABILITY_HEAD_UNIT);
            linkedHashMapI.put(29, zzrs.NET_CAPABILITY_ENTERPRISE);
        }
        if (i >= 33) {
            linkedHashMapI.put(35, zzrs.NET_CAPABILITY_PRIORITIZE_BANDWIDTH);
            linkedHashMapI.put(34, zzrs.NET_CAPABILITY_PRIORITIZE_LATENCY);
            linkedHashMapI.put(33, zzrs.NET_CAPABILITY_MMTEL);
        }
        return linkedHashMapI;
    }
}
