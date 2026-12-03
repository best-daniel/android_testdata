package com.stytch.sdk.ui.b2c.screens;

import androidx.fragment.app.g;
import com.stytch.sdk.common.StytchResult;
import com.stytch.sdk.common.events.Events;
import com.stytch.sdk.common.network.models.Locale;
import com.stytch.sdk.common.network.models.LoginOrCreateOTPData;
import com.stytch.sdk.consumer.StytchClient;
import com.stytch.sdk.consumer.magicLinks.MagicLinks;
import com.stytch.sdk.consumer.network.models.UserSearchResponseData;
import com.stytch.sdk.consumer.network.models.UserType;
import com.stytch.sdk.consumer.oauth.OAuth;
import com.stytch.sdk.consumer.otp.OTP;
import com.stytch.sdk.consumer.passwords.Passwords;
import com.stytch.sdk.consumer.userManagement.UserManagement;
import com.stytch.sdk.ui.b2c.data.ApplicationUIState;
import com.stytch.sdk.ui.b2c.data.EMLDetails;
import com.stytch.sdk.ui.b2c.data.EmailMagicLinksOptions;
import com.stytch.sdk.ui.b2c.data.GenericErrorDetails;
import com.stytch.sdk.ui.b2c.data.NavigationRoute;
import com.stytch.sdk.ui.b2c.data.OAuthOptions;
import com.stytch.sdk.ui.b2c.data.OAuthProvider;
import com.stytch.sdk.ui.b2c.data.OTPDetails;
import com.stytch.sdk.ui.b2c.data.OTPMethods;
import com.stytch.sdk.ui.b2c.data.OTPOptions;
import com.stytch.sdk.ui.b2c.data.PasswordOptions;
import com.stytch.sdk.ui.b2c.data.PasswordResetDetails;
import com.stytch.sdk.ui.b2c.data.PasswordResetType;
import com.stytch.sdk.ui.b2c.data.StytchProduct;
import com.stytch.sdk.ui.b2c.data.StytchProductConfig;
import com.stytch.sdk.ui.shared.data.EmailState;
import com.stytch.sdk.ui.shared.data.EventTypes;
import com.stytch.sdk.ui.shared.data.PhoneNumberState;
import com.stytch.sdk.ui.shared.utils.StringExtensionsKt;
import defpackage.bb5;
import defpackage.c4b;
import defpackage.e31;
import defpackage.etc;
import defpackage.g23;
import defpackage.hmf;
import defpackage.iic;
import defpackage.jf3;
import defpackage.jq7;
import defpackage.jv2;
import defpackage.kf3;
import defpackage.kq3;
import defpackage.ksb;
import defpackage.ktc;
import defpackage.kv2;
import defpackage.l9a;
import defpackage.lr8;
import defpackage.mwc;
import defpackage.nof;
import defpackage.oq3;
import defpackage.qj1;
import defpackage.rt0;
import defpackage.si3;
import defpackage.utb;
import defpackage.v68;
import defpackage.wye;
import defpackage.x21;
import defpackage.xh3;
import defpackage.yo9;
import defpackage.z3b;
import defpackage.zh3;
import defpackage.zkb;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class MainScreenViewModel extends etc {
    private final v68 _eventFlow;
    private final z3b eventFlow;
    private final l9a savedStateHandle;
    private final StytchClient stytchClient;
    private final zkb uiState;
    public static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[OTPMethods.values().length];
            try {
                iArr[OTPMethods.SMS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OTPMethods.EMAIL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OTPMethods.WHATSAPP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[OAuthProvider.values().length];
            try {
                iArr2[OAuthProvider.AMAZON.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[OAuthProvider.APPLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[OAuthProvider.BITBUCKET.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[OAuthProvider.COINBASE.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[OAuthProvider.DISCORD.ordinal()] = 5;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[OAuthProvider.FACEBOOK.ordinal()] = 6;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[OAuthProvider.FIGMA.ordinal()] = 7;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[OAuthProvider.GITLAB.ordinal()] = 8;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[OAuthProvider.GITHUB.ordinal()] = 9;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[OAuthProvider.GOOGLE.ordinal()] = 10;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr2[OAuthProvider.LINKEDIN.ordinal()] = 11;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr2[OAuthProvider.MICROSOFT.ordinal()] = 12;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr2[OAuthProvider.SALESFORCE.ordinal()] = 13;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr2[OAuthProvider.SLACK.ordinal()] = 14;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr2[OAuthProvider.SNAPCHAT.ordinal()] = 15;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr2[OAuthProvider.TIKTOK.ordinal()] = 16;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr2[OAuthProvider.TWITCH.ordinal()] = 17;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr2[OAuthProvider.TWITTER.ordinal()] = 18;
            } catch (NoSuchFieldError unused21) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.ui.b2c.screens.MainScreenViewModel$getUserType$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.ui.b2c.screens.MainScreenViewModel", f = "MainScreenViewModel.kt", l = {330}, m = "getUserType")
    public static final class AnonymousClass1 extends kf3 {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(jf3<? super AnonymousClass1> jf3Var) {
            super(jf3Var);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MainScreenViewModel.this.getUserType(null, this);
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.ui.b2c.screens.MainScreenViewModel$onEmailAddressSubmit$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.ui.b2c.screens.MainScreenViewModel$onEmailAddressSubmit$1", f = "MainScreenViewModel.kt", l = {292, 297, 300, 320, 323}, m = "invokeSuspend")
    public static final class C02181 extends utb implements bb5 {
        final /* synthetic */ StytchProductConfig $productConfig;
        int I$0;
        Object L$0;
        boolean Z$0;
        int label;

        /* JADX INFO: renamed from: com.stytch.sdk.ui.b2c.screens.MainScreenViewModel$onEmailAddressSubmit$1$WhenMappings */
        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[UserType.values().length];
                try {
                    iArr[UserType.NEW.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[UserType.PASSWORD.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[UserType.PASSWORDLESS.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C02181(StytchProductConfig stytchProductConfig, jf3<? super C02181> jf3Var) {
            super(2, jf3Var);
            this.$productConfig = stytchProductConfig;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return MainScreenViewModel.this.new C02181(this.$productConfig, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((C02181) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        /* JADX WARN: Code duplicated, block: B:30:0x00b4  */
        /* JADX WARN: Code duplicated, block: B:31:0x00b6  */
        /* JADX WARN: Code duplicated, block: B:33:0x00c0 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:34:0x00c2 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:35:0x00c4  */
        /* JADX WARN: Code duplicated, block: B:36:0x0100  */
        /* JADX WARN: Code duplicated, block: B:43:0x0121  */
        /* JADX WARN: Code duplicated, block: B:47:0x0133  */
        /* JADX WARN: Code duplicated, block: B:48:0x0136  */
        /* JADX WARN: Code duplicated, block: B:54:0x0148  */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x011b, code lost:
        
            if (r1 == r9) goto L56;
         */
        /* JADX WARN: Code restructure failed: missing block: B:44:0x012d, code lost:
        
            if (r1 == r9) goto L56;
         */
        /* JADX WARN: Code restructure failed: missing block: B:50:0x0141, code lost:
        
            if (r1 == r9) goto L56;
         */
        /* JADX WARN: Code restructure failed: missing block: B:55:0x015b, code lost:
        
            if (r4.emit(r5, r21) == r9) goto L56;
         */
        @Override // defpackage.rp0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r22) {
            /*
                Method dump skipped, instruction units count: 390
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.stytch.sdk.ui.b2c.screens.MainScreenViewModel.C02181.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.ui.b2c.screens.MainScreenViewModel$onStartOAuthLogin$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.ui.b2c.screens.MainScreenViewModel$onStartOAuthLogin$1", f = "MainScreenViewModel.kt", l = {143, 151, 166}, m = "invokeSuspend")
    public static final class C02191 extends utb implements bb5 {
        final /* synthetic */ g23 $context;
        final /* synthetic */ StytchProductConfig $productConfig;
        final /* synthetic */ OAuthProvider $provider;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        final /* synthetic */ MainScreenViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C02191(StytchProductConfig stytchProductConfig, MainScreenViewModel mainScreenViewModel, g23 g23Var, OAuthProvider oAuthProvider, jf3<? super C02191> jf3Var) {
            super(2, jf3Var);
            this.$productConfig = stytchProductConfig;
            this.this$0 = mainScreenViewModel;
            this.$context = g23Var;
            this.$provider = oAuthProvider;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return new C02191(this.$productConfig, this.this$0, this.$context, this.$provider, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((C02191) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        /* JADX WARN: Code duplicated, block: B:20:0x0087  */
        /* JADX WARN: Code duplicated, block: B:23:0x00a2  */
        /* JADX WARN: Code duplicated, block: B:25:0x00a6  */
        /* JADX WARN: Code duplicated, block: B:27:0x00b1  */
        /* JADX WARN: Code duplicated, block: B:28:0x00b5  */
        /* JADX WARN: Code duplicated, block: B:30:0x00b8  */
        /* JADX WARN: Code duplicated, block: B:31:0x00bd  */
        /* JADX WARN: Code duplicated, block: B:42:0x00e6  */
        /* JADX WARN: Code duplicated, block: B:43:0x00ee  */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x009f, code lost:
        
            if (r1.emit(r2, r18) == r6) goto L41;
         */
        /* JADX WARN: Code restructure failed: missing block: B:40:0x00e3, code lost:
        
            if (r1.emit(r2, r18) == r6) goto L41;
         */
        @Override // defpackage.rp0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r19) {
            /*
                Method dump skipped, instruction units count: 256
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.stytch.sdk.ui.b2c.screens.MainScreenViewModel.C02191.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.ui.b2c.screens.MainScreenViewModel$sendEmailMagicLinkForReturningUserAndGetNavigationRoute$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.ui.b2c.screens.MainScreenViewModel", f = "MainScreenViewModel.kt", l = {346}, m = "sendEmailMagicLinkForReturningUserAndGetNavigationRoute")
    public static final class C02201 extends kf3 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C02201(jf3<? super C02201> jf3Var) {
            super(jf3Var);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MainScreenViewModel.this.sendEmailMagicLinkForReturningUserAndGetNavigationRoute(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.ui.b2c.screens.MainScreenViewModel$sendEmailOTPForReturningUserAndGetNavigationRoute$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.ui.b2c.screens.MainScreenViewModel", f = "MainScreenViewModel.kt", l = {378}, m = "sendEmailOTPForReturningUserAndGetNavigationRoute")
    public static final class C02211 extends kf3 {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C02211(jf3<? super C02211> jf3Var) {
            super(jf3Var);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MainScreenViewModel.this.sendEmailOTPForReturningUserAndGetNavigationRoute(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.ui.b2c.screens.MainScreenViewModel$sendResetPasswordForReturningUserAndGetNavigationRoute$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.ui.b2c.screens.MainScreenViewModel", f = "MainScreenViewModel.kt", l = {422}, m = "sendResetPasswordForReturningUserAndGetNavigationRoute")
    public static final class C02221 extends kf3 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C02221(jf3<? super C02221> jf3Var) {
            super(jf3Var);
        }

        @Override // defpackage.rp0
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MainScreenViewModel.this.sendResetPasswordForReturningUserAndGetNavigationRoute(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.ui.b2c.screens.MainScreenViewModel$sendSmsOTP$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.ui.b2c.screens.MainScreenViewModel$sendSmsOTP$1", f = "MainScreenViewModel.kt", l = {457, 460}, m = "invokeSuspend")
    public static final class C02231 extends utb implements bb5 {
        final /* synthetic */ Locale $locale;
        final /* synthetic */ OTPOptions $otpOptions;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C02231(OTPOptions oTPOptions, Locale locale, jf3<? super C02231> jf3Var) {
            super(2, jf3Var);
            this.$otpOptions = oTPOptions;
            this.$locale = locale;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return MainScreenViewModel.this.new C02231(this.$otpOptions, this.$locale, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((C02231) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x00cb, code lost:
        
            if (r6.emit(r7, r26) == r5) goto L18;
         */
        @Override // defpackage.rp0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r27) {
            /*
                Method dump skipped, instruction units count: 286
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.stytch.sdk.ui.b2c.screens.MainScreenViewModel.C02231.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: com.stytch.sdk.ui.b2c.screens.MainScreenViewModel$sendWhatsAppOTP$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kq3(c = "com.stytch.sdk.ui.b2c.screens.MainScreenViewModel$sendWhatsAppOTP$1", f = "MainScreenViewModel.kt", l = {496, 499}, m = "invokeSuspend")
    public static final class C02241 extends utb implements bb5 {
        final /* synthetic */ Locale $locale;
        final /* synthetic */ OTPOptions $otpOptions;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C02241(OTPOptions oTPOptions, Locale locale, jf3<? super C02241> jf3Var) {
            super(2, jf3Var);
            this.$otpOptions = oTPOptions;
            this.$locale = locale;
        }

        @Override // defpackage.rp0
        public final jf3<iic> create(Object obj, jf3<?> jf3Var) {
            return MainScreenViewModel.this.new C02241(this.$otpOptions, this.$locale, jf3Var);
        }

        @Override // defpackage.bb5
        public final Object invoke(xh3 xh3Var, jf3<? super iic> jf3Var) {
            return ((C02241) create(xh3Var, jf3Var)).invokeSuspend(iic.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x00cb, code lost:
        
            if (r6.emit(r7, r26) == r5) goto L18;
         */
        @Override // defpackage.rp0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r27) {
            /*
                Method dump skipped, instruction units count: 286
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.stytch.sdk.ui.b2c.screens.MainScreenViewModel.C02241.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public MainScreenViewModel(l9a l9aVar, StytchClient stytchClient) {
        l9aVar.getClass();
        stytchClient.getClass();
        this.savedStateHandle = l9aVar;
        this.stytchClient = stytchClient;
        this.uiState = l9aVar.a(ApplicationUIState.SAVED_STATE_KEY, new ApplicationUIState(null, null, null, null, false, false, null, false, 255, null));
        c4b c4bVarB = hmf.b(0, 0, null, 7);
        this._eventFlow = c4bVarB;
        this.eventFlow = qj1.b(c4bVarB);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object handleEMLorEOTPSubmission(String str, StytchProductConfig stytchProductConfig, jf3<? super NavigationRoute> jf3Var) {
        boolean zContains = stytchProductConfig.getProducts().contains(StytchProduct.EMAIL_MAGIC_LINKS);
        if (stytchProductConfig.getProducts().contains(StytchProduct.OTP) && stytchProductConfig.getOtpOptions().getMethods().contains(OTPMethods.EMAIL)) {
            return sendEmailOTPForReturningUserAndGetNavigationRoute(str, stytchProductConfig.getOtpOptions(), stytchProductConfig.getLocale(), jf3Var);
        }
        if (zContains) {
            return sendEmailMagicLinkForReturningUserAndGetNavigationRoute(str, stytchProductConfig.getEmailMagicLinksOptions(), stytchProductConfig.getLocale(), jf3Var);
        }
        return null;
    }

    public static /* synthetic */ void onEmailAddressSubmit$default(MainScreenViewModel mainScreenViewModel, StytchProductConfig stytchProductConfig, xh3 xh3Var, int i, Object obj) {
        if ((i & 2) != 0) {
            xh3Var = nof.c(mainScreenViewModel);
        }
        mainScreenViewModel.onEmailAddressSubmit(stytchProductConfig, xh3Var);
    }

    public static /* synthetic */ void onStartOAuthLogin$default(MainScreenViewModel mainScreenViewModel, g23 g23Var, OAuthProvider oAuthProvider, StytchProductConfig stytchProductConfig, xh3 xh3Var, int i, Object obj) {
        if ((i & 8) != 0) {
            xh3Var = nof.c(mainScreenViewModel);
        }
        mainScreenViewModel.onStartOAuthLogin(g23Var, oAuthProvider, stytchProductConfig, xh3Var);
    }

    public static /* synthetic */ void onStartThirdPartyOAuth$sdk_release$default(MainScreenViewModel mainScreenViewModel, g23 g23Var, OAuthProvider oAuthProvider, OAuthOptions oAuthOptions, int i, Object obj) {
        if ((i & 4) != 0) {
            oAuthOptions = null;
        }
        mainScreenViewModel.onStartThirdPartyOAuth$sdk_release(g23Var, oAuthProvider, oAuthOptions);
    }

    public static /* synthetic */ void sendSmsOTP$default(MainScreenViewModel mainScreenViewModel, OTPOptions oTPOptions, Locale locale, xh3 xh3Var, int i, Object obj) {
        if ((i & 4) != 0) {
            xh3Var = nof.c(mainScreenViewModel);
        }
        mainScreenViewModel.sendSmsOTP(oTPOptions, locale, xh3Var);
    }

    public static /* synthetic */ void sendWhatsAppOTP$default(MainScreenViewModel mainScreenViewModel, OTPOptions oTPOptions, Locale locale, xh3 xh3Var, int i, Object obj) {
        if ((i & 4) != 0) {
            xh3Var = nof.c(mainScreenViewModel);
        }
        mainScreenViewModel.sendWhatsAppOTP(oTPOptions, locale, xh3Var);
    }

    public final z3b getEventFlow() {
        return this.eventFlow;
    }

    public final List<ProductComponent> getProductComponents(List<? extends StytchProduct> list, g gVar) {
        boolean z;
        list.getClass();
        gVar.getClass();
        boolean zContains = list.contains(StytchProduct.OAUTH);
        int i = 0;
        if (list.isEmpty()) {
            z = false;
            break;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                z = false;
                break;
            }
            if (kv2.n(StytchProduct.OTP, StytchProduct.PASSWORDS, StytchProduct.EMAIL_MAGIC_LINKS).contains((StytchProduct) it.next())) {
                z = true;
                break;
            }
        }
        boolean z2 = list.contains(StytchProduct.BIOMETRICS) && StytchClient.getBiometrics().isRegistrationAvailable(gVar);
        boolean z3 = (zContains || z2) && z;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                kv2.s();
                throw null;
            }
            StytchProduct stytchProduct = (StytchProduct) obj;
            if (z3 && i > 0) {
                arrayList.add(ProductComponent.DIVIDER);
            }
            if (stytchProduct == StytchProduct.OAUTH) {
                arrayList.add(ProductComponent.BUTTONS);
            }
            if (stytchProduct == StytchProduct.PASSWORDS || stytchProduct == StytchProduct.EMAIL_MAGIC_LINKS || stytchProduct == StytchProduct.OTP) {
                arrayList.add(ProductComponent.INPUTS);
            }
            if (stytchProduct == StytchProduct.BIOMETRICS && z2) {
                arrayList.add(ProductComponent.BIOMETRICS);
            }
            i = i2;
        }
        return jv2.v0(jv2.A0(arrayList));
    }

    public final List<TabTypes> getTabTitleOrdering(List<? extends StytchProduct> list, List<? extends OTPMethods> list2) {
        list.getClass();
        list2.getClass();
        boolean z = false;
        if (!list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (kv2.n(StytchProduct.EMAIL_MAGIC_LINKS, StytchProduct.PASSWORDS).contains((StytchProduct) it.next())) {
                    z = true;
                    break;
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        if (z) {
            arrayList.add(TabTypes.EMAIL);
        }
        Iterator<T> it2 = list2.iterator();
        while (it2.hasNext()) {
            int i = WhenMappings.$EnumSwitchMapping$0[((OTPMethods) it2.next()).ordinal()];
            if (i == 1) {
                arrayList.add(TabTypes.SMS);
            } else if (i == 2) {
                arrayList.add(TabTypes.EMAIL);
            } else {
                if (i != 3) {
                    x21.d();
                    return null;
                }
                arrayList.add(TabTypes.WHATSAPP);
            }
        }
        return jv2.v0(jv2.A0(arrayList));
    }

    public final zkb getUiState() {
        return this.uiState;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getUserType(String str, jf3<? super UserType> jf3Var) {
        AnonymousClass1 anonymousClass1;
        if (jf3Var instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) jf3Var;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(jf3Var);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(jf3Var);
        }
        Object objSearch = anonymousClass1.result;
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            mwc.g(objSearch);
            UserManagement user = StytchClient.getUser();
            UserManagement.SearchParams searchParams = new UserManagement.SearchParams(str);
            anonymousClass1.label = 1;
            objSearch = user.search(searchParams, anonymousClass1);
            zh3 zh3Var = zh3.a;
            if (objSearch == zh3Var) {
                return zh3Var;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            mwc.g(objSearch);
        }
        StytchResult stytchResult = (StytchResult) objSearch;
        if (stytchResult instanceof StytchResult.Success) {
            return ((UserSearchResponseData) ((StytchResult.Success) stytchResult).getValue()).getUserType();
        }
        if (stytchResult instanceof StytchResult.Error) {
            return null;
        }
        x21.d();
        return null;
    }

    public final void onCountryCodeChanged(String str) {
        str.getClass();
        this.savedStateHandle.b(ApplicationUIState.copy$default((ApplicationUIState) this.uiState.getValue(), null, null, new PhoneNumberState(str, null, null, null, 2, null), null, false, false, null, false, 243, null), ApplicationUIState.SAVED_STATE_KEY);
    }

    public final void onEmailAddressChanged(String str) {
        str.getClass();
        this.savedStateHandle.b(ApplicationUIState.copy$default((ApplicationUIState) this.uiState.getValue(), new EmailState(str, null, Boolean.valueOf(StringExtensionsKt.isValidEmailAddress(str)), null, null, false, false, 122, null), null, null, null, false, false, null, false, 246, null), ApplicationUIState.SAVED_STATE_KEY);
    }

    public final void onEmailAddressSubmit(StytchProductConfig stytchProductConfig, xh3 xh3Var) {
        stytchProductConfig.getClass();
        xh3Var.getClass();
        this.savedStateHandle.b(ApplicationUIState.copy$default((ApplicationUIState) this.uiState.getValue(), null, null, null, null, true, false, null, false, 239, null), ApplicationUIState.SAVED_STATE_KEY);
        wye.e(xh3Var, null, null, new C02181(stytchProductConfig, null), 3);
    }

    public final void onPhoneNumberChanged(String str) {
        str.getClass();
        this.savedStateHandle.b(ApplicationUIState.copy$default((ApplicationUIState) this.uiState.getValue(), null, null, new PhoneNumberState(null, str, null, null, 1, null), null, false, false, null, false, 243, null), ApplicationUIState.SAVED_STATE_KEY);
    }

    public final void onStartOAuthLogin(g23 g23Var, OAuthProvider oAuthProvider, StytchProductConfig stytchProductConfig, xh3 xh3Var) {
        g23Var.getClass();
        oAuthProvider.getClass();
        stytchProductConfig.getClass();
        xh3Var.getClass();
        this.savedStateHandle.b(ApplicationUIState.copy$default((ApplicationUIState) this.uiState.getValue(), null, null, null, null, true, false, null, false, 239, null), ApplicationUIState.SAVED_STATE_KEY);
        if (oAuthProvider == OAuthProvider.GOOGLE) {
            wye.e(xh3Var, null, null, new C02191(stytchProductConfig, this, g23Var, oAuthProvider, null), 3);
        } else {
            onStartThirdPartyOAuth$sdk_release(g23Var, oAuthProvider, stytchProductConfig.getOAuthOptions());
        }
    }

    public final void onStartThirdPartyOAuth$sdk_release(g23 g23Var, OAuthProvider oAuthProvider, OAuthOptions oAuthOptions) {
        g23Var.getClass();
        oAuthProvider.getClass();
        OAuth.ThirdParty.StartParameters startParameters = new OAuth.ThirdParty.StartParameters(g23Var, 5552, ksb.p(this.stytchClient.getConfigurationManager$sdk_release().getPublicToken$sdk_release(), "://oauth"), ksb.p(this.stytchClient.getConfigurationManager$sdk_release().getPublicToken$sdk_release(), "://oauth"), null, null, null, 112, null);
        switch (WhenMappings.$EnumSwitchMapping$1[oAuthProvider.ordinal()]) {
            case 1:
                StytchClient.getOauth().getAmazon().start(startParameters);
                break;
            case 2:
                StytchClient.getOauth().getApple().start(startParameters);
                break;
            case 3:
                StytchClient.getOauth().getBitbucket().start(startParameters);
                break;
            case 4:
                StytchClient.getOauth().getCoinbase().start(startParameters);
                break;
            case 5:
                StytchClient.getOauth().getDiscord().start(startParameters);
                break;
            case 6:
                StytchClient.getOauth().getFacebook().start(startParameters);
                break;
            case 7:
                StytchClient.getOauth().getFigma().start(startParameters);
                break;
            case 8:
                StytchClient.getOauth().getGitlab().start(startParameters);
                break;
            case 9:
                StytchClient.getOauth().getGithub().start(startParameters);
                break;
            case 10:
                StytchClient.getOauth().getGoogle().start(startParameters);
                break;
            case 11:
                StytchClient.getOauth().getLinkedin().start(startParameters);
                break;
            case 12:
                StytchClient.getOauth().getMicrosoft().start(startParameters);
                break;
            case 13:
                StytchClient.getOauth().getSalesforce().start(startParameters);
                break;
            case 14:
                StytchClient.getOauth().getSlack().start(startParameters);
                break;
            case 15:
                StytchClient.getOauth().getSnapchat().start(startParameters);
                break;
            case 16:
                StytchClient.getOauth().getTiktok().start(startParameters);
                break;
            case 17:
                StytchClient.getOauth().getTwitch().start(startParameters);
                break;
            case 18:
                StytchClient.getOauth().getTwitter().start(startParameters);
                break;
            default:
                x21.d();
                return;
        }
        this.savedStateHandle.b(ApplicationUIState.copy$default((ApplicationUIState) this.uiState.getValue(), null, null, null, null, false, false, null, false, 239, null), ApplicationUIState.SAVED_STATE_KEY);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object sendEmailMagicLinkForReturningUserAndGetNavigationRoute(String str, EmailMagicLinksOptions emailMagicLinksOptions, Locale locale, jf3<? super NavigationRoute> jf3Var) {
        C02201 c02201;
        MagicLinks.EmailMagicLinks.Parameters parameters$sdk_release;
        Object objLoginOrCreate;
        MainScreenViewModel mainScreenViewModel = this;
        if (jf3Var instanceof C02201) {
            c02201 = (C02201) jf3Var;
            int i = c02201.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02201.label = i - Integer.MIN_VALUE;
            } else {
                c02201 = mainScreenViewModel.new C02201(jf3Var);
            }
        } else {
            c02201 = mainScreenViewModel.new C02201(jf3Var);
        }
        Object obj = c02201.result;
        int i2 = c02201.label;
        if (i2 == 0) {
            mwc.g(obj);
            parameters$sdk_release = emailMagicLinksOptions.toParameters$sdk_release(str, mainScreenViewModel.stytchClient.getConfigurationManager$sdk_release().getPublicToken$sdk_release(), locale);
            MagicLinks.EmailMagicLinks email = StytchClient.getMagicLinks().getEmail();
            c02201.L$0 = mainScreenViewModel;
            c02201.L$1 = parameters$sdk_release;
            c02201.label = 1;
            objLoginOrCreate = email.loginOrCreate(parameters$sdk_release, c02201);
            zh3 zh3Var = zh3.a;
            if (objLoginOrCreate == zh3Var) {
                return zh3Var;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            MagicLinks.EmailMagicLinks.Parameters parameters = (MagicLinks.EmailMagicLinks.Parameters) c02201.L$1;
            MainScreenViewModel mainScreenViewModel2 = (MainScreenViewModel) c02201.L$0;
            mwc.g(obj);
            parameters$sdk_release = parameters;
            mainScreenViewModel = mainScreenViewModel2;
            objLoginOrCreate = obj;
        }
        StytchResult stytchResult = (StytchResult) objLoginOrCreate;
        if (stytchResult instanceof StytchResult.Success) {
            Events.DefaultImpls.logEvent$default(mainScreenViewModel.stytchClient.getEvents$sdk_release(), EventTypes.EMAIL_SENT, jq7.g(new lr8("email", parameters$sdk_release.getEmail()), new lr8("type", EventTypes.LOGIN_OR_CREATE_EML)), null, 4, null);
            return new NavigationRoute.EMLConfirmation(new EMLDetails(parameters$sdk_release), true);
        }
        if (!(stytchResult instanceof StytchResult.Error)) {
            x21.d();
            return null;
        }
        StytchResult.Error error = (StytchResult.Error) stytchResult;
        mainScreenViewModel.savedStateHandle.b(ApplicationUIState.copy$default((ApplicationUIState) mainScreenViewModel.uiState.getValue(), null, null, null, new GenericErrorDetails(error.getException().getMessage(), StringExtensionsKt.getUserFacingErrorMessageId(error.getException()), null, 4, null), false, false, null, false, 247, null), ApplicationUIState.SAVED_STATE_KEY);
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object sendEmailOTPForReturningUserAndGetNavigationRoute(String str, OTPOptions oTPOptions, Locale locale, jf3<? super NavigationRoute> jf3Var) {
        C02211 c02211;
        OTP.EmailOTP.Parameters emailOtpParameters$sdk_release;
        Object objLoginOrCreate;
        MainScreenViewModel mainScreenViewModel = this;
        String str2 = str;
        if (jf3Var instanceof C02211) {
            c02211 = (C02211) jf3Var;
            int i = c02211.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02211.label = i - Integer.MIN_VALUE;
            } else {
                c02211 = mainScreenViewModel.new C02211(jf3Var);
            }
        } else {
            c02211 = mainScreenViewModel.new C02211(jf3Var);
        }
        Object obj = c02211.result;
        int i2 = c02211.label;
        if (i2 == 0) {
            mwc.g(obj);
            emailOtpParameters$sdk_release = oTPOptions.toEmailOtpParameters$sdk_release(str2, locale);
            OTP.EmailOTP email = StytchClient.getOtps().getEmail();
            c02211.L$0 = mainScreenViewModel;
            c02211.L$1 = str2;
            c02211.L$2 = emailOtpParameters$sdk_release;
            c02211.label = 1;
            objLoginOrCreate = email.loginOrCreate(emailOtpParameters$sdk_release, c02211);
            zh3 zh3Var = zh3.a;
            if (objLoginOrCreate == zh3Var) {
                return zh3Var;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            OTP.EmailOTP.Parameters parameters = (OTP.EmailOTP.Parameters) c02211.L$2;
            str2 = (String) c02211.L$1;
            MainScreenViewModel mainScreenViewModel2 = (MainScreenViewModel) c02211.L$0;
            mwc.g(obj);
            emailOtpParameters$sdk_release = parameters;
            mainScreenViewModel = mainScreenViewModel2;
            objLoginOrCreate = obj;
        }
        StytchResult stytchResult = (StytchResult) objLoginOrCreate;
        if (stytchResult instanceof StytchResult.Success) {
            Events.DefaultImpls.logEvent$default(mainScreenViewModel.stytchClient.getEvents$sdk_release(), EventTypes.EMAIL_SENT, jq7.g(new lr8("email", emailOtpParameters$sdk_release.getEmail()), new lr8("type", EventTypes.LOGIN_OR_CREATE_OTP)), null, 4, null);
            return new NavigationRoute.OTPConfirmation(new OTPDetails.EmailOTP(emailOtpParameters$sdk_release, ((LoginOrCreateOTPData) ((StytchResult.Success) stytchResult).getValue()).getMethodId()), true, str2);
        }
        if (!(stytchResult instanceof StytchResult.Error)) {
            x21.d();
            return null;
        }
        StytchResult.Error error = (StytchResult.Error) stytchResult;
        mainScreenViewModel.savedStateHandle.b(ApplicationUIState.copy$default((ApplicationUIState) mainScreenViewModel.uiState.getValue(), null, null, null, new GenericErrorDetails(error.getException().getMessage(), StringExtensionsKt.getUserFacingErrorMessageId(error.getException()), null, 4, null), false, false, null, false, 247, null), ApplicationUIState.SAVED_STATE_KEY);
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object sendResetPasswordForReturningUserAndGetNavigationRoute(String str, PasswordOptions passwordOptions, Locale locale, jf3<? super NavigationRoute> jf3Var) {
        C02221 c02221;
        Passwords.ResetByEmailStartParameters resetByEmailStartParameters$sdk_release;
        Object objResetByEmailStart;
        MainScreenViewModel mainScreenViewModel = this;
        if (jf3Var instanceof C02221) {
            c02221 = (C02221) jf3Var;
            int i = c02221.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02221.label = i - Integer.MIN_VALUE;
            } else {
                c02221 = mainScreenViewModel.new C02221(jf3Var);
            }
        } else {
            c02221 = mainScreenViewModel.new C02221(jf3Var);
        }
        Object obj = c02221.result;
        int i2 = c02221.label;
        if (i2 == 0) {
            mwc.g(obj);
            resetByEmailStartParameters$sdk_release = passwordOptions.toResetByEmailStartParameters$sdk_release(str, mainScreenViewModel.stytchClient.getConfigurationManager$sdk_release().getPublicToken$sdk_release(), locale);
            Passwords passwords = StytchClient.getPasswords();
            c02221.L$0 = mainScreenViewModel;
            c02221.L$1 = resetByEmailStartParameters$sdk_release;
            c02221.label = 1;
            objResetByEmailStart = passwords.resetByEmailStart(resetByEmailStartParameters$sdk_release, c02221);
            zh3 zh3Var = zh3.a;
            if (objResetByEmailStart == zh3Var) {
                return zh3Var;
            }
        } else {
            if (i2 != 1) {
                oq3.j("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Passwords.ResetByEmailStartParameters resetByEmailStartParameters = (Passwords.ResetByEmailStartParameters) c02221.L$1;
            MainScreenViewModel mainScreenViewModel2 = (MainScreenViewModel) c02221.L$0;
            mwc.g(obj);
            resetByEmailStartParameters$sdk_release = resetByEmailStartParameters;
            mainScreenViewModel = mainScreenViewModel2;
            objResetByEmailStart = obj;
        }
        StytchResult stytchResult = (StytchResult) objResetByEmailStart;
        if (stytchResult instanceof StytchResult.Success) {
            Events.DefaultImpls.logEvent$default(mainScreenViewModel.stytchClient.getEvents$sdk_release(), EventTypes.EMAIL_SENT, jq7.g(new lr8("email", resetByEmailStartParameters$sdk_release.getEmail()), new lr8("type", EventTypes.RESET_PASSWORD)), null, 4, null);
            return new NavigationRoute.PasswordResetSent(new PasswordResetDetails(resetByEmailStartParameters$sdk_release, PasswordResetType.NO_PASSWORD_SET));
        }
        if (!(stytchResult instanceof StytchResult.Error)) {
            x21.d();
            return null;
        }
        StytchResult.Error error = (StytchResult.Error) stytchResult;
        mainScreenViewModel.savedStateHandle.b(ApplicationUIState.copy$default((ApplicationUIState) mainScreenViewModel.uiState.getValue(), null, null, null, new GenericErrorDetails(error.getException().getMessage(), StringExtensionsKt.getUserFacingErrorMessageId(error.getException()), null, 4, null), false, false, null, false, 247, null), ApplicationUIState.SAVED_STATE_KEY);
        return null;
    }

    public final void sendSmsOTP(OTPOptions oTPOptions, Locale locale, xh3 xh3Var) {
        oTPOptions.getClass();
        locale.getClass();
        xh3Var.getClass();
        this.savedStateHandle.b(ApplicationUIState.copy$default((ApplicationUIState) this.uiState.getValue(), null, null, null, null, true, false, null, false, 239, null), ApplicationUIState.SAVED_STATE_KEY);
        wye.e(xh3Var, null, null, new C02231(oTPOptions, locale, null), 3);
    }

    public final void sendWhatsAppOTP(OTPOptions oTPOptions, Locale locale, xh3 xh3Var) {
        oTPOptions.getClass();
        locale.getClass();
        xh3Var.getClass();
        this.savedStateHandle.b(ApplicationUIState.copy$default((ApplicationUIState) this.uiState.getValue(), null, null, null, null, true, false, null, false, 239, null), ApplicationUIState.SAVED_STATE_KEY);
        wye.e(xh3Var, null, null, new C02241(oTPOptions, locale, null), 3);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final MainScreenViewModel factory$lambda$1$lambda$0(l9a l9aVar, si3 si3Var) {
            si3Var.getClass();
            return new MainScreenViewModel(l9aVar, StytchClient.INSTANCE);
        }

        public final ktc factory(l9a l9aVar) {
            l9aVar.getClass();
            e31 e31Var = new e31(2);
            e31Var.b(yo9.a(MainScreenViewModel.class), new rt0(l9aVar, 2));
            return e31Var.c();
        }

        private Companion() {
        }
    }
}
