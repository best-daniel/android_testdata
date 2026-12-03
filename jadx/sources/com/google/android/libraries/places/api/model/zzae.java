package com.google.android.libraries.places.api.model;

import defpackage.qq6;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
abstract class zzae extends ContentBlock {
    public final String a;
    public final String b;
    public final List c;
    public final List d;

    public zzae(String str, String str2, List list, List list2) {
        this.a = str;
        this.b = str2;
        this.c = list;
        this.d = list2;
    }

    @Override // com.google.android.libraries.places.api.model.ContentBlock
    public final String a() {
        return this.a;
    }

    @Override // com.google.android.libraries.places.api.model.ContentBlock
    public final String b() {
        return this.b;
    }

    @Override // com.google.android.libraries.places.api.model.ContentBlock
    public final List c() {
        return this.d;
    }

    @Override // com.google.android.libraries.places.api.model.ContentBlock
    public final List d() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ContentBlock)) {
            return false;
        }
        ContentBlock contentBlock = (ContentBlock) obj;
        String str = this.a;
        if (str == null) {
            if (contentBlock.a() != null) {
                return false;
            }
        } else if (!str.equals(contentBlock.a())) {
            return false;
        }
        String str2 = this.b;
        if (str2 == null) {
            if (contentBlock.b() != null) {
                return false;
            }
        } else if (!str2.equals(contentBlock.b())) {
            return false;
        }
        List list = this.c;
        if (list == null) {
            if (contentBlock.d() != null) {
                return false;
            }
        } else if (!list.equals(contentBlock.d())) {
            return false;
        }
        List list2 = this.d;
        if (list2 == null) {
            return contentBlock.c() == null;
        }
        return list2.equals(contentBlock.c());
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = str == null ? 0 : str.hashCode();
        String str2 = this.b;
        int iHashCode2 = str2 == null ? 0 : str2.hashCode();
        int i = iHashCode ^ 1000003;
        List list = this.c;
        int iHashCode3 = ((((i * 1000003) ^ iHashCode2) * 1000003) ^ (list == null ? 0 : list.hashCode())) * 1000003;
        List list2 = this.d;
        return iHashCode3 ^ (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        String strValueOf = String.valueOf(this.c);
        String strValueOf2 = String.valueOf(this.d);
        String str = this.a;
        int length = String.valueOf(str).length();
        String str2 = this.b;
        int length2 = String.valueOf(str2).length();
        StringBuilder sb = new StringBuilder(length + 43 + length2 + 31 + strValueOf.length() + 21 + strValueOf2.length() + 1);
        qq6.o(sb, "ContentBlock{content=", str, ", contentLanguageCode=", str2);
        qq6.o(sb, ", referencedPlaceResourceNames=", strValueOf, ", referencedPlaceIds=", strValueOf2);
        sb.append('}');
        return sb.toString();
    }
}
