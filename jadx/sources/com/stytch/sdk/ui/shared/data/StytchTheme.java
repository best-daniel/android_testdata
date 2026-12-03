package com.stytch.sdk.ui.shared.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.stytch.sdk.common.annotations.JacocoExcludeGenerated;
import defpackage.ch0;
import defpackage.ksb;
import defpackage.px3;
import defpackage.rg6;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
@JacocoExcludeGenerated
public final class StytchTheme implements Parcelable {
    private final int backgroundColor;
    private final int buttonBackgroundColor;
    private final int buttonBorderColor;
    private final int buttonBorderRadius;
    private final int buttonTextColor;
    private final int dialogTextColor;
    private final int disabledButtonBackgroundColor;
    private final int disabledButtonBorderColor;
    private final int disabledButtonTextColor;
    private final int disabledInputBackgroundColor;
    private final int disabledInputBorderColor;
    private final int disabledInputTextColor;
    private final int disabledTextColor;
    private final int errorColor;
    private final boolean hideHeaderText;
    private final int inputBackgroundColor;
    private final int inputBorderColor;
    private final int inputBorderRadius;
    private final int inputPlaceholderTextColor;
    private final int inputTextColor;
    private final String logoUrl;
    private final int primaryTextColor;
    private final int secondaryTextColor;
    private final int socialButtonBackgroundColor;
    private final int socialButtonTextColor;
    private final int successColor;
    public static final Companion Companion = new Companion(null);
    public static final Parcelable.Creator<StytchTheme> CREATOR = new Creator();
    public static final int $stable = 8;

    public /* synthetic */ StytchTheme(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, int i21, int i22, int i23, int i24, boolean z, String str, int i25, DefaultConstructorMarker defaultConstructorMarker) {
        this((i25 & 1) != 0 ? StytchThemeKt.WHITE : i, (i25 & 2) != 0 ? StytchThemeKt.BLACK : i2, (i25 & 4) != 0 ? StytchThemeKt.SLATE : i3, (i25 & 8) != 0 ? StytchThemeKt.STEEL : i4, (i25 & 16) != 0 ? StytchThemeKt.PINE : i5, (i25 & 32) != 0 ? StytchThemeKt.MAROON : i6, (i25 & 64) != 0 ? StytchThemeKt.WHITE : i7, (i25 & 128) != 0 ? StytchThemeKt.CHARCOAL : i8, (i25 & 256) != 0 ? StytchThemeKt.CHARCOAL : i9, (i25 & 512) != 0 ? StytchThemeKt.WHITE : i10, (i25 & 1024) != 0 ? StytchThemeKt.CHARCOAL : i11, (i25 & 2048) != 0 ? 4 : i12, (i25 & 4096) != 0 ? StytchThemeKt.CHALK : i13, (i25 & 8192) != 0 ? StytchThemeKt.CHALK : i14, (i25 & 16384) != 0 ? StytchThemeKt.STEEL : i15, (i25 & 32768) != 0 ? 4 : i16, (i25 & 65536) != 0 ? StytchThemeKt.CEMENT : i17, (i25 & 131072) != 0 ? StytchThemeKt.WHITE : i18, (i25 & 262144) != 0 ? StytchThemeKt.CHARCOAL : i19, (i25 & 524288) != 0 ? StytchThemeKt.STEEL : i20, (i25 & 1048576) != 0 ? StytchThemeKt.FOG : i21, (i25 & 2097152) != 0 ? StytchThemeKt.CHALK : i22, (i25 & 4194304) != 0 ? StytchThemeKt.STEEL : i23, (i25 & 8388608) != 0 ? StytchThemeKt.CHARCOAL : i24, (i25 & 16777216) != 0 ? false : z, (i25 & 33554432) != 0 ? null : str);
    }

    public static /* synthetic */ StytchTheme copy$default(StytchTheme stytchTheme, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, int i21, int i22, int i23, int i24, boolean z, String str, int i25, Object obj) {
        String str2;
        boolean z2;
        int i26 = (i25 & 1) != 0 ? stytchTheme.backgroundColor : i;
        int i27 = (i25 & 2) != 0 ? stytchTheme.primaryTextColor : i2;
        int i28 = (i25 & 4) != 0 ? stytchTheme.secondaryTextColor : i3;
        int i29 = (i25 & 8) != 0 ? stytchTheme.disabledTextColor : i4;
        int i30 = (i25 & 16) != 0 ? stytchTheme.successColor : i5;
        int i31 = (i25 & 32) != 0 ? stytchTheme.errorColor : i6;
        int i32 = (i25 & 64) != 0 ? stytchTheme.socialButtonBackgroundColor : i7;
        int i33 = (i25 & 128) != 0 ? stytchTheme.socialButtonTextColor : i8;
        int i34 = (i25 & 256) != 0 ? stytchTheme.buttonBackgroundColor : i9;
        int i35 = (i25 & 512) != 0 ? stytchTheme.buttonTextColor : i10;
        int i36 = (i25 & 1024) != 0 ? stytchTheme.buttonBorderColor : i11;
        int i37 = (i25 & 2048) != 0 ? stytchTheme.buttonBorderRadius : i12;
        int i38 = (i25 & 4096) != 0 ? stytchTheme.disabledButtonBackgroundColor : i13;
        int i39 = (i25 & 8192) != 0 ? stytchTheme.disabledButtonBorderColor : i14;
        int i40 = i26;
        int i41 = (i25 & 16384) != 0 ? stytchTheme.disabledButtonTextColor : i15;
        int i42 = (i25 & 32768) != 0 ? stytchTheme.inputBorderRadius : i16;
        int i43 = (i25 & 65536) != 0 ? stytchTheme.inputBorderColor : i17;
        int i44 = (i25 & 131072) != 0 ? stytchTheme.inputBackgroundColor : i18;
        int i45 = (i25 & 262144) != 0 ? stytchTheme.inputTextColor : i19;
        int i46 = (i25 & 524288) != 0 ? stytchTheme.inputPlaceholderTextColor : i20;
        int i47 = (i25 & 1048576) != 0 ? stytchTheme.disabledInputBorderColor : i21;
        int i48 = (i25 & 2097152) != 0 ? stytchTheme.disabledInputBackgroundColor : i22;
        int i49 = (i25 & 4194304) != 0 ? stytchTheme.disabledInputTextColor : i23;
        int i50 = (i25 & 8388608) != 0 ? stytchTheme.dialogTextColor : i24;
        boolean z3 = (i25 & 16777216) != 0 ? stytchTheme.hideHeaderText : z;
        if ((i25 & 33554432) != 0) {
            z2 = z3;
            str2 = stytchTheme.logoUrl;
        } else {
            str2 = str;
            z2 = z3;
        }
        return stytchTheme.copy(i40, i27, i28, i29, i30, i31, i32, i33, i34, i35, i36, i37, i38, i39, i41, i42, i43, i44, i45, i46, i47, i48, i49, i50, z2, str2);
    }

    public final int component1() {
        return this.backgroundColor;
    }

    public final int component10() {
        return this.buttonTextColor;
    }

    public final int component11() {
        return this.buttonBorderColor;
    }

    public final int component12() {
        return this.buttonBorderRadius;
    }

    public final int component13() {
        return this.disabledButtonBackgroundColor;
    }

    public final int component14() {
        return this.disabledButtonBorderColor;
    }

    public final int component15() {
        return this.disabledButtonTextColor;
    }

    public final int component16() {
        return this.inputBorderRadius;
    }

    public final int component17() {
        return this.inputBorderColor;
    }

    public final int component18() {
        return this.inputBackgroundColor;
    }

    public final int component19() {
        return this.inputTextColor;
    }

    public final int component2() {
        return this.primaryTextColor;
    }

    public final int component20() {
        return this.inputPlaceholderTextColor;
    }

    public final int component21() {
        return this.disabledInputBorderColor;
    }

    public final int component22() {
        return this.disabledInputBackgroundColor;
    }

    public final int component23() {
        return this.disabledInputTextColor;
    }

    public final int component24() {
        return this.dialogTextColor;
    }

    public final boolean component25() {
        return this.hideHeaderText;
    }

    public final String component26() {
        return this.logoUrl;
    }

    public final int component3() {
        return this.secondaryTextColor;
    }

    public final int component4() {
        return this.disabledTextColor;
    }

    public final int component5() {
        return this.successColor;
    }

    public final int component6() {
        return this.errorColor;
    }

    public final int component7() {
        return this.socialButtonBackgroundColor;
    }

    public final int component8() {
        return this.socialButtonTextColor;
    }

    public final int component9() {
        return this.buttonBackgroundColor;
    }

    public final StytchTheme copy(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, int i21, int i22, int i23, int i24, boolean z, String str) {
        return new StytchTheme(i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, i17, i18, i19, i20, i21, i22, i23, i24, z, str);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StytchTheme)) {
            return false;
        }
        StytchTheme stytchTheme = (StytchTheme) obj;
        return this.backgroundColor == stytchTheme.backgroundColor && this.primaryTextColor == stytchTheme.primaryTextColor && this.secondaryTextColor == stytchTheme.secondaryTextColor && this.disabledTextColor == stytchTheme.disabledTextColor && this.successColor == stytchTheme.successColor && this.errorColor == stytchTheme.errorColor && this.socialButtonBackgroundColor == stytchTheme.socialButtonBackgroundColor && this.socialButtonTextColor == stytchTheme.socialButtonTextColor && this.buttonBackgroundColor == stytchTheme.buttonBackgroundColor && this.buttonTextColor == stytchTheme.buttonTextColor && this.buttonBorderColor == stytchTheme.buttonBorderColor && this.buttonBorderRadius == stytchTheme.buttonBorderRadius && this.disabledButtonBackgroundColor == stytchTheme.disabledButtonBackgroundColor && this.disabledButtonBorderColor == stytchTheme.disabledButtonBorderColor && this.disabledButtonTextColor == stytchTheme.disabledButtonTextColor && this.inputBorderRadius == stytchTheme.inputBorderRadius && this.inputBorderColor == stytchTheme.inputBorderColor && this.inputBackgroundColor == stytchTheme.inputBackgroundColor && this.inputTextColor == stytchTheme.inputTextColor && this.inputPlaceholderTextColor == stytchTheme.inputPlaceholderTextColor && this.disabledInputBorderColor == stytchTheme.disabledInputBorderColor && this.disabledInputBackgroundColor == stytchTheme.disabledInputBackgroundColor && this.disabledInputTextColor == stytchTheme.disabledInputTextColor && this.dialogTextColor == stytchTheme.dialogTextColor && this.hideHeaderText == stytchTheme.hideHeaderText && rg6.d(this.logoUrl, stytchTheme.logoUrl);
    }

    public final int getBackgroundColor() {
        return this.backgroundColor;
    }

    public final int getButtonBackgroundColor() {
        return this.buttonBackgroundColor;
    }

    public final int getButtonBorderColor() {
        return this.buttonBorderColor;
    }

    public final int getButtonBorderRadius() {
        return this.buttonBorderRadius;
    }

    public final int getButtonTextColor() {
        return this.buttonTextColor;
    }

    public final int getDialogTextColor() {
        return this.dialogTextColor;
    }

    public final int getDisabledButtonBackgroundColor() {
        return this.disabledButtonBackgroundColor;
    }

    public final int getDisabledButtonBorderColor() {
        return this.disabledButtonBorderColor;
    }

    public final int getDisabledButtonTextColor() {
        return this.disabledButtonTextColor;
    }

    public final int getDisabledInputBackgroundColor() {
        return this.disabledInputBackgroundColor;
    }

    public final int getDisabledInputBorderColor() {
        return this.disabledInputBorderColor;
    }

    public final int getDisabledInputTextColor() {
        return this.disabledInputTextColor;
    }

    public final int getDisabledTextColor() {
        return this.disabledTextColor;
    }

    public final int getErrorColor() {
        return this.errorColor;
    }

    public final boolean getHideHeaderText() {
        return this.hideHeaderText;
    }

    public final int getInputBackgroundColor() {
        return this.inputBackgroundColor;
    }

    public final int getInputBorderColor() {
        return this.inputBorderColor;
    }

    public final int getInputBorderRadius() {
        return this.inputBorderRadius;
    }

    public final int getInputPlaceholderTextColor() {
        return this.inputPlaceholderTextColor;
    }

    public final int getInputTextColor() {
        return this.inputTextColor;
    }

    public final String getLogoUrl() {
        return this.logoUrl;
    }

    public final int getPrimaryTextColor() {
        return this.primaryTextColor;
    }

    public final int getSecondaryTextColor() {
        return this.secondaryTextColor;
    }

    public final int getSocialButtonBackgroundColor() {
        return this.socialButtonBackgroundColor;
    }

    public final int getSocialButtonTextColor() {
        return this.socialButtonTextColor;
    }

    public final int getSuccessColor() {
        return this.successColor;
    }

    public int hashCode() {
        int i = ksb.i(px3.c(this.dialogTextColor, px3.c(this.disabledInputTextColor, px3.c(this.disabledInputBackgroundColor, px3.c(this.disabledInputBorderColor, px3.c(this.inputPlaceholderTextColor, px3.c(this.inputTextColor, px3.c(this.inputBackgroundColor, px3.c(this.inputBorderColor, px3.c(this.inputBorderRadius, px3.c(this.disabledButtonTextColor, px3.c(this.disabledButtonBorderColor, px3.c(this.disabledButtonBackgroundColor, px3.c(this.buttonBorderRadius, px3.c(this.buttonBorderColor, px3.c(this.buttonTextColor, px3.c(this.buttonBackgroundColor, px3.c(this.socialButtonTextColor, px3.c(this.socialButtonBackgroundColor, px3.c(this.errorColor, px3.c(this.successColor, px3.c(this.disabledTextColor, px3.c(this.secondaryTextColor, px3.c(this.primaryTextColor, Integer.hashCode(this.backgroundColor) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31, this.hideHeaderText);
        String str = this.logoUrl;
        return i + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        int i = this.backgroundColor;
        int i2 = this.primaryTextColor;
        int i3 = this.secondaryTextColor;
        int i4 = this.disabledTextColor;
        int i5 = this.successColor;
        int i6 = this.errorColor;
        int i7 = this.socialButtonBackgroundColor;
        int i8 = this.socialButtonTextColor;
        int i9 = this.buttonBackgroundColor;
        int i10 = this.buttonTextColor;
        int i11 = this.buttonBorderColor;
        int i12 = this.buttonBorderRadius;
        int i13 = this.disabledButtonBackgroundColor;
        int i14 = this.disabledButtonBorderColor;
        int i15 = this.disabledButtonTextColor;
        int i16 = this.inputBorderRadius;
        int i17 = this.inputBorderColor;
        int i18 = this.inputBackgroundColor;
        int i19 = this.inputTextColor;
        int i20 = this.inputPlaceholderTextColor;
        int i21 = this.disabledInputBorderColor;
        int i22 = this.disabledInputBackgroundColor;
        int i23 = this.disabledInputTextColor;
        int i24 = this.dialogTextColor;
        boolean z = this.hideHeaderText;
        String str = this.logoUrl;
        StringBuilder sbN = ch0.n("StytchTheme(backgroundColor=", i, ", primaryTextColor=", i2, ", secondaryTextColor=");
        px3.t(sbN, i3, ", disabledTextColor=", i4, ", successColor=");
        px3.t(sbN, i5, ", errorColor=", i6, ", socialButtonBackgroundColor=");
        px3.t(sbN, i7, ", socialButtonTextColor=", i8, ", buttonBackgroundColor=");
        px3.t(sbN, i9, ", buttonTextColor=", i10, ", buttonBorderColor=");
        px3.t(sbN, i11, ", buttonBorderRadius=", i12, ", disabledButtonBackgroundColor=");
        px3.t(sbN, i13, ", disabledButtonBorderColor=", i14, ", disabledButtonTextColor=");
        px3.t(sbN, i15, ", inputBorderRadius=", i16, ", inputBorderColor=");
        px3.t(sbN, i17, ", inputBackgroundColor=", i18, ", inputTextColor=");
        px3.t(sbN, i19, ", inputPlaceholderTextColor=", i20, ", disabledInputBorderColor=");
        px3.t(sbN, i21, ", disabledInputBackgroundColor=", i22, ", disabledInputTextColor=");
        px3.t(sbN, i23, ", dialogTextColor=", i24, ", hideHeaderText=");
        sbN.append(z);
        sbN.append(", logoUrl=");
        sbN.append(str);
        sbN.append(")");
        return sbN.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.getClass();
        parcel.writeInt(this.backgroundColor);
        parcel.writeInt(this.primaryTextColor);
        parcel.writeInt(this.secondaryTextColor);
        parcel.writeInt(this.disabledTextColor);
        parcel.writeInt(this.successColor);
        parcel.writeInt(this.errorColor);
        parcel.writeInt(this.socialButtonBackgroundColor);
        parcel.writeInt(this.socialButtonTextColor);
        parcel.writeInt(this.buttonBackgroundColor);
        parcel.writeInt(this.buttonTextColor);
        parcel.writeInt(this.buttonBorderColor);
        parcel.writeInt(this.buttonBorderRadius);
        parcel.writeInt(this.disabledButtonBackgroundColor);
        parcel.writeInt(this.disabledButtonBorderColor);
        parcel.writeInt(this.disabledButtonTextColor);
        parcel.writeInt(this.inputBorderRadius);
        parcel.writeInt(this.inputBorderColor);
        parcel.writeInt(this.inputBackgroundColor);
        parcel.writeInt(this.inputTextColor);
        parcel.writeInt(this.inputPlaceholderTextColor);
        parcel.writeInt(this.disabledInputBorderColor);
        parcel.writeInt(this.disabledInputBackgroundColor);
        parcel.writeInt(this.disabledInputTextColor);
        parcel.writeInt(this.dialogTextColor);
        parcel.writeInt(this.hideHeaderText ? 1 : 0);
        parcel.writeString(this.logoUrl);
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final StytchTheme defaultDarkTheme() {
            return new StytchTheme(StytchThemeKt.CHARCOAL, StytchThemeKt.WHITE, StytchThemeKt.CEMENT, 0, StytchThemeKt.MINT, StytchThemeKt.PEACH, 0, 0, StytchThemeKt.WHITE, StytchThemeKt.CHARCOAL, StytchThemeKt.WHITE, 0, StytchThemeKt.INK, StytchThemeKt.INK, 0, 0, StytchThemeKt.SLATE, StytchThemeKt.CHARCOAL, StytchThemeKt.WHITE, 0, StytchThemeKt.INK, StytchThemeKt.INK, 0, 0, false, null, 63490248, null);
        }

        public final StytchTheme defaultLightTheme() {
            return new StytchTheme(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, false, null, 67108863, null);
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Creator implements Parcelable.Creator<StytchTheme> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final StytchTheme createFromParcel(Parcel parcel) {
            parcel.getClass();
            return new StytchTheme(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt() != 0, parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final StytchTheme[] newArray(int i) {
            return new StytchTheme[i];
        }
    }

    public StytchTheme(int i) {
        this(i, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, false, null, 67108862, null);
    }

    public StytchTheme(int i, int i2) {
        this(i, i2, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, false, null, 67108860, null);
    }

    public StytchTheme(int i, int i2, int i3) {
        this(i, i2, i3, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, false, null, 67108856, null);
    }

    public StytchTheme(int i, int i2, int i3, int i4) {
        this(i, i2, i3, i4, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, false, null, 67108848, null);
    }

    public StytchTheme(int i, int i2, int i3, int i4, int i5) {
        this(i, i2, i3, i4, i5, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, false, null, 67108832, null);
    }

    public StytchTheme(int i, int i2, int i3, int i4, int i5, int i6) {
        this(i, i2, i3, i4, i5, i6, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, false, null, 67108800, null);
    }

    public StytchTheme(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        this(i, i2, i3, i4, i5, i6, i7, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, false, null, 67108736, null);
    }

    public StytchTheme(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        this(i, i2, i3, i4, i5, i6, i7, i8, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, false, null, 67108608, null);
    }

    public StytchTheme(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        this(i, i2, i3, i4, i5, i6, i7, i8, i9, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, false, null, 67108352, null);
    }

    public StytchTheme(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
        this(i, i2, i3, i4, i5, i6, i7, i8, i9, i10, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, false, null, 67107840, null);
    }

    public StytchTheme(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11) {
        this(i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, false, null, 67106816, null);
    }

    public StytchTheme(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12) {
        this(i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, false, null, 67104768, null);
    }

    public StytchTheme(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13) {
        this(i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, false, null, 67100672, null);
    }

    public StytchTheme(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14) {
        this(i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, false, null, 67092480, null);
    }

    public StytchTheme(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15) {
        this(i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, 0, 0, 0, 0, 0, 0, 0, 0, 0, false, null, 67076096, null);
    }

    public StytchTheme(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        this(i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, 0, 0, 0, 0, 0, 0, 0, 0, false, null, 67043328, null);
    }

    public StytchTheme(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        this(i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, i17, 0, 0, 0, 0, 0, 0, 0, false, null, 66977792, null);
    }

    public StytchTheme(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        this(i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, i17, i18, 0, 0, 0, 0, 0, 0, false, null, 66846720, null);
    }

    public StytchTheme(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19) {
        this(i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, i17, i18, i19, 0, 0, 0, 0, 0, false, null, 66584576, null);
    }

    public StytchTheme(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20) {
        this(i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, i17, i18, i19, i20, 0, 0, 0, 0, false, null, 66060288, null);
    }

    public StytchTheme(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, int i21) {
        this(i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, i17, i18, i19, i20, i21, 0, 0, 0, false, null, 65011712, null);
    }

    public StytchTheme(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, int i21, int i22) {
        this(i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, i17, i18, i19, i20, i21, i22, 0, 0, false, null, 62914560, null);
    }

    public StytchTheme(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, int i21, int i22, int i23) {
        this(i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, i17, i18, i19, i20, i21, i22, i23, 0, false, null, 58720256, null);
    }

    public StytchTheme(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, int i21, int i22, int i23, int i24) {
        this(i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, i17, i18, i19, i20, i21, i22, i23, i24, false, null, 50331648, null);
    }

    public StytchTheme(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, int i21, int i22, int i23, int i24, boolean z) {
        this(i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, i17, i18, i19, i20, i21, i22, i23, i24, z, null, 33554432, null);
    }

    public StytchTheme(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, int i21, int i22, int i23, int i24, boolean z, String str) {
        this.backgroundColor = i;
        this.primaryTextColor = i2;
        this.secondaryTextColor = i3;
        this.disabledTextColor = i4;
        this.successColor = i5;
        this.errorColor = i6;
        this.socialButtonBackgroundColor = i7;
        this.socialButtonTextColor = i8;
        this.buttonBackgroundColor = i9;
        this.buttonTextColor = i10;
        this.buttonBorderColor = i11;
        this.buttonBorderRadius = i12;
        this.disabledButtonBackgroundColor = i13;
        this.disabledButtonBorderColor = i14;
        this.disabledButtonTextColor = i15;
        this.inputBorderRadius = i16;
        this.inputBorderColor = i17;
        this.inputBackgroundColor = i18;
        this.inputTextColor = i19;
        this.inputPlaceholderTextColor = i20;
        this.disabledInputBorderColor = i21;
        this.disabledInputBackgroundColor = i22;
        this.disabledInputTextColor = i23;
        this.dialogTextColor = i24;
        this.hideHeaderText = z;
        this.logoUrl = str;
    }

    public StytchTheme() {
        this(0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, false, null, 67108863, null);
    }
}
