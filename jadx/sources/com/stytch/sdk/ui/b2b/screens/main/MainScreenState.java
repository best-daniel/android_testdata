package com.stytch.sdk.ui.b2b.screens.main;

import com.stytch.sdk.b2b.network.models.AllowedAuthMethods;
import com.stytch.sdk.b2b.network.models.InternalOrganizationData;
import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import com.stytch.sdk.ui.b2b.data.AuthFlowType;
import com.stytch.sdk.ui.b2b.data.B2BOAuthProviderConfig;
import com.stytch.sdk.ui.b2b.data.StytchB2BProduct;
import com.stytch.sdk.ui.shared.data.EmailState;
import com.stytch.sdk.ui.shared.data.PasswordState;
import defpackage.bn4;
import defpackage.ch0;
import defpackage.ih1;
import defpackage.rg6;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@JacocoExcludeGenerated
public final class MainScreenState {
    public static final int $stable = 8;
    private final AuthFlowType authFlowType;
    private final EmailState emailState;
    private final List<B2BOAuthProviderConfig> oauthProviderSettings;
    private final InternalOrganizationData organizationData;
    private final PasswordState passwordState;
    private final List<AllowedAuthMethods> primaryAuthMethods;
    private final List<StytchB2BProduct> products;

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ MainScreenState(List list, EmailState emailState, PasswordState passwordState, AuthFlowType authFlowType, InternalOrganizationData internalOrganizationData, List list2, List list3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        int i2 = i & 1;
        bn4 bn4Var = bn4.a;
        this(i2 != 0 ? bn4Var : list, (i & 2) != 0 ? new EmailState(null, null, null, null, null, false, false, 127, null) : emailState, (i & 4) != 0 ? new PasswordState(null, null, false, null, 0, false, null, null, 255, null) : passwordState, (i & 8) != 0 ? AuthFlowType.ORGANIZATION : authFlowType, (i & 16) != 0 ? null : internalOrganizationData, (i & 32) != 0 ? bn4Var : list2, (i & 64) != 0 ? bn4Var : list3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MainScreenState copy$default(MainScreenState mainScreenState, List list, EmailState emailState, PasswordState passwordState, AuthFlowType authFlowType, InternalOrganizationData internalOrganizationData, List list2, List list3, int i, Object obj) {
        if ((i & 1) != 0) {
            list = mainScreenState.primaryAuthMethods;
        }
        if ((i & 2) != 0) {
            emailState = mainScreenState.emailState;
        }
        if ((i & 4) != 0) {
            passwordState = mainScreenState.passwordState;
        }
        if ((i & 8) != 0) {
            authFlowType = mainScreenState.authFlowType;
        }
        if ((i & 16) != 0) {
            internalOrganizationData = mainScreenState.organizationData;
        }
        if ((i & 32) != 0) {
            list2 = mainScreenState.products;
        }
        if ((i & 64) != 0) {
            list3 = mainScreenState.oauthProviderSettings;
        }
        List list4 = list2;
        List list5 = list3;
        InternalOrganizationData internalOrganizationData2 = internalOrganizationData;
        PasswordState passwordState2 = passwordState;
        return mainScreenState.copy(list, emailState, passwordState2, authFlowType, internalOrganizationData2, list4, list5);
    }

    public final List<AllowedAuthMethods> component1() {
        return this.primaryAuthMethods;
    }

    public final EmailState component2() {
        return this.emailState;
    }

    public final PasswordState component3() {
        return this.passwordState;
    }

    public final AuthFlowType component4() {
        return this.authFlowType;
    }

    public final InternalOrganizationData component5() {
        return this.organizationData;
    }

    public final List<StytchB2BProduct> component6() {
        return this.products;
    }

    public final List<B2BOAuthProviderConfig> component7() {
        return this.oauthProviderSettings;
    }

    public final MainScreenState copy(List<? extends AllowedAuthMethods> list, EmailState emailState, PasswordState passwordState, AuthFlowType authFlowType, InternalOrganizationData internalOrganizationData, List<? extends StytchB2BProduct> list2, List<B2BOAuthProviderConfig> list3) {
        list.getClass();
        emailState.getClass();
        passwordState.getClass();
        authFlowType.getClass();
        list2.getClass();
        list3.getClass();
        return new MainScreenState(list, emailState, passwordState, authFlowType, internalOrganizationData, list2, list3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MainScreenState)) {
            return false;
        }
        MainScreenState mainScreenState = (MainScreenState) obj;
        return rg6.d(this.primaryAuthMethods, mainScreenState.primaryAuthMethods) && rg6.d(this.emailState, mainScreenState.emailState) && rg6.d(this.passwordState, mainScreenState.passwordState) && this.authFlowType == mainScreenState.authFlowType && rg6.d(this.organizationData, mainScreenState.organizationData) && rg6.d(this.products, mainScreenState.products) && rg6.d(this.oauthProviderSettings, mainScreenState.oauthProviderSettings);
    }

    public final AuthFlowType getAuthFlowType() {
        return this.authFlowType;
    }

    public final EmailState getEmailState() {
        return this.emailState;
    }

    public final List<B2BOAuthProviderConfig> getOauthProviderSettings() {
        return this.oauthProviderSettings;
    }

    public final InternalOrganizationData getOrganizationData() {
        return this.organizationData;
    }

    public final PasswordState getPasswordState() {
        return this.passwordState;
    }

    public final List<AllowedAuthMethods> getPrimaryAuthMethods() {
        return this.primaryAuthMethods;
    }

    public final List<StytchB2BProduct> getProducts() {
        return this.products;
    }

    public int hashCode() {
        int iHashCode = (this.authFlowType.hashCode() + ((this.passwordState.hashCode() + ((this.emailState.hashCode() + (this.primaryAuthMethods.hashCode() * 31)) * 31)) * 31)) * 31;
        InternalOrganizationData internalOrganizationData = this.organizationData;
        return this.oauthProviderSettings.hashCode() + ch0.b((iHashCode + (internalOrganizationData == null ? 0 : internalOrganizationData.hashCode())) * 31, 31, this.products);
    }

    public String toString() {
        List<AllowedAuthMethods> list = this.primaryAuthMethods;
        EmailState emailState = this.emailState;
        PasswordState passwordState = this.passwordState;
        AuthFlowType authFlowType = this.authFlowType;
        InternalOrganizationData internalOrganizationData = this.organizationData;
        List<StytchB2BProduct> list2 = this.products;
        List<B2BOAuthProviderConfig> list3 = this.oauthProviderSettings;
        StringBuilder sb = new StringBuilder("MainScreenState(primaryAuthMethods=");
        sb.append(list);
        sb.append(", emailState=");
        sb.append(emailState);
        sb.append(", passwordState=");
        sb.append(passwordState);
        sb.append(", authFlowType=");
        sb.append(authFlowType);
        sb.append(", organizationData=");
        sb.append(internalOrganizationData);
        sb.append(", products=");
        sb.append(list2);
        sb.append(", oauthProviderSettings=");
        return ih1.k(sb, list3, ")");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MainScreenState(List<? extends AllowedAuthMethods> list, EmailState emailState, PasswordState passwordState, AuthFlowType authFlowType, InternalOrganizationData internalOrganizationData, List<? extends StytchB2BProduct> list2, List<B2BOAuthProviderConfig> list3) {
        list.getClass();
        emailState.getClass();
        passwordState.getClass();
        authFlowType.getClass();
        list2.getClass();
        list3.getClass();
        this.primaryAuthMethods = list;
        this.emailState = emailState;
        this.passwordState = passwordState;
        this.authFlowType = authFlowType;
        this.organizationData = internalOrganizationData;
        this.products = list2;
        this.oauthProviderSettings = list3;
    }

    public MainScreenState() {
        this(null, null, null, null, null, null, null, 127, null);
    }
}
