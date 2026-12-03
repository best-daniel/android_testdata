package com.auth0.android.jwt;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import defpackage.aof;
import defpackage.bec;
import defpackage.gi6;
import defpackage.hi6;
import defpackage.hs4;
import defpackage.ii6;
import defpackage.jfc;
import defpackage.qq6;
import defpackage.uib;
import defpackage.v7;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class JWT implements Parcelable {
    public static final Parcelable.Creator<JWT> CREATOR = new aof(15);
    public final String a;
    public final Map b;

    public JWT(String str) {
        String[] strArrSplit = str.split("\\.");
        if (strArrSplit.length == 2 && str.endsWith(".")) {
            strArrSplit = new String[]{strArrSplit[0], strArrSplit[1], ""};
        }
        if (strArrSplit.length != 3) {
            throw new DecodeException(qq6.f(strArrSplit.length, "The token was expected to have 3 parts, but got ", "."));
        }
        try {
            this.b = (Map) b().w(a(strArrSplit[0]), new gi6().b);
            try {
                String str2 = strArrSplit[2];
                this.a = str;
            } catch (Exception e) {
                throw new DecodeException("The token's payload had an invalid JSON format.", e);
            }
        } catch (Exception e2) {
            throw new DecodeException("The token's payload had an invalid JSON format.", e2);
        }
    }

    public static String a(String str) {
        try {
            return new String(Base64.decode(str, 11), Charset.defaultCharset());
        } catch (IllegalArgumentException e) {
            throw new DecodeException("Received bytes didn't correspond to a valid Base64 encoded string.", e);
        }
    }

    public static v7 b() {
        hs4 hs4Var = hs4.c;
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        LinkedList linkedList = new LinkedList();
        hi6 hi6Var = new hi6();
        jfc jfcVar = new jfc(ii6.class);
        arrayList.add(new bec(hi6Var, jfcVar, jfcVar.b == jfcVar.a));
        ArrayList arrayList3 = new ArrayList(arrayList2.size() + arrayList.size() + 3);
        arrayList3.addAll(arrayList);
        Collections.reverse(arrayList3);
        ArrayList arrayList4 = new ArrayList(arrayList2);
        Collections.reverse(arrayList4);
        arrayList3.addAll(arrayList4);
        boolean z = uib.a;
        return new v7(hs4Var, new HashMap(map), new ArrayList(arrayList), new ArrayList(arrayList2), arrayList3, new ArrayList(linkedList));
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final String toString() {
        return this.a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.a);
    }
}
