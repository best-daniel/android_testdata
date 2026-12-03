package com.stytch.sdk.ui.b2b.extensions;

import com.stytch.sdk.b2b.network.models.InternalOrganizationData;
import com.stytch.sdk.b2b.network.models.SSOActiveConnection;
import com.stytch.sdk.ui.b2b.data.AuthFlowType;
import com.stytch.sdk.ui.b2b.data.ProductComponent;
import com.stytch.sdk.ui.b2b.data.StytchB2BProduct;
import defpackage.jv2;
import defpackage.kv2;
import defpackage.x21;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class GenerateProductComponentsOrderingKt {

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[StytchB2BProduct.values().length];
            try {
                iArr[StytchB2BProduct.EMAIL_MAGIC_LINKS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StytchB2BProduct.EMAIL_OTP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[StytchB2BProduct.OAUTH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[StytchB2BProduct.SSO.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[StytchB2BProduct.PASSWORDS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static final List<ProductComponent> addDividers(List<ProductComponent> list) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                kv2.s();
                throw null;
            }
            ProductComponent productComponent = (ProductComponent) obj;
            ArrayList arrayListP = kv2.p(productComponent);
            if (productComponent.isInputComponent$sdk_release()) {
                if (i > 0) {
                    arrayListP.add(0, ProductComponent.Divider);
                }
                if (i < list.size() - 1) {
                    arrayListP.add(ProductComponent.Divider);
                }
            }
            arrayList.addAll(arrayListP);
            i = i2;
        }
        return arrayList;
    }

    public static final List<ProductComponent> generateProductComponentsOrdering(List<? extends StytchB2BProduct> list, AuthFlowType authFlowType, InternalOrganizationData internalOrganizationData) {
        list.getClass();
        authFlowType.getClass();
        return addDividers(mapProductsToComponents(list, authFlowType, internalOrganizationData));
    }

    /* JADX WARN: Code duplicated, block: B:37:0x006c  */
    private static final List<ProductComponent> mapProductsToComponents(List<? extends StytchB2BProduct> list, AuthFlowType authFlowType, InternalOrganizationData internalOrganizationData) {
        ProductComponent productComponent;
        boolean z;
        List<SSOActiveConnection> ssoActiveConnections;
        boolean z2 = (list.contains(StytchB2BProduct.EMAIL_MAGIC_LINKS) || list.contains(StytchB2BProduct.EMAIL_OTP)) && list.contains(StytchB2BProduct.PASSWORDS);
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            int i = WhenMappings.$EnumSwitchMapping$0[((StytchB2BProduct) it.next()).ordinal()];
            if (i == 1 || i == 2) {
                if (z2) {
                    productComponent = ProductComponent.PasswordEMLCombined;
                } else {
                    productComponent = authFlowType == AuthFlowType.ORGANIZATION ? ProductComponent.EmailForm : ProductComponent.EmailDiscoveryForm;
                }
            } else if (i != 3) {
                productComponent = null;
                if (i == 4) {
                    if (authFlowType != AuthFlowType.ORGANIZATION) {
                        z = false;
                    } else {
                        if ((internalOrganizationData == null || (ssoActiveConnections = internalOrganizationData.getSsoActiveConnections()) == null) ? false : !ssoActiveConnections.isEmpty()) {
                            z = true;
                        } else {
                            z = false;
                        }
                    }
                    if (authFlowType == AuthFlowType.DISCOVERY || z) {
                        productComponent = ProductComponent.SSOButtons;
                    }
                } else {
                    if (i != 5) {
                        x21.d();
                        return null;
                    }
                    productComponent = z2 ? ProductComponent.PasswordEMLCombined : ProductComponent.PasswordsEmailForm;
                }
            } else {
                productComponent = ProductComponent.OAuthButtons;
            }
            if (productComponent != null) {
                arrayList.add(productComponent);
            }
        }
        return new ArrayList(jv2.A0(arrayList));
    }
}
