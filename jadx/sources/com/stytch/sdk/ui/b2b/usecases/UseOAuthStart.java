package com.stytch.sdk.ui.b2b.usecases;

import android.app.Activity;
import com.stytch.sdk.b2b.StytchB2BClient;
import com.stytch.sdk.b2b.network.models.InternalOrganizationData;
import com.stytch.sdk.b2b.oauth.OAuth;
import com.stytch.sdk.ui.b2b.data.B2BOAuthProviderConfig;
import com.stytch.sdk.ui.b2b.data.B2BOAuthProviders;
import com.stytch.sdk.ui.b2b.data.B2BUIState;
import defpackage.x21;
import defpackage.zkb;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class UseOAuthStart {
    public static final int $stable = 8;
    private final zkb state;

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[B2BOAuthProviders.values().length];
            try {
                iArr[B2BOAuthProviders.GOOGLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[B2BOAuthProviders.MICROSOFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[B2BOAuthProviders.HUBSPOT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[B2BOAuthProviders.GITHUB.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[B2BOAuthProviders.SLACK.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public UseOAuthStart(zkb zkbVar) {
        zkbVar.getClass();
        this.state = zkbVar;
    }

    public final void invoke(Activity activity, B2BOAuthProviderConfig b2BOAuthProviderConfig) {
        OAuth.Provider google;
        String organizationId;
        activity.getClass();
        b2BOAuthProviderConfig.getClass();
        int i = WhenMappings.$EnumSwitchMapping$0[b2BOAuthProviderConfig.getType().ordinal()];
        if (i == 1) {
            google = StytchB2BClient.getOauth().getGoogle();
        } else if (i == 2) {
            google = StytchB2BClient.getOauth().getMicrosoft();
        } else if (i == 3) {
            google = StytchB2BClient.getOauth().getHubspot();
        } else if (i == 4) {
            google = StytchB2BClient.getOauth().getGithub();
        } else {
            if (i != 5) {
                x21.d();
                return;
            }
            google = StytchB2BClient.getOauth().getSlack();
        }
        InternalOrganizationData activeOrganization = ((B2BUIState) this.state.getValue()).getActiveOrganization();
        if (activeOrganization == null || (organizationId = activeOrganization.getOrganizationId()) == null) {
            google.getDiscovery().start(new OAuth.ProviderDiscovery.DiscoveryStartParameters(activity, UseOAuthStartKt.OAUTH_START_IDENTIFIER, UseGetRedirectUrlKt.getRedirectUrl(), b2BOAuthProviderConfig.getCustomScopes(), b2BOAuthProviderConfig.getProviderParams()));
            return;
        }
        google.start(new OAuth.Provider.StartParameters(activity, UseOAuthStartKt.OAUTH_START_IDENTIFIER, organizationId, null, UseGetRedirectUrlKt.getRedirectUrl(), UseGetRedirectUrlKt.getRedirectUrl(), b2BOAuthProviderConfig.getCustomScopes(), b2BOAuthProviderConfig.getProviderParams(), 8, null));
    }
}
