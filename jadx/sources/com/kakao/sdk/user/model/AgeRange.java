package com.kakao.sdk.user.model;

import defpackage.d17;
import defpackage.ex6;
import defpackage.jva;
import defpackage.kva;
import defpackage.mic;
import defpackage.tob;
import kotlinx.serialization.KSerializer;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
@kva(with = AgeRangeSerializer.class)
public final class AgeRange {
    private static final /* synthetic */ AgeRange[] $VALUES;
    private static final ex6 $cachedSerializer$delegate;

    @jva("0~9")
    public static final AgeRange AGE_0_9;

    @jva("10~14")
    public static final AgeRange AGE_10_14;

    @jva("15~19")
    public static final AgeRange AGE_15_19;

    @jva("20~29")
    public static final AgeRange AGE_20_29;

    @jva("30~39")
    public static final AgeRange AGE_30_39;

    @jva("40~49")
    public static final AgeRange AGE_40_49;

    @jva("50~59")
    public static final AgeRange AGE_50_59;

    @jva("60~69")
    public static final AgeRange AGE_60_69;

    @jva("70~79")
    public static final AgeRange AGE_70_79;

    @jva("80~89")
    public static final AgeRange AGE_80_89;

    @jva("90~")
    public static final AgeRange AGE_90_ABOVE;
    public static final Companion Companion;

    @mic
    public static final AgeRange UNKNOWN;

    /* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
    public static final class Companion {
        public final KSerializer serializer() {
            return (KSerializer) AgeRange.$cachedSerializer$delegate.getValue();
        }
    }

    static {
        AgeRange ageRange = new AgeRange("AGE_0_9", 0);
        AGE_0_9 = ageRange;
        AgeRange ageRange2 = new AgeRange("AGE_10_14", 1);
        AGE_10_14 = ageRange2;
        AgeRange ageRange3 = new AgeRange("AGE_15_19", 2);
        AGE_15_19 = ageRange3;
        AgeRange ageRange4 = new AgeRange("AGE_20_29", 3);
        AGE_20_29 = ageRange4;
        AgeRange ageRange5 = new AgeRange("AGE_30_39", 4);
        AGE_30_39 = ageRange5;
        AgeRange ageRange6 = new AgeRange("AGE_40_49", 5);
        AGE_40_49 = ageRange6;
        AgeRange ageRange7 = new AgeRange("AGE_50_59", 6);
        AGE_50_59 = ageRange7;
        AgeRange ageRange8 = new AgeRange("AGE_60_69", 7);
        AGE_60_69 = ageRange8;
        AgeRange ageRange9 = new AgeRange("AGE_70_79", 8);
        AGE_70_79 = ageRange9;
        AgeRange ageRange10 = new AgeRange("AGE_80_89", 9);
        AGE_80_89 = ageRange10;
        AgeRange ageRange11 = new AgeRange("AGE_90_ABOVE", 10);
        AGE_90_ABOVE = ageRange11;
        AgeRange ageRange12 = new AgeRange("UNKNOWN", 11);
        UNKNOWN = ageRange12;
        $VALUES = new AgeRange[]{ageRange, ageRange2, ageRange3, ageRange4, ageRange5, ageRange6, ageRange7, ageRange8, ageRange9, ageRange10, ageRange11, ageRange12};
        Companion = new Companion();
        $cachedSerializer$delegate = tob.c(d17.a, AgeRange$Companion$$cachedSerializer$delegate$1.INSTANCE);
    }

    public static AgeRange valueOf(String str) {
        return (AgeRange) Enum.valueOf(AgeRange.class, str);
    }

    public static AgeRange[] values() {
        return (AgeRange[]) $VALUES.clone();
    }
}
