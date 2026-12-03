package com.google.android.libraries.places.api.model;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.dpe;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class EVConnectorType implements Parcelable {
    public static final Parcelable.Creator<EVConnectorType> CREATOR;
    public static final EVConnectorType X;
    public static final EVConnectorType Y;
    public static final EVConnectorType Z;
    public static final EVConnectorType a;
    public static final EVConnectorType b;
    public static final EVConnectorType c;
    public static final EVConnectorType d;
    public static final EVConnectorType e;
    public static final EVConnectorType f;
    public static final EVConnectorType g;
    public static final EVConnectorType y1;
    public static final /* synthetic */ EVConnectorType[] z1;

    static {
        EVConnectorType eVConnectorType = new EVConnectorType("EV_CONNECTOR_TYPE_UNSPECIFIED", 0);
        a = eVConnectorType;
        EVConnectorType eVConnectorType2 = new EVConnectorType("EV_CONNECTOR_TYPE_OTHER", 1);
        b = eVConnectorType2;
        EVConnectorType eVConnectorType3 = new EVConnectorType("EV_CONNECTOR_TYPE_J1772", 2);
        c = eVConnectorType3;
        EVConnectorType eVConnectorType4 = new EVConnectorType("EV_CONNECTOR_TYPE_TYPE_2", 3);
        d = eVConnectorType4;
        EVConnectorType eVConnectorType5 = new EVConnectorType("EV_CONNECTOR_TYPE_CHADEMO", 4);
        e = eVConnectorType5;
        EVConnectorType eVConnectorType6 = new EVConnectorType("EV_CONNECTOR_TYPE_CCS_COMBO_1", 5);
        f = eVConnectorType6;
        EVConnectorType eVConnectorType7 = new EVConnectorType("EV_CONNECTOR_TYPE_CCS_COMBO_2", 6);
        g = eVConnectorType7;
        EVConnectorType eVConnectorType8 = new EVConnectorType("EV_CONNECTOR_TYPE_TESLA", 7);
        X = eVConnectorType8;
        EVConnectorType eVConnectorType9 = new EVConnectorType("EV_CONNECTOR_TYPE_UNSPECIFIED_GB_T", 8);
        Y = eVConnectorType9;
        EVConnectorType eVConnectorType10 = new EVConnectorType("EV_CONNECTOR_TYPE_UNSPECIFIED_WALL_OUTLET", 9);
        Z = eVConnectorType10;
        EVConnectorType eVConnectorType11 = new EVConnectorType("EV_CONNECTOR_TYPE_NACS", 10);
        y1 = eVConnectorType11;
        z1 = new EVConnectorType[]{eVConnectorType, eVConnectorType2, eVConnectorType3, eVConnectorType4, eVConnectorType5, eVConnectorType6, eVConnectorType7, eVConnectorType8, eVConnectorType9, eVConnectorType10, eVConnectorType11};
        CREATOR = new dpe(17);
    }

    public static EVConnectorType valueOf(String str) {
        return (EVConnectorType) Enum.valueOf(EVConnectorType.class, str);
    }

    public static EVConnectorType[] values() {
        return (EVConnectorType[]) z1.clone();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(name());
    }
}
