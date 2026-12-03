package com.google.android.libraries.places.api.model;

import android.os.Parcelable;
import android.text.SpannableString;
import android.text.style.CharacterStyle;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AutocompletePrediction implements Parcelable {
    public static final SpannableString l(String str, List list, CharacterStyle characterStyle) {
        SpannableString spannableString = new SpannableString(str);
        if (str.length() != 0 && characterStyle != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                zzhh zzhhVar = (zzhh) it.next();
                spannableString.setSpan(CharacterStyle.wrap(characterStyle), zzhhVar.a(), zzhhVar.b() + zzhhVar.a(), 0);
            }
        }
        return spannableString;
    }

    public abstract Integer a();

    public abstract String b();

    public abstract List c();

    public abstract String d();

    public abstract String e();

    public abstract String f();

    public abstract List g();

    public abstract List j();

    public abstract List k();
}
