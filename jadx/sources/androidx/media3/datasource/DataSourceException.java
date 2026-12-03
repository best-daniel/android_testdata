package androidx.media3.datasource;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class DataSourceException extends IOException {
    public final int a;

    public DataSourceException(int i) {
        this.a = i;
    }

    public DataSourceException(Exception exc, int i) {
        super(exc);
        this.a = i;
    }

    public DataSourceException(int i, Exception exc, String str) {
        super(str, exc);
        this.a = i;
    }
}
