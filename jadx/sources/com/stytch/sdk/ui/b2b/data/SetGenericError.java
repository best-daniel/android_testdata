package com.stytch.sdk.ui.b2b.data;

import defpackage.bn4;
import defpackage.ih1;
import defpackage.rg6;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class SetGenericError implements B2BUIAction {
    public static final int $stable = 8;
    private final List<String> arguments;
    private final Integer errorMessageId;
    private final String errorText;

    public /* synthetic */ SetGenericError(String str, Integer num, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : num, (i & 4) != 0 ? bn4.a : list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SetGenericError copy$default(SetGenericError setGenericError, String str, Integer num, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = setGenericError.errorText;
        }
        if ((i & 2) != 0) {
            num = setGenericError.errorMessageId;
        }
        if ((i & 4) != 0) {
            list = setGenericError.arguments;
        }
        return setGenericError.copy(str, num, list);
    }

    public final String component1() {
        return this.errorText;
    }

    public final Integer component2() {
        return this.errorMessageId;
    }

    public final List<String> component3() {
        return this.arguments;
    }

    public final SetGenericError copy(String str, Integer num, List<String> list) {
        list.getClass();
        return new SetGenericError(str, num, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SetGenericError)) {
            return false;
        }
        SetGenericError setGenericError = (SetGenericError) obj;
        return rg6.d(this.errorText, setGenericError.errorText) && rg6.d(this.errorMessageId, setGenericError.errorMessageId) && rg6.d(this.arguments, setGenericError.arguments);
    }

    public final List<String> getArguments() {
        return this.arguments;
    }

    public final Integer getErrorMessageId() {
        return this.errorMessageId;
    }

    public final String getErrorText() {
        return this.errorText;
    }

    public int hashCode() {
        String str = this.errorText;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.errorMessageId;
        return this.arguments.hashCode() + ((iHashCode + (num != null ? num.hashCode() : 0)) * 31);
    }

    public String toString() {
        String str = this.errorText;
        Integer num = this.errorMessageId;
        List<String> list = this.arguments;
        StringBuilder sb = new StringBuilder("SetGenericError(errorText=");
        sb.append(str);
        sb.append(", errorMessageId=");
        sb.append(num);
        sb.append(", arguments=");
        return ih1.k(sb, list, ")");
    }

    public SetGenericError(String str, Integer num, List<String> list) {
        list.getClass();
        this.errorText = str;
        this.errorMessageId = num;
        this.arguments = list;
    }

    public SetGenericError() {
        this(null, null, null, 7, null);
    }
}
