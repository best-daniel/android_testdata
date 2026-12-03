package defpackage;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public final class dy8 extends s3a {
    public String c;
    public String d;

    @Override // defpackage.rd5
    public final String b() {
        String strConcat = (this.c != null ? ch0.l(new StringBuilder("p="), this.c, "<") : "p=") + this.d;
        if (this.c != null) {
            strConcat = strConcat.concat(">");
        }
        return strConcat.concat("\r\n");
    }
}
