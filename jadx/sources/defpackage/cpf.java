package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class cpf {
    public static final /* synthetic */ cpf[] a = {new cpf("CUSTOM_UI_SLOTS", 0), new cpf("REVIEWS_ARENT_VERIFIED", 1), new cpf("ABOUT_RESULTS", 2), new cpf("REVIEW_ORDERING", 3), new cpf("REPORT_BUSINESS_CONDUCT", 4)};

    /* JADX INFO: Fake field, exist only in values array */
    cpf EF5;

    public static cpf valueOf(String str) {
        return (cpf) Enum.valueOf(cpf.class, str);
    }

    public static cpf[] values() {
        return (cpf[]) a.clone();
    }
}
