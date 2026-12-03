package com.kakao.sdk.user.model;

import defpackage.cx0;
import defpackage.kva;
import defpackage.l53;
import defpackage.lob;
import defpackage.rg6;
import defpackage.zpf;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
@kva
public final class Account {
    public static final Companion Companion = new Companion();
    private final AgeRange ageRange;
    private final Boolean ageRangeNeedsAgreement;
    private final String birthday;
    private final Boolean birthdayNeedsAgreement;
    private final BirthdayType birthdayType;
    private final String birthyear;
    private final Boolean birthyearNeedsAgreement;
    private final String email;
    private final Boolean emailNeedsAgreement;
    private final Gender gender;
    private final Boolean genderNeedsAgreement;
    private final Boolean isEmailValid;
    private final Boolean isEmailVerified;
    private final Boolean isKorean;
    private final Boolean isKoreanNeedsAgreement;
    private final Boolean isLeapMonth;
    private final String legalBirthDate;
    private final Boolean legalBirthDateNeedsAgreement;
    private final Gender legalGender;
    private final Boolean legalGenderNeedsAgreement;
    private final String legalName;
    private final Boolean legalNameNeedsAgreement;
    private final String name;
    private final Boolean nameNeedsAgreement;
    private final String phoneNumber;
    private final Boolean phoneNumberNeedsAgreement;
    private final Profile profile;
    private final Boolean profileImageNeedsAgreement;
    private final Boolean profileNeedsAgreement;
    private final Boolean profileNicknameNeedsAgreement;

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Companion {
        public final KSerializer serializer() {
            return Account$$serializer.INSTANCE;
        }
    }

    public /* synthetic */ Account(int i, Boolean bool, Boolean bool2, Boolean bool3, Profile profile, Boolean bool4, String str, Boolean bool5, Boolean bool6, Boolean bool7, String str2, Boolean bool8, AgeRange ageRange, Boolean bool9, String str3, Boolean bool10, String str4, BirthdayType birthdayType, Boolean bool11, Boolean bool12, Gender gender, Boolean bool13, String str5, Boolean bool14, String str6, Boolean bool15, Gender gender2, Boolean bool16, String str7, Boolean bool17, Boolean bool18) {
        if (1073741823 != (i & 1073741823)) {
            zpf.b(i, 1073741823, Account$$serializer.INSTANCE.getDescriptor());
            throw null;
        }
        this.profileNeedsAgreement = bool;
        this.profileNicknameNeedsAgreement = bool2;
        this.profileImageNeedsAgreement = bool3;
        this.profile = profile;
        this.nameNeedsAgreement = bool4;
        this.name = str;
        this.emailNeedsAgreement = bool5;
        this.isEmailValid = bool6;
        this.isEmailVerified = bool7;
        this.email = str2;
        this.ageRangeNeedsAgreement = bool8;
        this.ageRange = ageRange;
        this.birthyearNeedsAgreement = bool9;
        this.birthyear = str3;
        this.birthdayNeedsAgreement = bool10;
        this.birthday = str4;
        this.birthdayType = birthdayType;
        this.isLeapMonth = bool11;
        this.genderNeedsAgreement = bool12;
        this.gender = gender;
        this.legalNameNeedsAgreement = bool13;
        this.legalName = str5;
        this.legalBirthDateNeedsAgreement = bool14;
        this.legalBirthDate = str6;
        this.legalGenderNeedsAgreement = bool15;
        this.legalGender = gender2;
        this.phoneNumberNeedsAgreement = bool16;
        this.phoneNumber = str7;
        this.isKoreanNeedsAgreement = bool17;
        this.isKorean = bool18;
    }

    public static final void a(Account account, l53 l53Var, PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor) {
        l53Var.getClass();
        pluginGeneratedSerialDescriptor.getClass();
        cx0 cx0Var = cx0.a;
        l53Var.r(pluginGeneratedSerialDescriptor, 0, cx0Var, account.profileNeedsAgreement);
        l53Var.r(pluginGeneratedSerialDescriptor, 1, cx0Var, account.profileNicknameNeedsAgreement);
        l53Var.r(pluginGeneratedSerialDescriptor, 2, cx0Var, account.profileImageNeedsAgreement);
        l53Var.r(pluginGeneratedSerialDescriptor, 3, Profile$$serializer.INSTANCE, account.profile);
        l53Var.r(pluginGeneratedSerialDescriptor, 4, cx0Var, account.nameNeedsAgreement);
        lob lobVar = lob.a;
        l53Var.r(pluginGeneratedSerialDescriptor, 5, lobVar, account.name);
        l53Var.r(pluginGeneratedSerialDescriptor, 6, cx0Var, account.emailNeedsAgreement);
        l53Var.r(pluginGeneratedSerialDescriptor, 7, cx0Var, account.isEmailValid);
        l53Var.r(pluginGeneratedSerialDescriptor, 8, cx0Var, account.isEmailVerified);
        l53Var.r(pluginGeneratedSerialDescriptor, 9, lobVar, account.email);
        l53Var.r(pluginGeneratedSerialDescriptor, 10, cx0Var, account.ageRangeNeedsAgreement);
        l53Var.r(pluginGeneratedSerialDescriptor, 11, AgeRangeSerializer.INSTANCE, account.ageRange);
        l53Var.r(pluginGeneratedSerialDescriptor, 12, cx0Var, account.birthyearNeedsAgreement);
        l53Var.r(pluginGeneratedSerialDescriptor, 13, lobVar, account.birthyear);
        l53Var.r(pluginGeneratedSerialDescriptor, 14, cx0Var, account.birthdayNeedsAgreement);
        l53Var.r(pluginGeneratedSerialDescriptor, 15, lobVar, account.birthday);
        l53Var.r(pluginGeneratedSerialDescriptor, 16, BirthdayTypeSerializer.INSTANCE, account.birthdayType);
        l53Var.r(pluginGeneratedSerialDescriptor, 17, cx0Var, account.isLeapMonth);
        l53Var.r(pluginGeneratedSerialDescriptor, 18, cx0Var, account.genderNeedsAgreement);
        GenderSerializer genderSerializer = GenderSerializer.INSTANCE;
        l53Var.r(pluginGeneratedSerialDescriptor, 19, genderSerializer, account.gender);
        l53Var.r(pluginGeneratedSerialDescriptor, 20, cx0Var, account.legalNameNeedsAgreement);
        l53Var.r(pluginGeneratedSerialDescriptor, 21, lobVar, account.legalName);
        l53Var.r(pluginGeneratedSerialDescriptor, 22, cx0Var, account.legalBirthDateNeedsAgreement);
        l53Var.r(pluginGeneratedSerialDescriptor, 23, lobVar, account.legalBirthDate);
        l53Var.r(pluginGeneratedSerialDescriptor, 24, cx0Var, account.legalGenderNeedsAgreement);
        l53Var.r(pluginGeneratedSerialDescriptor, 25, genderSerializer, account.legalGender);
        l53Var.r(pluginGeneratedSerialDescriptor, 26, cx0Var, account.phoneNumberNeedsAgreement);
        l53Var.r(pluginGeneratedSerialDescriptor, 27, lobVar, account.phoneNumber);
        l53Var.r(pluginGeneratedSerialDescriptor, 28, cx0Var, account.isKoreanNeedsAgreement);
        l53Var.r(pluginGeneratedSerialDescriptor, 29, cx0Var, account.isKorean);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Account)) {
            return false;
        }
        Account account = (Account) obj;
        return rg6.d(this.profileNeedsAgreement, account.profileNeedsAgreement) && rg6.d(this.profileNicknameNeedsAgreement, account.profileNicknameNeedsAgreement) && rg6.d(this.profileImageNeedsAgreement, account.profileImageNeedsAgreement) && rg6.d(this.profile, account.profile) && rg6.d(this.nameNeedsAgreement, account.nameNeedsAgreement) && rg6.d(this.name, account.name) && rg6.d(this.emailNeedsAgreement, account.emailNeedsAgreement) && rg6.d(this.isEmailValid, account.isEmailValid) && rg6.d(this.isEmailVerified, account.isEmailVerified) && rg6.d(this.email, account.email) && rg6.d(this.ageRangeNeedsAgreement, account.ageRangeNeedsAgreement) && this.ageRange == account.ageRange && rg6.d(this.birthyearNeedsAgreement, account.birthyearNeedsAgreement) && rg6.d(this.birthyear, account.birthyear) && rg6.d(this.birthdayNeedsAgreement, account.birthdayNeedsAgreement) && rg6.d(this.birthday, account.birthday) && this.birthdayType == account.birthdayType && rg6.d(this.isLeapMonth, account.isLeapMonth) && rg6.d(this.genderNeedsAgreement, account.genderNeedsAgreement) && this.gender == account.gender && rg6.d(this.legalNameNeedsAgreement, account.legalNameNeedsAgreement) && rg6.d(this.legalName, account.legalName) && rg6.d(this.legalBirthDateNeedsAgreement, account.legalBirthDateNeedsAgreement) && rg6.d(this.legalBirthDate, account.legalBirthDate) && rg6.d(this.legalGenderNeedsAgreement, account.legalGenderNeedsAgreement) && this.legalGender == account.legalGender && rg6.d(this.phoneNumberNeedsAgreement, account.phoneNumberNeedsAgreement) && rg6.d(this.phoneNumber, account.phoneNumber) && rg6.d(this.isKoreanNeedsAgreement, account.isKoreanNeedsAgreement) && rg6.d(this.isKorean, account.isKorean);
    }

    public final int hashCode() {
        Boolean bool = this.profileNeedsAgreement;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.profileNicknameNeedsAgreement;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.profileImageNeedsAgreement;
        int iHashCode3 = (iHashCode2 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Profile profile = this.profile;
        int iHashCode4 = (iHashCode3 + (profile == null ? 0 : profile.hashCode())) * 31;
        Boolean bool4 = this.nameNeedsAgreement;
        int iHashCode5 = (iHashCode4 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        String str = this.name;
        int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool5 = this.emailNeedsAgreement;
        int iHashCode7 = (iHashCode6 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        Boolean bool6 = this.isEmailValid;
        int iHashCode8 = (iHashCode7 + (bool6 == null ? 0 : bool6.hashCode())) * 31;
        Boolean bool7 = this.isEmailVerified;
        int iHashCode9 = (iHashCode8 + (bool7 == null ? 0 : bool7.hashCode())) * 31;
        String str2 = this.email;
        int iHashCode10 = (iHashCode9 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool8 = this.ageRangeNeedsAgreement;
        int iHashCode11 = (iHashCode10 + (bool8 == null ? 0 : bool8.hashCode())) * 31;
        AgeRange ageRange = this.ageRange;
        int iHashCode12 = (iHashCode11 + (ageRange == null ? 0 : ageRange.hashCode())) * 31;
        Boolean bool9 = this.birthyearNeedsAgreement;
        int iHashCode13 = (iHashCode12 + (bool9 == null ? 0 : bool9.hashCode())) * 31;
        String str3 = this.birthyear;
        int iHashCode14 = (iHashCode13 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool10 = this.birthdayNeedsAgreement;
        int iHashCode15 = (iHashCode14 + (bool10 == null ? 0 : bool10.hashCode())) * 31;
        String str4 = this.birthday;
        int iHashCode16 = (iHashCode15 + (str4 == null ? 0 : str4.hashCode())) * 31;
        BirthdayType birthdayType = this.birthdayType;
        int iHashCode17 = (iHashCode16 + (birthdayType == null ? 0 : birthdayType.hashCode())) * 31;
        Boolean bool11 = this.isLeapMonth;
        int iHashCode18 = (iHashCode17 + (bool11 == null ? 0 : bool11.hashCode())) * 31;
        Boolean bool12 = this.genderNeedsAgreement;
        int iHashCode19 = (iHashCode18 + (bool12 == null ? 0 : bool12.hashCode())) * 31;
        Gender gender = this.gender;
        int iHashCode20 = (iHashCode19 + (gender == null ? 0 : gender.hashCode())) * 31;
        Boolean bool13 = this.legalNameNeedsAgreement;
        int iHashCode21 = (iHashCode20 + (bool13 == null ? 0 : bool13.hashCode())) * 31;
        String str5 = this.legalName;
        int iHashCode22 = (iHashCode21 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Boolean bool14 = this.legalBirthDateNeedsAgreement;
        int iHashCode23 = (iHashCode22 + (bool14 == null ? 0 : bool14.hashCode())) * 31;
        String str6 = this.legalBirthDate;
        int iHashCode24 = (iHashCode23 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Boolean bool15 = this.legalGenderNeedsAgreement;
        int iHashCode25 = (iHashCode24 + (bool15 == null ? 0 : bool15.hashCode())) * 31;
        Gender gender2 = this.legalGender;
        int iHashCode26 = (iHashCode25 + (gender2 == null ? 0 : gender2.hashCode())) * 31;
        Boolean bool16 = this.phoneNumberNeedsAgreement;
        int iHashCode27 = (iHashCode26 + (bool16 == null ? 0 : bool16.hashCode())) * 31;
        String str7 = this.phoneNumber;
        int iHashCode28 = (iHashCode27 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Boolean bool17 = this.isKoreanNeedsAgreement;
        int iHashCode29 = (iHashCode28 + (bool17 == null ? 0 : bool17.hashCode())) * 31;
        Boolean bool18 = this.isKorean;
        return iHashCode29 + (bool18 != null ? bool18.hashCode() : 0);
    }

    public final String toString() {
        return "Account(profileNeedsAgreement=" + this.profileNeedsAgreement + ", profileNicknameNeedsAgreement=" + this.profileNicknameNeedsAgreement + ", profileImageNeedsAgreement=" + this.profileImageNeedsAgreement + ", profile=" + this.profile + ", nameNeedsAgreement=" + this.nameNeedsAgreement + ", name=" + this.name + ", emailNeedsAgreement=" + this.emailNeedsAgreement + ", isEmailValid=" + this.isEmailValid + ", isEmailVerified=" + this.isEmailVerified + ", email=" + this.email + ", ageRangeNeedsAgreement=" + this.ageRangeNeedsAgreement + ", ageRange=" + this.ageRange + ", birthyearNeedsAgreement=" + this.birthyearNeedsAgreement + ", birthyear=" + this.birthyear + ", birthdayNeedsAgreement=" + this.birthdayNeedsAgreement + ", birthday=" + this.birthday + ", birthdayType=" + this.birthdayType + ", isLeapMonth=" + this.isLeapMonth + ", genderNeedsAgreement=" + this.genderNeedsAgreement + ", gender=" + this.gender + ", legalNameNeedsAgreement=" + this.legalNameNeedsAgreement + ", legalName=" + this.legalName + ", legalBirthDateNeedsAgreement=" + this.legalBirthDateNeedsAgreement + ", legalBirthDate=" + this.legalBirthDate + ", legalGenderNeedsAgreement=" + this.legalGenderNeedsAgreement + ", legalGender=" + this.legalGender + ", phoneNumberNeedsAgreement=" + this.phoneNumberNeedsAgreement + ", phoneNumber=" + this.phoneNumber + ", isKoreanNeedsAgreement=" + this.isKoreanNeedsAgreement + ", isKorean=" + this.isKorean + ")";
    }
}
