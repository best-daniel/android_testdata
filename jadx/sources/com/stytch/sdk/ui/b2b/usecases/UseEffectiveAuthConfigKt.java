package com.stytch.sdk.ui.b2b.usecases;

import com.stytch.sdk.b2b.network.models.AllowedAuthMethods;
import com.stytch.sdk.ui.b2b.data.B2BOAuthProviders;
import com.stytch.sdk.ui.b2b.data.StytchB2BProduct;
import defpackage.jq7;
import defpackage.jv2;
import defpackage.lr8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class UseEffectiveAuthConfigKt {
    private static final Map<StytchB2BProduct, AllowedAuthMethods> productsToAuthMethods = jq7.g(new lr8(StytchB2BProduct.OAUTH, null), new lr8(StytchB2BProduct.SSO, AllowedAuthMethods.SSO), new lr8(StytchB2BProduct.EMAIL_MAGIC_LINKS, AllowedAuthMethods.MAGIC_LINK), new lr8(StytchB2BProduct.PASSWORDS, AllowedAuthMethods.PASSWORD), new lr8(StytchB2BProduct.EMAIL_OTP, AllowedAuthMethods.EMAIL_OTP));
    private static final Map<B2BOAuthProviders, AllowedAuthMethods> oauthProvidersToAuthMethods = jq7.g(new lr8(B2BOAuthProviders.GOOGLE, AllowedAuthMethods.GOOGLE_OAUTH), new lr8(B2BOAuthProviders.MICROSOFT, AllowedAuthMethods.MICROSOFT_OAUTH), new lr8(B2BOAuthProviders.HUBSPOT, AllowedAuthMethods.HUBSPOT_OAUTH), new lr8(B2BOAuthProviders.SLACK, AllowedAuthMethods.SLACK_OAUTH), new lr8(B2BOAuthProviders.GITHUB, AllowedAuthMethods.GITHUB_OAUTH));

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<AllowedAuthMethods> flattenConfigToAuthMethods(List<? extends StytchB2BProduct> list, List<? extends B2BOAuthProviders> list2) {
        ArrayList arrayList = new ArrayList();
        for (StytchB2BProduct stytchB2BProduct : list) {
            if (stytchB2BProduct == StytchB2BProduct.OAUTH) {
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    AllowedAuthMethods allowedAuthMethods = oauthProvidersToAuthMethods.get((B2BOAuthProviders) it.next());
                    if (allowedAuthMethods != null) {
                        arrayList.add(allowedAuthMethods);
                    }
                }
            } else {
                AllowedAuthMethods allowedAuthMethods2 = productsToAuthMethods.get(stytchB2BProduct);
                if (allowedAuthMethods2 != null) {
                    arrayList.add(allowedAuthMethods2);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> T getKeyByValue(Map<T, ? extends AllowedAuthMethods> map, AllowedAuthMethods allowedAuthMethods) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<T, ? extends AllowedAuthMethods> entry : map.entrySet()) {
            if (entry.getValue() == allowedAuthMethods) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return (T) jv2.O(linkedHashMap.keySet());
    }
}
