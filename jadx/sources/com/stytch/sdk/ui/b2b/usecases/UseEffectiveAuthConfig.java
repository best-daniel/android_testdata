package com.stytch.sdk.ui.b2b.usecases;

import com.stytch.sdk.b2b.network.models.AllowedAuthMethods;
import com.stytch.sdk.b2b.network.models.AuthMethods;
import com.stytch.sdk.b2b.network.models.InternalOrganizationData;
import com.stytch.sdk.ui.b2b.data.B2BOAuthProviderConfig;
import com.stytch.sdk.ui.b2b.data.B2BOAuthProviders;
import com.stytch.sdk.ui.b2b.data.B2BUIState;
import com.stytch.sdk.ui.b2b.data.StytchB2BProduct;
import com.stytch.sdk.ui.b2b.data.StytchB2BProductConfig;
import defpackage.fn4;
import defpackage.jv2;
import defpackage.kv2;
import defpackage.zkb;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class UseEffectiveAuthConfig {
    public static final int $stable = 8;
    private final StytchB2BProductConfig productConfig;
    private final zkb state;

    public UseEffectiveAuthConfig(zkb zkbVar, StytchB2BProductConfig stytchB2BProductConfig) {
        zkbVar.getClass();
        stytchB2BProductConfig.getClass();
        this.state = zkbVar;
        this.productConfig = stytchB2BProductConfig;
    }

    private final List<AllowedAuthMethods> getAuthMethodsToShow() {
        if (getRestrictedAuthMethods().isEmpty()) {
            return getFlattenedConfiguredAuthMethods();
        }
        List<AllowedAuthMethods> flattenedConfiguredAuthMethods = getFlattenedConfiguredAuthMethods();
        ArrayList arrayList = new ArrayList();
        for (Object obj : flattenedConfiguredAuthMethods) {
            AllowedAuthMethods allowedAuthMethods = (AllowedAuthMethods) obj;
            if (getRestrictedAuthMethods().isEmpty() || getRestrictedAuthMethods().contains(allowedAuthMethods)) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty() || !getHasPrimaryAuthMethods()) {
            return arrayList;
        }
        InternalOrganizationData activeOrganization = ((B2BUIState) this.state.getValue()).getActiveOrganization();
        if ((activeOrganization != null ? activeOrganization.getAuthMethods() : null) != AuthMethods.RESTRICTED) {
            return kv2.m(AllowedAuthMethods.MAGIC_LINK);
        }
        List listFlattenConfigToAuthMethods = UseEffectiveAuthConfigKt.flattenConfigToAuthMethods(jv2.v0(UseEffectiveAuthConfigKt.productsToAuthMethods.keySet()), jv2.v0(UseEffectiveAuthConfigKt.oauthProvidersToAuthMethods.keySet()));
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : listFlattenConfigToAuthMethods) {
            AllowedAuthMethods allowedAuthMethods2 = (AllowedAuthMethods) obj2;
            if (getRestrictedAuthMethods().isEmpty() || getRestrictedAuthMethods().contains(allowedAuthMethods2)) {
                arrayList2.add(obj2);
            }
        }
        return arrayList2;
    }

    private final List<AllowedAuthMethods> getFlattenedConfiguredAuthMethods() {
        List<StytchB2BProduct> products = this.productConfig.getProducts();
        List<B2BOAuthProviderConfig> oauthProviderConfig = getOauthProviderConfig();
        ArrayList arrayList = new ArrayList(kv2.d(oauthProviderConfig, 10));
        Iterator<T> it = oauthProviderConfig.iterator();
        while (it.hasNext()) {
            arrayList.add(((B2BOAuthProviderConfig) it.next()).getType());
        }
        return UseEffectiveAuthConfigKt.flattenConfigToAuthMethods(products, arrayList);
    }

    private final boolean getHasPrimaryAuthMethods() {
        return !((B2BUIState) this.state.getValue()).getPrimaryAuthMethods().isEmpty();
    }

    private final List<B2BOAuthProviderConfig> getOauthProviderConfig() {
        return this.productConfig.getOauthOptions().getProviders();
    }

    private final Set<AllowedAuthMethods> getRestrictedAuthMethods() {
        InternalOrganizationData activeOrganization;
        List<AllowedAuthMethods> allowedAuthMethods;
        boolean zIsEmpty = ((B2BUIState) this.state.getValue()).getPrimaryAuthMethods().isEmpty();
        zkb zkbVar = this.state;
        if (!zIsEmpty) {
            return jv2.A0(((B2BUIState) zkbVar.getValue()).getPrimaryAuthMethods());
        }
        InternalOrganizationData activeOrganization2 = ((B2BUIState) zkbVar.getValue()).getActiveOrganization();
        return ((activeOrganization2 != null ? activeOrganization2.getAuthMethods() : null) != AuthMethods.RESTRICTED || (activeOrganization = ((B2BUIState) this.state.getValue()).getActiveOrganization()) == null || (allowedAuthMethods = activeOrganization.getAllowedAuthMethods()) == null) ? fn4.a : jv2.A0(allowedAuthMethods);
    }

    public final Set<B2BOAuthProviderConfig> getOauthProviderSettings() {
        List<AllowedAuthMethods> authMethodsToShow = getAuthMethodsToShow();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = authMethodsToShow.iterator();
        while (it.hasNext()) {
            B2BOAuthProviders b2BOAuthProviders = (B2BOAuthProviders) UseEffectiveAuthConfigKt.getKeyByValue(UseEffectiveAuthConfigKt.oauthProvidersToAuthMethods, (AllowedAuthMethods) it.next());
            Object obj = null;
            if (b2BOAuthProviders != null) {
                for (Object obj2 : getOauthProviderConfig()) {
                    if (((B2BOAuthProviderConfig) obj2).getType() == b2BOAuthProviders) {
                        obj = obj2;
                        break;
                    }
                }
                obj = (B2BOAuthProviderConfig) obj;
            }
            if (obj != null) {
                arrayList.add(obj);
            }
        }
        return jv2.A0(arrayList);
    }

    public final Set<StytchB2BProduct> getProducts() {
        List<AllowedAuthMethods> authMethodsToShow = getAuthMethodsToShow();
        ArrayList arrayList = new ArrayList();
        for (AllowedAuthMethods allowedAuthMethods : authMethodsToShow) {
            StytchB2BProduct stytchB2BProduct = UseEffectiveAuthConfigKt.oauthProvidersToAuthMethods.values().contains(allowedAuthMethods) ? StytchB2BProduct.OAUTH : (StytchB2BProduct) UseEffectiveAuthConfigKt.getKeyByValue(UseEffectiveAuthConfigKt.productsToAuthMethods, allowedAuthMethods);
            if (stytchB2BProduct != null) {
                arrayList.add(stytchB2BProduct);
            }
        }
        return jv2.A0(arrayList);
    }
}
