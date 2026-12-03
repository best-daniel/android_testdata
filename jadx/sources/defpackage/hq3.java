package defpackage;

import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class hq3 {
    public static final ConcurrentHashMap a = new ConcurrentHashMap();

    public static String a(Date date, i30 i30Var) {
        Locale locale;
        i30Var.getClass();
        h20.b.getClass();
        h20 h20Var = h20.c;
        String strB = i30Var.b(h20Var);
        String strM = oe9.m(h20Var.a, "|", strB);
        ConcurrentHashMap concurrentHashMap = a;
        Object obj = concurrentHashMap.get(strM);
        if (obj == null) {
            List listX = sob.X(iq7.f.b(h20Var), new char[]{'_'}, 6);
            int size = listX.size();
            if (size != 1) {
                locale = size != 2 ? new Locale((String) listX.get(0), (String) listX.get(1), (String) listX.get(2)) : new Locale((String) listX.get(0), (String) listX.get(1));
            } else {
                locale = new Locale((String) listX.get(0));
            }
            DateTimeFormatter dateTimeFormatterOfPattern = DateTimeFormatter.ofPattern(strB, locale);
            Object objPutIfAbsent = concurrentHashMap.putIfAbsent(strM, dateTimeFormatterOfPattern);
            obj = objPutIfAbsent == null ? dateTimeFormatterOfPattern : objPutIfAbsent;
        }
        obj.getClass();
        String str = ((DateTimeFormatter) obj).format(date.toInstant().atZone(ZoneId.systemDefault()));
        str.getClass();
        return str;
    }
}
