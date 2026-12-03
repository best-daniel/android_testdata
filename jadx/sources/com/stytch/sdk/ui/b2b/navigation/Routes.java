package com.stytch.sdk.ui.b2b.navigation;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.d17;
import defpackage.ex6;
import defpackage.gd8;
import defpackage.if3;
import defpackage.kva;
import defpackage.tob;
import defpackage.v1a;
import java.lang.annotation.Annotation;
import kotlinx.serialization.KSerializer;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class Routes {
    public static final int $stable = 0;
    public static final Routes INSTANCE = new Routes();

    private Routes() {
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kva
    public static final class DeeplinkParser implements Route, Parcelable {
        public static final DeeplinkParser INSTANCE = new DeeplinkParser();
        public static final Parcelable.Creator<DeeplinkParser> CREATOR = new Creator();
        public static final int $stable = 8;
        private static final /* synthetic */ ex6 $cachedSerializer$delegate = tob.c(d17.a, new gd8(23));

        private DeeplinkParser() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _init_$_anonymous_() {
            return new if3("com.stytch.sdk.ui.b2b.navigation.Routes.DeeplinkParser", INSTANCE, new Annotation[0]);
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return (KSerializer) $cachedSerializer$delegate.getValue();
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof DeeplinkParser);
        }

        public int hashCode() {
            return -1567357775;
        }

        public final KSerializer serializer() {
            return get$cachedSerializer();
        }

        public String toString() {
            return "DeeplinkParser";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeInt(1);
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        public static final class Creator implements Parcelable.Creator<DeeplinkParser> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final DeeplinkParser createFromParcel(Parcel parcel) {
                parcel.getClass();
                parcel.readInt();
                return DeeplinkParser.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final DeeplinkParser[] newArray(int i) {
                return new DeeplinkParser[i];
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kva
    public static final class Discovery implements Route, Parcelable {
        public static final Discovery INSTANCE = new Discovery();
        public static final Parcelable.Creator<Discovery> CREATOR = new Creator();
        public static final int $stable = 8;
        private static final /* synthetic */ ex6 $cachedSerializer$delegate = tob.c(d17.a, new gd8(24));

        private Discovery() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _init_$_anonymous_() {
            return new if3("com.stytch.sdk.ui.b2b.navigation.Routes.Discovery", INSTANCE, new Annotation[0]);
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return (KSerializer) $cachedSerializer$delegate.getValue();
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Discovery);
        }

        public int hashCode() {
            return 1660527652;
        }

        public final KSerializer serializer() {
            return get$cachedSerializer();
        }

        public String toString() {
            return "Discovery";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeInt(1);
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        public static final class Creator implements Parcelable.Creator<Discovery> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Discovery createFromParcel(Parcel parcel) {
                parcel.getClass();
                parcel.readInt();
                return Discovery.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Discovery[] newArray(int i) {
                return new Discovery[i];
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kva
    public static final class EmailConfirmation implements Route, Parcelable {
        public static final EmailConfirmation INSTANCE = new EmailConfirmation();
        public static final Parcelable.Creator<EmailConfirmation> CREATOR = new Creator();
        public static final int $stable = 8;
        private static final /* synthetic */ ex6 $cachedSerializer$delegate = tob.c(d17.a, new gd8(25));

        private EmailConfirmation() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _init_$_anonymous_() {
            return new if3("com.stytch.sdk.ui.b2b.navigation.Routes.EmailConfirmation", INSTANCE, new Annotation[0]);
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return (KSerializer) $cachedSerializer$delegate.getValue();
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof EmailConfirmation);
        }

        public int hashCode() {
            return 1872956517;
        }

        public final KSerializer serializer() {
            return get$cachedSerializer();
        }

        public String toString() {
            return "EmailConfirmation";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeInt(1);
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        public static final class Creator implements Parcelable.Creator<EmailConfirmation> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final EmailConfirmation createFromParcel(Parcel parcel) {
                parcel.getClass();
                parcel.readInt();
                return EmailConfirmation.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final EmailConfirmation[] newArray(int i) {
                return new EmailConfirmation[i];
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kva
    public static final class EmailMethodSelection implements Route, Parcelable {
        public static final EmailMethodSelection INSTANCE = new EmailMethodSelection();
        public static final Parcelable.Creator<EmailMethodSelection> CREATOR = new Creator();
        public static final int $stable = 8;
        private static final /* synthetic */ ex6 $cachedSerializer$delegate = tob.c(d17.a, new gd8(26));

        private EmailMethodSelection() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _init_$_anonymous_() {
            return new if3("com.stytch.sdk.ui.b2b.navigation.Routes.EmailMethodSelection", INSTANCE, new Annotation[0]);
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return (KSerializer) $cachedSerializer$delegate.getValue();
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof EmailMethodSelection);
        }

        public int hashCode() {
            return -1464041605;
        }

        public final KSerializer serializer() {
            return get$cachedSerializer();
        }

        public String toString() {
            return "EmailMethodSelection";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeInt(1);
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        public static final class Creator implements Parcelable.Creator<EmailMethodSelection> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final EmailMethodSelection createFromParcel(Parcel parcel) {
                parcel.getClass();
                parcel.readInt();
                return EmailMethodSelection.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final EmailMethodSelection[] newArray(int i) {
                return new EmailMethodSelection[i];
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kva
    public static final class EmailOTPEntry implements Route, Parcelable {
        public static final EmailOTPEntry INSTANCE = new EmailOTPEntry();
        public static final Parcelable.Creator<EmailOTPEntry> CREATOR = new Creator();
        public static final int $stable = 8;
        private static final /* synthetic */ ex6 $cachedSerializer$delegate = tob.c(d17.a, new gd8(27));

        private EmailOTPEntry() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _init_$_anonymous_() {
            return new if3("com.stytch.sdk.ui.b2b.navigation.Routes.EmailOTPEntry", INSTANCE, new Annotation[0]);
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return (KSerializer) $cachedSerializer$delegate.getValue();
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof EmailOTPEntry);
        }

        public int hashCode() {
            return 1180551223;
        }

        public final KSerializer serializer() {
            return get$cachedSerializer();
        }

        public String toString() {
            return "EmailOTPEntry";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeInt(1);
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        public static final class Creator implements Parcelable.Creator<EmailOTPEntry> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final EmailOTPEntry createFromParcel(Parcel parcel) {
                parcel.getClass();
                parcel.readInt();
                return EmailOTPEntry.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final EmailOTPEntry[] newArray(int i) {
                return new EmailOTPEntry[i];
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kva
    public static final class Error implements Route, Parcelable {
        public static final Error INSTANCE = new Error();
        public static final Parcelable.Creator<Error> CREATOR = new Creator();
        public static final int $stable = 8;
        private static final /* synthetic */ ex6 $cachedSerializer$delegate = tob.c(d17.a, new gd8(28));

        private Error() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _init_$_anonymous_() {
            return new if3("com.stytch.sdk.ui.b2b.navigation.Routes.Error", INSTANCE, new Annotation[0]);
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return (KSerializer) $cachedSerializer$delegate.getValue();
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Error);
        }

        public int hashCode() {
            return 345066108;
        }

        public final KSerializer serializer() {
            return get$cachedSerializer();
        }

        public String toString() {
            return "Error";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeInt(1);
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        public static final class Creator implements Parcelable.Creator<Error> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Error createFromParcel(Parcel parcel) {
                parcel.getClass();
                parcel.readInt();
                return Error.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Error[] newArray(int i) {
                return new Error[i];
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kva
    public static final class Loading implements Route, Parcelable {
        public static final Loading INSTANCE = new Loading();
        public static final Parcelable.Creator<Loading> CREATOR = new Creator();
        public static final int $stable = 8;
        private static final /* synthetic */ ex6 $cachedSerializer$delegate = tob.c(d17.a, new gd8(29));

        private Loading() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _init_$_anonymous_() {
            return new if3("com.stytch.sdk.ui.b2b.navigation.Routes.Loading", INSTANCE, new Annotation[0]);
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return (KSerializer) $cachedSerializer$delegate.getValue();
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Loading);
        }

        public int hashCode() {
            return -1583280976;
        }

        public final KSerializer serializer() {
            return get$cachedSerializer();
        }

        public String toString() {
            return "Loading";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeInt(1);
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        public static final class Creator implements Parcelable.Creator<Loading> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Loading createFromParcel(Parcel parcel) {
                parcel.getClass();
                parcel.readInt();
                return Loading.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Loading[] newArray(int i) {
                return new Loading[i];
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kva
    public static final class MFAEnrollmentSelection implements Route, Parcelable {
        public static final MFAEnrollmentSelection INSTANCE = new MFAEnrollmentSelection();
        public static final Parcelable.Creator<MFAEnrollmentSelection> CREATOR = new Creator();
        public static final int $stable = 8;
        private static final /* synthetic */ ex6 $cachedSerializer$delegate = tob.c(d17.a, new v1a(0));

        private MFAEnrollmentSelection() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _init_$_anonymous_() {
            return new if3("com.stytch.sdk.ui.b2b.navigation.Routes.MFAEnrollmentSelection", INSTANCE, new Annotation[0]);
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return (KSerializer) $cachedSerializer$delegate.getValue();
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof MFAEnrollmentSelection);
        }

        public int hashCode() {
            return 81796588;
        }

        public final KSerializer serializer() {
            return get$cachedSerializer();
        }

        public String toString() {
            return "MFAEnrollmentSelection";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeInt(1);
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        public static final class Creator implements Parcelable.Creator<MFAEnrollmentSelection> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final MFAEnrollmentSelection createFromParcel(Parcel parcel) {
                parcel.getClass();
                parcel.readInt();
                return MFAEnrollmentSelection.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final MFAEnrollmentSelection[] newArray(int i) {
                return new MFAEnrollmentSelection[i];
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kva
    public static final class Main implements Route, Parcelable {
        public static final Main INSTANCE = new Main();
        public static final Parcelable.Creator<Main> CREATOR = new Creator();
        public static final int $stable = 8;
        private static final /* synthetic */ ex6 $cachedSerializer$delegate = tob.c(d17.a, new v1a(1));

        private Main() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _init_$_anonymous_() {
            return new if3("com.stytch.sdk.ui.b2b.navigation.Routes.Main", INSTANCE, new Annotation[0]);
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return (KSerializer) $cachedSerializer$delegate.getValue();
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Main);
        }

        public int hashCode() {
            return 981184197;
        }

        public final KSerializer serializer() {
            return get$cachedSerializer();
        }

        public String toString() {
            return "Main";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeInt(1);
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        public static final class Creator implements Parcelable.Creator<Main> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Main createFromParcel(Parcel parcel) {
                parcel.getClass();
                parcel.readInt();
                return Main.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Main[] newArray(int i) {
                return new Main[i];
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kva
    public static final class PasswordAuthenticate implements Route, Parcelable {
        public static final PasswordAuthenticate INSTANCE = new PasswordAuthenticate();
        public static final Parcelable.Creator<PasswordAuthenticate> CREATOR = new Creator();
        public static final int $stable = 8;
        private static final /* synthetic */ ex6 $cachedSerializer$delegate = tob.c(d17.a, new v1a(2));

        private PasswordAuthenticate() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _init_$_anonymous_() {
            return new if3("com.stytch.sdk.ui.b2b.navigation.Routes.PasswordAuthenticate", INSTANCE, new Annotation[0]);
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return (KSerializer) $cachedSerializer$delegate.getValue();
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof PasswordAuthenticate);
        }

        public int hashCode() {
            return 1699100188;
        }

        public final KSerializer serializer() {
            return get$cachedSerializer();
        }

        public String toString() {
            return "PasswordAuthenticate";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeInt(1);
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        public static final class Creator implements Parcelable.Creator<PasswordAuthenticate> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final PasswordAuthenticate createFromParcel(Parcel parcel) {
                parcel.getClass();
                parcel.readInt();
                return PasswordAuthenticate.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final PasswordAuthenticate[] newArray(int i) {
                return new PasswordAuthenticate[i];
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kva
    public static final class PasswordForgot implements Route, Parcelable {
        public static final PasswordForgot INSTANCE = new PasswordForgot();
        public static final Parcelable.Creator<PasswordForgot> CREATOR = new Creator();
        public static final int $stable = 8;
        private static final /* synthetic */ ex6 $cachedSerializer$delegate = tob.c(d17.a, new v1a(3));

        private PasswordForgot() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _init_$_anonymous_() {
            return new if3("com.stytch.sdk.ui.b2b.navigation.Routes.PasswordForgot", INSTANCE, new Annotation[0]);
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return (KSerializer) $cachedSerializer$delegate.getValue();
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof PasswordForgot);
        }

        public int hashCode() {
            return -1090341974;
        }

        public final KSerializer serializer() {
            return get$cachedSerializer();
        }

        public String toString() {
            return "PasswordForgot";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeInt(1);
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        public static final class Creator implements Parcelable.Creator<PasswordForgot> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final PasswordForgot createFromParcel(Parcel parcel) {
                parcel.getClass();
                parcel.readInt();
                return PasswordForgot.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final PasswordForgot[] newArray(int i) {
                return new PasswordForgot[i];
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kva
    public static final class PasswordReset implements Route, Parcelable {
        public static final PasswordReset INSTANCE = new PasswordReset();
        public static final Parcelable.Creator<PasswordReset> CREATOR = new Creator();
        public static final int $stable = 8;
        private static final /* synthetic */ ex6 $cachedSerializer$delegate = tob.c(d17.a, new v1a(4));

        private PasswordReset() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _init_$_anonymous_() {
            return new if3("com.stytch.sdk.ui.b2b.navigation.Routes.PasswordReset", INSTANCE, new Annotation[0]);
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return (KSerializer) $cachedSerializer$delegate.getValue();
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof PasswordReset);
        }

        public int hashCode() {
            return -578576408;
        }

        public final KSerializer serializer() {
            return get$cachedSerializer();
        }

        public String toString() {
            return "PasswordReset";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeInt(1);
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        public static final class Creator implements Parcelable.Creator<PasswordReset> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final PasswordReset createFromParcel(Parcel parcel) {
                parcel.getClass();
                parcel.readInt();
                return PasswordReset.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final PasswordReset[] newArray(int i) {
                return new PasswordReset[i];
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kva
    public static final class PasswordResetVerifyConfirmation implements Route, Parcelable {
        public static final PasswordResetVerifyConfirmation INSTANCE = new PasswordResetVerifyConfirmation();
        public static final Parcelable.Creator<PasswordResetVerifyConfirmation> CREATOR = new Creator();
        public static final int $stable = 8;
        private static final /* synthetic */ ex6 $cachedSerializer$delegate = tob.c(d17.a, new v1a(5));

        private PasswordResetVerifyConfirmation() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _init_$_anonymous_() {
            return new if3("com.stytch.sdk.ui.b2b.navigation.Routes.PasswordResetVerifyConfirmation", INSTANCE, new Annotation[0]);
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return (KSerializer) $cachedSerializer$delegate.getValue();
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof PasswordResetVerifyConfirmation);
        }

        public int hashCode() {
            return 1125297494;
        }

        public final KSerializer serializer() {
            return get$cachedSerializer();
        }

        public String toString() {
            return "PasswordResetVerifyConfirmation";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeInt(1);
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        public static final class Creator implements Parcelable.Creator<PasswordResetVerifyConfirmation> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final PasswordResetVerifyConfirmation createFromParcel(Parcel parcel) {
                parcel.getClass();
                parcel.readInt();
                return PasswordResetVerifyConfirmation.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final PasswordResetVerifyConfirmation[] newArray(int i) {
                return new PasswordResetVerifyConfirmation[i];
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kva
    public static final class PasswordSetNew implements Route, Parcelable {
        public static final PasswordSetNew INSTANCE = new PasswordSetNew();
        public static final Parcelable.Creator<PasswordSetNew> CREATOR = new Creator();
        public static final int $stable = 8;
        private static final /* synthetic */ ex6 $cachedSerializer$delegate = tob.c(d17.a, new v1a(6));

        private PasswordSetNew() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _init_$_anonymous_() {
            return new if3("com.stytch.sdk.ui.b2b.navigation.Routes.PasswordSetNew", INSTANCE, new Annotation[0]);
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return (KSerializer) $cachedSerializer$delegate.getValue();
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof PasswordSetNew);
        }

        public int hashCode() {
            return -727362971;
        }

        public final KSerializer serializer() {
            return get$cachedSerializer();
        }

        public String toString() {
            return "PasswordSetNew";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeInt(1);
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        public static final class Creator implements Parcelable.Creator<PasswordSetNew> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final PasswordSetNew createFromParcel(Parcel parcel) {
                parcel.getClass();
                parcel.readInt();
                return PasswordSetNew.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final PasswordSetNew[] newArray(int i) {
                return new PasswordSetNew[i];
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kva
    public static final class PasswordSetNewConfirmation implements Route, Parcelable {
        public static final PasswordSetNewConfirmation INSTANCE = new PasswordSetNewConfirmation();
        public static final Parcelable.Creator<PasswordSetNewConfirmation> CREATOR = new Creator();
        public static final int $stable = 8;
        private static final /* synthetic */ ex6 $cachedSerializer$delegate = tob.c(d17.a, new v1a(7));

        private PasswordSetNewConfirmation() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _init_$_anonymous_() {
            return new if3("com.stytch.sdk.ui.b2b.navigation.Routes.PasswordSetNewConfirmation", INSTANCE, new Annotation[0]);
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return (KSerializer) $cachedSerializer$delegate.getValue();
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof PasswordSetNewConfirmation);
        }

        public int hashCode() {
            return -1646935238;
        }

        public final KSerializer serializer() {
            return get$cachedSerializer();
        }

        public String toString() {
            return "PasswordSetNewConfirmation";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeInt(1);
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        public static final class Creator implements Parcelable.Creator<PasswordSetNewConfirmation> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final PasswordSetNewConfirmation createFromParcel(Parcel parcel) {
                parcel.getClass();
                parcel.readInt();
                return PasswordSetNewConfirmation.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final PasswordSetNewConfirmation[] newArray(int i) {
                return new PasswordSetNewConfirmation[i];
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kva
    public static final class RecoveryCodeEntry implements Route, Parcelable {
        public static final RecoveryCodeEntry INSTANCE = new RecoveryCodeEntry();
        public static final Parcelable.Creator<RecoveryCodeEntry> CREATOR = new Creator();
        public static final int $stable = 8;
        private static final /* synthetic */ ex6 $cachedSerializer$delegate = tob.c(d17.a, new v1a(8));

        private RecoveryCodeEntry() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _init_$_anonymous_() {
            return new if3("com.stytch.sdk.ui.b2b.navigation.Routes.RecoveryCodeEntry", INSTANCE, new Annotation[0]);
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return (KSerializer) $cachedSerializer$delegate.getValue();
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof RecoveryCodeEntry);
        }

        public int hashCode() {
            return 1162533092;
        }

        public final KSerializer serializer() {
            return get$cachedSerializer();
        }

        public String toString() {
            return "RecoveryCodeEntry";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeInt(1);
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        public static final class Creator implements Parcelable.Creator<RecoveryCodeEntry> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RecoveryCodeEntry createFromParcel(Parcel parcel) {
                parcel.getClass();
                parcel.readInt();
                return RecoveryCodeEntry.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RecoveryCodeEntry[] newArray(int i) {
                return new RecoveryCodeEntry[i];
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kva
    public static final class RecoveryCodeSave implements Route, Parcelable {
        public static final RecoveryCodeSave INSTANCE = new RecoveryCodeSave();
        public static final Parcelable.Creator<RecoveryCodeSave> CREATOR = new Creator();
        public static final int $stable = 8;
        private static final /* synthetic */ ex6 $cachedSerializer$delegate = tob.c(d17.a, new v1a(9));

        private RecoveryCodeSave() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _init_$_anonymous_() {
            return new if3("com.stytch.sdk.ui.b2b.navigation.Routes.RecoveryCodeSave", INSTANCE, new Annotation[0]);
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return (KSerializer) $cachedSerializer$delegate.getValue();
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof RecoveryCodeSave);
        }

        public int hashCode() {
            return 1561926347;
        }

        public final KSerializer serializer() {
            return get$cachedSerializer();
        }

        public String toString() {
            return "RecoveryCodeSave";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeInt(1);
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        public static final class Creator implements Parcelable.Creator<RecoveryCodeSave> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RecoveryCodeSave createFromParcel(Parcel parcel) {
                parcel.getClass();
                parcel.readInt();
                return RecoveryCodeSave.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final RecoveryCodeSave[] newArray(int i) {
                return new RecoveryCodeSave[i];
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kva
    public static final class SMSOTPEnrollment implements Route, Parcelable {
        public static final SMSOTPEnrollment INSTANCE = new SMSOTPEnrollment();
        public static final Parcelable.Creator<SMSOTPEnrollment> CREATOR = new Creator();
        public static final int $stable = 8;
        private static final /* synthetic */ ex6 $cachedSerializer$delegate = tob.c(d17.a, new v1a(10));

        private SMSOTPEnrollment() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _init_$_anonymous_() {
            return new if3("com.stytch.sdk.ui.b2b.navigation.Routes.SMSOTPEnrollment", INSTANCE, new Annotation[0]);
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return (KSerializer) $cachedSerializer$delegate.getValue();
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof SMSOTPEnrollment);
        }

        public int hashCode() {
            return 2014566082;
        }

        public final KSerializer serializer() {
            return get$cachedSerializer();
        }

        public String toString() {
            return "SMSOTPEnrollment";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeInt(1);
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        public static final class Creator implements Parcelable.Creator<SMSOTPEnrollment> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final SMSOTPEnrollment createFromParcel(Parcel parcel) {
                parcel.getClass();
                parcel.readInt();
                return SMSOTPEnrollment.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final SMSOTPEnrollment[] newArray(int i) {
                return new SMSOTPEnrollment[i];
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kva
    public static final class SMSOTPEntry implements Route, Parcelable {
        public static final SMSOTPEntry INSTANCE = new SMSOTPEntry();
        public static final Parcelable.Creator<SMSOTPEntry> CREATOR = new Creator();
        public static final int $stable = 8;
        private static final /* synthetic */ ex6 $cachedSerializer$delegate = tob.c(d17.a, new v1a(11));

        private SMSOTPEntry() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _init_$_anonymous_() {
            return new if3("com.stytch.sdk.ui.b2b.navigation.Routes.SMSOTPEntry", INSTANCE, new Annotation[0]);
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return (KSerializer) $cachedSerializer$delegate.getValue();
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof SMSOTPEntry);
        }

        public int hashCode() {
            return 259306996;
        }

        public final KSerializer serializer() {
            return get$cachedSerializer();
        }

        public String toString() {
            return "SMSOTPEntry";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeInt(1);
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        public static final class Creator implements Parcelable.Creator<SMSOTPEntry> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final SMSOTPEntry createFromParcel(Parcel parcel) {
                parcel.getClass();
                parcel.readInt();
                return SMSOTPEntry.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final SMSOTPEntry[] newArray(int i) {
                return new SMSOTPEntry[i];
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kva
    public static final class SSODiscoveryEmail implements Route, Parcelable {
        public static final SSODiscoveryEmail INSTANCE = new SSODiscoveryEmail();
        public static final Parcelable.Creator<SSODiscoveryEmail> CREATOR = new Creator();
        public static final int $stable = 8;
        private static final /* synthetic */ ex6 $cachedSerializer$delegate = tob.c(d17.a, new v1a(12));

        private SSODiscoveryEmail() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _init_$_anonymous_() {
            return new if3("com.stytch.sdk.ui.b2b.navigation.Routes.SSODiscoveryEmail", INSTANCE, new Annotation[0]);
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return (KSerializer) $cachedSerializer$delegate.getValue();
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof SSODiscoveryEmail);
        }

        public int hashCode() {
            return 1353092655;
        }

        public final KSerializer serializer() {
            return get$cachedSerializer();
        }

        public String toString() {
            return "SSODiscoveryEmail";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeInt(1);
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        public static final class Creator implements Parcelable.Creator<SSODiscoveryEmail> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final SSODiscoveryEmail createFromParcel(Parcel parcel) {
                parcel.getClass();
                parcel.readInt();
                return SSODiscoveryEmail.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final SSODiscoveryEmail[] newArray(int i) {
                return new SSODiscoveryEmail[i];
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kva
    public static final class SSODiscoveryFallback implements Route, Parcelable {
        public static final SSODiscoveryFallback INSTANCE = new SSODiscoveryFallback();
        public static final Parcelable.Creator<SSODiscoveryFallback> CREATOR = new Creator();
        public static final int $stable = 8;
        private static final /* synthetic */ ex6 $cachedSerializer$delegate = tob.c(d17.a, new v1a(13));

        private SSODiscoveryFallback() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _init_$_anonymous_() {
            return new if3("com.stytch.sdk.ui.b2b.navigation.Routes.SSODiscoveryFallback", INSTANCE, new Annotation[0]);
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return (KSerializer) $cachedSerializer$delegate.getValue();
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof SSODiscoveryFallback);
        }

        public int hashCode() {
            return 1715402607;
        }

        public final KSerializer serializer() {
            return get$cachedSerializer();
        }

        public String toString() {
            return "SSODiscoveryFallback";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeInt(1);
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        public static final class Creator implements Parcelable.Creator<SSODiscoveryFallback> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final SSODiscoveryFallback createFromParcel(Parcel parcel) {
                parcel.getClass();
                parcel.readInt();
                return SSODiscoveryFallback.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final SSODiscoveryFallback[] newArray(int i) {
                return new SSODiscoveryFallback[i];
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kva
    public static final class SSODiscoveryMenu implements Route, Parcelable {
        public static final SSODiscoveryMenu INSTANCE = new SSODiscoveryMenu();
        public static final Parcelable.Creator<SSODiscoveryMenu> CREATOR = new Creator();
        public static final int $stable = 8;
        private static final /* synthetic */ ex6 $cachedSerializer$delegate = tob.c(d17.a, new v1a(14));

        private SSODiscoveryMenu() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _init_$_anonymous_() {
            return new if3("com.stytch.sdk.ui.b2b.navigation.Routes.SSODiscoveryMenu", INSTANCE, new Annotation[0]);
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return (KSerializer) $cachedSerializer$delegate.getValue();
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof SSODiscoveryMenu);
        }

        public int hashCode() {
            return -1757236116;
        }

        public final KSerializer serializer() {
            return get$cachedSerializer();
        }

        public String toString() {
            return "SSODiscoveryMenu";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeInt(1);
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        public static final class Creator implements Parcelable.Creator<SSODiscoveryMenu> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final SSODiscoveryMenu createFromParcel(Parcel parcel) {
                parcel.getClass();
                parcel.readInt();
                return SSODiscoveryMenu.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final SSODiscoveryMenu[] newArray(int i) {
                return new SSODiscoveryMenu[i];
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kva
    public static final class Success implements Route, Parcelable {
        public static final Success INSTANCE = new Success();
        public static final Parcelable.Creator<Success> CREATOR = new Creator();
        public static final int $stable = 8;
        private static final /* synthetic */ ex6 $cachedSerializer$delegate = tob.c(d17.a, new v1a(15));

        private Success() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _init_$_anonymous_() {
            return new if3("com.stytch.sdk.ui.b2b.navigation.Routes.Success", INSTANCE, new Annotation[0]);
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return (KSerializer) $cachedSerializer$delegate.getValue();
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof Success);
        }

        public int hashCode() {
            return 507865975;
        }

        public final KSerializer serializer() {
            return get$cachedSerializer();
        }

        public String toString() {
            return "Success";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeInt(1);
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        public static final class Creator implements Parcelable.Creator<Success> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Success createFromParcel(Parcel parcel) {
                parcel.getClass();
                parcel.readInt();
                return Success.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final Success[] newArray(int i) {
                return new Success[i];
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kva
    public static final class TOTPEnrollment implements Route, Parcelable {
        public static final TOTPEnrollment INSTANCE = new TOTPEnrollment();
        public static final Parcelable.Creator<TOTPEnrollment> CREATOR = new Creator();
        public static final int $stable = 8;
        private static final /* synthetic */ ex6 $cachedSerializer$delegate = tob.c(d17.a, new v1a(16));

        private TOTPEnrollment() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _init_$_anonymous_() {
            return new if3("com.stytch.sdk.ui.b2b.navigation.Routes.TOTPEnrollment", INSTANCE, new Annotation[0]);
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return (KSerializer) $cachedSerializer$delegate.getValue();
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof TOTPEnrollment);
        }

        public int hashCode() {
            return 1936688775;
        }

        public final KSerializer serializer() {
            return get$cachedSerializer();
        }

        public String toString() {
            return "TOTPEnrollment";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeInt(1);
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        public static final class Creator implements Parcelable.Creator<TOTPEnrollment> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final TOTPEnrollment createFromParcel(Parcel parcel) {
                parcel.getClass();
                parcel.readInt();
                return TOTPEnrollment.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final TOTPEnrollment[] newArray(int i) {
                return new TOTPEnrollment[i];
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    @kva
    public static final class TOTPEntry implements Route, Parcelable {
        public static final TOTPEntry INSTANCE = new TOTPEntry();
        public static final Parcelable.Creator<TOTPEntry> CREATOR = new Creator();
        public static final int $stable = 8;
        private static final /* synthetic */ ex6 $cachedSerializer$delegate = tob.c(d17.a, new v1a(17));

        private TOTPEntry() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _init_$_anonymous_() {
            return new if3("com.stytch.sdk.ui.b2b.navigation.Routes.TOTPEntry", INSTANCE, new Annotation[0]);
        }

        private final /* synthetic */ KSerializer get$cachedSerializer() {
            return (KSerializer) $cachedSerializer$delegate.getValue();
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof TOTPEntry);
        }

        public int hashCode() {
            return -1883144433;
        }

        public final KSerializer serializer() {
            return get$cachedSerializer();
        }

        public String toString() {
            return "TOTPEntry";
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i) {
            parcel.getClass();
            parcel.writeInt(1);
        }

        /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
        public static final class Creator implements Parcelable.Creator<TOTPEntry> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final TOTPEntry createFromParcel(Parcel parcel) {
                parcel.getClass();
                parcel.readInt();
                return TOTPEntry.INSTANCE;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public final TOTPEntry[] newArray(int i) {
                return new TOTPEntry[i];
            }
        }
    }
}
