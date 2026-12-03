package com.google.android.libraries.places.api.model;

import defpackage.b66;
import defpackage.oq3;
import defpackage.s16;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class p0 {
    public String a;
    public Integer b;
    public List c;
    public String d;
    public String e;
    public String f;
    public List g;
    public List h;
    public List i;

    public final AutocompletePrediction a() {
        C$AutoValue_AutocompletePrediction c$AutoValue_AutocompletePrediction = (C$AutoValue_AutocompletePrediction) b();
        b66 b66VarQ = b66.q(c$AutoValue_AutocompletePrediction.c);
        if (b66VarQ == null) {
            s16.u("Null types");
            return null;
        }
        this.c = b66VarQ;
        b66 b66VarQ2 = b66.q(c$AutoValue_AutocompletePrediction.g);
        if (b66VarQ2 == null) {
            s16.u("Null fullTextMatchedSubstrings");
            return null;
        }
        this.g = b66VarQ2;
        b66 b66VarQ3 = b66.q(c$AutoValue_AutocompletePrediction.X);
        if (b66VarQ3 == null) {
            s16.u("Null primaryTextMatchedSubstrings");
            return null;
        }
        this.h = b66VarQ3;
        b66 b66VarQ4 = b66.q(c$AutoValue_AutocompletePrediction.Y);
        if (b66VarQ4 != null) {
            this.i = b66VarQ4;
            return b();
        }
        s16.u("Null secondaryTextMatchedSubstrings");
        return null;
    }

    public final AutocompletePrediction b() {
        List list;
        String str;
        String str2;
        String str3;
        List list2;
        List list3;
        List list4;
        String str4 = this.a;
        if (str4 != null && (list = this.c) != null && (str = this.d) != null && (str2 = this.e) != null && (str3 = this.f) != null && (list2 = this.g) != null && (list3 = this.h) != null && (list4 = this.i) != null) {
            return new zzdv(str4, this.b, list, str, str2, str3, list2, list3, list4);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" placeId");
        }
        if (this.c == null) {
            sb.append(" types");
        }
        if (this.d == null) {
            sb.append(" fullText");
        }
        if (this.e == null) {
            sb.append(" primaryText");
        }
        if (this.f == null) {
            sb.append(" secondaryText");
        }
        if (this.g == null) {
            sb.append(" fullTextMatchedSubstrings");
        }
        if (this.h == null) {
            sb.append(" primaryTextMatchedSubstrings");
        }
        if (this.i == null) {
            sb.append(" secondaryTextMatchedSubstrings");
        }
        oq3.j("Missing required properties:".concat(sb.toString()));
        return null;
    }
}
