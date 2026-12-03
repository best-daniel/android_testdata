package defpackage;

import java.math.BigInteger;

/* JADX INFO: compiled from: r8-map-id-fa65f63e50ee3daadeef3309925aaa7e6aa7f049971ae2c668ea00b5e610c691 */
/* JADX INFO: loaded from: classes2.dex */
public final class a4a extends e3d {
    public final /* synthetic */ int b;

    @Override // defpackage.e3d
    public final c3d a() {
        int i;
        int i2;
        switch (this.b) {
            case 0:
                BigInteger bigIntegerValueOf = BigInteger.valueOf(1L);
                BigInteger bigIntegerB = b4a.b("02F40E7E2221F295DE297117B7F3D62F5C6A97FFCB8CEFF1CD6BA8CE4A9A18AD84FFABBD8EFA59332BE7AD6756A66E294AFD185A78FF12AA520E4DE739BACA0C7FFEFF7F2955727A");
                byte[] bArrA = ym5.a("2AA058F73A0E33AB486B0F610410C53A7F132310");
                BigInteger bigIntegerB2 = b4a.b("03FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFE661CE18FF55987308059B186823851EC7DD9CA1161DE93D5174D66E8382E9BB2FE84E47");
                BigInteger bigIntegerValueOf2 = BigInteger.valueOf(2L);
                lg4 lg4Var = new lg4(571, 2, 5, 10, bigIntegerValueOf, bigIntegerB, bigIntegerB2, bigIntegerValueOf2);
                return new c3d(lg4Var, new a3d(lg4Var, ym5.a("040303001D34B856296C16C0D40D3CD7750A93D1D2955FA80AA5F40FC8DB7B2ABDBDE53950F4C0D293CDD711A35B67FB1499AE60038614F1394ABFA3B4C850D927E1E7769C8EEC2D19037BF27342DA639B6DCCFFFEB73D69D78C6C27A6009CBBCA1980F8533921E8A684423E43BAB08A576291AF8F461BB2A8B3531D2F0485C19B16E2F1516E23DD3C1A4827AF1B8AC15B")), bigIntegerB2, bigIntegerValueOf2, bArrA);
            case 1:
                BigInteger bigIntegerB3 = b4a.b("FFFFFFFDFFFFFFFFFFFFFFFFFFFFFFFF");
                BigInteger bigIntegerB4 = b4a.b("FFFFFFFDFFFFFFFFFFFFFFFFFFFFFFFC");
                BigInteger bigIntegerB5 = b4a.b("E87579C11079F43DD824993C2CEE5ED3");
                byte[] bArrA2 = ym5.a("000E0D4D696E6768756151750CC03A4473D03679");
                BigInteger bigIntegerB6 = b4a.b("FFFFFFFE0000000075A30D1B9038A115");
                BigInteger bigIntegerValueOf3 = BigInteger.valueOf(1L);
                ng4 ng4Var = new ng4(bigIntegerB3, bigIntegerB4, bigIntegerB5, bigIntegerB6, bigIntegerValueOf3);
                return new c3d(ng4Var, new a3d(ng4Var, ym5.a("04161FF7528B899B2D0C28607CA52C5B86CF5AC8395BAFEB13C02DA292DDED7A83")), bigIntegerB6, bigIntegerValueOf3, bArrA2);
            case 2:
                BigInteger bigIntegerB7 = b4a.b("FFFFFFFDFFFFFFFFFFFFFFFFFFFFFFFF");
                BigInteger bigIntegerB8 = b4a.b("D6031998D1B3BBFEBF59CC9BBFF9AEE1");
                BigInteger bigIntegerB9 = b4a.b("5EEEFCA380D02919DC2C6558BB6D8A5D");
                byte[] bArrA3 = ym5.a("004D696E67687561517512D8F03431FCE63B88F4");
                BigInteger bigIntegerB10 = b4a.b("3FFFFFFF7FFFFFFFBE0024720613B5A3");
                BigInteger bigIntegerValueOf4 = BigInteger.valueOf(4L);
                ng4 ng4Var2 = new ng4(bigIntegerB7, bigIntegerB8, bigIntegerB9, bigIntegerB10, bigIntegerValueOf4);
                return new c3d(ng4Var2, new a3d(ng4Var2, ym5.a("047B6AA5D85E572983E6FB32A7CDEBC14027B6916A894D3AEE7106FE805FC34B44")), bigIntegerB10, bigIntegerValueOf4, bArrA3);
            case 3:
                BigInteger bigIntegerB11 = b4a.b("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFAC73");
                BigInteger bigInteger = eg4.a;
                BigInteger bigIntegerValueOf5 = BigInteger.valueOf(7L);
                BigInteger bigIntegerB12 = b4a.b("0100000000000000000001B8FA16DFAB9ACA16B6B3");
                BigInteger bigIntegerValueOf6 = BigInteger.valueOf(1L);
                BigInteger bigInteger2 = new BigInteger("9ba48cba5ebcb9b6bd33b92830b2a2e0e192f10a", 16);
                new BigInteger("c39c6c3b3a36d7701b9c71a1f5804ae5d0003f4", 16);
                BigInteger[] bigIntegerArr = {new BigInteger("9162fbe73984472a0a9e", 16), new BigInteger("-96341f1138933bc2f505", 16)};
                BigInteger[] bigIntegerArr2 = {new BigInteger("127971af8721782ecffa3", 16), new BigInteger("9162fbe73984472a0a9e", 16)};
                new BigInteger("9162fbe73984472a0a9d0590", 16);
                new BigInteger("96341f1138933bc2f503fd44", 16);
                pmc.a(bigIntegerArr, "v1");
                pmc.a(bigIntegerArr2, "v2");
                hg4 ng4Var3 = new ng4(bigIntegerB11, bigInteger, bigIntegerValueOf5, bigIntegerB12, bigIntegerValueOf6);
                synchronized (ng4Var3) {
                    i = ng4Var3.f;
                }
                ng4Var3.f(bigInteger2);
                if (!ng4Var3.j(i)) {
                    oq3.j("unsupported coordinate system");
                    return null;
                }
                hg4 hg4VarA = ng4Var3.a();
                if (hg4VarA == ng4Var3) {
                    oq3.j("implementation returned current curve");
                    return null;
                }
                synchronized (hg4VarA) {
                    hg4VarA.f = i;
                    break;
                }
                return new c3d(hg4VarA, new a3d(hg4VarA, ym5.a("043B4C382CE37AA192A4019E763036F4F5DD4D7EBB938CF935318FDCED6BC28286531733C3F03C4FEE")), bigIntegerB12, bigIntegerValueOf6, null);
            case 4:
                BigInteger bigIntegerB13 = b4a.b("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF7FFFFFFF");
                BigInteger bigIntegerB14 = b4a.b("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFF7FFFFFFC");
                BigInteger bigIntegerB15 = b4a.b("1C97BEFC54BD7A8B65ACF89F81D4D4ADC565FA45");
                byte[] bArrA4 = ym5.a("1053CDE42C14D696E67687561517533BF3F83345");
                BigInteger bigIntegerB16 = b4a.b("0100000000000000000001F4C8F927AED3CA752257");
                BigInteger bigIntegerValueOf7 = BigInteger.valueOf(1L);
                ng4 ng4Var4 = new ng4(bigIntegerB13, bigIntegerB14, bigIntegerB15, bigIntegerB16, bigIntegerValueOf7);
                return new c3d(ng4Var4, new a3d(ng4Var4, ym5.a("044A96B5688EF573284664698968C38BB913CBFC8223A628553168947D59DCC912042351377AC5FB32")), bigIntegerB16, bigIntegerValueOf7, bArrA4);
            case 5:
                BigInteger bigIntegerB17 = b4a.b("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFAC73");
                BigInteger bigIntegerB18 = b4a.b("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFAC70");
                BigInteger bigIntegerB19 = b4a.b("B4E134D3FB59EB8BAB57274904664D5AF50388BA");
                byte[] bArrA5 = ym5.a("B99B99B099B323E02709A4D696E6768756151751");
                BigInteger bigIntegerB20 = b4a.b("0100000000000000000000351EE786A818F3A1A16B");
                BigInteger bigIntegerValueOf8 = BigInteger.valueOf(1L);
                ng4 ng4Var5 = new ng4(bigIntegerB17, bigIntegerB18, bigIntegerB19, bigIntegerB20, bigIntegerValueOf8);
                return new c3d(ng4Var5, new a3d(ng4Var5, ym5.a("0452DCB034293A117E1F4FF11B30F7199D3144CE6DFEAFFEF2E331F296E071FA0DF9982CFEA7D43F2E")), bigIntegerB20, bigIntegerValueOf8, bArrA5);
            case 6:
                BigInteger bigIntegerB21 = b4a.b("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFEE37");
                BigInteger bigInteger3 = eg4.a;
                BigInteger bigIntegerValueOf9 = BigInteger.valueOf(3L);
                BigInteger bigIntegerB22 = b4a.b("FFFFFFFFFFFFFFFFFFFFFFFE26F2FC170F69466A74DEFD8D");
                BigInteger bigIntegerValueOf10 = BigInteger.valueOf(1L);
                BigInteger bigInteger4 = new BigInteger("bb85691939b869c1d087f601554b96b80cb4f55b35f433c2", 16);
                new BigInteger("3d84f26c12238d7b4f3d516613c1759033b1a5800175d0b1", 16);
                BigInteger[] bigIntegerArr3 = {new BigInteger("71169be7330b3038edb025f1", 16), new BigInteger("-b3fb3400dec5c4adceb8655c", 16)};
                BigInteger[] bigIntegerArr4 = {new BigInteger("12511cfe811d0f4e6bc688b4d", 16), new BigInteger("71169be7330b3038edb025f1", 16)};
                new BigInteger("71169be7330b3038edb025f1d0f9", 16);
                new BigInteger("b3fb3400dec5c4adceb8655d4c94", 16);
                pmc.a(bigIntegerArr3, "v1");
                pmc.a(bigIntegerArr4, "v2");
                hg4 ng4Var6 = new ng4(bigIntegerB21, bigInteger3, bigIntegerValueOf9, bigIntegerB22, bigIntegerValueOf10);
                synchronized (ng4Var6) {
                    i2 = ng4Var6.f;
                }
                ng4Var6.f(bigInteger4);
                if (!ng4Var6.j(i2)) {
                    oq3.j("unsupported coordinate system");
                    return null;
                }
                hg4 hg4VarA2 = ng4Var6.a();
                if (hg4VarA2 == ng4Var6) {
                    oq3.j("implementation returned current curve");
                    return null;
                }
                synchronized (hg4VarA2) {
                    hg4VarA2.f = i2;
                    break;
                }
                return new c3d(hg4VarA2, new a3d(hg4VarA2, ym5.a("04DB4FF10EC057E9AE26B07D0280B7F4341DA5D1B1EAE06C7D9B2F2F6D9C5628A7844163D015BE86344082AA88D95E2F9D")), bigIntegerB22, bigIntegerValueOf10, null);
            case 7:
                BigInteger bigIntegerB23 = b4a.b("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFF");
                BigInteger bigIntegerB24 = b4a.b("FFFFFFFFFFFFFFFFFFFFFFFFFFFFFFFEFFFFFFFFFFFFFFFC");
                BigInteger bigIntegerB25 = b4a.b("64210519E59C80E70FA7E9AB72243049FEB8DEECC146B9B1");
                byte[] bArrA6 = ym5.a("3045AE6FC8422F64ED579528D38120EAE12196D5");
                BigInteger bigIntegerB26 = b4a.b("FFFFFFFFFFFFFFFFFFFFFFFF99DEF836146BC9B1B4D22831");
                BigInteger bigIntegerValueOf11 = BigInteger.valueOf(1L);
                ng4 ng4Var7 = new ng4(bigIntegerB23, bigIntegerB24, bigIntegerB25, bigIntegerB26, bigIntegerValueOf11);
                return new c3d(ng4Var7, new a3d(ng4Var7, ym5.a("04188DA80EB03090F67CBF20EB43A18800F4FF0AFD82FF101207192B95FFC8DA78631011ED6B24CDD573F977A11E794811")), bigIntegerB26, bigIntegerValueOf11, bArrA6);
            case 8:
                BigInteger bigInteger5 = new BigInteger("D35E472036BC4FB7E13C785ED201E065F98FCFA5B68F12A32D482EC7EE8658E98691555B44C59311", 16);
                BigInteger bigInteger6 = new BigInteger("01", 16);
                ng4 ng4Var8 = new ng4(new BigInteger("D35E472036BC4FB7E13C785ED201E065F98FCFA6F6F40DEF4F92B9EC7893EC28FCD412B1F1B32E27", 16), new BigInteger("D35E472036BC4FB7E13C785ED201E065F98FCFA6F6F40DEF4F92B9EC7893EC28FCD412B1F1B32E24", 16), new BigInteger("A7F561E038EB1ED560B3D147DB782013064C19F27ED27C6780AAF77FB8A547CEB5B4FEF422340353", 16), bigInteger5, bigInteger6);
                return new c3d(ng4Var8, new a3d(ng4Var8, ym5.a("04925BE9FB01AFC6FB4D3E7D4990010F813408AB106C4F09CB7EE07868CC136FFF3357F624A21BED5263BA3A7A27483EBF6671DBEF7ABB30EBEE084E58A0B077AD42A5A0989D1EE71B1B9BC0455FB0D2C3")), bigInteger5, bigInteger6, null);
            case 9:
                BigInteger bigInteger7 = new BigInteger("8CB91E82A3386D280F5D6F7E50E641DF152F7109ED5456B31F166E6CAC0425A7CF3AB6AF6B7FC3103B883202E9046565", 16);
                BigInteger bigInteger8 = new BigInteger("01", 16);
                ng4 ng4Var9 = new ng4(new BigInteger("8CB91E82A3386D280F5D6F7E50E641DF152F7109ED5456B412B1DA197FB71123ACD3A729901D1A71874700133107EC53", 16), new BigInteger("7BC382C63D8C150C3C72080ACE05AFA0C2BEA28E4FB22787139165EFBA91F90F8AA5814A503AD4EB04A8C7DD22CE2826", 16), new BigInteger("4A8C7DD22CE28268B39B55416F0447C2FB77DE107DCD2A62E880EA53EEB62D57CB4390295DBC9943AB78696FA504C11", 16), bigInteger7, bigInteger8);
                return new c3d(ng4Var9, new a3d(ng4Var9, ym5.a("041D1C64F068CF45FFA2A63A81B7C13F6B8847A3E77EF14FE3DB7FCAFE0CBD10E8E826E03436D646AAEF87B2E247D4AF1E8ABE1D7520F9C2A45CB1EB8E95CFD55262B70B29FEEC5864E19C054FF99129280E4646217791811142820341263C5315")), bigInteger7, bigInteger8, null);
            case 10:
                BigInteger bigInteger9 = new BigInteger("8CB91E82A3386D280F5D6F7E50E641DF152F7109ED5456B31F166E6CAC0425A7CF3AB6AF6B7FC3103B883202E9046565", 16);
                BigInteger bigInteger10 = new BigInteger("01", 16);
                ng4 ng4Var10 = new ng4(new BigInteger("8CB91E82A3386D280F5D6F7E50E641DF152F7109ED5456B412B1DA197FB71123ACD3A729901D1A71874700133107EC53", 16), new BigInteger("8CB91E82A3386D280F5D6F7E50E641DF152F7109ED5456B412B1DA197FB71123ACD3A729901D1A71874700133107EC50", 16), new BigInteger("7F519EADA7BDA81BD826DBA647910F8C4B9346ED8CCDC64E4B1ABD11756DCE1D2074AA263B88805CED70355A33B471EE", 16), bigInteger9, bigInteger10);
                return new c3d(ng4Var10, new a3d(ng4Var10, ym5.a("0418DE98B02DB9A306F2AFCD7235F72A819B80AB12EBD653172476FECD462AABFFC4FF191B946A5F54D8D0AA2F418808CC25AB056962D30651A114AFD2755AD336747F93475B7A1FCA3B88F2B6A208CCFE469408584DC2B2912675BF5B9E582928")), bigInteger9, bigInteger10, null);
            case 11:
                BigInteger bigInteger11 = new BigInteger("AADD9DB8DBE9C48B3FD4E6AE33C9FC07CB308DB3B3C9D20ED6639CCA70330870553E5C414CA92619418661197FAC10471DB1D381085DDADDB58796829CA90069", 16);
                BigInteger bigInteger12 = new BigInteger("01", 16);
                ng4 ng4Var11 = new ng4(new BigInteger("AADD9DB8DBE9C48B3FD4E6AE33C9FC07CB308DB3B3C9D20ED6639CCA703308717D4D9B009BC66842AECDA12AE6A380E62881FF2F2D82C68528AA6056583A48F3", 16), new BigInteger("7830A3318B603B89E2327145AC234CC594CBDD8D3DF91610A83441CAEA9863BC2DED5D5AA8253AA10A2EF1C98B9AC8B57F1117A72BF2C7B9E7C1AC4D77FC94CA", 16), new BigInteger("3DF91610A83441CAEA9863BC2DED5D5AA8253AA10A2EF1C98B9AC8B57F1117A72BF2C7B9E7C1AC4D77FC94CADC083E67984050B75EBAE5DD2809BD638016F723", 16), bigInteger11, bigInteger12);
                return new c3d(ng4Var11, new a3d(ng4Var11, ym5.a("0481AEE4BDD82ED9645A21322E9C4C6A9385ED9F70B5D916C1B43B62EEF4D0098EFF3B1F78E2D0D48D50D1687B93B97D5F7C6D5047406A5E688B352209BCB9F8227DDE385D566332ECC0EABFA9CF7822FDF209F70024A57B1AA000C55B881F8111B2DCDE494A5F485E5BCA4BD88A2763AED1CA2B2FA8F0540678CD1E0F3AD80892")), bigInteger11, bigInteger12, null);
            case 12:
                BigInteger bigInteger13 = new BigInteger("AADD9DB8DBE9C48B3FD4E6AE33C9FC07CB308DB3B3C9D20ED6639CCA70330870553E5C414CA92619418661197FAC10471DB1D381085DDADDB58796829CA90069", 16);
                BigInteger bigInteger14 = new BigInteger("01", 16);
                ng4 ng4Var12 = new ng4(new BigInteger("AADD9DB8DBE9C48B3FD4E6AE33C9FC07CB308DB3B3C9D20ED6639CCA703308717D4D9B009BC66842AECDA12AE6A380E62881FF2F2D82C68528AA6056583A48F3", 16), new BigInteger("AADD9DB8DBE9C48B3FD4E6AE33C9FC07CB308DB3B3C9D20ED6639CCA703308717D4D9B009BC66842AECDA12AE6A380E62881FF2F2D82C68528AA6056583A48F0", 16), new BigInteger("7CBBBCF9441CFAB76E1890E46884EAE321F70C0BCB4981527897504BEC3E36A62BCDFA2304976540F6450085F2DAE145C22553B465763689180EA2571867423E", 16), bigInteger13, bigInteger14);
                return new c3d(ng4Var12, new a3d(ng4Var12, ym5.a("04640ECE5C12788717B9C1BA06CBC2A6FEBA85842458C56DDE9DB1758D39C0313D82BA51735CDB3EA499AA77A7D6943A64F7A3F25FE26F06B51BAA2696FA9035DA5B534BD595F5AF0FA2C892376C84ACE1BB4E3019B71634C01131159CAE03CEE9D9932184BEEF216BD71DF2DADF86A627306ECFF96DBB8BACE198B61E00F8B332")), bigInteger13, bigInteger14, null);
            case 13:
                BigInteger bigInteger15 = new BigInteger("E95E4A5F737059DC60DF5991D45029409E60FC09", 16);
                BigInteger bigInteger16 = new BigInteger("01", 16);
                ng4 ng4Var13 = new ng4(new BigInteger("E95E4A5F737059DC60DFC7AD95B3D8139515620F", 16), new BigInteger("340E7BE2A280EB74E2BE61BADA745D97E8F7C300", 16), new BigInteger("1E589A8595423412134FAA2DBDEC95C8D8675E58", 16), bigInteger15, bigInteger16);
                return new c3d(ng4Var13, new a3d(ng4Var13, ym5.a("04BED5AF16EA3F6A4F62938C4631EB5AF7BDBCDBC31667CB477A1A8EC338F94741669C976316DA6321")), bigInteger15, bigInteger16, null);
            case 14:
                BigInteger bigInteger17 = new BigInteger("E95E4A5F737059DC60DF5991D45029409E60FC09", 16);
                BigInteger bigInteger18 = new BigInteger("01", 16);
                ng4 ng4Var14 = new ng4(new BigInteger("E95E4A5F737059DC60DFC7AD95B3D8139515620F", 16), new BigInteger("E95E4A5F737059DC60DFC7AD95B3D8139515620C", 16), new BigInteger("7A556B6DAE535B7B51ED2C4D7DAA7A0B5C55F380", 16), bigInteger17, bigInteger18);
                return new c3d(ng4Var14, new a3d(ng4Var14, ym5.a("04B199B13B9B34EFC1397E64BAEB05ACC265FF2378ADD6718B7C7C1961F0991B842443772152C9E0AD")), bigInteger17, bigInteger18, null);
            case 15:
                BigInteger bigInteger19 = new BigInteger("C302F41D932A36CDA7A3462F9E9E916B5BE8F1029AC4ACC1", 16);
                BigInteger bigInteger20 = new BigInteger("01", 16);
                ng4 ng4Var15 = new ng4(new BigInteger("C302F41D932A36CDA7A3463093D18DB78FCE476DE1A86297", 16), new BigInteger("6A91174076B1E0E19C39C031FE8685C1CAE040E5C69A28EF", 16), new BigInteger("469A28EF7C28CCA3DC721D044F4496BCCA7EF4146FBF25C9", 16), bigInteger19, bigInteger20);
                return new c3d(ng4Var15, new a3d(ng4Var15, ym5.a("04C0A0647EAAB6A48753B033C56CB0F0900A2F5C4853375FD614B690866ABD5BB88B5F4828C1490002E6773FA2FA299B8F")), bigInteger19, bigInteger20, null);
            case 16:
                BigInteger bigInteger21 = new BigInteger("C302F41D932A36CDA7A3462F9E9E916B5BE8F1029AC4ACC1", 16);
                BigInteger bigInteger22 = new BigInteger("01", 16);
                ng4 ng4Var16 = new ng4(new BigInteger("C302F41D932A36CDA7A3463093D18DB78FCE476DE1A86297", 16), new BigInteger("C302F41D932A36CDA7A3463093D18DB78FCE476DE1A86294", 16), new BigInteger("13D56FFAEC78681E68F9DEB43B35BEC2FB68542E27897B79", 16), bigInteger21, bigInteger22);
                return new c3d(ng4Var16, new a3d(ng4Var16, ym5.a("043AE9E58C82F63C30282E1FE7BBF43FA72C446AF6F4618129097E2C5667C2223A902AB5CA449D0084B7E5B3DE7CCC01C9")), bigInteger21, bigInteger22, null);
            case 17:
                BigInteger bigInteger23 = new BigInteger("D7C134AA264366862A18302575D0FB98D116BC4B6DDEBCA3A5A7939F", 16);
                BigInteger bigInteger24 = new BigInteger("01", 16);
                ng4 ng4Var17 = new ng4(new BigInteger("D7C134AA264366862A18302575D1D787B09F075797DA89F57EC8C0FF", 16), new BigInteger("68A5E62CA9CE6C1C299803A6C1530B514E182AD8B0042A59CAD29F43", 16), new BigInteger("2580F63CCFE44138870713B1A92369E33E2135D266DBB372386C400B", 16), bigInteger23, bigInteger24);
                return new c3d(ng4Var17, new a3d(ng4Var17, ym5.a("040D9029AD2C7E5CF4340823B2A87DC68C9E4CE3174C1E6EFDEE12C07D58AA56F772C0726F24C6B89E4ECDAC24354B9E99CAA3F6D3761402CD")), bigInteger23, bigInteger24, null);
            case 18:
                BigInteger bigInteger25 = new BigInteger("D7C134AA264366862A18302575D0FB98D116BC4B6DDEBCA3A5A7939F", 16);
                BigInteger bigInteger26 = new BigInteger("01", 16);
                ng4 ng4Var18 = new ng4(new BigInteger("D7C134AA264366862A18302575D1D787B09F075797DA89F57EC8C0FF", 16), new BigInteger("D7C134AA264366862A18302575D1D787B09F075797DA89F57EC8C0FC", 16), new BigInteger("4B337D934104CD7BEF271BF60CED1ED20DA14C08B3BB64F18A60888D", 16), bigInteger25, bigInteger26);
                return new c3d(ng4Var18, new a3d(ng4Var18, ym5.a("046AB1E344CE25FF3896424E7FFE14762ECB49F8928AC0C76029B4D5800374E9F5143E568CD23F3F4D7C0D4B1E41C8CC0D1C6ABD5F1A46DB4C")), bigInteger25, bigInteger26, null);
            case 19:
                BigInteger bigInteger27 = new BigInteger("A9FB57DBA1EEA9BC3E660A909D838D718C397AA3B561A6F7901E0E82974856A7", 16);
                BigInteger bigInteger28 = new BigInteger("01", 16);
                ng4 ng4Var19 = new ng4(new BigInteger("A9FB57DBA1EEA9BC3E660A909D838D726E3BF623D52620282013481D1F6E5377", 16), new BigInteger("7D5A0975FC2C3057EEF67530417AFFE7FB8055C126DC5C6CE94A4B44F330B5D9", 16), new BigInteger("26DC5C6CE94A4B44F330B5D9BBD77CBF958416295CF7E1CE6BCCDC18FF8C07B6", 16), bigInteger27, bigInteger28);
                return new c3d(ng4Var19, new a3d(ng4Var19, ym5.a("048BD2AEB9CB7E57CB2C4B482FFC81B7AFB9DE27E1E3BD23C23A4453BD9ACE3262547EF835C3DAC4FD97F8461A14611DC9C27745132DED8E545C1D54C72F046997")), bigInteger27, bigInteger28, null);
            case 20:
                BigInteger bigInteger29 = new BigInteger("A9FB57DBA1EEA9BC3E660A909D838D718C397AA3B561A6F7901E0E82974856A7", 16);
                BigInteger bigInteger30 = new BigInteger("01", 16);
                ng4 ng4Var20 = new ng4(new BigInteger("A9FB57DBA1EEA9BC3E660A909D838D726E3BF623D52620282013481D1F6E5377", 16), new BigInteger("A9FB57DBA1EEA9BC3E660A909D838D726E3BF623D52620282013481D1F6E5374", 16), new BigInteger("662C61C430D84EA4FE66A7733D0B76B7BF93EBC4AF2F49256AE58101FEE92B04", 16), bigInteger29, bigInteger30);
                return new c3d(ng4Var20, new a3d(ng4Var20, ym5.a("04A3E8EB3CC1CFE7B7732213B23A656149AFA142C47AAFBC2B79A191562E1305F42D996C823439C56D7F7B22E14644417E69BCB6DE39D027001DABE8F35B25C9BE")), bigInteger29, bigInteger30, null);
            case 21:
                BigInteger bigInteger31 = new BigInteger("D35E472036BC4FB7E13C785ED201E065F98FCFA5B68F12A32D482EC7EE8658E98691555B44C59311", 16);
                BigInteger bigInteger32 = new BigInteger("01", 16);
                ng4 ng4Var21 = new ng4(new BigInteger("D35E472036BC4FB7E13C785ED201E065F98FCFA6F6F40DEF4F92B9EC7893EC28FCD412B1F1B32E27", 16), new BigInteger("3EE30B568FBAB0F883CCEBD46D3F3BB8A2A73513F5EB79DA66190EB085FFA9F492F375A97D860EB4", 16), new BigInteger("520883949DFDBC42D3AD198640688A6FE13F41349554B49ACC31DCCD884539816F5EB4AC8FB1F1A6", 16), bigInteger31, bigInteger32);
                return new c3d(ng4Var21, new a3d(ng4Var21, ym5.a("0443BD7E9AFB53D8B85289BCC48EE5BFE6F20137D10A087EB6E7871E2A10A599C710AF8D0D39E2061114FDD05545EC1CC8AB4093247F77275E0743FFED117182EAA9C77877AAAC6AC7D35245D1692E8EE1")), bigInteger31, bigInteger32, null);
            case hc7.REQUEST_RESPONSE_FIELD_NUMBER /* 22 */:
                BigInteger bigInteger33 = new BigInteger("03FFFFFFFFFFFFFFFFFFFE1AEE140F110AFF961309", 16);
                BigInteger bigIntegerValueOf12 = BigInteger.valueOf(2L);
                lg4 lg4Var2 = new lg4(163, 1, 2, 8, new BigInteger("07A526C63D3E25A256A007699F5447E32AE456B50E", 16), new BigInteger("03F7061798EB99E238FD6F1BF95B48FEEB4854252B", 16), bigInteger33, bigIntegerValueOf12);
                return new c3d(lg4Var2, new a3d(lg4Var2, ym5.a("0202F9F87B7C574D0BDECF8A22E6524775F98CDEBDCB")), bigInteger33, bigIntegerValueOf12, null);
            case hc7.TRACK_SUBSCRIBED_FIELD_NUMBER /* 23 */:
                BigInteger bigInteger34 = new BigInteger("ffffffffffffffffffffffff99def836146bc9b1b4d22831", 16);
                BigInteger bigIntegerValueOf13 = BigInteger.valueOf(1L);
                ng4 ng4Var22 = new ng4(new BigInteger("6277101735386680763835789423207666416083908700390324961279"), new BigInteger("fffffffffffffffffffffffffffffffefffffffffffffffc", 16), new BigInteger("64210519e59c80e70fa7e9ab72243049feb8deecc146b9b1", 16), bigInteger34, bigIntegerValueOf13);
                return new c3d(ng4Var22, new a3d(ng4Var22, ym5.a("03188da80eb03090f67cbf20eb43a18800f4ff0afd82ff1012")), bigInteger34, bigIntegerValueOf13, ym5.a("3045AE6FC8422f64ED579528D38120EAE12196D5"));
            case hc7.ROOM_MOVED_FIELD_NUMBER /* 24 */:
                BigInteger bigInteger35 = new BigInteger("010092537397ECA4F6145799D62B0A19CE06FE26AD", 16);
                BigInteger bigIntegerValueOf14 = BigInteger.valueOf(65390L);
                lg4 lg4Var3 = new lg4(176, 1, 2, 43, new BigInteger("00E4E6DB2995065C407D9D39B8D0967B96704BA8E9C90B", 16), new BigInteger("005DDA470ABE6414DE8EC133AE28E9BBD7FCEC0AE0FFF2", 16), bigInteger35, bigIntegerValueOf14);
                return new c3d(lg4Var3, new a3d(lg4Var3, ym5.a("038D16C2866798B600F9F08BB4A8E860F3298CE04A5798")), bigInteger35, bigIntegerValueOf14, null);
            case hc7.MEDIA_SECTIONS_REQUIREMENT_FIELD_NUMBER /* 25 */:
                BigInteger bigInteger36 = new BigInteger("40000000000000000000000004A20E90C39067C893BBB9A5", 16);
                BigInteger bigIntegerValueOf15 = BigInteger.valueOf(2L);
                lg4 lg4Var4 = new lg4(191, 9, new BigInteger("2866537B676752636A68F56554E12640276B649EF7526267", 16), new BigInteger("2E45EF571F00786F67B0081B9495A3D95462F5DE0AA185EC", 16), bigInteger36, bigIntegerValueOf15);
                return new c3d(lg4Var4, new a3d(lg4Var4, ym5.a("0236B3DAF8A23206F9C4F299D7B21A9C369137F2C84AE1AA0D")), bigInteger36, bigIntegerValueOf15, ym5.a("4E13CA542744D696E67687561517552F279A8C84"));
            case hc7.SUBSCRIBED_AUDIO_CODEC_UPDATE_FIELD_NUMBER /* 26 */:
                BigInteger bigInteger37 = new BigInteger("20000000000000000000000050508CB89F652824E06B8173", 16);
                BigInteger bigIntegerValueOf16 = BigInteger.valueOf(4L);
                lg4 lg4Var5 = new lg4(191, 9, new BigInteger("401028774D7777C7B7666D1366EA432071274F89FF01E718", 16), new BigInteger("0620048D28BCBD03B6249C99182B7C8CD19700C362C46A01", 16), bigInteger37, bigIntegerValueOf16);
                return new c3d(lg4Var5, new a3d(lg4Var5, ym5.a("023809B2B7CC1B28CC5A87926AAD83FD28789E81E2C9E3BF10")), bigInteger37, bigIntegerValueOf16, null);
            case hc7.PUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 27 */:
                BigInteger bigInteger38 = new BigInteger("155555555555555555555555610C0B196812BFB6288A3EA3", 16);
                BigInteger bigIntegerValueOf17 = BigInteger.valueOf(6L);
                lg4 lg4Var6 = new lg4(191, 9, new BigInteger("6C01074756099122221056911C77D77E77A777E7E7E77FCB", 16), new BigInteger("71FE1AF926CF847989EFEF8DB459F66394D90F32AD3F15E8", 16), bigInteger38, bigIntegerValueOf17);
                return new c3d(lg4Var6, new a3d(lg4Var6, ym5.a("03375D4CE24FDE434489DE8746E71786015009E66E38A926DD")), bigInteger38, bigIntegerValueOf17, null);
            case hc7.UNPUBLISH_DATA_TRACK_RESPONSE_FIELD_NUMBER /* 28 */:
                BigInteger bigInteger39 = new BigInteger("0101BAF95C9723C57B6C21DA2EFF2D5ED588BDD5717E212F9D", 16);
                BigInteger bigIntegerValueOf18 = BigInteger.valueOf(65096L);
                lg4 lg4Var7 = new lg4(208, 1, 2, 83, new BigInteger("0", 16), new BigInteger("00C8619ED45A62E6212E1160349E2BFA844439FAFC2A3FD1638F9E", 16), bigInteger39, bigIntegerValueOf18);
                return new c3d(lg4Var7, new a3d(lg4Var7, ym5.a("0289FDFBE4ABE193DF9559ECF07AC0CE78554E2784EB8C1ED1A57A")), bigInteger39, bigIntegerValueOf18, null);
            default:
                BigInteger bigInteger40 = new BigInteger("2000000000000000000000000000000F4D42FFE1492A4993F1CAD666E447", 16);
                BigInteger bigIntegerValueOf19 = BigInteger.valueOf(4L);
                lg4 lg4Var8 = new lg4(239, 36, new BigInteger("32010857077C5431123A46B808906756F543423E8D27877578125778AC76", 16), new BigInteger("790408F2EEDAF392B012EDEFB3392F30F4327C0CA3F31FC383C422AA8C16", 16), bigInteger40, bigIntegerValueOf19);
                return new c3d(lg4Var8, new a3d(lg4Var8, ym5.a("0257927098FA932E7C0A96D3FD5B706EF7E5F5C156E16B7E7C86038552E91D")), bigInteger40, bigIntegerValueOf19, null);
        }
    }
}
