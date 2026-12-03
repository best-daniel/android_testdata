package com.stytch.sdk.common.utils;

import android.net.Uri;
import defpackage.ih1;
import defpackage.jv2;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class URIHelpersKt {
    public static final Uri buildUri(String str, Map<String, ? extends Object> map) {
        str.getClass();
        map.getClass();
        Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
        for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
            if (entry.getValue() != null) {
                Object value = entry.getValue();
                if (value instanceof String) {
                    builderBuildUpon.appendQueryParameter(entry.getKey(), String.valueOf(entry.getValue()));
                } else if (value instanceof List) {
                    String key = entry.getKey();
                    Object value2 = entry.getValue();
                    value2.getClass();
                    builderBuildUpon.appendQueryParameter(key, jv2.V((List) value2, " ", null, null, null, 62));
                } else if (value instanceof Map) {
                    Object value3 = entry.getValue();
                    value3.getClass();
                    for (Map.Entry entry2 : ((Map) value3).entrySet()) {
                        builderBuildUpon.appendQueryParameter(ih1.h(entry2.getKey(), "provider_"), String.valueOf(entry2.getValue()));
                    }
                }
            }
        }
        Uri uriBuild = builderBuildUpon.build();
        uriBuild.getClass();
        return uriBuild;
    }
}
