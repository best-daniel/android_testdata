package com.stytch.sdk.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.stytch.sdk.b2b.B2BRedirectType;
import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import defpackage.rg6;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@JacocoExcludeGenerated
public final class DeeplinkTokenPair implements Parcelable {
    public static final int $stable = 0;
    public static final Parcelable.Creator<DeeplinkTokenPair> CREATOR = new Creator();
    private final B2BRedirectType redirectType;
    private final String token;
    private final TokenType tokenType;

    public DeeplinkTokenPair(TokenType tokenType, String str, B2BRedirectType b2BRedirectType) {
        tokenType.getClass();
        this.tokenType = tokenType;
        this.token = str;
        this.redirectType = b2BRedirectType;
    }

    public static /* synthetic */ DeeplinkTokenPair copy$default(DeeplinkTokenPair deeplinkTokenPair, TokenType tokenType, String str, B2BRedirectType b2BRedirectType, int i, Object obj) {
        if ((i & 1) != 0) {
            tokenType = deeplinkTokenPair.tokenType;
        }
        if ((i & 2) != 0) {
            str = deeplinkTokenPair.token;
        }
        if ((i & 4) != 0) {
            b2BRedirectType = deeplinkTokenPair.redirectType;
        }
        return deeplinkTokenPair.copy(tokenType, str, b2BRedirectType);
    }

    public final TokenType component1() {
        return this.tokenType;
    }

    public final String component2() {
        return this.token;
    }

    public final B2BRedirectType component3() {
        return this.redirectType;
    }

    public final DeeplinkTokenPair copy(TokenType tokenType, String str, B2BRedirectType b2BRedirectType) {
        tokenType.getClass();
        return new DeeplinkTokenPair(tokenType, str, b2BRedirectType);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DeeplinkTokenPair)) {
            return false;
        }
        DeeplinkTokenPair deeplinkTokenPair = (DeeplinkTokenPair) obj;
        return rg6.d(this.tokenType, deeplinkTokenPair.tokenType) && rg6.d(this.token, deeplinkTokenPair.token) && this.redirectType == deeplinkTokenPair.redirectType;
    }

    public final B2BRedirectType getRedirectType() {
        return this.redirectType;
    }

    public final String getToken() {
        return this.token;
    }

    public final TokenType getTokenType() {
        return this.tokenType;
    }

    public int hashCode() {
        int iHashCode = this.tokenType.hashCode() * 31;
        String str = this.token;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        B2BRedirectType b2BRedirectType = this.redirectType;
        return iHashCode2 + (b2BRedirectType != null ? b2BRedirectType.hashCode() : 0);
    }

    public String toString() {
        return "DeeplinkTokenPair(tokenType=" + this.tokenType + ", token=" + this.token + ", redirectType=" + this.redirectType + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeValue(this.tokenType);
        parcel.writeString(this.token);
        B2BRedirectType b2BRedirectType = this.redirectType;
        if (b2BRedirectType == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeString(b2BRedirectType.name());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<DeeplinkTokenPair> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DeeplinkTokenPair createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new DeeplinkTokenPair((TokenType) parcel.readValue(DeeplinkTokenPair.class.getClassLoader()), parcel.readString(), parcel.readInt() == 0 ? null : B2BRedirectType.valueOf(parcel.readString()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final DeeplinkTokenPair[] newArray(int i) {
            return new DeeplinkTokenPair[i];
        }
    }

    public /* synthetic */ DeeplinkTokenPair(TokenType tokenType, String str, B2BRedirectType b2BRedirectType, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(tokenType, str, (i & 4) != 0 ? null : b2BRedirectType);
    }
}
