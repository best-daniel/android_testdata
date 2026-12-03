package android.gov.nist.javax.sdp.parser;

import defpackage.a27;
import defpackage.bxe;
import java.text.ParseException;
import java.util.Hashtable;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes.dex */
public class ParserFactory {
    private static Class[] constructorArgs = {String.class};
    private static final String packageName = "android.gov.nist.javax.sdp.parser";
    private static Hashtable parserTable;

    static {
        Hashtable hashtable = new Hashtable();
        parserTable = hashtable;
        hashtable.put("a", getParser("AttributeFieldParser"));
        parserTable.put("b", getParser("BandwidthFieldParser"));
        parserTable.put("c", getParser("ConnectionFieldParser"));
        parserTable.put("e", getParser("EmailFieldParser"));
        parserTable.put("i", getParser("InformationFieldParser"));
        parserTable.put("k", getParser("KeyFieldParser"));
        parserTable.put("m", getParser("MediaFieldParser"));
        parserTable.put("o", getParser("OriginFieldParser"));
        parserTable.put("p", getParser("PhoneFieldParser"));
        parserTable.put("v", getParser("ProtoVersionFieldParser"));
        parserTable.put("r", getParser("RepeatFieldParser"));
        parserTable.put("s", getParser("SessionNameFieldParser"));
        parserTable.put("t", getParser("TimeFieldParser"));
        parserTable.put("u", getParser("URIFieldParser"));
        parserTable.put("z", getParser("ZoneFieldParser"));
    }

    public static SDPParser createParser(String str) throws ParseException {
        int i = a27.e;
        int iIndexOf = str.indexOf("=");
        String strSubstring = iIndexOf == -1 ? null : str.substring(0, iIndexOf);
        if (strSubstring == null) {
            return null;
        }
        Class cls = (Class) parserTable.get(strSubstring.toLowerCase());
        if (cls == null) {
            throw new ParseException("Could not find parser for ".concat(strSubstring), 0);
        }
        try {
            return (SDPParser) cls.getConstructor(constructorArgs).newInstance(str);
        } catch (Exception e) {
            bxe.h(e);
            throw null;
        }
    }

    private static Class getParser(String str) {
        try {
            return Class.forName("android.gov.nist.javax.sdp.parser." + str);
        } catch (ClassNotFoundException e) {
            System.out.println("Could not find class");
            e.printStackTrace();
            System.exit(0);
            return null;
        }
    }
}
