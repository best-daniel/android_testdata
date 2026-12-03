package com.stytch.sdk.ui.b2b.screens.deepLinkParser;

import com.stytch.sdk.b2b.B2BRedirectType;
import com.stytch.sdk.b2b.B2BTokenType;
import com.stytch.sdk.common.DeeplinkTokenPair;
import com.stytch.sdk.common.TokenType;
import com.stytch.sdk.ui.b2b.BaseViewModel;
import com.stytch.sdk.ui.b2b.data.B2BErrorType;
import com.stytch.sdk.ui.b2b.data.SetB2BError;
import com.stytch.sdk.ui.b2b.data.SetNextRoute;
import com.stytch.sdk.ui.b2b.data.StytchB2BProductConfig;
import com.stytch.sdk.ui.b2b.navigation.Routes;
import com.stytch.sdk.ui.b2b.usecases.UseMagicLinksAuthenticate;
import com.stytch.sdk.ui.b2b.usecases.UseMagicLinksDiscoveryAuthenticate;
import com.stytch.sdk.ui.b2b.usecases.UseOAuthAuthenticate;
import com.stytch.sdk.ui.b2b.usecases.UseOAuthDiscoveryAuthenticate;
import com.stytch.sdk.ui.b2b.usecases.UseSSOAuthenticate;
import defpackage.bb5;
import defpackage.nof;
import defpackage.x21;
import defpackage.zkb;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class DeepLinkParserScreenViewModel extends BaseViewModel {
    public static final int $stable = 8;
    private final zkb state;
    private final UseMagicLinksAuthenticate useMagicLinksAuthenticate;
    private final UseMagicLinksDiscoveryAuthenticate useMagicLinksDiscoveryAuthenticate;
    private final UseOAuthAuthenticate useOAuthAuthenticate;
    private final UseOAuthDiscoveryAuthenticate useOAuthDiscoveryAuthenticate;
    private final UseSSOAuthenticate useSSOAuthenticate;

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[B2BTokenType.values().length];
            try {
                iArr[B2BTokenType.MULTI_TENANT_MAGIC_LINKS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[B2BTokenType.MULTI_TENANT_PASSWORDS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[B2BTokenType.DISCOVERY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[B2BTokenType.DISCOVERY_OAUTH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[B2BTokenType.OAUTH.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[B2BTokenType.SSO.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[B2BTokenType.UNKNOWN.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeepLinkParserScreenViewModel(zkb zkbVar, bb5 bb5Var, StytchB2BProductConfig stytchB2BProductConfig) {
        super(zkbVar, bb5Var);
        zkbVar.getClass();
        bb5Var.getClass();
        stytchB2BProductConfig.getClass();
        this.state = zkbVar;
        this.useMagicLinksAuthenticate = new UseMagicLinksAuthenticate(nof.c(this), stytchB2BProductConfig, new DeepLinkParserScreenViewModel$useMagicLinksAuthenticate$1(this), new DeepLinkParserScreenViewModel$useMagicLinksAuthenticate$2(this));
        this.useMagicLinksDiscoveryAuthenticate = new UseMagicLinksDiscoveryAuthenticate(nof.c(this), zkbVar, new DeepLinkParserScreenViewModel$useMagicLinksDiscoveryAuthenticate$1(this), new DeepLinkParserScreenViewModel$useMagicLinksDiscoveryAuthenticate$2(this));
        this.useOAuthDiscoveryAuthenticate = new UseOAuthDiscoveryAuthenticate(nof.c(this), zkbVar, new DeepLinkParserScreenViewModel$useOAuthDiscoveryAuthenticate$1(this), new DeepLinkParserScreenViewModel$useOAuthDiscoveryAuthenticate$2(this));
        this.useOAuthAuthenticate = new UseOAuthAuthenticate(nof.c(this), stytchB2BProductConfig, new DeepLinkParserScreenViewModel$useOAuthAuthenticate$1(this), new DeepLinkParserScreenViewModel$useOAuthAuthenticate$2(this));
        this.useSSOAuthenticate = new UseSSOAuthenticate(nof.c(this), new DeepLinkParserScreenViewModel$useSSOAuthenticate$1(this), stytchB2BProductConfig, new DeepLinkParserScreenViewModel$useSSOAuthenticate$2(this));
    }

    public final zkb getState$sdk_release() {
        return this.state;
    }

    public final void handleDeepLink$sdk_release(DeeplinkTokenPair deeplinkTokenPair) {
        deeplinkTokenPair.getClass();
        String token = deeplinkTokenPair.getToken();
        if (token == null || token.length() == 0) {
            return;
        }
        TokenType tokenType = deeplinkTokenPair.getTokenType();
        tokenType.getClass();
        switch (WhenMappings.$EnumSwitchMapping$0[((B2BTokenType) tokenType).ordinal()]) {
            case 1:
                this.useMagicLinksAuthenticate.invoke(deeplinkTokenPair.getToken());
                break;
            case 2:
                dispatch$sdk_release(new SetNextRoute(Routes.PasswordReset.INSTANCE));
                break;
            case 3:
                if (deeplinkTokenPair.getRedirectType() != B2BRedirectType.RESET_PASSWORD) {
                    this.useMagicLinksDiscoveryAuthenticate.invoke(deeplinkTokenPair.getToken());
                } else {
                    dispatch$sdk_release(new SetNextRoute(Routes.PasswordReset.INSTANCE));
                }
                break;
            case 4:
                this.useOAuthDiscoveryAuthenticate.invoke(deeplinkTokenPair.getToken());
                break;
            case 5:
                this.useOAuthAuthenticate.invoke(deeplinkTokenPair.getToken());
                break;
            case 6:
                this.useSSOAuthenticate.invoke(deeplinkTokenPair.getToken());
                break;
            case 7:
                dispatch$sdk_release(new SetB2BError(B2BErrorType.Default));
                break;
            default:
                x21.d();
                break;
        }
    }
}
