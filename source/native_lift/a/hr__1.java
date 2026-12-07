package a;

import java.lang.reflect.*;
import java.lang.invoke.*;
import java.util.*;
import java.util.concurrent.*;
import java.util.function.*;
import java.io.*;

// Recovered native class a/hr  (readable: AirAnchor)
// module: Air Anchor
public class hr extends xC {

    private AQ h; // La/AQ;
    private bN g; // La/bN;
    private wX j; // La/wX;
    private boolean b; // Z
    private dp n; // La/dp;
    private static long a; // J
    private static String c; // Ljava/lang/String;
    private static long[] d; // [J
    private static ConcurrentMap f; // Ljava/util/concurrent/ConcurrentMap;
    private static Map k; // Ljava/util/Map;
    private static Object[] l; // [Ljava/lang/Object;
    private static String[] o; // [Ljava/lang/String;

    public hr() {
        // non-native constructor; body in original jar
    }

    // native EA: 0x46ef3a8ab420  (()V)
    // lift confidence: medium
    public void W() {
            long v12;
            long v16;
            long v20;
            long v24;
            int v26;
            long v32;
            long v37;
            long v38;
            long v44;
            long v46;
            long v53;
            long v62;
            long v69;
            long v71;
            long v77;
            long v79;
            long v81;
            long v88;
            long v96;
            long v99;
            long v108;
            long v110;
            long v116;
            long v121;

        if (self != 0) {
            super.W();
            self.j = 0;
            if (((int)(NativeSupport.raw(36908, v121))) == 0) {
                v44 = Object.lookup();
                return;
                v46 = new Class[3];
                v46[0] = MethodHandles.Lookup.class;
                v46[1] = String.class;
                v46[2] = MethodType.class;
                v53 = MethodType.methodType();
                return;
                v44.findStatic();
                v62 = new Class[2];
                v62[0] = Integer.TYPE;
                v62[1] = Long.TYPE;
                v69 = MethodType.methodType();
                v71 = new Object[3];
                v71[0] = v44;
                v71[1] = "c";
                v71[2] = v69;
                v121 = InternalUtil.invokeMethodHandle();
                v121 = InternalUtil.spreadOf();
                v77 = NewGlobalRef(v121);
                v121 = sub_46EF4360ED20(a1, 36908, v77);
            }
            v12 = new Object[2];
            v16 = Integer.valueOf();
            v12[0] = v16;
            v20 = Long.valueOf();
            v12[1] = v20;
            v24 = InternalUtil.invokeSpread();
            v26 = v24.intValue();
            self.b = v26;
            if (((int)(NativeSupport.raw(36910, v121))) == 0) {
                v79 = Object.lookup();
                return;
                v81 = new Class[3];
                v81[0] = MethodHandles.Lookup.class;
                v81[1] = String.class;
                v81[2] = MethodType.class;
                v88 = MethodType.methodType();
                return;
                v79.findStatic();
                v96 = new Class[3];
                v99 = env;
                NativeSupport.raw(a1, v96, 0, Object.class);
                v96[1] = Long.TYPE;
                v96[2] = Long.TYPE;
                v108 = MethodType.methodType();
                v110 = new Object[3];
                v110[0] = v79;
                v110[1] = "\u00cf";
                v110[2] = v108;
                v121 = InternalUtil.invokeMethodHandle();
                v121 = InternalUtil.spreadOf();
                v116 = NewGlobalRef(v121);
                v121 = sub_46EF4360ED20(a1, 36910, v116);
            }
            v32 = new Object[3];
            v32[0] = self.n;
            v37 = Long.valueOf();
            v32[1] = v37;
            v38 = Long.valueOf();
            v32[2] = v38;
            InternalUtil.invokeSpread();
        }
    }

    // native EA: 0x46ef3a8ac9a0  ((La/Y5;)V)
    // lift confidence: low
    public void P(Y5 arg0) {
            long v9;
            long v11;
            long v16;
            long v17;
            long v21;
            long v25;
            long v30;
            long v31;
            long v36;
            long v38;
            long v45;
            long v50;
            long v56;
            long v59;
            long v61;
            long v67;
            long v69;
            long v70;
            long v76;
            long v77;
            long v81;
            long v84;
            long v85;
            long v91;
            long v92;
            long v96;
            long v98;
            long v104;
            long v105;
            long v109;
            long v111;
            long v117;
            long v118;
            long v122;
            long v124;
            long v126;
            long v127;
            long v133;
            long v135;
            long v139;
            long v143;
            long v145;
            long v148;
            long v150;
            long v156;
            long v158;
            long v164;
            long v165;
            long v169;
            long v171;
            long v173;
            long v174;
            long v180;
            long v182;
            long v186;
            long v190;
            long v192;
            long v195;
            long v197;
            long v203;
            long v205;
            long v206;
            long v212;
            long v213;
            long v217;
            long v218;
            long v220;
            long v221;
            long v222;
            long v224;
            long v226;
            long v228;
            long v231;
            long v232;
            long v238;
            long v239;
            long v243;
            long v245;
            long v246;
            byte v247;
            long v249;
            long v251;
            long v258;
            long v266;
            long v275;
            long v277;
            long v283;
            long v285;
            long v286;
            long v293;
            long v295;
            long v301;
            long v303;
            long v304;
            long v309;
            long v313;
            long v315;
            long v321;
            long v323;
            long v326;
            long v330;
            long v332;
            long v338;
            long v339;
            long v344;
            long v346;
            long v349;
            long v350;
            long v352;
            long v354;
            long v359;
            long v360;
            long v364;
            long v366;
            long v368;
            long v375;
            long v380;
            long v389;
            long v391;
            long v397;
            long v401;
            long v403;
            long v404;
            long v407;
            long v414;
            long v419;
            long v425;
            long v428;
            long v430;
            long v436;
            long v438;
            long v444;
            long v448;
            long v450;
            long v457;
            long v462;
            long v468;
            long v472;
            long v474;
            long v480;
            long v482;
            long v484;
            long v490;
            long v495;
            long v501;
            long v504;
            long v506;
            long v512;
            long v514;
            long v517;
            long v519;
            long v520;
            long v523;
            long v527;
            long v529;
            long v535;
            long v537;
            long v543;
            long v546;
            long v548;
            long v554;
            long v556;
            long v558;
            long v560;
            long v562;
            long v564;
            long v566;
            long v572;
            long v573;
            long v578;
            long v580;
            long v581;
            long v583;
            long v585;
            long v587;
            long v590;
            long v593;
            long v598;
            long v599;
            long v603;
            long v605;
            long v607;
            long v614;
            long v619;
            long v628;
            long v630;
            long v636;
            long v638;
            long v642;
            long v643;
            long v645;
            long v649;
            long v651;
            long v654;
            long v656;
            long v657;
            long v663;
            long v665;
            long v666;
            long v672;
            long v673;
            long v675;
            long v677;
            long v679;
            long v681;
            long v682;
            long v684;
            long v686;
            long v688;
            long v691;
            long v693;
            long v699;
            long v701;
            long v702;
            long v704;
            long v708;
            long v710;
            long v713;
            long v715;
            long v716;
            long v722;
            long v724;
            long v730;
            long v731;
            long v732;
            long v736;
            long v742;
            long v744;
            long v745;
            long v748;
            long v752;
            long v754;
            long v760;
            long v761;
            long v766;
            long v768;
            long v771;
            long v773;
            long v779;
            long v780;
            long v782;
            long v785;
            long v787;
            long v788;
            long v795;
            long v797;
            long v800;
            long v804;
            long v810;
            long v813;
            long v815;
            long v821;
            long v823;
            long v829;
            long v830;
            long v835;
            long v836;
            long v838;
            long v840;
            long v841;
            long v847;
            long v850;
            long v852;
            long v858;
            long v863;
            long v871;
            long v873;
            long v879;
            long v881;
            long v886;
            long v887;
            long v891;
            long v893;
            long v897;
            long v899;
            long v906;
            long v911;
            long v920;
            long v922;
            long v928;
            long v930;
            long v935;
            long v936;
            long v940;
            long v941;
            long v942;
            long v946;
            long v948;
            long v949;
            long v951;
            long v953;
            long v955;
            long v958;
            long v960;
            long v963;
            long v967;
            long v968;
            long v970;
            long v974;
            long v976;
            long v979;
            long v981;
            long v982;
            long v988;
            long v990;
            long v991;
            long v993;
            long v997;
            long v998;
            long v1001;
            long v1005;
            long v1007;
            long v1009;
            long v1010;
            long v1012;
            long v1014;
            long v1016;
            long v1019;
            long v1023;
            long v1027;
            long v1028;
            long v1030;
            long v1034;
            long v1036;
            long v1039;
            long v1041;
            long v1042;
            long v1048;
            long v1050;
            long v1051;
            long v1057;
            long v1058;
            long v1062;
            long v1064;
            long v1066;
            long v1067;
            long v1069;
            long v1071;
            long v1073;
            long v1076;
            long v1078;
            long v1082;
            long v1083;
            long v1087;
            long v1089;
            long v1092;
            long v1094;
            long v1095;
            long v1101;
            long v1103;
            long v1109;
            long v1110;
            long v1114;
            long v1116;
            long v1118;
            long v1119;
            long v1125;
            long v1127;
            long v1133;
            long v1135;
            long v1142;
            long v1145;
            long v1147;
            long v1153;
            long v1155;
            long v1161;
            long v1162;
            long v1166;
            long v1168;
            long v1169;
            byte v1171;
            long v1174;
            long v1176;
            long v1177;
            long v1184;
            long v1186;
            long v1192;
            long v1193;
            long v1198;
            long v1200;
            long v1203;
            long v1205;
            long v1211;
            long v1213;
            long v1215;
            long v1221;
            long v1226;
            long v1234;
            long v1236;
            long v1242;
            long v1244;
            long v1249;
            long v1250;
            long v1254;
            long v1256;
            long v1258;
            long v1264;
            long v1269;
            long v1278;
            long v1280;
            long v1286;
            long v1288;
            long v1293;
            long v1294;
            long v1298;
            long v1302;
            long v1304;
            long v1310;
            long v1315;
            long v1324;
            long v1326;
            long v1332;
            long v1334;
            long v1339;
            long v1340;
            long v1343;
            long v1345;
            long v1347;
            long v1353;
            long v1361;
            long v1370;
            long v1372;
            long v1376;
            long v1378;
            long v1383;
            long v1384;
            long v1388;
            long v1391;
            long v1393;
            long v1394;
            long v1401;
            long v1403;
            long v1409;
            long v1412;
            long v1417;
            long v1419;
            long v1421;
            long v1427;
            long v1429;
            long v1433;
            long v1437;
            long v1441;
            long v1443;
            long v1444;
            long v1446;
            long v1448;
            long v1454;
            long v1455;
            long v1459;
            long v1461;
            long v1464;
            long v1466;
            long v1468;
            long v1474;
            long v1476;
            long v1482;
            long v1484;
            long v1490;
            long v1493;
            long v1495;
            long v1501;
            long v1504;
            long v1506;
            long v1513;
            long v1518;
            long v1527;
            long v1529;
            long v1535;
            long v1537;
            long v1542;
            long v1543;
            long v1547;
            long v1552;
            long v1554;
            long v1561;
            long v1570;
            long v1577;
            long v1579;
            long v1585;
            long v1587;
            long v1591;
            long v1595;
            long v1599;
            int v1601;
            long v1605;
            long v1607;
            long v1609;
            long v1616;
            long v1625;
            long v1632;
            long v1634;
            long v1640;
            long v1642;
            long v1646;
            long v1650;
            long v1654;
            int v1656;
            int v1657;
            long v1664;
            long v1666;
            long v1667;
            long v1674;
            long v1676;
            long v1680;
            long v1684;
            long v1686;
            long v1689;
            long v1691;
            long v1697;
            long v1699;
            long v1704;
            long v1705;
            long v1709;
            long v1711;
            long v1713;
            long v1720;
            long v1728;
            long v1729;
            long v1734;
            long v1737;
            long v1739;
            long v1745;
            long v1747;
            long v1752;
            long v1753;
            long v1757;
            long v1762;
            long v1764;
            long v1771;
            long v1776;
            long v1785;
            long v1787;
            long v1793;
            long v1795;
            long v1800;
            long v1801;
            long v1805;
            long v1809;
            long v1811;
            long v1818;
            long v1826;
            long v1836;
            long v1838;
            long v1844;
            long v1846;
            long v1851;
            long v1852;
            long v1856;
            long v1859;
            long v1861;
            long v1868;
            long v1877;
            long v1884;
            long v1886;
            long v1892;
            long v1894;
            long v1898;
            long v1902;
            long v1906;
            long v1909;
            long v1911;
            long v1912;
            long v1919;
            long v1921;
            long v1927;
            long v1930;
            long v1935;
            long v1937;
            long v1939;
            long v1945;
            long v1947;
            long v1951;
            long v1955;
            long v1962;
            long v1964;
            long v1965;
            long v1972;
            long v1974;
            long v1978;
            long v1983;
            long v1985;
            long v1988;
            long v1990;
            long v1996;
            long v1998;
            long v2003;
            long v2004;
            long v2008;
            long v2012;
            long v2014;
            long v2021;
            long v2030;
            long v2035;
            long v2037;
            long v2039;
            long v2045;
            long v2047;
            long v2051;
            long v2055;
            long v2059;
            long v2066;
            long v2068;
            long v2075;
            long v2083;
            long v2084;
            long v2089;
            long v2092;
            long v2094;
            long v2100;
            long v2102;
            long v2107;
            long v2108;
            long v2113;
            long v2115;
            long v2116;
            long v2118;
            long v2120;
            long v2121;
            long v2128;
            long v2130;
            long v2136;
            long v2138;
            long v2139;
            long v2144;
            long v2147;
            long v2149;
            long v2155;
            long v2157;
            long v2158;
            long v2163;
            long v2164;
            long v2168;
            long v2171;
            long v2176;
            long v2178;
            long v2179;
            long v2186;
            long v2188;
            long v2194;
            long v2196;
            long v2202;
            long v2205;
            long v2207;
            long v2213;
            long v2215;
            long v2216;
            long v2221;
            long v2222;
            long v2226;
            long v2229;
            long v2231;
            long v2238;
            long v2245;
            long v2246;
            long v2250;
            long v2255;
            long v2258;
            long v2260;
            long v2266;
            long v2268;
            long v2272;
            long v2278;
            long v2279;
            long v2283;
            long v2288;
            long v2290;
            long v2297;
            long v2305;
            long v2314;
            long v2316;
            long v2322;
            long v2324;
            long v2329;
            long v2330;
            long v2334;
            long v2337;
            long v2339;
            long v2340;
            long v2347;
            long v2349;
            long v2355;
            long v2358;
            long v2363;
            long v2365;
            long v2367;
            long v2373;
            long v2375;
            long v2379;
            long v2383;
            long v2387;
            long v2390;
            long v2392;
            long v2399;
            long v2408;
            long v2415;
            long v2417;
            long v2421;
            long v2423;
            long v2427;
            long v2431;
            long v2435;
            long v2437;
            long v2438;
            long v2439;
            long v2442;
            long v2443;
            long v2444;
            long v2445;
            long v2447;
            long v2449;
            long v2451;
            long v2453;
            long v2460;
            long v2465;
            long v2474;
            long v2476;
            long v2482;
            long v2484;
            long v2489;
            long v2490;
            long v2494;
            long v2498;
            long v2500;
            long v2507;
            long v2512;
            long v2521;
            long v2523;
            long v2529;
            long v2531;
            long v2536;
            long v2537;
            long v2541;
            long v2542;
            long v2544;
            long v2550;
            long v2551;
            long v2556;
            long v2558;
            long v2561;
            long v2563;
            long v2564;
            long v2571;
            long v2573;
            long v2579;
            long v2583;
            long v2585;
            long v2588;
            long v2590;
            long v2594;
            long v2596;
            long v2603;
            long v2611;
            long v2620;
            long v2622;
            long v2628;
            long v2630;
            long v2635;
            long v2636;
            long v2642;
            long v2644;
            long v2645;
            long v2652;
            long v2654;
            long v2660;
            long v2661;
            long v2666;
            long v2668;
            long v2671;
            long v2673;
            long v2679;
            long v2681;
            long v2684;
            long v2686;
            long v2693;
            long v2701;
            long v2707;
            long v2710;
            long v2712;
            long v2718;
            long v2720;
            long v2726;
            long v2727;
            long v2732;
            long v2733;
            long v2736;
            long v2738;
            long v2745;
            long v2750;
            long v2759;
            long v2761;
            long v2767;
            long v2769;
            long v2774;
            long v2775;
            long v2779;
            long v2782;
            long v2784;
            long v2791;
            long v2796;
            long v2805;
            long v2807;
            long v2813;
            long v2815;
            long v2820;
            long v2821;
            long v2825;
            long v2826;
            long v2828;
            long v2831;
            long v2834;
            long v2836;
            long v2837;
            long v2840;
            long v2844;
            long v2846;
            long v2851;
            long v2853;
            long v2860;
            long v2865;
            long v2874;
            long v2876;
            long v2882;
            long v2884;
            long v2889;
            long v2890;
            long v2894;
            long v2895;
            long v2898;
            long v2900;
            long v2907;
            long v2912;
            long v2921;
            long v2923;
            long v2929;
            long v2931;
            long v2936;
            long v2937;
            long v2941;
            long v2945;
            long v2951;
            long v2953;
            long v2954;
            long v2960;
            long v2961;
            long v2965;
            byte v2967;
            long v2974;
            long v2976;
            long v2983;
            long v2988;
            long v2997;
            long v2999;
            long v3005;
            long v3007;
            long v3012;
            long v3013;
            long v3017;
            long v3018;
            long v3020;
            long v3026;
            long v3027;
            long v3031;
            long v3032;
            long v3036;
            long v3037;
            long v3038;
            long v3042;
            long v3044;
            long v3047;
            long v3049;
            long v3050;
            long v3056;
            long v3058;
            long v3059;
            long v3064;
            long v3066;
            long v3068;
            long v3071;
            long v3073;
            long v3079;
            long v3080;
            long v3084;
            long v3088;
            long v3090;
            long v3091;
            long v3094;
            long v3098;
            long v3100;
            long v3106;
            long v3107;
            long v3112;
            long v3114;
            long v3117;
            long v3119;
            long v3125;
            long v3128;
            long v3130;
            long v3137;
            long v3142;
            long v3151;
            long v3153;
            long v3159;
            long v3161;
            long v3166;
            long v3167;
            long v3171;
            long v3173;
            long v3175;
            long v3182;
            long v3187;
            long v3195;
            long v3197;
            long v3203;
            long v3205;
            long v3210;
            long v3211;
            long v3215;
            long v3219;
            long v3225;
            byte v3227;
            long v3228;
            long v3231;
            long v3233;
            long v3240;
            long v3245;
            long v3254;
            long v3256;
            long v3262;
            long v3264;
            long v3269;
            long v3270;
            long v3274;
            long v3275;
            long v3277;
            long v3283;
            long v3284;
            long v3288;
            byte v3291;
            long v3293;
            long v3296;
            long v3311;
            long v3329;
            long v3330;
            long v3332;
            long v3335;
            long v3337;
            long v3345;
            long v3351;
            long v3366;
            long v3369;
            long v3375;
            long v3377;
            long v3381;
            long v3385;
            long v3389;
            long v3393;
            long v3395;
            long v3397;
            long v3404;
            long v3412;
            long v3421;
            long v3423;
            long v3427;
            long v3429;
            long v3434;
            long v3435;
            long v3444;
            long v3446;
            long v3453;
            long v3462;
            long v3469;
            long v3471;
            long v3477;
            long v3479;
            long v3483;
            long v3487;
            long v3491;
            long v3496;
            long v3500;
            long v3502;
            long v3503;
            long v3506;
            long v3510;
            long v3512;
            long v3518;
            long v3519;
            long v3524;
            long v3526;
            long v3529;
            long v3531;
            long v3537;
            long v3539;
            long v3542;
            long v3544;
            long v3551;
            long v3556;
            long v3565;
            long v3567;
            long v3573;
            long v3575;
            long v3580;
            long v3581;
            long v3585;
            long v3586;
            long v3588;
            long v3594;
            long v3595;
            long v3599;
            long v3601;
            long v3608;
            long v3610;
            long v3613;
            long v3616;
            long v3617;
            long v3619;
            long v3621;
            long v3623;
            long v3628;
            long v3630;
            long v3632;
            long v3634;
            long v3643;
            long v3646;
            long v3649;
            long v3651;
            long v3655;
            long v3660;
            long v3666;
            long v3669;
            long v3702;
            long v3703;
            long v3704;
            long v3705;
            long v3706;
            long v3708;
            long v3709;
            long v3710;
            long v3712;
            long v3714;
            long v3715;
            int v3718;
            long v3719;
            long v3725;
            long v3726;
            long v3727;
            long v3728;

        if (hr.class == 0) {
            // goto LABEL_4;
        }
        if (hr.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v9 = hr.a ^ 0x8CFD6EBDD71;
        v3706 = 32;
        v3710 = hr.a ^ 0x249B005EF4B9;
        v3715 = hr.a ^ 0x5EF4B9;
        v3705 = ((int)hr.a) ^ 0x5EF4B9;
        if (((int)(NativeSupport.raw(36920, v3702))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v36 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v38 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v38[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v38[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v38[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v45 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v3708 = v36.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v50 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v56 = GetStaticObjectField(Long.class);
            v50[0] = v56;
            v50[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v59 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v61 = new Object[3];
            v61[0] = v36;
            v61[1] = "O";
            v61[2] = v59;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v3702 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v3702 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v67 = NewGlobalRef(v3702);
            v3702 = sub_46EF4360ED20(a1, 36920, v67);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v11 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v16 = Long.valueOf();
        v11[0] = v16;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v17 = Long.valueOf();
        v11[1] = v17;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v21 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (v21 != 0) {
            // goto LABEL_19;
            // goto LABEL_348;
        }
        if (((int)(NativeSupport.raw(36922, v3702))) != 0) {
            // goto LABEL_59;
        }
        if (Object.class == 0) {
            // goto LABEL_192;
        }
        if (lookup == 0) {
            // goto LABEL_192;
        }
        v220 = Object.lookup();
        // goto LABEL_192;
        v285 = env;
        if (Class.class == 0) {
            // goto LABEL_276;
        }
        v286 = NativeSupport.raw(a1, 3, Class.class, 0);
        v285 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_276;
        }
        NativeSupport.raw(a1, v286, 0, MethodHandles.Lookup.class);
        v285 = env;
        if (String.class == 0) {
            // goto LABEL_276;
        }
        NativeSupport.raw(a1, v286, 1, String.class);
        v285 = env;
        if (MethodType.class == 0) {
            // goto LABEL_276;
        }
        NativeSupport.raw(a1, v286, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_192;
        }
        v293 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_192;
        }
        // goto LABEL_192;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_192;
        }
        v295 = env;
        if (self.findStatic == 0) {
            v221 = NativeSupport.raw(a1);
            // goto LABEL_193;
        }
        NativeSupport.raw(a1, aBxes);
        v220.findStatic();
        if (NativeSupport.hasException()) {
            // goto LABEL_192;
        }
        if (Boolean.class == 0) {
            // goto LABEL_192;
        }
        v301 = env;
        v3708 = NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
        v285 = env;
        // label LABEL_276:
        v221 = NativeSupport.raw(a1);
        // goto LABEL_193;
        NativeSupport.raw(a1, v303, 0, v304);
        if (Long.class == 0) {
            // goto LABEL_192;
        }
        v301 = env;
        v309 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v303[1] = v309;
        v303[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_192;
        }
        v313 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_192;
        }
        v285 = env;
        if (Object.class == 0) {
            // goto LABEL_276;
        }
        v315 = NativeSupport.raw(a1, 3, Object.class, 0, v303, v293);
        v315[0] = v220;
        v315[1] = "\u00cf";
        v315[2] = v313;
        if (InternalUtil.class == 0) {
            // goto LABEL_192;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_192;
        }
        v3702 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_192;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_192;
        }
        v3702 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_192;
        }
        v321 = NewGlobalRef(v3702);
        v3702 = sub_46EF4360ED20(a1, 36922, v321);
        // label LABEL_59:
        v69 = env;
        if (Object.class == 0) {
            v226 = NativeSupport.raw(a1);
            // label LABEL_199:
            v228 = env;
            if (Pl.class == 0) {
                // goto LABEL_3511;
            }
            if ((NativeSupport.raw(a1, v226, Pl.class)) == 0) {
                v247 = v226 instanceof Pl;
                // label LABEL_299:
                if (v247 == 0) {
                    // goto LABEL_3635;
                }
                // label LABEL_300:
                // goto LABEL_301;
            }
            // label LABEL_201:
            if (((int)(NativeSupport.raw(36923, v3702))) != 0) {
                // goto LABEL_202;
            }
            // label LABEL_218:
            v246 = NativeSupport.exceptionOccurred();
            // label LABEL_297:
            v352 = env;
            if (Pl.class == 0) {
                // goto LABEL_341;
            }
            v247 = NativeSupport.raw(a1, v246, Pl.class);
            // goto LABEL_299;
            v231 = env;
            if (Class.class == 0) {
                // goto LABEL_296;
            }
            v323 = NativeSupport.raw(a1, 3, Class.class, 0);
            v231 = env;
            // label LABEL_296:
            v246 = NativeSupport.raw(a1);
            // goto LABEL_297;
            NativeSupport.raw(a1, v323, 2, v326);
            if (methodType == 0) {
                // goto LABEL_218;
            }
            v330 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_218;
            }
            // goto LABEL_218;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_218;
            }
            v332 = env;
            if (self.findStatic == 0) {
                v246 = NativeSupport.raw(a1);
                // goto LABEL_297;
            }
            v3613 = NativeSupport.raw(a1, aBxes);
            v245.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_218;
            }
            if (Pl.class == 0) {
                // goto LABEL_1373;
            }
            v338 = env;
            v339 = NativeSupport.raw(a1, 3, Class.class, 0, v3613, v330);
            v338 = env;
            NativeSupport.raw(a1, v339, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_295;
            }
            v344 = env;
            if (Long.TYPE == 0) {
                v350 = NativeSupport.raw(a1);
                // goto LABEL_396;
            }
            v346 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v339[1] = v346;
            v339[2] = Long.TYPE;
            // label LABEL_295:
            // label LABEL_396:
            if ((v350 instanceof Pl) == 0) {
                // goto LABEL_3622;
            }
            // label LABEL_301:
            if (((int)(NativeSupport.raw(36925, v3702))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                if (lookup == 0) {
                    // goto LABEL_4;
                }
                v366 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v368 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                v368[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                v368[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v368[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_4;
                }
                v375 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_4;
                }
                v366.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v380 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v380[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_4;
                }
                v380[1] = Long.TYPE;
                v380[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v389 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v391 = new Object[3];
                v391[0] = v366;
                v391[1] = "O";
                v391[2] = v389;
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_4;
                }
                v3702 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_4;
                }
                v3702 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v397 = NewGlobalRef(v3702);
                v3702 = sub_46EF4360ED20(a1, 36925, v397);
            }
            v354 = new Object[3];
            v354[0] = v350;
            v359 = Long.valueOf();
            v354[1] = v359;
            v360 = Long.valueOf();
            v354[2] = v360;
            v364 = InternalUtil.invokeSpread();
            if (v364 == 0) {
                if (NullPointerException.class == 0) {
                    // goto LABEL_4;
                }
                // goto LABEL_3624;
            }
            // goto LABEL_3607;
            // goto LABEL_4;
            v338 = env;
            v438 = NativeSupport.raw(a1, 3, Object.class, 0, v339);
            v438[0] = v245;
            v438[1] = "O";
            v438[2] = v349;
            v3702 = InternalUtil.invokeMethodHandle();
            v3702 = InternalUtil.spreadOf();
            v444 = NewGlobalRef(v3702);
            v3702 = sub_46EF4360ED20(a1, 36923, v444);
            // label LABEL_202:
            v231 = env;
            v232 = NativeSupport.raw(a1, 3, Object.class, 0);
            v232[0] = v364;
            v238 = Long.valueOf();
            v232[1] = v238;
            v239 = Long.valueOf();
            v232[2] = v239;
            v243 = InternalUtil.invokeSpread();
            if (v243 != 0) {
                Throw();
            } else {
                v401 = env;
                if (NullPointerException.class == 0) {
                    v246 = NativeSupport.raw(a1);
                    // goto LABEL_297;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            }
            // goto LABEL_218;
            // goto LABEL_296;
            // goto LABEL_295;
            v350 = NativeSupport.raw(a1);
            // goto LABEL_396;
        }
        v70 = NativeSupport.raw(a1, 3, Object.class, 0, v11);
        v70[0] = v243;
        v76 = Long.valueOf();
        v70[1] = v76;
        if (NativeSupport.hasException()) {
            // goto LABEL_192;
        }
        v77 = Long.valueOf();
        v70[2] = v77;
        if (NativeSupport.hasException()) {
            // goto LABEL_192;
        }
        v81 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // label LABEL_192:
            v221 = NativeSupport.exceptionOccurred();
            // goto LABEL_193;
        }
        v3703 = (int)(v81.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_192;
        }
        if (((int)v3703) == 0) {
            if (self == 0) {
                // label LABEL_348:
                if (NullPointerException.class == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
            }
            // label LABEL_19:
            if (hr.class == 0) {
                // goto LABEL_4;
            }
            if (self.n == 0) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(36926, v3702))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                if (lookup == 0) {
                    // goto LABEL_4;
                }
                v249 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v251 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                v251[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                v251[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v251[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_4;
                }
                v258 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_4;
                }
                v249.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Void.class == 0) {
                    // goto LABEL_4;
                }
                if (Void.TYPE == 0) {
                    // goto LABEL_4;
                }
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v266 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v266[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_4;
                }
                v266[1] = Long.TYPE;
                v266[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v275 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v277 = new Object[3];
                v277[0] = v249;
                v277[1] = "\u00cf";
                v277[2] = v275;
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_4;
                }
                v3702 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_4;
                }
                v3702 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v283 = NewGlobalRef(v3702);
                v3702 = sub_46EF4360ED20(a1, 36926, v283);
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v25 = new Object[3];
            v25[0] = self.n;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_4;
            }
            v30 = Long.valueOf();
            v25[1] = v30;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v31 = Long.valueOf();
            v25[2] = v31;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_4;
            }
            InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // label LABEL_31:
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(36927, v3702))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_356;
            }
            if (lookup == 0) {
                // goto LABEL_356;
            }
            v403 = Object.lookup();
            // goto LABEL_356;
            v126 = env;
            if (Class.class == 0) {
                // goto LABEL_455;
            }
            v407 = NativeSupport.raw(a1, 3, Class.class, 0);
            v126 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_455;
            }
            NativeSupport.raw(a1, v407, 0, MethodHandles.Lookup.class);
            v126 = env;
            if (String.class == 0) {
                // goto LABEL_455;
            }
            NativeSupport.raw(a1, v407, 1, String.class);
            v126 = env;
            if (MethodType.class == 0) {
                // goto LABEL_455;
            }
            NativeSupport.raw(a1, v407, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_356;
            }
            v414 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_356;
            }
            // goto LABEL_356;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_356;
            }
            v135 = env;
            if (self.findStatic == 0) {
                // goto LABEL_456;
            }
            v3616 = NativeSupport.raw(a1, aBxes);
            v3708 = v403.findStatic();
            // goto LABEL_356;
            v126 = env;
            if (Class.class == 0) {
                // goto LABEL_455;
            }
            v419 = NativeSupport.raw(a1, 2, Class.class, 0, v3616, v414);
            if (Long.class == 0) {
                // goto LABEL_356;
            }
            v143 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_457;
            }
            v425 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v419[0] = v425;
            v419[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_356;
            }
            v428 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_356;
            }
            v126 = env;
            if (Object.class == 0) {
                // goto LABEL_455;
            }
            v430 = NativeSupport.raw(a1, 3, Object.class, 0, v419);
            v430[0] = v403;
            v430[1] = "O";
            v430[2] = v428;
            if (InternalUtil.class == 0) {
                // goto LABEL_356;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_356;
            }
            v3702 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_356;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_356;
            }
            v3702 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_356;
            }
            v436 = NewGlobalRef(v3702);
            v3702 = sub_46EF4360ED20(a1, 36927, v436);
        }
        v84 = env;
        if (Object.class == 0) {
            // goto LABEL_530;
        }
        v85 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Long.class == 0) {
            // goto LABEL_545;
        }
        if (Long.class == 0) {
            // goto LABEL_545;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_545;
        }
        v91 = Long.valueOf();
        v85[0] = v91;
        if (NativeSupport.hasException()) {
            // goto LABEL_356;
        }
        v92 = Long.valueOf();
        v85[1] = v92;
        if (NativeSupport.hasException()) {
            // goto LABEL_356;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_545;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_545;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_545;
        }
        v96 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_356;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_356;
        }
        if (((int)(NativeSupport.raw(36928, v3702))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_356;
            }
            if (lookup == 0) {
                // goto LABEL_356;
            }
            v448 = Object.lookup();
            // goto LABEL_356;
            v126 = env;
            if (Class.class == 0) {
                // goto LABEL_455;
            }
            v450 = NativeSupport.raw(a1, 3, Class.class, 0);
            v126 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_455;
            }
            NativeSupport.raw(a1, v450, 0, MethodHandles.Lookup.class);
            v126 = env;
            if (String.class == 0) {
                // goto LABEL_455;
            }
            NativeSupport.raw(a1, v450, 1, String.class);
            v126 = env;
            if (MethodType.class == 0) {
                // goto LABEL_455;
            }
            NativeSupport.raw(a1, v450, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_356;
            }
            v457 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_356;
            }
            // goto LABEL_356;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_356;
            }
            v135 = env;
            if (self.findStatic == 0) {
                // goto LABEL_456;
            }
            v3617 = NativeSupport.raw(a1, aBxes);
            v3708 = v448.findStatic();
            // goto LABEL_356;
            v126 = env;
            if (Class.class == 0) {
                // goto LABEL_455;
            }
            v462 = NativeSupport.raw(a1, 3, Class.class, 0, v3617, v457);
            v126 = env;
            if (Object.class == 0) {
                // goto LABEL_455;
            }
            NativeSupport.raw(a1, v462, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_356;
            }
            v143 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_457;
            }
            v468 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v462[1] = v468;
            v462[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_356;
            }
            v472 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_356;
            }
            v126 = env;
            if (Object.class == 0) {
                // goto LABEL_455;
            }
            v474 = NativeSupport.raw(a1, 3, Object.class, 0, v462);
            v474[0] = v448;
            v474[1] = "\u00cf";
            v474[2] = v472;
            if (InternalUtil.class == 0) {
                // goto LABEL_356;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_356;
            }
            v3702 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_356;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_356;
            }
            v3702 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_356;
            }
            v480 = NewGlobalRef(v3702);
            v3702 = sub_46EF4360ED20(a1, 36928, v480);
        }
        v84 = env;
        if (Object.class == 0) {
            // goto LABEL_530;
        }
        v98 = NativeSupport.raw(a1, 3, Object.class, 0, v85);
        v98[0] = v96;
        if (Long.class == 0) {
            // goto LABEL_545;
        }
        if (Long.class == 0) {
            // goto LABEL_545;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_545;
        }
        v104 = Long.valueOf();
        v98[1] = v104;
        if (NativeSupport.hasException()) {
            // goto LABEL_356;
        }
        v105 = Long.valueOf();
        v98[2] = v105;
        if (NativeSupport.hasException()) {
            // goto LABEL_356;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_545;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_545;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_545;
        }
        v109 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_356;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_356;
        }
        if (((int)(NativeSupport.raw(36932, v3702))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_356;
            }
            if (lookup == 0) {
                // goto LABEL_356;
            }
            v482 = Object.lookup();
            // goto LABEL_356;
            v126 = env;
            if (Class.class == 0) {
                // goto LABEL_455;
            }
            v484 = NativeSupport.raw(a1, 3, Class.class, 0);
            v126 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_455;
            }
            NativeSupport.raw(a1, v484, 0, MethodHandles.Lookup.class);
            v126 = env;
            if (String.class == 0) {
                // goto LABEL_455;
            }
            NativeSupport.raw(a1, v484, 1, String.class);
            v126 = env;
            if (MethodType.class == 0) {
                // goto LABEL_455;
            }
            NativeSupport.raw(a1, v484, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_356;
            }
            v490 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_356;
            }
            // goto LABEL_356;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_356;
            }
            v135 = env;
            if (self.findStatic == 0) {
                // goto LABEL_456;
            }
            v3619 = NativeSupport.raw(a1, aBxes);
            v3708 = v482.findStatic();
            // goto LABEL_356;
            v126 = env;
            if (Class.class == 0) {
                // goto LABEL_455;
            }
            v495 = NativeSupport.raw(a1, 3, Class.class, 0, v3619, v490);
            v126 = env;
            if (Object.class == 0) {
                // goto LABEL_455;
            }
            NativeSupport.raw(a1, v495, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_356;
            }
            v143 = env;
            if (Long.TYPE == 0) {
                // goto LABEL_457;
            }
            v501 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v495[1] = v501;
            v495[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_356;
            }
            v504 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_356;
            }
            v126 = env;
            if (Object.class == 0) {
                // goto LABEL_455;
            }
            v506 = NativeSupport.raw(a1, 3, Object.class, 0, v495);
            v506[0] = v482;
            v506[1] = "\u00cf";
            v506[2] = v504;
            if (InternalUtil.class == 0) {
                // goto LABEL_356;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_356;
            }
            v3702 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_356;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_356;
            }
            v3702 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_356;
            }
            v512 = NewGlobalRef(v3702);
            v3702 = sub_46EF4360ED20(a1, 36932, v512);
        }
        v84 = env;
        if (Object.class == 0) {
            // goto LABEL_530;
        }
        v111 = NativeSupport.raw(a1, 3, Object.class, 0, v98);
        v111[0] = v109;
        if (Long.class == 0) {
            // goto LABEL_545;
        }
        if (Long.class == 0) {
            // goto LABEL_545;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_545;
        }
        v117 = Long.valueOf();
        v111[1] = v117;
        if (NativeSupport.hasException()) {
            // goto LABEL_356;
        }
        v118 = Long.valueOf();
        v111[2] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_356;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_545;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_545;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_545;
        }
        v122 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_356;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_356;
        }
        if (((int)(NativeSupport.raw(36935, v3702))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_356;
            }
            if (lookup == 0) {
                // goto LABEL_356;
            }
            v124 = Object.lookup();
            // goto LABEL_356;
            v126 = env;
            if (Class.class == 0) {
                // goto LABEL_455;
            }
            v127 = NativeSupport.raw(a1, 3, Class.class, 0);
            v126 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_455;
            }
            NativeSupport.raw(a1, v127, 0, MethodHandles.Lookup.class);
            v126 = env;
            if (String.class == 0) {
                // goto LABEL_455;
            }
            NativeSupport.raw(a1, v127, 1, String.class);
            v126 = env;
            if (MethodType.class == 0) {
                // goto LABEL_455;
            }
            NativeSupport.raw(a1, v127, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_356;
            }
            v133 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_356;
            }
            // goto LABEL_356;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_356;
            }
            v135 = env;
            v3608 = NativeSupport.raw(a1, aBxes);
            v3708 = v124.findStatic();
            // goto LABEL_356;
            v126 = env;
            if (Class.class == 0) {
                // goto LABEL_455;
            }
            v139 = NativeSupport.raw(a1, 2, Class.class, 0, v3608, v133);
            if (Long.class == 0) {
                // goto LABEL_356;
            }
            v143 = env;
            v145 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v139[0] = v145;
            v139[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_356;
            }
            v148 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_356;
            }
            v126 = env;
            v150 = NativeSupport.raw(a1, 3, Object.class, 0, v139);
            v150[0] = v124;
            v150[1] = "\u00cd";
            v150[2] = v148;
            v3702 = InternalUtil.invokeMethodHandle();
            v3702 = InternalUtil.spreadOf();
            v156 = NewGlobalRef(v3702);
            v3702 = sub_46EF4360ED20(a1, 36935, v156);
            // goto LABEL_137;
            // label LABEL_356:
            v404 = NativeSupport.exceptionOccurred();
            // label LABEL_357:
            v352 = env;
            if (Pl.class == 0) {
                // goto LABEL_341;
            }
            if ((NativeSupport.raw(a1, v404, Pl.class)) == 0) {
                // goto LABEL_3635;
            }
            // goto LABEL_359;
            // label LABEL_455:
            v404 = NativeSupport.raw(a1);
            // goto LABEL_357;
            // label LABEL_457:
            v404 = NativeSupport.raw(a1);
            // goto LABEL_357;
            // label LABEL_456:
            v404 = NativeSupport.raw(a1);
            // goto LABEL_357;
        }
        // label LABEL_137:
        v84 = env;
        if (Object.class == 0) {
            // goto LABEL_530;
        }
        v158 = NativeSupport.raw(a1, 2, Object.class, 0, v111);
        if (Long.class == 0) {
            // goto LABEL_545;
        }
        if (Long.class == 0) {
            // goto LABEL_545;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_545;
        }
        v164 = Long.valueOf();
        v158[0] = v164;
        if (NativeSupport.hasException()) {
            // goto LABEL_356;
        }
        v165 = Long.valueOf();
        v158[1] = v165;
        if (NativeSupport.hasException()) {
            // goto LABEL_356;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_545;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_545;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_545;
        }
        v169 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_356;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_356;
        }
        if (v122 != v169) {
            // goto LABEL_3638;
            v514 = env;
            if (NullPointerException.class == 0) {
                v562 = NativeSupport.raw(a1);
                // label LABEL_546:
                v558 = env;
                if (Pl.class == 0) {
                    // goto LABEL_2976;
                }
                if ((NativeSupport.raw(a1, v562, Pl.class)) == 0) {
                    // goto LABEL_3635;
                }
                // label LABEL_549:
                if (((int)(NativeSupport.raw(36946, v3702))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    if (lookup == 0) {
                        // goto LABEL_4;
                    }
                    v605 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    v607 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_4;
                    }
                    v607[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    v607[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v607[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_4;
                    }
                    v614 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.findStatic == 0) {
                        // goto LABEL_4;
                    }
                    v605.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    v619 = new Class[3];
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v619[0] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_4;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_4;
                    }
                    v619[1] = Long.TYPE;
                    v619[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v628 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v630 = new Object[3];
                    v630[0] = v605;
                    v630[1] = "O";
                    v630[2] = v628;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_4;
                    }
                    v3702 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_4;
                    }
                    v3702 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v636 = NewGlobalRef(v3702);
                    v3702 = sub_46EF4360ED20(a1, 36946, v636);
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v593 = new Object[3];
                v593[0] = v562;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_4;
                }
                v598 = Long.valueOf();
                v593[1] = v598;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v599 = Long.valueOf();
                v593[2] = v599;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_4;
                }
                v603 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_559;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // label LABEL_3638:
            if (hr.class == 0) {
                // goto LABEL_545;
            }
            if (self.n == 0) {
                // goto LABEL_545;
            }
            if (((int)(NativeSupport.raw(36940, v3702))) != 0) {
                // goto LABEL_519;
            }
            if (Object.class == 0) {
                // goto LABEL_545;
            }
            if (lookup == 0) {
                // goto LABEL_545;
            }
            v517 = Object.lookup();
            // goto LABEL_493;
            v519 = env;
            if (Class.class == 0) {
                // goto LABEL_494;
            }
            v520 = NativeSupport.raw(a1, 3, Class.class, 0);
            v519 = env;
            // label LABEL_494:
            v554 = NativeSupport.raw(a1);
            // goto LABEL_515;
            NativeSupport.raw(a1, v520, 2, v523);
            if (methodType == 0) {
                // goto LABEL_493;
            }
            v527 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_493;
            }
            // goto LABEL_493;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_493;
            }
            v529 = env;
            if (self.findStatic == 0) {
                v554 = NativeSupport.raw(a1);
                // goto LABEL_515;
            }
            NativeSupport.raw(a1, aBxes);
            v517.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_493;
            }
            if (Void.class == 0) {
                // goto LABEL_493;
            }
            v535 = env;
            if (Void.TYPE == 0) {
                // label LABEL_495:
                v554 = NativeSupport.raw(a1);
                // goto LABEL_515;
            }
            NativeSupport.raw(a1, Void.class, Void.TYPE);
            v519 = env;
            if (Class.class == 0) {
                // goto LABEL_494;
            }
            v537 = NativeSupport.raw(a1, 3, Class.class, 0);
            v519 = env;
            if (Object.class == 0) {
                // goto LABEL_494;
            }
            NativeSupport.raw(a1, v537, 0, Object.class);
            v535 = env;
            v543 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v537[1] = v543;
            v537[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_493;
            }
            v546 = Object.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_493;
            }
            v519 = env;
            v548 = NativeSupport.raw(a1, 3, Object.class, 0, v537, v527);
            v548[0] = v517;
            v548[1] = "\u00cf";
            v548[2] = v546;
            if (InternalUtil.class == 0) {
                // goto LABEL_493;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_493;
            }
            v3702 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_493;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_493;
            }
            v3702 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_493;
            }
            v564 = NewGlobalRef(v3702);
            v3702 = sub_46EF4360ED20(a1, 36940, v564);
            // label LABEL_519:
            v84 = env;
            v566 = NativeSupport.raw(a1, 3, Object.class, 0);
            v566[0] = v603.n;
            v572 = Long.valueOf();
            v566[1] = v572;
            v573 = Long.valueOf();
            v566[2] = v573;
            InternalUtil.invokeSpread();
            v578 = env;
            if (NativeSupport.hasException()) {
                v562 = NativeSupport.raw(a1);
                // goto LABEL_546;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                // goto LABEL_4;
            }
            // label LABEL_545:
            v562 = NativeSupport.exceptionOccurred();
            // goto LABEL_546;
            // label LABEL_530:
            v562 = NativeSupport.raw(a1);
            // goto LABEL_546;
            // goto LABEL_494;
            // goto LABEL_495;
            // label LABEL_493:
            v554 = NativeSupport.exceptionOccurred();
            // label LABEL_515:
            v558 = env;
            if (Pl.class == 0) {
                // goto LABEL_2976;
            }
            if ((NativeSupport.raw(a1, v554, Pl.class)) == 0) {
                // goto LABEL_3635;
            }
            // label LABEL_359:
            // goto LABEL_549;
        }
        if (((int)(NativeSupport.raw(36950, v3702))) != 0) {
            // goto LABEL_177;
        }
        if (Object.class == 0) {
            // goto LABEL_188;
        }
        if (lookup == 0) {
            // goto LABEL_188;
        }
        v171 = Object.lookup();
        // goto LABEL_188;
        v173 = env;
        v174 = NativeSupport.raw(a1, 3, Class.class, 0);
        v173 = env;
        NativeSupport.raw(a1, v174, 0, MethodHandles.Lookup.class);
        v173 = env;
        NativeSupport.raw(a1, v174, 1, String.class);
        v173 = env;
        NativeSupport.raw(a1, v174, 2, MethodType.class);
        if (MethodType.methodType == 0) {
            // goto LABEL_188;
        }
        v180 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_188;
        }
        // goto LABEL_188;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_188;
        }
        v182 = env;
        if (self.findStatic == 0) {
            v218 = NativeSupport.raw(a1);
            // goto LABEL_499;
        }
        v3610 = NativeSupport.raw(a1, aBxes);
        v3708 = v171.findStatic();
        // goto LABEL_188;
        v173 = env;
        v186 = NativeSupport.raw(a1, 2, Class.class, 0, v3610, v180);
        if (Long.class == 0) {
            // label LABEL_188:
            v218 = NativeSupport.exceptionOccurred();
            // goto LABEL_499;
        }
        v190 = env;
        if (Long.TYPE == 0) {
            v218 = NativeSupport.raw(a1);
            // goto LABEL_499;
        }
        v192 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v186[0] = v192;
        v186[1] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_188;
        }
        v195 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_188;
        }
        v173 = env;
        v197 = NativeSupport.raw(a1, 3, Object.class, 0, v186);
        v197[0] = v171;
        v197[1] = "\u00cd";
        v197[2] = v195;
        if (InternalUtil.class == 0) {
            // goto LABEL_188;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_188;
        }
        v3702 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_188;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_188;
        }
        v3702 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_188;
        }
        v203 = NewGlobalRef(v3702);
        v3702 = sub_46EF4360ED20(a1, 36950, v203);
        // label LABEL_177:
        v205 = env;
        if (Object.class == 0) {
            v556 = NativeSupport.raw(a1);
            // label LABEL_504:
            v558 = env;
            if (Pl.class == 0) {
                // goto LABEL_2976;
            }
            if ((NativeSupport.raw(a1, v556, Pl.class)) == 0) {
                // goto LABEL_3635;
            }
            // goto LABEL_787;
        }
        v206 = NativeSupport.raw(a1, 2, Object.class, 0, v158);
        v212 = Long.valueOf();
        v206[0] = v212;
        if (NativeSupport.hasException()) {
            // goto LABEL_188;
        }
        v213 = Long.valueOf();
        v206[1] = v213;
        if (NativeSupport.hasException()) {
            // goto LABEL_188;
        }
        v217 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_188;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_188;
        }
        if (((int)(NativeSupport.raw(36956, v3702))) == 0) {
            if (Object.class == 0) {
                v222 = NativeSupport.exceptionOccurred();
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_781;
            }
            if (lookup == 0) {
                v222 = NativeSupport.exceptionOccurred();
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_781;
            }
            v560 = Object.lookup();
            if (NativeSupport.hasException()) {
                v222 = NativeSupport.exceptionOccurred();
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_781;
            }
            v222 = NativeSupport.exceptionOccurred();
            v224 = env;
            if (Pl.class == 0) {
                // goto LABEL_1271;
            }
            // goto LABEL_781;
            v580 = env;
            if (Class.class == 0) {
                v222 = NativeSupport.raw(a1);
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_781;
            }
            v581 = NativeSupport.raw(a1, 3, Class.class, 0);
            v583 = env;
            if (MethodHandles.Lookup.class == 0) {
                v222 = NativeSupport.raw(a1);
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_781;
            }
            NativeSupport.raw(a1, v581, 0, MethodHandles.Lookup.class);
            v585 = env;
            if (String.class == 0) {
                v222 = NativeSupport.raw(a1);
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_781;
            }
            NativeSupport.raw(a1, v581, 1, String.class);
            v587 = env;
            if (MethodType.class == 0) {
                v222 = NativeSupport.raw(a1);
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_781;
            }
            NativeSupport.raw(a1, v581, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                v222 = NativeSupport.exceptionOccurred();
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_781;
            }
            v590 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                v222 = NativeSupport.exceptionOccurred();
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_781;
            }
            v222 = NativeSupport.exceptionOccurred();
            v224 = env;
            if (Pl.class == 0) {
                // goto LABEL_1271;
            }
            // goto LABEL_781;
            if (MethodHandles.Lookup.class == 0) {
                v222 = NativeSupport.exceptionOccurred();
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_781;
            }
            v638 = env;
            if (self.findStatic == 0) {
                v222 = NativeSupport.raw(a1);
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_781;
            }
            v3621 = NativeSupport.raw(a1, aBxes);
            v3708 = v560.findStatic();
            if (NativeSupport.hasException()) {
                v222 = NativeSupport.exceptionOccurred();
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_781;
            }
            v222 = NativeSupport.exceptionOccurred();
            v224 = env;
            if (Pl.class == 0) {
                // goto LABEL_1271;
            }
            // goto LABEL_781;
            v642 = env;
            if (Class.class == 0) {
                v222 = NativeSupport.raw(a1);
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_781;
            }
            v643 = NativeSupport.raw(a1, 3, Class.class, 0, v3621, v590);
            v645 = env;
            if (Object.class == 0) {
                v222 = NativeSupport.raw(a1);
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_781;
            }
            NativeSupport.raw(a1, v643, 0, Object.class);
            if (Long.class == 0) {
                v222 = NativeSupport.exceptionOccurred();
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_781;
            }
            v649 = env;
            if (Long.TYPE == 0) {
                v222 = NativeSupport.raw(a1);
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_781;
            }
            v651 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v643[1] = v651;
            v643[2] = Long.TYPE;
            if (MethodType.class == 0) {
                v222 = NativeSupport.exceptionOccurred();
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_781;
            }
            v654 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                v222 = NativeSupport.exceptionOccurred();
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_781;
            }
            v656 = env;
            if (Object.class == 0) {
                v222 = NativeSupport.raw(a1);
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_781;
            }
            v657 = NativeSupport.raw(a1, 3, Object.class, 0, v643);
            v657[0] = v560;
            v657[1] = "\u00cf";
            v657[2] = v654;
            if (InternalUtil.class == 0) {
                v222 = NativeSupport.exceptionOccurred();
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_781;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                v222 = NativeSupport.exceptionOccurred();
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_781;
            }
            v3702 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                v222 = NativeSupport.exceptionOccurred();
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_781;
            }
            if (InternalUtil.spreadOf == 0) {
                v222 = NativeSupport.exceptionOccurred();
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_781;
            }
            v3702 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                v222 = NativeSupport.exceptionOccurred();
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_781;
            }
            v663 = NewGlobalRef(v3702);
            v3702 = sub_46EF4360ED20(a1, 36956, v663);
        }
        v665 = env;
        v666 = NativeSupport.raw(a1, 3, Object.class, 0, v206);
        v666[0] = v217;
        if (Long.class == 0) {
            // goto LABEL_784;
        }
        if (Long.class == 0) {
            // goto LABEL_784;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_784;
        }
        v672 = Long.valueOf();
        v666[1] = v672;
        if (NativeSupport.hasException()) {
            v222 = NativeSupport.exceptionOccurred();
            v224 = env;
            if (Pl.class == 0) {
                // goto LABEL_1271;
            }
            // goto LABEL_781;
        }
        v673 = Long.valueOf();
        v666[2] = v673;
        if (NativeSupport.hasException()) {
            v222 = NativeSupport.exceptionOccurred();
            v224 = env;
            if (Pl.class == 0) {
                // goto LABEL_1271;
            }
            // goto LABEL_781;
        }
        // label LABEL_784:
        v731 = NativeSupport.exceptionOccurred();
        // goto LABEL_785;
        v677 = v675.method();
        if (NativeSupport.hasException()) {
            v222 = NativeSupport.exceptionOccurred();
            v224 = env;
            if (Pl.class == 0) {
                // goto LABEL_1271;
            }
            // goto LABEL_781;
        }
        if (NativeSupport.hasException()) {
            v222 = NativeSupport.exceptionOccurred();
            v224 = env;
            if (Pl.class == 0) {
                // goto LABEL_1271;
            }
            // goto LABEL_781;
        }
        if (((int)(NativeSupport.raw(36964, v3702))) == 0) {
            if (Object.class == 0) {
                v222 = NativeSupport.exceptionOccurred();
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_781;
            }
            if (lookup == 0) {
                v222 = NativeSupport.exceptionOccurred();
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_781;
            }
            v679 = Object.lookup();
            if (NativeSupport.hasException()) {
                v222 = NativeSupport.exceptionOccurred();
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_781;
            }
            v222 = NativeSupport.exceptionOccurred();
            v224 = env;
            if (Pl.class == 0) {
                // goto LABEL_1271;
            }
            // goto LABEL_781;
            v681 = env;
            if (Class.class == 0) {
                v222 = NativeSupport.raw(a1);
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_781;
            }
            v682 = NativeSupport.raw(a1, 3, Class.class, 0);
            v684 = env;
            if (MethodHandles.Lookup.class == 0) {
                v222 = NativeSupport.raw(a1);
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_781;
            }
            NativeSupport.raw(a1, v682, 0, MethodHandles.Lookup.class);
            v686 = env;
            if (String.class == 0) {
                v222 = NativeSupport.raw(a1);
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_781;
            }
            NativeSupport.raw(a1, v682, 1, String.class);
            v688 = env;
            if (MethodType.class == 0) {
                v222 = NativeSupport.raw(a1);
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_781;
            }
            NativeSupport.raw(a1, v682, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                v222 = NativeSupport.exceptionOccurred();
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_781;
            }
            v691 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                v222 = NativeSupport.exceptionOccurred();
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_781;
            }
            v222 = NativeSupport.exceptionOccurred();
            v224 = env;
            if (Pl.class == 0) {
                // goto LABEL_1271;
            }
            // goto LABEL_781;
            if (MethodHandles.Lookup.class == 0) {
                v222 = NativeSupport.exceptionOccurred();
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_781;
            }
            v693 = env;
            if (self.findStatic == 0) {
                v222 = NativeSupport.raw(a1);
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_781;
            }
            NativeSupport.raw(a1, aBxes);
            v3708 = v679.findStatic();
            if (NativeSupport.hasException()) {
                v222 = NativeSupport.exceptionOccurred();
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_781;
            }
            if (Boolean.class == 0) {
                v222 = NativeSupport.exceptionOccurred();
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_781;
            }
            v699 = env;
            if (Boolean.TYPE == 0) {
                v222 = NativeSupport.raw(a1);
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_781;
            }
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v701 = env;
            if (Class.class == 0) {
                v222 = NativeSupport.raw(a1);
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_781;
            }
            v702 = NativeSupport.raw(a1, 3, Class.class, 0);
            v704 = env;
            if (Object.class == 0) {
                v222 = NativeSupport.raw(a1);
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_781;
            }
            NativeSupport.raw(a1, v702, 0, Object.class);
            if (Long.class == 0) {
                v222 = NativeSupport.exceptionOccurred();
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_781;
            }
            v708 = env;
            if (Long.TYPE == 0) {
                v222 = NativeSupport.raw(a1);
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_781;
            }
            v710 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v702[1] = v710;
            v702[2] = Long.TYPE;
            if (MethodType.class == 0) {
                v222 = NativeSupport.exceptionOccurred();
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_781;
            }
            v713 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                v222 = NativeSupport.exceptionOccurred();
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_781;
            }
            v715 = env;
            if (Object.class == 0) {
                v222 = NativeSupport.raw(a1);
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_781;
            }
            v716 = NativeSupport.raw(a1, 3, Object.class, 0, v702, v691);
            v716[0] = v679;
            v716[1] = "\u00cf";
            v716[2] = v713;
            if (InternalUtil.class == 0) {
                v222 = NativeSupport.exceptionOccurred();
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_781;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                v222 = NativeSupport.exceptionOccurred();
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_781;
            }
            v3702 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                v222 = NativeSupport.exceptionOccurred();
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_781;
            }
            if (InternalUtil.spreadOf == 0) {
                v222 = NativeSupport.exceptionOccurred();
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_781;
            }
            v3702 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                v222 = NativeSupport.exceptionOccurred();
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_781;
            }
            v722 = NewGlobalRef(v3702);
            v3702 = sub_46EF4360ED20(a1, 36964, v722);
        }
        v665 = env;
        v724 = NativeSupport.raw(a1, 3, Object.class, 0, v666);
        v724[0] = v677;
        if (Long.class == 0) {
            // goto LABEL_784;
        }
        if (Long.class == 0) {
            // goto LABEL_784;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_784;
        }
        v730 = Long.valueOf();
        v724[1] = v730;
        if (NativeSupport.hasException()) {
            v222 = NativeSupport.exceptionOccurred();
            v224 = env;
            if (Pl.class == 0) {
                // goto LABEL_1271;
            }
            // goto LABEL_781;
        }
        v732 = Long.valueOf();
        v724[2] = v732;
        if (NativeSupport.hasException()) {
            v222 = NativeSupport.exceptionOccurred();
            v224 = env;
            if (Pl.class == 0) {
                // goto LABEL_1271;
            }
            // goto LABEL_781;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_784;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_784;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_784;
        }
        v736 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            v222 = NativeSupport.exceptionOccurred();
            v224 = env;
            if (Pl.class == 0) {
                // goto LABEL_1271;
            }
            // goto LABEL_781;
        }
        if (Boolean.class == 0) {
            // goto LABEL_784;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_784;
        }
        v3703 = (int)(v736.booleanValue());
        if (NativeSupport.hasException()) {
            v222 = NativeSupport.exceptionOccurred();
            v224 = env;
            // label LABEL_781:
            if ((NativeSupport.raw(a1, v222, Pl.class)) == 0) {
                if ((v222 instanceof Pl) == 0) {
                    // goto LABEL_3635;
                }
                // goto LABEL_932;
            }
            // goto LABEL_787;
            // label LABEL_1271:
            NativeSupport.raw(a1);
            // goto LABEL_3635;
        }
        if (((int)v3703) != 0) {
            if (self == 0) {
                v782 = env;
                if (NullPointerException.class == 0) {
                    // goto LABEL_869;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_929;
                }
            }
            if (hr.class == 0) {
                // goto LABEL_929;
            }
            if (self.n == 0) {
                // goto LABEL_929;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_929;
            }
            if (((int)(NativeSupport.raw(36977, v3702))) != 0) {
                // goto LABEL_857;
            }
            if (Object.class == 0) {
                // goto LABEL_929;
            }
            if (lookup == 0) {
                // goto LABEL_929;
            }
            v785 = Object.lookup();
            // goto LABEL_929;
            v787 = env;
            if (Class.class == 0) {
                // goto LABEL_868;
            }
            v788 = NativeSupport.raw(a1, 3, Class.class, 0);
            v787 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_868;
            }
            NativeSupport.raw(a1, v788, 0, MethodHandles.Lookup.class);
            v787 = env;
            if (String.class == 0) {
                // goto LABEL_868;
            }
            NativeSupport.raw(a1, v788, 1, String.class);
            v787 = env;
            if (MethodType.class == 0) {
                // goto LABEL_868;
            }
            NativeSupport.raw(a1, v788, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_929;
            }
            v795 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_929;
            }
            // goto LABEL_929;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_929;
            }
            v797 = env;
            if (self.findStatic == 0) {
                v836 = NativeSupport.raw(a1);
                // goto LABEL_930;
            }
            NativeSupport.raw(a1, aBxes);
            v785.findStatic();
            // label LABEL_929:
            v836 = NativeSupport.exceptionOccurred();
            // label LABEL_930:
            v352 = env;
            if ((NativeSupport.raw(a1, v836, Pl.class)) == 0) {
                // goto LABEL_3635;
            }
            // label LABEL_932:
            // goto LABEL_933;
            // goto LABEL_341;
            v782 = env;
            NativeSupport.raw(a1, v800, TYPE);
            v787 = env;
            if (Class.class == 0) {
                // goto LABEL_868;
            }
            v804 = NativeSupport.raw(a1, 3, Class.class, 0);
            v787 = env;
            if (Object.class == 0) {
                // goto LABEL_868;
            }
            NativeSupport.raw(a1, v804, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_929;
            }
            v782 = env;
            v810 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v804[1] = v810;
            v804[2] = Long.TYPE;
            v813 = MethodType.methodType();
            v787 = env;
            if (Object.class == 0) {
                // goto LABEL_868;
            }
            v815 = NativeSupport.raw(a1, 3, Object.class, 0, v804, v795);
            v815[0] = v785;
            v815[1] = "\u00cf";
            v815[2] = v813;
            v3702 = InternalUtil.invokeMethodHandle();
            v3702 = InternalUtil.spreadOf();
            v821 = NewGlobalRef(v3702);
            v3702 = sub_46EF4360ED20(a1, 36977, v821);
            // label LABEL_857:
            v787 = env;
            v823 = NativeSupport.raw(a1, 3, Object.class, 0);
            v823[0] = v836;
            v829 = Long.valueOf();
            v823[1] = v829;
            v830 = Long.valueOf();
            v823[2] = v830;
            InternalUtil.invokeSpread();
            v835 = env;
            if (NativeSupport.hasException()) {
                v836 = NativeSupport.raw(a1);
                // goto LABEL_930;
            }
            if ((NativeSupport.raw(a1)) == 0) {
                // goto LABEL_4;
            }
            // goto LABEL_929;
            // label LABEL_868:
            v836 = NativeSupport.raw(a1);
            // goto LABEL_930;
            // goto LABEL_929;
            // label LABEL_869:
            v836 = NativeSupport.raw(a1);
            // goto LABEL_930;
        }
        if (((int)(NativeSupport.raw(36982, v3702))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v850 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v852 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v852[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v852[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v852[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v858 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v3708 = v850.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v863 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v863[0] = Long.TYPE;
            v863[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v871 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v873 = new Object[3];
            v873[0] = v850;
            v873[1] = "\u00cd";
            v873[2] = v871;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v3702 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v3702 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v879 = NewGlobalRef(v3702);
            v3702 = sub_46EF4360ED20(a1, 36982, v879);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v881 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v886 = Long.valueOf();
        v881[0] = v886;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v887 = Long.valueOf();
        v881[1] = v887;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v891 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(36984, v3702))) == 0) {
            if (Object.class == 0) {
                v222 = NativeSupport.exceptionOccurred();
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_1111;
            }
            if (lookup == 0) {
                v222 = NativeSupport.exceptionOccurred();
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_1111;
            }
            v893 = Object.lookup();
            if (NativeSupport.hasException()) {
                v222 = NativeSupport.exceptionOccurred();
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_1111;
            }
            v222 = NativeSupport.exceptionOccurred();
            v224 = env;
            if (Pl.class == 0) {
                // goto LABEL_1271;
            }
            // goto LABEL_1111;
            v948 = env;
            if (Class.class == 0) {
                v222 = NativeSupport.raw(a1);
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_1111;
            }
            v949 = NativeSupport.raw(a1, 3, Class.class, 0);
            v951 = env;
            if (MethodHandles.Lookup.class == 0) {
                v222 = NativeSupport.raw(a1);
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_1111;
            }
            NativeSupport.raw(a1, v949, 0, MethodHandles.Lookup.class);
            v953 = env;
            if (String.class == 0) {
                v222 = NativeSupport.raw(a1);
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_1111;
            }
            NativeSupport.raw(a1, v949, 1, String.class);
            v955 = env;
            if (MethodType.class == 0) {
                v222 = NativeSupport.raw(a1);
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_1111;
            }
            NativeSupport.raw(a1, v949, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                v222 = NativeSupport.exceptionOccurred();
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_1111;
            }
            v958 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                v222 = NativeSupport.exceptionOccurred();
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_1111;
            }
            v222 = NativeSupport.exceptionOccurred();
            v224 = env;
            if (Pl.class == 0) {
                // goto LABEL_1271;
            }
            // goto LABEL_1111;
            if (MethodHandles.Lookup.class == 0) {
                v222 = NativeSupport.exceptionOccurred();
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_1111;
            }
            v963 = env;
            if (self.findStatic == 0) {
                v222 = NativeSupport.raw(a1);
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_1111;
            }
            v3628 = NativeSupport.raw(a1, aBxes);
            v3708 = v893.findStatic();
            if (NativeSupport.hasException()) {
                v222 = NativeSupport.exceptionOccurred();
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_1111;
            }
            v222 = NativeSupport.exceptionOccurred();
            v224 = env;
            if (Pl.class == 0) {
                // goto LABEL_1271;
            }
            // goto LABEL_1111;
            v967 = env;
            if (Class.class == 0) {
                v222 = NativeSupport.raw(a1);
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_1111;
            }
            v968 = NativeSupport.raw(a1, 3, Class.class, 0, v3628, v958);
            v970 = env;
            if (Object.class == 0) {
                v222 = NativeSupport.raw(a1);
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_1111;
            }
            NativeSupport.raw(a1, v968, 0, Object.class);
            if (Long.class == 0) {
                v222 = NativeSupport.exceptionOccurred();
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_1111;
            }
            v974 = env;
            if (Long.TYPE == 0) {
                v222 = NativeSupport.raw(a1);
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_1111;
            }
            v976 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v968[1] = v976;
            v968[2] = Long.TYPE;
            if (MethodType.class == 0) {
                v222 = NativeSupport.exceptionOccurred();
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_1111;
            }
            v979 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                v222 = NativeSupport.exceptionOccurred();
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_1111;
            }
            v981 = env;
            if (Object.class == 0) {
                v222 = NativeSupport.raw(a1);
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_1111;
            }
            v982 = NativeSupport.raw(a1, 3, Object.class, 0, v968);
            v982[0] = v893;
            v982[1] = "\u00cf";
            v982[2] = v979;
            if (InternalUtil.class == 0) {
                v222 = NativeSupport.exceptionOccurred();
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_1111;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                v222 = NativeSupport.exceptionOccurred();
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_1111;
            }
            v3702 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                v222 = NativeSupport.exceptionOccurred();
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_1111;
            }
            if (InternalUtil.spreadOf == 0) {
                v222 = NativeSupport.exceptionOccurred();
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_1111;
            }
            v3702 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                v222 = NativeSupport.exceptionOccurred();
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_1111;
            }
            v988 = NewGlobalRef(v3702);
            v3702 = sub_46EF4360ED20(a1, 36984, v988);
        }
        v990 = env;
        if (Object.class == 0) {
            v998 = NativeSupport.raw(a1);
            // goto LABEL_1076;
        }
        v991 = NativeSupport.raw(a1, 3, Object.class, 0, v881);
        v991[0] = v891;
        v998 = NativeSupport.exceptionOccurred();
        // label LABEL_1076:
        v228 = env;
        if (Pl.class == 0) {
            // goto LABEL_3511;
        }
        if ((NativeSupport.raw(a1, v998, Pl.class)) != 0) {
            // label LABEL_1341:
            if (((int)(NativeSupport.raw(37002, v3702))) != 0) {
                // goto LABEL_1586;
            }
            if (Object.class == 0) {
                // goto LABEL_2971;
            }
            if (lookup == 0) {
                // goto LABEL_2971;
            }
            v1174 = Object.lookup();
            // goto LABEL_2971;
            v1176 = env;
            if (Class.class == 0) {
                // goto LABEL_2596;
            }
            v1177 = NativeSupport.raw(a1, 3, Class.class, 0);
            v1176 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_2596;
            }
            NativeSupport.raw(a1, v1177, 0, MethodHandles.Lookup.class);
            v1176 = env;
            if (String.class == 0) {
                // goto LABEL_2596;
            }
            NativeSupport.raw(a1, v1177, 1, String.class);
            v1176 = env;
            if (MethodType.class == 0) {
                // goto LABEL_2596;
            }
            NativeSupport.raw(a1, v1177, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_2971;
            }
            v1184 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_2971;
            }
            // goto LABEL_2971;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_2971;
            }
            v1186 = env;
            v3634 = NativeSupport.raw(a1, aBxes);
            v1174.findStatic();
            if (NativeSupport.hasException()) {
                // label LABEL_2971:
                v1444 = NativeSupport.exceptionOccurred();
                // goto LABEL_2972;
            }
            v1192 = env;
            v1193 = NativeSupport.raw(a1, 3, Class.class, 0, v3634, v1184);
            v1192 = env;
            NativeSupport.raw(a1, v1193, 0, Object.class);
            if (Long.class == 0) {
                // goto LABEL_1369;
            }
            v1198 = env;
            if (Long.TYPE == 0) {
                v1211 = NativeSupport.raw(a1);
                // goto LABEL_1583;
            }
            v1200 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v1193[1] = v1200;
            v1193[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_1369;
            }
            v1203 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_1369;
            }
            v1192 = env;
            v1205 = NativeSupport.raw(a1, 3, Object.class, 0, v1193);
            v1205[0] = v1174;
            v1205[1] = "O";
            v1205[2] = v1203;
            // label LABEL_1369:
            v1211 = NativeSupport.exceptionOccurred();
            // label LABEL_1583:
            if ((v1211 instanceof Pl) == 0) {
                // goto LABEL_3622;
            }
            // label LABEL_2543:
            if (((int)(NativeSupport.raw(37007, v3702))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                if (lookup == 0) {
                    // goto LABEL_4;
                }
                v2498 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v2500 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                v2500[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                v2500[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v2500[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_4;
                }
                v2507 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_4;
                }
                v2498.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v2512 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v2512[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_4;
                }
                v2512[1] = Long.TYPE;
                v2512[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v2521 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v2523 = new Object[3];
                v2523[0] = v2498;
                v2523[1] = "O";
                v2523[2] = v2521;
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_4;
                }
                v3702 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_4;
                }
                v3702 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v2529 = NewGlobalRef(v3702);
                v3702 = sub_46EF4360ED20(a1, 37007, v2529);
            }
            v2531 = new Object[3];
            v2531[0] = v1211;
            v2536 = Long.valueOf();
            v2531[1] = v2536;
            v2537 = Long.valueOf();
            v2531[2] = v2537;
            v2541 = InternalUtil.invokeSpread();
            if (v2541 == 0) {
                if (NullPointerException.class == 0) {
                    // goto LABEL_4;
                }
                // goto LABEL_3624;
            }
            // goto LABEL_3607;
            // goto LABEL_4;
            v1446 = NewGlobalRef(v3702);
            v3702 = sub_46EF4360ED20(a1, 37002, v1446);
            // label LABEL_1586:
            v1176 = env;
            v1448 = NativeSupport.raw(a1, 3, Object.class, 0);
            v1448[0] = v2541;
            if (Long.class == 0) {
                // goto LABEL_2971;
            }
            if (Long.class == 0) {
                // goto LABEL_2971;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_2971;
            }
            v1454 = Long.valueOf();
            v1448[1] = v1454;
            if (NativeSupport.hasException()) {
                // goto LABEL_2971;
            }
            v1455 = Long.valueOf();
            v1448[2] = v1455;
            if (NativeSupport.hasException()) {
                // goto LABEL_2971;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_2971;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_2971;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_2971;
            }
            v1459 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_2971;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_2971;
            }
            if (v1459 != 0) {
                Throw();
                // goto LABEL_2971;
            }
            v1461 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_2971;
            // goto LABEL_2538;
            // label LABEL_2596:
            v1444 = NativeSupport.raw(a1);
            // goto LABEL_2972;
            v1211 = NativeSupport.raw(a1);
            // goto LABEL_1583;
            // label LABEL_1373:
            v222 = NativeSupport.exceptionOccurred();
            // label LABEL_3512:
            // goto LABEL_3635;
            v1444 = NativeSupport.raw(a1);
            // label LABEL_2972:
            v558 = env;
            if (Pl.class == 0) {
                // goto LABEL_2976;
            }
            v1171 = NativeSupport.raw(a1, v1444, Pl.class);
            // goto LABEL_2974;
        }
        // label LABEL_1332:
        v1171 = v1444 instanceof Pl;
        // label LABEL_2974:
        if (v1171 == 0) {
            // goto LABEL_3635;
        }
        // goto LABEL_2543;
        v997 = v993.method();
        v991[1] = v997;
        if (NativeSupport.hasException()) {
            v222 = NativeSupport.exceptionOccurred();
            v224 = env;
            if (Pl.class == 0) {
                // goto LABEL_1271;
            }
            // goto LABEL_1111;
        }
        v1001 = InternalUtil.class.method();
        v991[2] = v1001;
        if (NativeSupport.hasException()) {
            v222 = NativeSupport.exceptionOccurred();
            v224 = env;
            if (Pl.class == 0) {
                // goto LABEL_1271;
            }
            // goto LABEL_1111;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_1329;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_1329;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_1329;
        }
        v1005 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            v222 = NativeSupport.exceptionOccurred();
            v224 = env;
            if (Pl.class == 0) {
                // goto LABEL_1271;
            }
            // goto LABEL_1111;
        }
        if (NativeSupport.hasException()) {
            v222 = NativeSupport.exceptionOccurred();
            v224 = env;
            if (Pl.class == 0) {
                // goto LABEL_1271;
            }
            // goto LABEL_1111;
        }
        if (((int)(NativeSupport.raw(36986, v3702))) == 0) {
            if (Object.class == 0) {
                v222 = NativeSupport.exceptionOccurred();
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_1111;
            }
            if (lookup == 0) {
                v222 = NativeSupport.exceptionOccurred();
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_1111;
            }
            v1007 = Object.lookup();
            if (NativeSupport.hasException()) {
                v222 = NativeSupport.exceptionOccurred();
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_1111;
            }
            v222 = NativeSupport.exceptionOccurred();
            v224 = env;
            if (Pl.class == 0) {
                // goto LABEL_1271;
            }
            // label LABEL_1111:
            if ((NativeSupport.raw(a1, v222, Pl.class)) == 0) {
                if ((v222 instanceof Pl) == 0) {
                    // goto LABEL_3635;
                }
                // goto LABEL_2542;
            }
            // goto LABEL_1340;
            v1009 = env;
            if (Class.class == 0) {
                v222 = NativeSupport.raw(a1);
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_1339;
            }
            v1010 = NativeSupport.raw(a1, 3, Class.class, 0);
            v1012 = env;
            if (MethodHandles.Lookup.class == 0) {
                v222 = NativeSupport.raw(a1);
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_1339;
            }
            NativeSupport.raw(a1, v1010, 0, MethodHandles.Lookup.class);
            v1014 = env;
            if (String.class == 0) {
                v222 = NativeSupport.raw(a1);
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_1339;
            }
            NativeSupport.raw(a1, v1010, 1, String.class);
            v1016 = env;
            if (MethodType.class == 0) {
                v222 = NativeSupport.raw(a1);
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_1339;
            }
            NativeSupport.raw(a1, v1010, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                v222 = NativeSupport.exceptionOccurred();
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_1339;
            }
            v1019 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                v222 = NativeSupport.exceptionOccurred();
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_1339;
            }
            v222 = NativeSupport.exceptionOccurred();
            v224 = env;
            if (Pl.class == 0) {
                // goto LABEL_1271;
            }
            // goto LABEL_1339;
            if (MethodHandles.Lookup.class == 0) {
                v222 = NativeSupport.exceptionOccurred();
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_1339;
            }
            v1023 = env;
            if (self.findStatic == 0) {
                v222 = NativeSupport.raw(a1);
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_1339;
            }
            v3630 = NativeSupport.raw(a1, aBxes);
            v3708 = v1007.findStatic();
            if (NativeSupport.hasException()) {
                v222 = NativeSupport.exceptionOccurred();
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_1339;
            }
            v222 = NativeSupport.exceptionOccurred();
            v224 = env;
            if (Pl.class == 0) {
                // goto LABEL_1271;
            }
            // goto LABEL_1339;
            v1027 = env;
            if (Class.class == 0) {
                v222 = NativeSupport.raw(a1);
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_1339;
            }
            v1028 = NativeSupport.raw(a1, 3, Class.class, 0, v3630, v1019);
            v1030 = env;
            if (Object.class == 0) {
                v222 = NativeSupport.raw(a1);
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_1339;
            }
            NativeSupport.raw(a1, v1028, 0, Object.class);
            if (Long.class == 0) {
                v222 = NativeSupport.exceptionOccurred();
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_1339;
            }
            v1034 = env;
            if (Long.TYPE == 0) {
                v222 = NativeSupport.raw(a1);
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_1339;
            }
            v1036 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v1028[1] = v1036;
            v1028[2] = Long.TYPE;
            if (MethodType.class == 0) {
                v222 = NativeSupport.exceptionOccurred();
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_1339;
            }
            v1039 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                v222 = NativeSupport.exceptionOccurred();
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_1339;
            }
            v1041 = env;
            if (Object.class == 0) {
                v222 = NativeSupport.raw(a1);
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_1339;
            }
            v1042 = NativeSupport.raw(a1, 3, Object.class, 0, v1028);
            v1042[0] = v1007;
            v1042[1] = "\u00cf";
            v1042[2] = v1039;
            if (InternalUtil.class == 0) {
                v222 = NativeSupport.exceptionOccurred();
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_1339;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                v222 = NativeSupport.exceptionOccurred();
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_1339;
            }
            v3702 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                v222 = NativeSupport.exceptionOccurred();
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_1339;
            }
            if (InternalUtil.spreadOf == 0) {
                v222 = NativeSupport.exceptionOccurred();
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_1339;
            }
            v3702 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                v222 = NativeSupport.exceptionOccurred();
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_1339;
            }
            v1048 = NewGlobalRef(v3702);
            v3702 = sub_46EF4360ED20(a1, 36986, v1048);
        }
        v1050 = env;
        if (Object.class == 0) {
            // goto LABEL_1334;
        }
        v1051 = NativeSupport.raw(a1, 3, Object.class, 0, v991);
        v1051[0] = v1005;
        if (Long.class == 0) {
            // goto LABEL_1329;
        }
        if (Long.class == 0) {
            // goto LABEL_1329;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_1329;
        }
        v1057 = Long.valueOf();
        v1051[1] = v1057;
        if (NativeSupport.hasException()) {
            v222 = NativeSupport.exceptionOccurred();
            v224 = env;
            if (Pl.class == 0) {
                // goto LABEL_1271;
            }
            // goto LABEL_1339;
        }
        v1058 = Long.valueOf();
        v1051[2] = v1058;
        if (NativeSupport.hasException()) {
            v222 = NativeSupport.exceptionOccurred();
            v224 = env;
            if (Pl.class == 0) {
                // goto LABEL_1271;
            }
            // goto LABEL_1339;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_1329;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_1329;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_1329;
        }
        v1062 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            v222 = NativeSupport.exceptionOccurred();
            v224 = env;
            if (Pl.class == 0) {
                // goto LABEL_1271;
            }
            // goto LABEL_1339;
        }
        if (NativeSupport.hasException()) {
            v222 = NativeSupport.exceptionOccurred();
            v224 = env;
            if (Pl.class == 0) {
                // goto LABEL_1271;
            }
            // goto LABEL_1339;
        }
        if (((int)(NativeSupport.raw(36992, v3702))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_1328;
            }
            if (lookup == 0) {
                v222 = NativeSupport.exceptionOccurred();
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_1339;
            }
            v1064 = Object.lookup();
            if (NativeSupport.hasException()) {
                v222 = NativeSupport.exceptionOccurred();
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_1339;
            }
            v222 = NativeSupport.exceptionOccurred();
            v224 = env;
            if (Pl.class == 0) {
                // goto LABEL_1271;
            }
            // goto LABEL_1339;
            v1066 = env;
            if (Class.class == 0) {
                v222 = NativeSupport.raw(a1);
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_1339;
            }
            v1067 = NativeSupport.raw(a1, 3, Class.class, 0);
            v1069 = env;
            if (MethodHandles.Lookup.class == 0) {
                v222 = NativeSupport.raw(a1);
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_1339;
            }
            NativeSupport.raw(a1, v1067, 0, MethodHandles.Lookup.class);
            v1071 = env;
            if (String.class == 0) {
                v222 = NativeSupport.raw(a1);
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_1339;
            }
            NativeSupport.raw(a1, v1067, 1, String.class);
            v1073 = env;
            if (MethodType.class == 0) {
                v222 = NativeSupport.raw(a1);
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_1339;
            }
            NativeSupport.raw(a1, v1067, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                v222 = NativeSupport.exceptionOccurred();
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_1339;
            }
            v1076 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                v222 = NativeSupport.exceptionOccurred();
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_1339;
            }
            v222 = NativeSupport.exceptionOccurred();
            v224 = env;
            if (Pl.class == 0) {
                // goto LABEL_1271;
            }
            // goto LABEL_1339;
            if (MethodHandles.Lookup.class == 0) {
                v222 = NativeSupport.exceptionOccurred();
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_1339;
            }
            v1078 = env;
            if (self.findStatic == 0) {
                v222 = NativeSupport.raw(a1);
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_1339;
            }
            v3632 = NativeSupport.raw(a1, aBxes);
            v3708 = v1064.findStatic();
            if (NativeSupport.hasException()) {
                v222 = NativeSupport.exceptionOccurred();
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_1339;
            }
            v222 = NativeSupport.exceptionOccurred();
            v224 = env;
            if (Pl.class == 0) {
                // goto LABEL_1271;
            }
            // goto LABEL_1339;
            v1082 = env;
            if (Class.class == 0) {
                v222 = NativeSupport.raw(a1);
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_1339;
            }
            v1083 = NativeSupport.raw(a1, 2, Class.class, 0, v3632, v1076);
            if (Long.class == 0) {
                v222 = NativeSupport.exceptionOccurred();
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_1339;
            }
            v1087 = env;
            if (Long.TYPE == 0) {
                v222 = NativeSupport.raw(a1);
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_1339;
            }
            v1089 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v1083[0] = v1089;
            v1083[1] = Long.TYPE;
            if (MethodType.class == 0) {
                v222 = NativeSupport.exceptionOccurred();
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_1339;
            }
            v1092 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                v222 = NativeSupport.exceptionOccurred();
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_1339;
            }
            v1094 = env;
            if (Object.class == 0) {
                v222 = NativeSupport.raw(a1);
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_1339;
            }
            v1095 = NativeSupport.raw(a1, 3, Object.class, 0, v1083);
            v1095[0] = v1064;
            v1095[1] = "\u00cd";
            v1095[2] = v1092;
            if (InternalUtil.class == 0) {
                v222 = NativeSupport.exceptionOccurred();
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_1339;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                v222 = NativeSupport.exceptionOccurred();
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_1339;
            }
            v3702 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                v222 = NativeSupport.exceptionOccurred();
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_1339;
            }
            if (InternalUtil.spreadOf == 0) {
                v222 = NativeSupport.exceptionOccurred();
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // label LABEL_1339:
                if ((NativeSupport.raw(a1, v222, Pl.class)) == 0) {
                    if ((v222 instanceof Pl) == 0) {
                        // goto LABEL_3635;
                    }
                    // label LABEL_2542:
                    // goto LABEL_2543;
                }
                // goto LABEL_1340;
            }
            v3702 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                v222 = NativeSupport.exceptionOccurred();
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_1339;
            }
            v1101 = NewGlobalRef(v3702);
            v3702 = sub_46EF4360ED20(a1, 36992, v1101);
        }
        v1050 = env;
        if (Object.class == 0) {
            // label LABEL_1334:
            v1169 = NativeSupport.raw(a1);
            // goto LABEL_1330;
        }
        v1103 = NativeSupport.raw(a1, 2, Object.class, 0, v1051);
        if (Long.class == 0) {
            // goto LABEL_1329;
        }
        if (Long.class == 0) {
            // goto LABEL_1329;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_1329;
        }
        v1109 = Long.valueOf();
        v1103[0] = v1109;
        if (NativeSupport.hasException()) {
            // goto LABEL_1328;
        }
        v1110 = Long.valueOf();
        v1103[1] = v1110;
        if (NativeSupport.hasException()) {
            // goto LABEL_1328;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_1329;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_1329;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_1329;
        }
        v1114 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_1328;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_1328;
        }
        if (((int)(NativeSupport.raw(36996, v3702))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_1328;
            }
            if (lookup == 0) {
                // goto LABEL_1328;
            }
            v1116 = Object.lookup();
            // goto LABEL_1328;
            v1118 = env;
            v1119 = NativeSupport.raw(a1, 3, Class.class, 0);
            v1118 = env;
            NativeSupport.raw(a1, v1119, 0, MethodHandles.Lookup.class);
            v1118 = env;
            NativeSupport.raw(a1, v1119, 1, String.class);
            v1118 = env;
            NativeSupport.raw(a1, v1119, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_1328;
            }
            v1125 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_1328;
            }
            // goto LABEL_1328;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_1328;
            }
            v1127 = env;
            if (self.findStatic == 0) {
                v1168 = NativeSupport.raw(a1);
                // label LABEL_1338:
                v224 = env;
                if (Pl.class == 0) {
                    // goto LABEL_1271;
                }
                // goto LABEL_1339;
            }
            NativeSupport.raw(a1, aBxes);
            v3708 = v1116.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_1328;
            }
            if (Boolean.class == 0) {
                // goto LABEL_1328;
            }
            v1133 = env;
            if (Boolean.TYPE == 0) {
                // label LABEL_1335:
                v1168 = NativeSupport.raw(a1);
                // goto LABEL_1338;
            }
            NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
            v1118 = env;
            v1135 = NativeSupport.raw(a1, 4, Class.class, 0);
            v1118 = env;
            NativeSupport.raw(a1, v1135, 0, Object.class);
            v1135[1] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_1328;
            }
            v1133 = env;
            v1142 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v1135[2] = v1142;
            v1135[3] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_1328;
            }
            v1145 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_1328;
            }
            v1118 = env;
            v1147 = NativeSupport.raw(a1, 3, Object.class, 0, v1135, v1125);
            v1147[0] = v1116;
            v1147[1] = "\u00cf";
            v1147[2] = v1145;
            if (InternalUtil.class == 0) {
                // goto LABEL_1328;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_1328;
            }
            v3702 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_1328;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_1328;
            }
            v3702 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_1328;
            }
            v1153 = NewGlobalRef(v3702);
            v3702 = sub_46EF4360ED20(a1, 36996, v1153);
            // goto LABEL_1315;
            // goto LABEL_1333;
            // goto LABEL_1335;
            // label LABEL_1333:
            v1168 = NativeSupport.raw(a1);
            // goto LABEL_1338;
        }
        // label LABEL_1315:
        v1050 = env;
        if (Object.class == 0) {
            // goto LABEL_1334;
        }
        v1155 = NativeSupport.raw(a1, 4, Object.class, 0, v1103);
        v1155[0] = v222;
        v1155[1] = v1114;
        if (Long.class == 0) {
            // goto LABEL_1329;
        }
        if (Long.class == 0) {
            // goto LABEL_1329;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_1329;
        }
        v1161 = Long.valueOf();
        v1155[2] = v1161;
        if (NativeSupport.hasException()) {
            // goto LABEL_1328;
        }
        v1162 = Long.valueOf();
        v1155[3] = v1162;
        if (NativeSupport.hasException()) {
            // goto LABEL_1328;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_1329;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_1329;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_1329;
        }
        v1166 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // label LABEL_1328:
            v1168 = NativeSupport.exceptionOccurred();
            // goto LABEL_1338;
        }
        // label LABEL_1329:
        v1169 = NativeSupport.exceptionOccurred();
        // label LABEL_1330:
        v228 = env;
        if (Pl.class == 0) {
            // goto LABEL_3511;
        }
        if ((NativeSupport.raw(a1, v1169, Pl.class)) != 0) {
            // label LABEL_1340:
            // goto LABEL_1341;
        }
        // goto LABEL_1332;
        v3703 = (int)(v1166.method());
        if (NativeSupport.hasException()) {
            // goto LABEL_1328;
        }
        if (((int)v3703) == 0) {
            if (self == 0) {
                v1461 = env;
                if (NullPointerException.class == 0) {
                    // label LABEL_2538:
                    v1444 = NativeSupport.raw(a1);
                    // goto LABEL_2972;
                }
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                if (NativeSupport.hasException()) {
                    // goto LABEL_1634;
                }
            }
            if (hr.class == 0) {
                // goto LABEL_2971;
            }
            if (self.n == 0) {
                // goto LABEL_2971;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_1634;
            }
            if (((int)(NativeSupport.raw(37005, v3702))) != 0) {
                // goto LABEL_2585;
            }
            if (Object.class == 0) {
                // goto LABEL_2971;
            }
            if (lookup == 0) {
                // goto LABEL_2971;
            }
            v1464 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_1634;
            }
            // goto LABEL_2971;
            v1176 = env;
            if (Class.class == 0) {
                // goto LABEL_2596;
            }
            v1466 = NativeSupport.raw(a1, 3, Class.class, 0);
            v1468 = env;
            NativeSupport.raw(a1, v1466, 0, MethodHandles.Lookup.class);
            v1468 = env;
            NativeSupport.raw(a1, v1466, 1, String.class);
            v1468 = env;
            NativeSupport.raw(a1, v1466, 2, MethodType.class);
            if (MethodType.methodType == 0) {
                // goto LABEL_1634;
            }
            v1474 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_1634;
            }
            // goto LABEL_1634;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_1634;
            }
            v1476 = env;
            if (self.findStatic == 0) {
                v1501 = NativeSupport.raw(a1);
                // goto LABEL_2540;
            }
            NativeSupport.raw(a1, aBxes);
            v1464.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_1634;
            }
            if (Void.class == 0) {
                // goto LABEL_1634;
            }
            v1482 = env;
            if (Void.TYPE == 0) {
                // goto LABEL_1636;
            }
            NativeSupport.raw(a1, Void.class, Void.TYPE);
            v1468 = env;
            if (Class.class == 0) {
                // goto LABEL_1635;
            }
            v1484 = NativeSupport.raw(a1, 3, Class.class, 0);
            v1468 = env;
            if (Object.class == 0) {
                // goto LABEL_1635;
            }
            NativeSupport.raw(a1, v1484, 0, Object.class);
            if (Long.class == 0) {
                // label LABEL_1634:
                v1501 = NativeSupport.exceptionOccurred();
                // label LABEL_2540:
                v558 = env;
                if (Pl.class == 0) {
                    // goto LABEL_2976;
                }
                if ((NativeSupport.raw(a1, v1501, Pl.class)) == 0) {
                    // goto LABEL_3635;
                }
                // goto LABEL_2542;
            }
            v1482 = env;
            if (Long.TYPE == 0) {
                // label LABEL_1636:
                v1501 = NativeSupport.raw(a1);
                // goto LABEL_2540;
            }
            v1490 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v1484[1] = v1490;
            v1484[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_1634;
            }
            v1493 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_1634;
            }
            v1468 = env;
            v1495 = NativeSupport.raw(a1, 3, Object.class, 0, v1484, v1474);
            v1495[0] = v1464;
            v1495[1] = "\u00cf";
            v1495[2] = v1493;
            if (InternalUtil.class == 0) {
                // goto LABEL_1634;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_1634;
            }
            v3702 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_1634;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_1634;
            }
            v3702 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_1634;
            }
            v2542 = NewGlobalRef(v3702);
            v3702 = sub_46EF4360ED20(a1, 37005, v2542);
            // label LABEL_2585:
            v1176 = env;
            if (Object.class == 0) {
                // goto LABEL_2596;
            }
            v2544 = NativeSupport.raw(a1, 3, Object.class, 0);
            v2544[0] = self.n;
            if (Long.class == 0) {
                // goto LABEL_2971;
            }
            if (Long.class == 0) {
                // goto LABEL_2971;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_2971;
            }
            v2550 = Long.valueOf();
            v2544[1] = v2550;
            if (NativeSupport.hasException()) {
                // goto LABEL_2971;
            }
            v2551 = Long.valueOf();
            v2544[2] = v2551;
            if (NativeSupport.hasException()) {
                // goto LABEL_2971;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_2971;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_2971;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_2971;
            }
            InternalUtil.invokeSpread();
            v2556 = env;
            if ((NativeSupport.raw(a1)) == 0) {
                // goto LABEL_4;
            }
            // goto LABEL_2971;
            v1444 = NativeSupport.raw(a1);
            // goto LABEL_2972;
            // label LABEL_1635:
            v1501 = NativeSupport.raw(a1);
            // goto LABEL_2540;
        }
        if (((int)(NativeSupport.raw(37009, v3702))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v1213 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v1215 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v1215[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v1215[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v1215[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v1221 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v3708 = v1213.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v1226 = new Class[2];
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v1226[0] = Long.TYPE;
            v1226[1] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v1234 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v1236 = new Object[3];
            v1236[0] = v1213;
            v1236[1] = "\u00cd";
            v1236[2] = v1234;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v3702 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v3702 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v1242 = NewGlobalRef(v3702);
            v3702 = sub_46EF4360ED20(a1, 37009, v1242);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v1244 = new Object[2];
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v1249 = Long.valueOf();
        v1244[0] = v1249;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v1250 = Long.valueOf();
        v1244[1] = v1250;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v1254 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(37010, v3702))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v1256 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v1258 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v1258[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v1258[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v1258[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v1264 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v3708 = v1256.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v1269 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v1269[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v1269[1] = Long.TYPE;
            v1269[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v1278 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v1280 = new Object[3];
            v1280[0] = v1256;
            v1280[1] = "\u00cf";
            v1280[2] = v1278;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v3702 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v3702 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v1286 = NewGlobalRef(v3702);
            v3702 = sub_46EF4360ED20(a1, 37010, v1286);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v1288 = new Object[3];
        v1288[0] = v1254;
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v1293 = Long.valueOf();
        v1288[1] = v1293;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v1294 = Long.valueOf();
        v1288[2] = v1294;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v1298 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (lz.class == 0) {
            v222 = NativeSupport.exceptionOccurred();
            v558 = env;
            if ((NativeSupport.raw(a1, v222, Pl.class)) == 0) {
                // goto LABEL_3635;
            }
            if (((int)(NativeSupport.raw(37012, v3702))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                if (lookup == 0) {
                    // goto LABEL_4;
                }
                v1504 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v1506 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                v1506[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                v1506[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v1506[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_4;
                }
                v1513 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_4;
                }
                v1504.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v1518 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v1518[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_4;
                }
                v1518[1] = Long.TYPE;
                v1518[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v1527 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v1529 = new Object[3];
                v1529[0] = v1504;
                v1529[1] = "O";
                v1529[2] = v1527;
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_4;
                }
                v3702 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_4;
                }
                v3702 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v1535 = NewGlobalRef(v3702);
                v3702 = sub_46EF4360ED20(a1, 37012, v1535);
            }
            v1537 = new Object[3];
            v1537[0] = v222;
            v1542 = Long.valueOf();
            v1537[1] = v1542;
            v1543 = Long.valueOf();
            v1537[2] = v1543;
            v1547 = InternalUtil.invokeSpread();
            if (v1547 == 0) {
                if (NullPointerException.class == 0) {
                    // goto LABEL_4;
                }
                // goto LABEL_3624;
            }
            // goto LABEL_3607;
            // goto LABEL_4;
            // goto LABEL_2976;
        }
        if ((v1547 == 0) || ((v1547 instanceof lz) == 0)) {
            // label LABEL_2628:
            if (self == 0) {
                if (NullPointerException.class == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
            }
            if (hr.class == 0) {
                // goto LABEL_4;
            }
            if (self.n == 0) {
                // goto LABEL_4;
            }
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(37028, v3702))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                if (lookup == 0) {
                    // goto LABEL_4;
                }
                v2594 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v2596 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                v2596[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                v2596[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v2596[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_4;
                }
                v2603 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_4;
                }
                v2594.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Void.class == 0) {
                    // goto LABEL_4;
                }
                if (Void.TYPE == 0) {
                    // goto LABEL_4;
                }
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v2611 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v2611[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_4;
                }
                v2611[1] = Long.TYPE;
                v2611[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v2620 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v2622 = new Object[3];
                v2622[0] = v2594;
                v2622[1] = "\u00cf";
                v2622[2] = v2620;
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_4;
                }
                v3702 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_4;
                }
                v3702 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v2628 = NewGlobalRef(v3702);
                v3702 = sub_46EF4360ED20(a1, 37028, v2628);
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v2630 = new Object[3];
            v2630[0] = self.n;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_4;
            }
            v2635 = Long.valueOf();
            v2630[1] = v2635;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v2636 = Long.valueOf();
            v2630[2] = v2636;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_4;
            }
            InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_31;
        }
        if (lz.class == 0) {
            // goto LABEL_4;
        }
        if ((v1298 instanceof lz) == 0) {
            // goto LABEL_2915;
        }
        if (((int)(NativeSupport.raw(37013, v3702))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v1302 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v1304 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v1304[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v1304[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v1304[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v1310 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v3708 = v1302.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v1315 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v1315[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v1315[1] = Long.TYPE;
            v1315[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v1324 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v1326 = new Object[3];
            v1326[0] = v1302;
            v1326[1] = "\u00cf";
            v1326[2] = v1324;
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v3702 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v3702 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v1332 = NewGlobalRef(v3702);
            v3702 = sub_46EF4360ED20(a1, 37013, v1332);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v1334 = new Object[3];
        v1334[0] = v1298;
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v1339 = Long.valueOf();
        v1334[1] = v1339;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v1340 = Long.valueOf();
        v1334[2] = v1340;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v1343 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (((int)(NativeSupport.raw(37014, v3702))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            if (lookup == 0) {
                // goto LABEL_4;
            }
            v1345 = Object.lookup();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v1347 = new Class[3];
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            v1347[0] = MethodHandles.Lookup.class;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            v1347[1] = String.class;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v1347[2] = MethodType.class;
            if (MethodType.methodType == 0) {
                // goto LABEL_4;
            }
            v1353 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_4;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_4;
            }
            if (self.findStatic == 0) {
                // goto LABEL_4;
            }
            v3712 = v1345.findStatic();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Boolean.class == 0) {
                // goto LABEL_4;
            }
            if (Boolean.TYPE == 0) {
                // goto LABEL_4;
            }
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            v1361 = new Class[3];
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v1361[0] = Object.class;
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.TYPE == 0) {
                // goto LABEL_4;
            }
            v1361[1] = Long.TYPE;
            v1361[2] = Long.TYPE;
            if (MethodType.class == 0) {
                // goto LABEL_4;
            }
            v1370 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v1372 = new Object[3];
            v1372[0] = v1345;
            v1372[1] = "O";
            v1372[2] = v1370;
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_4;
            }
            v3702 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_4;
            }
            v3702 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v1376 = NewGlobalRef(v3702);
            v3702 = sub_46EF4360ED20(a1, 37014, v1376);
        }
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v1378 = new Object[3];
        v1378[0] = v1343;
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_4;
        }
        v1383 = Long.valueOf();
        v1378[1] = v1383;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v1384 = Long.valueOf();
        v1378[2] = v1384;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_4;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_4;
        }
        v1388 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Boolean.class == 0) {
            // goto LABEL_4;
        }
        if (self.booleanValue == 0) {
            // goto LABEL_4;
        }
        v3703 = (int)(v1388.booleanValue());
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v3708 = v3703;
        if (((int)v3703) == 0) {
            v3703 = 0;
            v3704 = 10614;
            v3705 = hr.a ^ 0x33BC78A03EB3165B;
            if (((int)(NativeSupport.raw(37018, v3702))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                if (lookup == 0) {
                    // goto LABEL_4;
                }
                v1552 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v1554 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                v1554[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                v1554[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v1554[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_4;
                }
                v1561 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_4;
                }
                v3712 = v1552.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Integer.class == 0) {
                    // goto LABEL_4;
                }
                if (Integer.TYPE == 0) {
                    // goto LABEL_4;
                }
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v1570 = new Class[2];
                v1570[0] = Integer.TYPE;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_4;
                }
                v1570[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v1577 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v1579 = new Object[3];
                v1579[0] = v1552;
                v1579[1] = "c";
                v1579[2] = v1577;
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_4;
                }
                v3702 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_4;
                }
                v3702 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v1585 = NewGlobalRef(v3702);
                v3702 = sub_46EF4360ED20(a1, 37018, v1585);
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v1587 = new Object[2];
            if (Integer.class == 0) {
                // goto LABEL_4;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_4;
            }
            v1591 = Integer.valueOf();
            v1587[0] = v1591;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_4;
            }
            v1595 = Long.valueOf();
            v1587[1] = v1595;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_4;
            }
            v1599 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Integer.class == 0) {
                // goto LABEL_4;
            }
            if (self.intValue == 0) {
                // goto LABEL_4;
            }
            v3704 = v1599.intValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            // goto LABEL_1723;
        }
        v3703 = v3708;
        v3704 = 23387;
        v3705 = hr.a ^ 0x2D140FBF05EB646C;
        if (((int)(NativeSupport.raw(37020, v3702))) == 0) {
            if (Object.class == 0) {
                // goto LABEL_1579;
            }
            if (lookup == 0) {
                // goto LABEL_1579;
            }
            v1391 = Object.lookup();
            // goto LABEL_1579;
            v1393 = env;
            if (Class.class == 0) {
                // goto LABEL_2493;
            }
            v1394 = NativeSupport.raw(a1, 3, Class.class, 0);
            v1393 = env;
            if (MethodHandles.Lookup.class == 0) {
                // goto LABEL_2493;
            }
            NativeSupport.raw(a1, v1394, 0, MethodHandles.Lookup.class);
            v1393 = env;
            if (String.class == 0) {
                // goto LABEL_2493;
            }
            NativeSupport.raw(a1, v1394, 1, String.class);
            v1393 = env;
            if (MethodType.class == 0) {
                // goto LABEL_2493;
            }
            NativeSupport.raw(a1, v1394, 2, MethodType.class);
            v1401 = MethodType.methodType();
            v1403 = env;
            if (self.findStatic == 0) {
                v1443 = NativeSupport.raw(a1);
                // goto LABEL_2494;
            }
            NativeSupport.raw(a1, "a");
            v3712 = v1391.findStatic();
            v1409 = env;
            if (Integer.TYPE == 0) {
                // goto LABEL_2492;
            }
            NativeSupport.raw(a1, Integer.class, Integer.TYPE);
            v1393 = env;
            if (Class.class == 0) {
                // goto LABEL_2493;
            }
            v1412 = NativeSupport.raw(a1, 2, Class.class, 0);
            v1412[0] = Integer.TYPE;
            v1409 = env;
            v1417 = NativeSupport.raw(a1, Long.class, Long.TYPE);
            v1412[1] = v1417;
            if (MethodType.class == 0) {
                // goto LABEL_1579;
            }
            v1419 = MethodType.methodType();
            if (NativeSupport.hasException()) {
                // goto LABEL_1579;
            }
            v1393 = env;
            v1421 = NativeSupport.raw(a1, 3, Object.class, 0, v1412, v1401);
            v1421[0] = v1391;
            v1421[1] = "c";
            v1421[2] = v1419;
            if (InternalUtil.class == 0) {
                // goto LABEL_1579;
            }
            if (InternalUtil.invokeMethodHandle == 0) {
                // goto LABEL_1579;
            }
            v3702 = InternalUtil.invokeMethodHandle();
            if (NativeSupport.hasException()) {
                // goto LABEL_1579;
            }
            if (InternalUtil.spreadOf == 0) {
                // goto LABEL_1579;
            }
            v3702 = InternalUtil.spreadOf();
            if (NativeSupport.hasException()) {
                // goto LABEL_1579;
            }
            v1427 = NewGlobalRef(v3702);
            v3702 = sub_46EF4360ED20(a1, 37020, v1427);
            // goto LABEL_1563;
            // label LABEL_2493:
            v1443 = NativeSupport.raw(a1);
            // goto LABEL_2494;
            // label LABEL_2492:
            v1443 = NativeSupport.raw(a1);
            // goto LABEL_2494;
            // label LABEL_1579:
            v1443 = NativeSupport.exceptionOccurred();
            // label LABEL_2494:
            v2449 = env;
            if (Pl.class == 0) {
                NativeSupport.raw(a1);
                // goto LABEL_3635;
            }
            if ((NativeSupport.raw(a1, v1443, Pl.class)) == 0) {
                // label LABEL_3635:
                Throw(v1443);
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(37026, v3702))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                if (lookup == 0) {
                    // goto LABEL_4;
                }
                v2451 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v2453 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                v2453[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                v2453[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v2453[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_4;
                }
                v2460 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_4;
                }
                v2451.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v2465 = new Class[3];
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v2465[0] = Object.class;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_4;
                }
                v2465[1] = Long.TYPE;
                v2465[2] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v2474 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v2476 = new Object[3];
                v2476[0] = v2451;
                v2476[1] = "O";
                v2476[2] = v2474;
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_4;
                }
                v3702 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_4;
                }
                v3702 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v2482 = NewGlobalRef(v3702);
                v3702 = sub_46EF4360ED20(a1, 37026, v2482);
            }
            v2484 = new Object[3];
            v2484[0] = v1443;
            v2489 = Long.valueOf();
            v2484[1] = v2489;
            v2490 = Long.valueOf();
            v2484[2] = v2490;
            v2494 = InternalUtil.invokeSpread();
            if (v2494 == 0) {
                if (NullPointerException.class == 0) {
                    // goto LABEL_4;
                }
                // goto LABEL_3624;
            }
            // goto LABEL_3607;
            // goto LABEL_4;
        }
        // label LABEL_1563:
        v1393 = env;
        if (Object.class == 0) {
            // goto LABEL_2493;
        }
        v1429 = NativeSupport.raw(a1, 2, Object.class, 0);
        if (Integer.class == 0) {
            // goto LABEL_1579;
        }
        if (Integer.class == 0) {
            // goto LABEL_1579;
        }
        if (Integer.valueOf == 0) {
            // goto LABEL_1579;
        }
        v1433 = Integer.valueOf();
        v1429[0] = v1433;
        if (NativeSupport.hasException()) {
            // goto LABEL_1579;
        }
        if (Long.class == 0) {
            // goto LABEL_1579;
        }
        if (Long.class == 0) {
            // goto LABEL_1579;
        }
        if (Long.valueOf == 0) {
            // goto LABEL_1579;
        }
        v1437 = Long.valueOf();
        v1429[1] = v1437;
        if (NativeSupport.hasException()) {
            // goto LABEL_1579;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_1579;
        }
        if (InternalUtil.class == 0) {
            // goto LABEL_1579;
        }
        if (InternalUtil.invokeSpread == 0) {
            // goto LABEL_1579;
        }
        v1441 = InternalUtil.invokeSpread();
        if (NativeSupport.hasException()) {
            // goto LABEL_1579;
        }
        if (Integer.class == 0) {
            // goto LABEL_1579;
        }
        if (self.intValue == 0) {
            // goto LABEL_1579;
        }
        v3704 = v1441.intValue();
        if (NativeSupport.hasException()) {
            // goto LABEL_1579;
        }
        // label LABEL_1723:
        v3718 = WORD2(v3710);
        v1601 = v2494 ^ v3704;
        v3719 = hr.a ^ 0x469563E233BD5E79;
        v3728 = hr.a ^ 0x5A284B671577BF9F;
        v3727 = hr.a ^ 0x4651593EF7E8E4EF;
        v3726 = hr.a ^ 0x79033E9BE4347316;
        v3725 = hr.a ^ 0x538C337D3D108C3;
        v1605 = 0;
        while (2) {
            v3712 = v1605;
            v3703 = v3708 ^ v1601;
            v3704 = 24897;
            if (((int)(NativeSupport.raw(37106, v3702))) == 0) {
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                if (lookup == 0) {
                    // goto LABEL_4;
                }
                v1607 = Object.lookup();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v1609 = new Class[3];
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                v1609[0] = MethodHandles.Lookup.class;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                v1609[1] = String.class;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v1609[2] = MethodType.class;
                if (MethodType.methodType == 0) {
                    // goto LABEL_4;
                }
                v1616 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // goto LABEL_4;
                if (MethodHandles.Lookup.class == 0) {
                    // goto LABEL_4;
                }
                if (self.findStatic == 0) {
                    // goto LABEL_4;
                }
                v1607.findStatic();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Integer.class == 0) {
                    // goto LABEL_4;
                }
                if (Integer.TYPE == 0) {
                    // goto LABEL_4;
                }
                if (Class.class == 0) {
                    // goto LABEL_4;
                }
                v1625 = new Class[2];
                v1625[0] = Integer.TYPE;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.TYPE == 0) {
                    // goto LABEL_4;
                }
                v1625[1] = Long.TYPE;
                if (MethodType.class == 0) {
                    // goto LABEL_4;
                }
                v1632 = MethodType.methodType();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v1634 = new Object[3];
                v1634[0] = v1607;
                v1634[1] = "c";
                v1634[2] = v1632;
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeMethodHandle == 0) {
                    // goto LABEL_4;
                }
                v3702 = InternalUtil.invokeMethodHandle();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.spreadOf == 0) {
                    // goto LABEL_4;
                }
                v3702 = InternalUtil.spreadOf();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v1640 = NewGlobalRef(v3702);
                v3702 = sub_46EF4360ED20(a1, 37106, v1640);
            }
            if (Object.class == 0) {
                // goto LABEL_4;
            }
            v1642 = new Object[2];
            if (Integer.class == 0) {
                // goto LABEL_4;
            }
            if (Integer.valueOf == 0) {
                // goto LABEL_4;
            }
            v1646 = Integer.valueOf();
            v1642[0] = v1646;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Long.class == 0) {
                // goto LABEL_4;
            }
            if (Long.valueOf == 0) {
                // goto LABEL_4;
            }
            v1650 = Long.valueOf();
            v1642[1] = v1650;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (InternalUtil.class == 0) {
                // goto LABEL_4;
            }
            if (InternalUtil.invokeSpread == 0) {
                // goto LABEL_4;
            }
            v1654 = InternalUtil.invokeSpread();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Integer.class == 0) {
                // goto LABEL_4;
            }
            if (self.intValue == 0) {
                // goto LABEL_4;
            }
            v3704 = v1654.intValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v1656 = v3703 ^ v3704;
            v3703 = v3703 ^ v3704;
            if (((int)v3712) >= 0xFF) {
            } else {
                v1657 = v3712 + 1;
            }
            v3712 = v1657;
            switch (v3703) {
                case 0:
                    // goto LABEL_2174;
                case 1:
                    if (0 != 0) {
                        // goto LABEL_3102;
                    }
                    // goto LABEL_2602;
                    v2558 = env;
                    if (NullPointerException.class == 0) {
                        v222 = NativeSupport.raw(a1);
                        v2831 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_3551;
                        }
                        if ((NativeSupport.raw(a1, v222, Pl.class)) == 0) {
                            if ((v222 instanceof Pl) == 0) {
                                // goto LABEL_3635;
                            }
                            // label LABEL_3559:
                            // goto LABEL_3282;
                        }
                        // goto LABEL_3138;
                    }
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_3008;
                    }
                    // label LABEL_2602:
                    if (hr.class == 0) {
                        // goto LABEL_3099;
                    }
                    if (self.h == 0) {
                        // goto LABEL_3099;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_3008;
                    }
                    if (((int)(NativeSupport.raw(37081, v3702))) != 0) {
                        // goto LABEL_2991;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_3008;
                    }
                    if (lookup == 0) {
                        // goto LABEL_3008;
                    }
                    v2561 = Object.lookup();
                    // goto LABEL_3008;
                    v2563 = env;
                    if (Class.class == 0) {
                        // goto LABEL_2626;
                    }
                    v2564 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v2563 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_2626;
                    }
                    NativeSupport.raw(a1, v2564, 0, MethodHandles.Lookup.class);
                    v2563 = env;
                    if (String.class == 0) {
                        // goto LABEL_2626;
                    }
                    NativeSupport.raw(a1, v2564, 1, String.class);
                    v2563 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_2626;
                    }
                    NativeSupport.raw(a1, v2564, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_3008;
                    }
                    v2571 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_3008;
                    }
                    // goto LABEL_3008;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_3008;
                    }
                    v2573 = env;
                    if (self.findStatic == 0) {
                        v2590 = NativeSupport.raw(a1);
                        // goto LABEL_3009;
                    }
                    v3649 = NativeSupport.raw(a1, aBxes);
                    v2561.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_3008;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_3008;
                    }
                    v2563 = env;
                    if (Class.class == 0) {
                        // goto LABEL_2626;
                    }
                    v2579 = NativeSupport.raw(a1, 3, Class.class, 0, v3649, v2571);
                    v2579[0] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_3008;
                    }
                    v2583 = env;
                    if (Long.TYPE == 0) {
                        v2590 = NativeSupport.raw(a1);
                        // goto LABEL_3009;
                    }
                    v2585 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v2579[1] = v2585;
                    v2579[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_3008;
                    }
                    v2588 = MethodType.methodType();
                    v2563 = env;
                    if (NativeSupport.hasException()) {
                        // label LABEL_2626:
                        v2590 = NativeSupport.raw(a1);
                        // goto LABEL_3009;
                    }
                    v2945 = NativeSupport.raw(a1, 3, Object.class, 0, v2579);
                    v2945[0] = v2561;
                    v2945[1] = "\u00cf";
                    v2945[2] = v2588;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_3008;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_3008;
                    }
                    v3702 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_3008;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_3008;
                    }
                    v3702 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_3008;
                    }
                    v2951 = NewGlobalRef(v3702);
                    v3702 = sub_46EF4360ED20(a1, 37081, v2951);
                    // label LABEL_2991:
                    v2953 = env;
                    if (Object.class == 0) {
                        v3059 = NativeSupport.raw(a1);
                        // goto LABEL_3136;
                    }
                    v2954 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v2954[0] = v222.h;
                    if (Long.class == 0) {
                        // goto LABEL_3099;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_3099;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_3099;
                    }
                    v2960 = Long.valueOf();
                    v2954[1] = v2960;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_3008;
                    }
                    v2961 = Long.valueOf();
                    v2954[2] = v2961;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_3008;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_3099;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_3099;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_3099;
                    }
                    v2965 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_3008;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_3008;
                    }
                    if (Boolean.class == 0) {
                        // goto LABEL_3099;
                    }
                    v2967 = v2965 instanceof Boolean;
                    if (v2967 != 0) {
                        if (Boolean.class == 0) {
                            // goto LABEL_3099;
                        }
                        if (self.booleanValue == 0) {
                            // goto LABEL_3099;
                        }
                        if (v2965 != 0) {
                            v3703 = (int)(v2965.booleanValue());
                            if (NativeSupport.hasException()) {
                                // label LABEL_3008:
                                v2590 = NativeSupport.exceptionOccurred();
                                // label LABEL_3009:
                                v228 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_3511;
                                }
                                if ((NativeSupport.raw(a1, v2590, Pl.class)) == 0) {
                                    if ((v2590 instanceof Pl) == 0) {
                                        // goto LABEL_3635;
                                    }
                                    // goto LABEL_3559;
                                }
                                // label LABEL_3138:
                                if (((int)(NativeSupport.raw(37084, v3702))) != 0) {
                                    // goto LABEL_3324;
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_3518;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_3518;
                                }
                                v3088 = Object.lookup();
                                // goto LABEL_3518;
                                v3090 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_3515;
                                }
                                v3091 = NativeSupport.raw(a1, 3, Class.class, 0);
                                v3090 = env;
                                // label LABEL_3515:
                                v3228 = NativeSupport.raw(a1);
                                // goto LABEL_3556;
                                NativeSupport.raw(a1, v3091, 2, v3094);
                                if (methodType == 0) {
                                    // goto LABEL_3518;
                                }
                                v3098 = Object.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_3518;
                                }
                                // goto LABEL_3518;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_3518;
                                }
                                v3100 = env;
                                if (self.findStatic == 0) {
                                    v3228 = NativeSupport.raw(a1);
                                    // label LABEL_3556:
                                    v2447 = env;
                                    if (Pl.class == 0) {
                                        // goto LABEL_3634;
                                    }
                                    v3227 = NativeSupport.raw(a1, v3228, Pl.class);
                                    // label LABEL_3558:
                                    if (v3227 == 0) {
                                        // goto LABEL_3635;
                                    }
                                    // goto LABEL_3559;
                                }
                                v3660 = NativeSupport.raw(a1, aBxes);
                                v3088.findStatic();
                                if (NativeSupport.hasException()) {
                                    // label LABEL_3518:
                                    v3228 = NativeSupport.exceptionOccurred();
                                    // goto LABEL_3556;
                                }
                                v3106 = env;
                                v3107 = NativeSupport.raw(a1, 3, Class.class, 0, v3660, v3098);
                                v3106 = env;
                                NativeSupport.raw(a1, v3107, 0, Object.class);
                                if (Long.class == 0) {
                                    // goto LABEL_3166;
                                }
                                v3112 = env;
                                if (Long.TYPE == 0) {
                                    v3125 = NativeSupport.raw(a1);
                                    // goto LABEL_3280;
                                }
                                v3114 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                v3107[1] = v3114;
                                v3107[2] = Long.TYPE;
                                if (MethodType.class == 0) {
                                    // goto LABEL_3166;
                                }
                                v3117 = Object.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_3166;
                                }
                                v3106 = env;
                                v3119 = NativeSupport.raw(a1, 3, Object.class, 0, v3107);
                                v3119[0] = v3088;
                                v3119[1] = "O";
                                v3119[2] = v3117;
                                // label LABEL_3166:
                                v3125 = NativeSupport.exceptionOccurred();
                                // label LABEL_3280:
                                if ((v3125 instanceof Pl) == 0) {
                                    // goto LABEL_3622;
                                }
                                // label LABEL_3282:
                                if (((int)(NativeSupport.raw(37085, v3702))) == 0) {
                                    if (Object.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (lookup == 0) {
                                        // goto LABEL_4;
                                    }
                                    v3231 = Object.lookup();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    // goto LABEL_4;
                                    if (Class.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v3233 = new Class[3];
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v3233[0] = MethodHandles.Lookup.class;
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v3233[1] = String.class;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v3233[2] = MethodType.class;
                                    if (MethodType.methodType == 0) {
                                        // goto LABEL_4;
                                    }
                                    v3240 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    // goto LABEL_4;
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.findStatic == 0) {
                                        // goto LABEL_4;
                                    }
                                    v3231.findStatic();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    // goto LABEL_4;
                                    if (Class.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v3245 = new Class[3];
                                    if (Object.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v3245[0] = Object.class;
                                    if (Long.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (Long.TYPE == 0) {
                                        // goto LABEL_4;
                                    }
                                    v3245[1] = Long.TYPE;
                                    v3245[2] = Long.TYPE;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v3254 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (Object.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v3256 = new Object[3];
                                    v3256[0] = v3231;
                                    v3256[1] = "O";
                                    v3256[2] = v3254;
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (InternalUtil.invokeMethodHandle == 0) {
                                        // goto LABEL_4;
                                    }
                                    v3702 = InternalUtil.invokeMethodHandle();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (InternalUtil.spreadOf == 0) {
                                        // goto LABEL_4;
                                    }
                                    v3702 = InternalUtil.spreadOf();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v3262 = NewGlobalRef(v3702);
                                    v3702 = sub_46EF4360ED20(a1, 37085, v3262);
                                }
                                v3264 = new Object[3];
                                v3264[0] = v3125;
                                v3269 = Long.valueOf();
                                v3264[1] = v3269;
                                v3270 = Long.valueOf();
                                v3264[2] = v3270;
                                v3274 = InternalUtil.invokeSpread();
                                if (v3274 != 0) {
                                    // goto LABEL_3607;
                                }
                                // goto LABEL_3624;
                                // goto LABEL_4;
                                v3275 = NewGlobalRef(v3702);
                                v3702 = sub_46EF4360ED20(a1, 37084, v3275);
                                // label LABEL_3324:
                                v3090 = env;
                                v3277 = NativeSupport.raw(a1, 3, Object.class, 0);
                                v3277[0] = v3274;
                                v3283 = Long.valueOf();
                                v3277[1] = v3283;
                                v3284 = Long.valueOf();
                                v3277[2] = v3284;
                                v3288 = InternalUtil.invokeSpread();
                                if (v3288 != 0) {
                                    Throw();
                                } else {
                                    v3496 = env;
                                    if (NullPointerException.class == 0) {
                                        v3228 = NativeSupport.raw(a1);
                                        // goto LABEL_3556;
                                    }
                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                }
                                // goto LABEL_3518;
                                // goto LABEL_3515;
                                v3125 = NativeSupport.raw(a1);
                                // goto LABEL_3280;
                                // label LABEL_3563:
                                v222 = NativeSupport.exceptionOccurred();
                                // goto LABEL_3564;
                            }
                            if (((int)v3288) != 0) {
                                // label LABEL_3102:
                                if (self == 0) {
                                    v3066 = env;
                                    if (NullPointerException.class == 0) {
                                        v3068 = NativeSupport.raw(a1);
                                        // label LABEL_3169:
                                        v2447 = env;
                                        if (Pl.class == 0) {
                                            // goto LABEL_3634;
                                        }
                                        if ((NativeSupport.raw(a1, v3068, Pl.class)) == 0) {
                                            // goto LABEL_3635;
                                        }
                                        if (((int)(NativeSupport.raw(37087, v3702))) == 0) {
                                            if (Object.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (lookup == 0) {
                                                // goto LABEL_4;
                                            }
                                            v3128 = Object.lookup();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            // goto LABEL_4;
                                            if (Class.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v3130 = new Class[3];
                                            if (MethodHandles.Lookup.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v3130[0] = MethodHandles.Lookup.class;
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v3130[1] = String.class;
                                            if (MethodType.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v3130[2] = MethodType.class;
                                            if (MethodType.methodType == 0) {
                                                // goto LABEL_4;
                                            }
                                            v3137 = MethodType.methodType();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            // goto LABEL_4;
                                            if (MethodHandles.Lookup.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.findStatic == 0) {
                                                // goto LABEL_4;
                                            }
                                            v3128.findStatic();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            // goto LABEL_4;
                                            if (Class.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v3142 = new Class[3];
                                            if (Object.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v3142[0] = Object.class;
                                            if (Long.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (Long.TYPE == 0) {
                                                // goto LABEL_4;
                                            }
                                            v3142[1] = Long.TYPE;
                                            v3142[2] = Long.TYPE;
                                            if (MethodType.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v3151 = MethodType.methodType();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (Object.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            v3153 = new Object[3];
                                            v3153[0] = v3128;
                                            v3153[1] = "O";
                                            v3153[2] = v3151;
                                            if (InternalUtil.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                // goto LABEL_4;
                                            }
                                            v3702 = InternalUtil.invokeMethodHandle();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (InternalUtil.spreadOf == 0) {
                                                // goto LABEL_4;
                                            }
                                            v3702 = InternalUtil.spreadOf();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            v3159 = NewGlobalRef(v3702);
                                            v3702 = sub_46EF4360ED20(a1, 37087, v3159);
                                        }
                                        v3161 = new Object[3];
                                        v3161[0] = v3068;
                                        v3166 = Long.valueOf();
                                        v3161[1] = v3166;
                                        v3167 = Long.valueOf();
                                        v3161[2] = v3167;
                                        v3171 = InternalUtil.invokeSpread();
                                        // goto LABEL_3209;
                                        // goto LABEL_4;
                                    }
                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_3108;
                                    }
                                }
                                // label LABEL_3108:
                                v3068 = NativeSupport.exceptionOccurred();
                                // goto LABEL_3169;
                                if (((int)v3171) != 0) {
                                    // goto LABEL_4;
                                }
                            }
                            if (((int)(NativeSupport.raw(37088, v3702))) == 0) {
                                if (Object.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_4;
                                }
                                v3173 = Object.lookup();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                // goto LABEL_4;
                                if (Class.class == 0) {
                                    // goto LABEL_4;
                                }
                                v3175 = new Class[3];
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_4;
                                }
                                v3175[0] = MethodHandles.Lookup.class;
                                if (String.class == 0) {
                                    // goto LABEL_4;
                                }
                                v3175[1] = String.class;
                                if (MethodType.class == 0) {
                                    // goto LABEL_4;
                                }
                                v3175[2] = MethodType.class;
                                if (MethodType.methodType == 0) {
                                    // goto LABEL_4;
                                }
                                v3182 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                // goto LABEL_4;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (self.findStatic == 0) {
                                    // goto LABEL_4;
                                }
                                v3173.findStatic();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                // goto LABEL_4;
                                if (Class.class == 0) {
                                    // goto LABEL_4;
                                }
                                v3187 = new Class[2];
                                if (Long.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (Long.TYPE == 0) {
                                    // goto LABEL_4;
                                }
                                v3187[0] = Long.TYPE;
                                v3187[1] = Long.TYPE;
                                if (MethodType.class == 0) {
                                    // goto LABEL_4;
                                }
                                v3195 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_4;
                                }
                                v3197 = new Object[3];
                                v3197[0] = v3173;
                                v3197[1] = "O";
                                v3197[2] = v3195;
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    // goto LABEL_4;
                                }
                                v3702 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    // goto LABEL_4;
                                }
                                v3702 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v3203 = NewGlobalRef(v3702);
                                v3702 = sub_46EF4360ED20(a1, 37088, v3203);
                            }
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            v3205 = new Object[2];
                            if (Long.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Long.valueOf == 0) {
                                // goto LABEL_4;
                            }
                            v3210 = Long.valueOf();
                            v3205[0] = v3210;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            v3211 = Long.valueOf();
                            v3205[1] = v3211;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_4;
                            }
                            if (InternalUtil.invokeSpread == 0) {
                                // goto LABEL_4;
                            }
                            v3215 = InternalUtil.invokeSpread();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (0 != 0) {
                                // goto LABEL_3456;
                            }
                            if (CEb.class == 0) {
                                v222 = NativeSupport.exceptionOccurred();
                                v2831 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_3551;
                                }
                                if ((NativeSupport.raw(a1, v222, Pl.class)) == 0) {
                                    v3291 = v222 instanceof Pl;
                                    // label LABEL_3632:
                                    if (v3291 == 0) {
                                        // goto LABEL_3635;
                                    }
                                    // goto LABEL_3633;
                                }
                                // label LABEL_3522:
                                if (((int)(NativeSupport.raw(37089, v3702))) == 0) {
                                    if (Object.class == 0) {
                                        // goto LABEL_3628;
                                    }
                                    if (lookup == 0) {
                                        // goto LABEL_3628;
                                    }
                                    v3500 = Object.lookup();
                                    // goto LABEL_3628;
                                    v3502 = env;
                                    if (Class.class == 0) {
                                        // goto LABEL_3625;
                                    }
                                    v3503 = NativeSupport.raw(a1, 3, Class.class, 0);
                                    v3502 = env;
                                    // label LABEL_3625:
                                    v3539 = NativeSupport.raw(a1);
                                    // goto LABEL_3630;
                                    NativeSupport.raw(a1, v3503, 2, v3506);
                                    if (methodType == 0) {
                                        // goto LABEL_3628;
                                    }
                                    v3510 = Object.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_3628;
                                    }
                                    // goto LABEL_3628;
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_3628;
                                    }
                                    v3512 = env;
                                    if (self.findStatic == 0) {
                                        v3539 = NativeSupport.raw(a1);
                                        // label LABEL_3630:
                                        v2447 = env;
                                        if (Pl.class == 0) {
                                            // goto LABEL_3634;
                                        }
                                        v3291 = NativeSupport.raw(a1, v3539, Pl.class);
                                        // goto LABEL_3632;
                                    }
                                    v3669 = NativeSupport.raw(a1, aBxes);
                                    v3500.findStatic();
                                    if (NativeSupport.hasException()) {
                                        // label LABEL_3628:
                                        v3539 = NativeSupport.exceptionOccurred();
                                        // goto LABEL_3630;
                                    }
                                    if (Pl.class == 0) {
                                        // goto LABEL_3563;
                                    }
                                    v3518 = env;
                                    if (Class.class == 0) {
                                        // goto LABEL_3552;
                                    }
                                    v3519 = NativeSupport.raw(a1, 3, Class.class, 0, v3669, v3510);
                                    v3518 = env;
                                    if (Object.class == 0) {
                                        // goto LABEL_3552;
                                    }
                                    NativeSupport.raw(a1, v3519, 0, Object.class);
                                    if (Long.class == 0) {
                                        // goto LABEL_3550;
                                    }
                                    v3524 = env;
                                    if (Long.TYPE == 0) {
                                        v3537 = NativeSupport.raw(a1);
                                        // goto LABEL_3566;
                                    }
                                    v3526 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                    v3519[1] = v3526;
                                    v3519[2] = Long.TYPE;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_3550;
                                    }
                                    v3529 = Object.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_3550;
                                    }
                                    v3518 = env;
                                    if (Object.class == 0) {
                                        // label LABEL_3552:
                                        v3537 = NativeSupport.raw(a1);
                                        // goto LABEL_3566;
                                    }
                                    v3531 = NativeSupport.raw(a1, 3, Object.class, 0, v3519);
                                    v3531[0] = v3500;
                                    v3531[1] = "O";
                                    v3531[2] = v3529;
                                    // label LABEL_3550:
                                    v3537 = NativeSupport.exceptionOccurred();
                                    // label LABEL_3566:
                                    if ((v3537 instanceof Pl) == 0) {
                                        // goto LABEL_3622;
                                    }
                                    // label LABEL_3568:
                                    if (((int)(NativeSupport.raw(37093, v3702))) == 0) {
                                        if (Object.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (lookup == 0) {
                                            // goto LABEL_4;
                                        }
                                        v3542 = Object.lookup();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        // goto LABEL_4;
                                        if (Class.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v3544 = new Class[3];
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v3544[0] = MethodHandles.Lookup.class;
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v3544[1] = String.class;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v3544[2] = MethodType.class;
                                        if (MethodType.methodType == 0) {
                                            // goto LABEL_4;
                                        }
                                        v3551 = MethodType.methodType();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        // goto LABEL_4;
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.findStatic == 0) {
                                            // goto LABEL_4;
                                        }
                                        v3542.findStatic();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        // goto LABEL_4;
                                        if (Class.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v3556 = new Class[3];
                                        if (Object.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v3556[0] = Object.class;
                                        if (Long.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (Long.TYPE == 0) {
                                            // goto LABEL_4;
                                        }
                                        v3556[1] = Long.TYPE;
                                        v3556[2] = Long.TYPE;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v3565 = MethodType.methodType();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (Object.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v3567 = new Object[3];
                                        v3567[0] = v3542;
                                        v3567[1] = "O";
                                        v3567[2] = v3565;
                                        if (InternalUtil.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (InternalUtil.invokeMethodHandle == 0) {
                                            // goto LABEL_4;
                                        }
                                        v3702 = InternalUtil.invokeMethodHandle();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (InternalUtil.spreadOf == 0) {
                                            // goto LABEL_4;
                                        }
                                        v3702 = InternalUtil.spreadOf();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v3573 = NewGlobalRef(v3702);
                                        v3702 = sub_46EF4360ED20(a1, 37093, v3573);
                                    }
                                    v3575 = new Object[3];
                                    v3575[0] = v3537;
                                    v3580 = Long.valueOf();
                                    v3575[1] = v3580;
                                    v3581 = Long.valueOf();
                                    v3575[2] = v3581;
                                    v3585 = InternalUtil.invokeSpread();
                                    if (v3585 == 0) {
                                        if (NullPointerException.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        // goto LABEL_3624;
                                    }
                                    // goto LABEL_3607;
                                    // goto LABEL_4;
                                    v3586 = NewGlobalRef(v3702);
                                    v3702 = sub_46EF4360ED20(a1, 37089, v3586);
                                }
                                v3502 = env;
                                v3588 = NativeSupport.raw(a1, 3, Object.class, 0, v3205);
                                v3588[0] = v3585;
                                v3594 = Long.valueOf();
                                v3588[1] = v3594;
                                v3595 = Long.valueOf();
                                v3588[2] = v3595;
                                v3599 = InternalUtil.invokeSpread();
                                if (v3599 != 0) {
                                    Throw();
                                } else {
                                    v3601 = env;
                                    if (NullPointerException.class == 0) {
                                        v3539 = NativeSupport.raw(a1);
                                        // goto LABEL_3630;
                                    }
                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                }
                                // goto LABEL_3628;
                                // goto LABEL_3625;
                            }
                            if (CEb.class == 0) {
                                // goto LABEL_3342;
                            }
                            v3219 = env;
                            v3705 = NativeSupport.raw(a1, CEb.class, CEb.W);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_3260;
                            }
                            if (dh.class == 0) {
                                // goto LABEL_3342;
                            }
                            if (self.w == 0) {
                                // goto LABEL_3342;
                            }
                            if (v3599 != 0) {
                                v3703 = v3599.w(&0xC1FBE0F219915FD);
                                if (NativeSupport.hasException()) {
                                    // label LABEL_3260:
                                    v222 = NativeSupport.exceptionOccurred();
                                    v228 = env;
                                    if (Pl.class == 0) {
                                        // goto LABEL_3511;
                                    }
                                    if ((NativeSupport.raw(a1, v222, Pl.class)) == 0) {
                                        if ((v222 instanceof Pl) == 0) {
                                            // goto LABEL_3635;
                                        }
                                        // label LABEL_3633:
                                        // goto LABEL_3568;
                                    }
                                    // goto LABEL_3522;
                                }
                                if (((int)v222) == 0) {
                                    // goto LABEL_4;
                                }
                                v3704 = hr.a >> 48;
                                v3705 = v3718;
                                v3706 = v3715;
                                if (((int)(NativeSupport.raw(37094, v3702))) == 0) {
                                    if (Object.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (lookup == 0) {
                                        // goto LABEL_4;
                                    }
                                    v3714 = Object.lookup();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    // goto LABEL_4;
                                    if (Class.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v3296 = new Class[1];
                                    if (Integer.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (Integer.TYPE == 0) {
                                        // goto LABEL_4;
                                    }
                                    v3296[0] = Integer.TYPE;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (MethodType.methodType == 0) {
                                        // goto LABEL_4;
                                    }
                                    v3709 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (hr.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (MethodHandleNatives.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (MethodHandleNatives.linkMethodHandleConstant == 0) {
                                        // goto LABEL_4;
                                    }
                                    // goto LABEL_4;
                                    if (Class.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v3311 = new Class[5];
                                    if (lz.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v3311[0] = lz.class;
                                    if (Short.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (Short.TYPE == 0) {
                                        // goto LABEL_4;
                                    }
                                    v3311[1] = Short.TYPE;
                                    if (Character.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (Character.TYPE == 0) {
                                        // goto LABEL_4;
                                    }
                                    v3311[2] = Character.TYPE;
                                    if (Integer.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (Integer.TYPE == 0) {
                                        // goto LABEL_4;
                                    }
                                    v3311[3] = Integer.TYPE;
                                    v3311[4] = Integer.TYPE;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v3666 = (int)(((int)(v3311 >>> 32)) >>> 32);
                                    v3329 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v3666 = 6;
                                    v3330 = MethodHandleNatives.linkMethodHandleConstant();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (Class.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v3332 = new Class[1];
                                    v3332[0] = Integer.TYPE;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v3335 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    // goto LABEL_4;
                                    if (Class.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v3337 = new Class[6];
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v3337[0] = MethodHandles.Lookup.class;
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v3337[1] = String.class;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v3337[2] = MethodType.class;
                                    v3337[3] = MethodType.class;
                                    if (MethodHandle.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v3337[4] = MethodHandle.class;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v3337[5] = MethodType.class;
                                    v3345 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    // goto LABEL_4;
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.findStatic == 0) {
                                        // goto LABEL_4;
                                    }
                                    v3714.findStatic();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    // goto LABEL_4;
                                    if (Class.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v3351 = new Class[4];
                                    if (lz.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v3351[0] = lz.class;
                                    if (Short.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (Short.TYPE == 0) {
                                        // goto LABEL_4;
                                    }
                                    v3351[1] = Short.TYPE;
                                    if (Character.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (Character.TYPE == 0) {
                                        // goto LABEL_4;
                                    }
                                    v3351[2] = Character.TYPE;
                                    if (Integer.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (Integer.TYPE == 0) {
                                        // goto LABEL_4;
                                    }
                                    v3351[3] = Integer.TYPE;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v3366 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (Object.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v3369 = new Object[6];
                                    v3369[0] = v3714;
                                    v3369[1] = "apply";
                                    v3369[2] = v3366;
                                    v3369[3] = v3709;
                                    v3369[4] = v3330;
                                    v3369[5] = v3335;
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (InternalUtil.invokeMethodHandle == 0) {
                                        // goto LABEL_4;
                                    }
                                    v3702 = InternalUtil.invokeMethodHandle();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (InternalUtil.spreadOf == 0) {
                                        // goto LABEL_4;
                                    }
                                    v3702 = InternalUtil.spreadOf();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v3375 = NewGlobalRef(v3702);
                                    v3702 = sub_46EF4360ED20(a1, 37094, v3375);
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_4;
                                }
                                v3377 = new Object[4];
                                v3377[0] = v1298;
                                if (Short.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (Short.valueOf == 0) {
                                    // goto LABEL_4;
                                }
                                v3381 = Short.valueOf();
                                v3377[1] = v3381;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (Character.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (Character.valueOf == 0) {
                                    // goto LABEL_4;
                                }
                                v3385 = Character.valueOf();
                                v3377[2] = v3385;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (Integer.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (Integer.valueOf == 0) {
                                    // goto LABEL_4;
                                }
                                v3389 = Integer.valueOf();
                                v3377[3] = v3389;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (InternalUtil.invokeSpread == 0) {
                                    // goto LABEL_4;
                                }
                                v3393 = InternalUtil.invokeSpread();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (((int)(NativeSupport.raw(37099, v3702))) == 0) {
                                    if (Object.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (lookup == 0) {
                                        // goto LABEL_4;
                                    }
                                    v3395 = Object.lookup();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    // goto LABEL_4;
                                    if (Class.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v3397 = new Class[3];
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v3397[0] = MethodHandles.Lookup.class;
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v3397[1] = String.class;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v3397[2] = MethodType.class;
                                    if (MethodType.methodType == 0) {
                                        // goto LABEL_4;
                                    }
                                    v3404 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    // goto LABEL_4;
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.findStatic == 0) {
                                        // goto LABEL_4;
                                    }
                                    v3715 = v3395.findStatic();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (Void.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (Void.TYPE == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (Class.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v3412 = new Class[3];
                                    if (Object.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v3412[0] = Object.class;
                                    if (Long.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (Long.TYPE == 0) {
                                        // goto LABEL_4;
                                    }
                                    v3412[1] = Long.TYPE;
                                    v3412[2] = Long.TYPE;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v3421 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (Object.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v3423 = new Object[3];
                                    v3423[0] = v3395;
                                    v3423[1] = "O";
                                    v3423[2] = v3421;
                                    if (InternalUtil.invokeMethodHandle == 0) {
                                        // goto LABEL_4;
                                    }
                                    v3702 = InternalUtil.invokeMethodHandle();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (InternalUtil.spreadOf == 0) {
                                        // goto LABEL_4;
                                    }
                                    v3702 = InternalUtil.spreadOf();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v3427 = NewGlobalRef(v3702);
                                    v3702 = sub_46EF4360ED20(a1, 37099, v3427);
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_4;
                                }
                                v3429 = new Object[3];
                                v3429[0] = v3393;
                                if (Long.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (Long.valueOf == 0) {
                                    // goto LABEL_4;
                                }
                                v3434 = Long.valueOf();
                                v3429[1] = v3434;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v3435 = Long.valueOf();
                                v3429[2] = v3435;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (InternalUtil.invokeSpread == 0) {
                                    // goto LABEL_4;
                                }
                                InternalUtil.invokeSpread();
                                if ((NativeSupport.hasException()) || (NativeSupport.hasException())) {
                                    // goto LABEL_4;
                                }
                                // label LABEL_3456:
                                if (CEb.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (CEb.W == 0) {
                                    // goto LABEL_4;
                                }
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (dh.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (self.y == 0) {
                                    // goto LABEL_4;
                                }
                                if (v3215 != 0) {
                                    v3215.y(self);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v3704 = 3479;
                                    v3705 = hr.a ^ 0x4BFDC8EA80BFB2A3;
                                    if (((int)(NativeSupport.raw(37102, v3702))) == 0) {
                                        if (Object.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (lookup == 0) {
                                            // goto LABEL_4;
                                        }
                                        v3444 = Object.lookup();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        // goto LABEL_4;
                                        if (Class.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v3446 = new Class[3];
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v3446[0] = MethodHandles.Lookup.class;
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v3446[1] = String.class;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v3446[2] = MethodType.class;
                                        if (MethodType.methodType == 0) {
                                            // goto LABEL_4;
                                        }
                                        v3453 = MethodType.methodType();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        // goto LABEL_4;
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.findStatic == 0) {
                                            // goto LABEL_4;
                                        }
                                        v3444.findStatic();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (Integer.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (Integer.TYPE == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (Class.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v3462 = new Class[2];
                                        v3462[0] = Integer.TYPE;
                                        if (Long.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (Long.TYPE == 0) {
                                            // goto LABEL_4;
                                        }
                                        v3462[1] = Long.TYPE;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v3469 = MethodType.methodType();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (Object.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v3471 = new Object[3];
                                        v3471[0] = v3444;
                                        v3471[1] = "c";
                                        v3471[2] = v3469;
                                        if (InternalUtil.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (InternalUtil.invokeMethodHandle == 0) {
                                            // goto LABEL_4;
                                        }
                                        v3702 = InternalUtil.invokeMethodHandle();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (InternalUtil.spreadOf == 0) {
                                            // goto LABEL_4;
                                        }
                                        v3702 = InternalUtil.spreadOf();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v3477 = NewGlobalRef(v3702);
                                        v3702 = sub_46EF4360ED20(a1, 37102, v3477);
                                    }
                                    v3479 = new Object[2];
                                    v3483 = Integer.valueOf();
                                    v3479[0] = v3483;
                                    v3487 = Long.valueOf();
                                    v3479[1] = v3487;
                                    v3491 = InternalUtil.invokeSpread();
                                    v3704 = v3491.intValue();
                                    self.b = (int)v3704;
                                } else {
                                    // goto LABEL_3624;
                                }
                                // goto LABEL_4;
                            }
                            v3219 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // label LABEL_3342:
                            v3293 = NativeSupport.exceptionOccurred();
                            // goto LABEL_3520;
                            v3293 = NativeSupport.raw(a1);
                            // label LABEL_3520:
                            v2831 = env;
                            if (Pl.class == 0) {
                                // goto LABEL_3551;
                            }
                            if ((NativeSupport.raw(a1, v3293, Pl.class)) == 0) {
                                if ((v3293 instanceof Pl) == 0) {
                                    // goto LABEL_3635;
                                }
                                // goto LABEL_3633;
                            }
                            // goto LABEL_3522;
                        }
        }
                    v3064 = env;
                    if (ClassCastException.class == 0) {
                        v3059 = NativeSupport.raw(a1);
                        // label LABEL_3136:
                        v2831 = env;
                        if (Pl.class == 0) {
                            // goto LABEL_3551;
                        }
                        if ((NativeSupport.raw(a1, v3059, Pl.class)) == 0) {
                            v3227 = v3059 instanceof Pl;
                            // goto LABEL_3558;
                        }
                        // goto LABEL_3138;
                    }
                    NativeSupport.raw(a1, ClassCastException.class, unk_46EF43BC18C8);
                    // label LABEL_3099:
                    v3059 = NativeSupport.exceptionOccurred();
                    // goto LABEL_3136;
                case 2:
                    // goto LABEL_4;
                case 3:
                    if (((int)(NativeSupport.raw(37029, v3702))) != 0) {
                        // goto LABEL_1798;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_2481;
                    }
                    if (lookup == 0) {
                        // goto LABEL_2481;
                    }
                    v1664 = Object.lookup();
                    // goto LABEL_2481;
                    v1666 = env;
                    if (Class.class == 0) {
                        // goto LABEL_2476;
                    }
                    v1667 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v1666 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_2476;
                    }
                    NativeSupport.raw(a1, v1667, 0, MethodHandles.Lookup.class);
                    v1666 = env;
                    if (String.class == 0) {
                        // goto LABEL_2476;
                    }
                    NativeSupport.raw(a1, v1667, 1, String.class);
                    v1666 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_2476;
                    }
                    NativeSupport.raw(a1, v1667, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_2481;
                    }
                    v1674 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_2481;
                    }
                    // goto LABEL_2481;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_2481;
                    }
                    v1676 = env;
                    if (self.findStatic == 0) {
                        // goto LABEL_2673;
                    }
                    v3643 = NativeSupport.raw(a1, aBxes);
                    v1664.findStatic();
                    // goto LABEL_2481;
                    v1666 = env;
                    if (Class.class == 0) {
                        // goto LABEL_2476;
                    }
                    v1680 = NativeSupport.raw(a1, 2, Class.class, 0, v3643, v1674);
                    if (Long.class == 0) {
                        // goto LABEL_2481;
                    }
                    v1684 = env;
                    if (Long.TYPE == 0) {
                        // goto LABEL_2674;
                    }
                    v1686 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v1680[0] = v1686;
                    v1680[1] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_2481;
                    }
                    v1689 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_2481;
                    }
                    v1666 = env;
                    if (Object.class == 0) {
                        // goto LABEL_2476;
                    }
                    v1691 = NativeSupport.raw(a1, 3, Object.class, 0, v1680);
                    v1691[0] = v1664;
                    v1691[1] = "\u00cd";
                    v1691[2] = v1689;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_2481;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_2481;
                    }
                    v3702 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_2481;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_2481;
                    }
                    v3702 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_2481;
                    }
                    v1697 = NewGlobalRef(v3702);
                    v3702 = sub_46EF4360ED20(a1, 37029, v1697);
                    // label LABEL_1798:
                    v1666 = env;
                    if (Object.class == 0) {
                        // goto LABEL_2476;
                    }
                    v1699 = NativeSupport.raw(a1, 2, Object.class, 0);
                    if (Long.class == 0) {
                        // goto LABEL_2481;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_2481;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_2481;
                    }
                    v1704 = Long.valueOf();
                    v1699[0] = v1704;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_2481;
                    }
                    v1705 = Long.valueOf();
                    v1699[1] = v1705;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_2481;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_2481;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_2481;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_2481;
                    }
                    v1709 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_2481;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_2481;
                    }
                    if (((int)(NativeSupport.raw(37032, v3702))) != 0) {
                        // goto LABEL_1839;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_2481;
                    }
                    if (lookup == 0) {
                        // goto LABEL_2481;
                    }
                    v1711 = Object.lookup();
                    // goto LABEL_2481;
                    v1666 = env;
                    if (Class.class == 0) {
                        // goto LABEL_2476;
                    }
                    v1713 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v1666 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_2476;
                    }
                    NativeSupport.raw(a1, v1713, 0, MethodHandles.Lookup.class);
                    v1666 = env;
                    if (String.class == 0) {
                        // goto LABEL_2476;
                    }
                    NativeSupport.raw(a1, v1713, 1, String.class);
                    v1666 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_2476;
                    }
                    NativeSupport.raw(a1, v1713, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_2481;
                    }
                    v1720 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_2481;
                    }
                    // goto LABEL_2481;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_2481;
                    }
                    v1676 = env;
                    if (self.findStatic == 0) {
                        // label LABEL_2673:
                        v2442 = NativeSupport.raw(a1);
                        // goto LABEL_2675;
                    }
                    NativeSupport.raw(a1, aBxes);
                    v1711.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_2481;
                    }
                    if (Boolean.class == 0) {
                        // goto LABEL_2481;
                    }
                    v1684 = env;
                    if (Boolean.TYPE == 0) {
                        // goto LABEL_2674;
                    }
                    NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                    v1666 = env;
                    // label LABEL_2476:
                    v2442 = NativeSupport.raw(a1);
                    // goto LABEL_2675;
                    NativeSupport.raw(a1, v1728, 0, v1729);
                    if (Long.class == 0) {
                        // goto LABEL_2481;
                    }
                    v1684 = env;
                    v1734 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v1728[1] = v1734;
                    v1728[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_2481;
                    }
                    v1737 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_2481;
                    }
                    v1666 = env;
                    if (Object.class == 0) {
                        // goto LABEL_2476;
                    }
                    v1739 = NativeSupport.raw(a1, 3, Object.class, 0, v1728, v1720);
                    v1739[0] = v1711;
                    v1739[1] = "O";
                    v1739[2] = v1737;
                    // label LABEL_2481:
                    v2442 = NativeSupport.exceptionOccurred();
                    // goto LABEL_2675;
                    v1745 = NewGlobalRef(v3702);
                    v3702 = sub_46EF4360ED20(a1, 37032, v1745);
                    // label LABEL_1839:
                    v1666 = env;
                    if (Object.class == 0) {
                        // goto LABEL_2476;
                    }
                    v1747 = NativeSupport.raw(a1, 3, Object.class, 0, v1699);
                    v1747[0] = v1709;
                    if (Long.class == 0) {
                        // goto LABEL_2481;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_2481;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_2481;
                    }
                    v1752 = Long.valueOf();
                    v1747[1] = v1752;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_2481;
                    }
                    v1753 = Long.valueOf();
                    v1747[2] = v1753;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_2481;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_2481;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_2481;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_2481;
                    }
                    v1757 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_2481;
                    }
                    if (Boolean.class == 0) {
                        // goto LABEL_2481;
                    }
                    if (self.booleanValue == 0) {
                        // goto LABEL_2481;
                    }
                    v3703 = (int)(v1757.booleanValue());
                    if (NativeSupport.hasException()) {
                        // goto LABEL_2481;
                    }
                    if (v3215 == 0) {
                        if (((int)v3703) != 0) {
                            if (((int)(NativeSupport.raw(37044, v3702))) == 0) {
                                if (Object.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_4;
                                }
                                v1762 = Object.lookup();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                // goto LABEL_4;
                                if (Class.class == 0) {
                                    // goto LABEL_4;
                                }
                                v1764 = new Class[3];
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_4;
                                }
                                v1764[0] = MethodHandles.Lookup.class;
                                if (String.class == 0) {
                                    // goto LABEL_4;
                                }
                                v1764[1] = String.class;
                                if (MethodType.class == 0) {
                                    // goto LABEL_4;
                                }
                                v1764[2] = MethodType.class;
                                if (MethodType.methodType == 0) {
                                    // goto LABEL_4;
                                }
                                v1771 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                // goto LABEL_4;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (self.findStatic == 0) {
                                    // goto LABEL_4;
                                }
                                v1762.findStatic();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                // goto LABEL_4;
                                if (Class.class == 0) {
                                    // goto LABEL_4;
                                }
                                v1776 = new Class[3];
                                if (Object.class == 0) {
                                    // goto LABEL_4;
                                }
                                v1776[0] = Object.class;
                                if (Long.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (Long.TYPE == 0) {
                                    // goto LABEL_4;
                                }
                                v1776[1] = Long.TYPE;
                                v1776[2] = Long.TYPE;
                                if (MethodType.class == 0) {
                                    // goto LABEL_4;
                                }
                                v1785 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_4;
                                }
                                v1787 = new Object[3];
                                v1787[0] = v1762;
                                v1787[1] = "\u00cf";
                                v1787[2] = v1785;
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    // goto LABEL_4;
                                }
                                v3702 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    // goto LABEL_4;
                                }
                                v3702 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v1793 = NewGlobalRef(v3702);
                                v3702 = sub_46EF4360ED20(a1, 37044, v1793);
                            }
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            v1795 = new Object[3];
                            v1795[0] = v3709;
                            if (Long.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Long.valueOf == 0) {
                                // goto LABEL_4;
                            }
                            v1800 = Long.valueOf();
                            v1795[1] = v1800;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            v1801 = Long.valueOf();
                            v1795[2] = v1801;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_4;
                            }
                            if (InternalUtil.invokeSpread == 0) {
                                // goto LABEL_4;
                            }
                            v1805 = InternalUtil.invokeSpread();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (self == 0) {
                                if (NullPointerException.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                            }
                            if (hr.class == 0) {
                                // goto LABEL_4;
                            }
                            if (self.j == 0) {
                                // goto LABEL_4;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (((int)(NativeSupport.raw(37046, v3702))) == 0) {
                                if (Object.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_4;
                                }
                                v1809 = Object.lookup();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                // goto LABEL_4;
                                if (Class.class == 0) {
                                    // goto LABEL_4;
                                }
                                v1811 = new Class[3];
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_4;
                                }
                                v1811[0] = MethodHandles.Lookup.class;
                                if (String.class == 0) {
                                    // goto LABEL_4;
                                }
                                v1811[1] = String.class;
                                if (MethodType.class == 0) {
                                    // goto LABEL_4;
                                }
                                v1811[2] = MethodType.class;
                                if (MethodType.methodType == 0) {
                                    // goto LABEL_4;
                                }
                                v1818 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                // goto LABEL_4;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (self.findStatic == 0) {
                                    // goto LABEL_4;
                                }
                                v1809.findStatic();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (Boolean.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (Boolean.TYPE == 0) {
                                    // goto LABEL_4;
                                }
                                if (Class.class == 0) {
                                    // goto LABEL_4;
                                }
                                v1826 = new Class[4];
                                if (Object.class == 0) {
                                    // goto LABEL_4;
                                }
                                v1826[0] = Object.class;
                                v1826[1] = Object.class;
                                if (Long.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (Long.TYPE == 0) {
                                    // goto LABEL_4;
                                }
                                v1826[2] = Long.TYPE;
                                v1826[3] = Long.TYPE;
                                if (MethodType.class == 0) {
                                    // goto LABEL_4;
                                }
                                v1836 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_4;
                                }
                                v1838 = new Object[3];
                                v1838[0] = v1809;
                                v1838[1] = "\u00cf";
                                v1838[2] = v1836;
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    // goto LABEL_4;
                                }
                                v3702 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    // goto LABEL_4;
                                }
                                v3702 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v1844 = NewGlobalRef(v3702);
                                v3702 = sub_46EF4360ED20(a1, 37046, v1844);
                            }
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            v1846 = new Object[4];
                            v1846[0] = v1805;
                            v1846[1] = self.j;
                            if (Long.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Long.valueOf == 0) {
                                // goto LABEL_4;
                            }
                            v1851 = Long.valueOf();
                            v1846[2] = v1851;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            v1852 = Long.valueOf();
                            v1846[3] = v1852;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_4;
                            }
                            if (InternalUtil.invokeSpread == 0) {
                                // goto LABEL_4;
                            }
                            v1856 = InternalUtil.invokeSpread();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (Boolean.class == 0) {
                                // goto LABEL_4;
                            }
                            if (self.booleanValue == 0) {
                                // goto LABEL_4;
                            }
                            v3703 = (int)(v1856.booleanValue());
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            // goto LABEL_1941;
                        }
                        if (self == 0) {
                            v2681 = env;
                            if (NullPointerException.class == 0) {
                                // goto LABEL_3264;
                            }
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_3112;
                            }
                        }
                        if (hr.class == 0) {
                            // goto LABEL_3112;
                        }
                        if (self.n == 0) {
                            // goto LABEL_3112;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_3112;
                        }
                        if (((int)(NativeSupport.raw(37040, v3702))) != 0) {
                            // goto LABEL_2743;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_3112;
                        }
                        if (lookup == 0) {
                            // goto LABEL_3112;
                        }
                        v2684 = Object.lookup();
                        // goto LABEL_3112;
                        v2644 = env;
                        if (Class.class == 0) {
                            // goto LABEL_3070;
                        }
                        v2686 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v2644 = env;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_3070;
                        }
                        NativeSupport.raw(a1, v2686, 0, MethodHandles.Lookup.class);
                        v2644 = env;
                        if (String.class == 0) {
                            // goto LABEL_3070;
                        }
                        NativeSupport.raw(a1, v2686, 1, String.class);
                        v2644 = env;
                        if (MethodType.class == 0) {
                            // goto LABEL_3070;
                        }
                        NativeSupport.raw(a1, v2686, 2, MethodType.class);
                        // label LABEL_3112:
                        v2733 = NativeSupport.exceptionOccurred();
                        // goto LABEL_3265;
                        v2654 = env;
                        NativeSupport.raw(a1, aBxes);
                        v2684.findStatic();
                        v2681 = env;
                        if (Void.TYPE == 0) {
                            // goto LABEL_3264;
                        }
                        NativeSupport.raw(a1, Void.class, Void.TYPE);
                        v2644 = env;
                        if (Class.class == 0) {
                            // goto LABEL_3070;
                        }
                        v2701 = NativeSupport.raw(a1, 3, Class.class, 0);
                        v2644 = env;
                        if (Object.class == 0) {
                            // goto LABEL_3070;
                        }
                        NativeSupport.raw(a1, v2701, 0, Object.class);
                        if (Long.class == 0) {
                            // goto LABEL_3112;
                        }
                        v2681 = env;
                        if (Long.TYPE == 0) {
                            // goto LABEL_3264;
                        }
                        v2707 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                        v2701[1] = v2707;
                        v2701[2] = Long.TYPE;
                        v2710 = MethodType.class.method();
                        v2644 = env;
                        if (Object.class == 0) {
                            // goto LABEL_3070;
                        }
                        v2712 = NativeSupport.raw(a1, 3, Object.class, 0, v2701, v2693);
                        v2712[0] = v2684;
                        v2712[1] = "\u00cf";
                        v2712[2] = v2710;
                        v3702 = InternalUtil.invokeMethodHandle();
                        v3702 = InternalUtil.spreadOf();
                        v2718 = NewGlobalRef(v3702);
                        v3702 = sub_46EF4360ED20(a1, 37040, v2718);
                        // label LABEL_2743:
                        v2644 = env;
                        v2720 = NativeSupport.raw(a1, 3, Object.class, 0);
                        v2720[0] = self.n;
                        v2726 = Long.valueOf();
                        v2720[1] = v2726;
                        v2727 = Long.valueOf();
                        v2720[2] = v2727;
                        InternalUtil.invokeSpread();
                        v2732 = env;
                        if (NativeSupport.hasException()) {
                            v2733 = NativeSupport.raw(a1);
                            // goto LABEL_3265;
                        }
                        if ((NativeSupport.raw(a1)) == 0) {
                            // goto LABEL_4;
                        }
                        // goto LABEL_3112;
                        // label LABEL_3070:
                        v2733 = NativeSupport.raw(a1);
                        // goto LABEL_3265;
                        // goto LABEL_3112;
                        // label LABEL_3071:
                        v2733 = NativeSupport.raw(a1);
                        // goto LABEL_3265;
                    }
                    // label LABEL_1941:
                    if (v3703 != 0) {
                        // goto LABEL_1985;
                    }
                    v3703 = v3708;
                    v3704 = 190;
                    if (((int)(NativeSupport.raw(37047, v3702))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        if (lookup == 0) {
                            // goto LABEL_4;
                        }
                        v1859 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        // goto LABEL_4;
                        if (Class.class == 0) {
                            // goto LABEL_4;
                        }
                        v1861 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_4;
                        }
                        v1861[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_4;
                        }
                        v1861[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_4;
                        }
                        v1861[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_4;
                        }
                        v1868 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        // goto LABEL_4;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.findStatic == 0) {
                            // goto LABEL_4;
                        }
                        v1859.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (Integer.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Integer.TYPE == 0) {
                            // goto LABEL_4;
                        }
                        if (Class.class == 0) {
                            // goto LABEL_4;
                        }
                        v1877 = new Class[2];
                        v1877[0] = Integer.TYPE;
                        if (Long.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_4;
                        }
                        v1877[1] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_4;
                        }
                        v1884 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        v1886 = new Object[3];
                        v1886[0] = v1859;
                        v1886[1] = "c";
                        v1886[2] = v1884;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_4;
                        }
                        v3702 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_4;
                        }
                        v3702 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v1892 = NewGlobalRef(v3702);
                        v3702 = sub_46EF4360ED20(a1, 37047, v1892);
                    }
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v1894 = new Object[2];
                    if (Integer.class == 0) {
                        // goto LABEL_4;
                    }
                    if (Integer.valueOf == 0) {
                        // goto LABEL_4;
                    }
                    v1898 = Integer.valueOf();
                    v1894[0] = v1898;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_4;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_4;
                    }
                    v1902 = Long.valueOf();
                    v1894[1] = v1902;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_4;
                    }
                    v1906 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Integer.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.intValue == 0) {
                        // goto LABEL_4;
                    }
                    v3704 = v1906.intValue();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v1601 = v3703 ^ v3704;
                    v1605 = (int)v3712;
                    if (v3215 != 0) {
                        // label LABEL_1985:
                        v3703 = v3708;
                        v3704 = 24897;
                        if (((int)(NativeSupport.raw(37049, v3702, v1605))) == 0) {
                            if (Object.class == 0) {
                                // goto LABEL_2483;
                            }
                            if (lookup == 0) {
                                // goto LABEL_2483;
                            }
                            v1909 = Object.lookup();
                            // goto LABEL_2483;
                            v1911 = env;
                            if (Class.class == 0) {
                                // goto LABEL_2482;
                            }
                            v1912 = NativeSupport.raw(a1, 3, Class.class, 0);
                            v1911 = env;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_2482;
                            }
                            NativeSupport.raw(a1, v1912, 0, MethodHandles.Lookup.class);
                            v1911 = env;
                            if (String.class == 0) {
                                // goto LABEL_2482;
                            }
                            NativeSupport.raw(a1, v1912, 1, String.class);
                            v1911 = env;
                            if (MethodType.class == 0) {
                                // goto LABEL_2482;
                            }
                            NativeSupport.raw(a1, v1912, 2, MethodType.class);
                            if (MethodType.methodType == 0) {
                                // goto LABEL_2483;
                            }
                            v1919 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_2483;
                            }
                            // goto LABEL_2483;
                            if (MethodHandles.Lookup.class == 0) {
                                // goto LABEL_2483;
                            }
                            v1921 = env;
                            if (self.findStatic == 0) {
                                v2444 = NativeSupport.raw(a1);
                                // goto LABEL_2756;
                            }
                            NativeSupport.raw(a1, "a");
                            v1909.findStatic();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_2483;
                            }
                            if (Integer.class == 0) {
                                // goto LABEL_2483;
                            }
                            v1927 = env;
                            if (Integer.TYPE == 0) {
                                // goto LABEL_2755;
                            }
                            NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                            v1911 = env;
                            if (Class.class == 0) {
                                // label LABEL_2482:
                                v2444 = NativeSupport.raw(a1);
                                // label LABEL_2756:
                                v2447 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_3634;
                                }
                                if ((NativeSupport.raw(a1, v2444, Pl.class)) == 0) {
                                    // goto LABEL_3635;
                                }
                                if (((int)(NativeSupport.raw(37052, v3702))) == 0) {
                                    if (Object.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (lookup == 0) {
                                        // goto LABEL_4;
                                    }
                                    v2736 = Object.lookup();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    // goto LABEL_4;
                                    if (Class.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v2738 = new Class[3];
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v2738[0] = MethodHandles.Lookup.class;
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v2738[1] = String.class;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v2738[2] = MethodType.class;
                                    if (MethodType.methodType == 0) {
                                        // goto LABEL_4;
                                    }
                                    v2745 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    // goto LABEL_4;
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.findStatic == 0) {
                                        // goto LABEL_4;
                                    }
                                    v2736.findStatic();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    // goto LABEL_4;
                                    if (Class.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v2750 = new Class[3];
                                    if (Object.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v2750[0] = Object.class;
                                    if (Long.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (Long.TYPE == 0) {
                                        // goto LABEL_4;
                                    }
                                    v2750[1] = Long.TYPE;
                                    v2750[2] = Long.TYPE;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v2759 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (Object.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v2761 = new Object[3];
                                    v2761[0] = v2736;
                                    v2761[1] = "O";
                                    v2761[2] = v2759;
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (InternalUtil.invokeMethodHandle == 0) {
                                        // goto LABEL_4;
                                    }
                                    v3702 = InternalUtil.invokeMethodHandle();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (InternalUtil.spreadOf == 0) {
                                        // goto LABEL_4;
                                    }
                                    v3702 = InternalUtil.spreadOf();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v2767 = NewGlobalRef(v3702);
                                    v3702 = sub_46EF4360ED20(a1, 37052, v2767);
                                }
                                v2769 = new Object[3];
                                v2769[0] = v2444;
                                v2774 = Long.valueOf();
                                v2769[1] = v2774;
                                v2775 = Long.valueOf();
                                v2769[2] = v2775;
                                v2779 = InternalUtil.invokeSpread();
                                if (v2779 == 0) {
                                    if (NullPointerException.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    // goto LABEL_3624;
                                }
                                // goto LABEL_3607;
                                // goto LABEL_4;
                            }
                            v1930 = NativeSupport.raw(a1, 2, Class.class, 0);
                            v1930[0] = Integer.TYPE;
                            if (Long.class == 0) {
                                // goto LABEL_2483;
                            }
                            v1927 = env;
                            if (Long.TYPE == 0) {
                                // label LABEL_2755:
                                v2444 = NativeSupport.raw(a1);
                                // goto LABEL_2756;
                            }
                            v1935 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v1930[1] = v1935;
                            if (MethodType.class == 0) {
                                // goto LABEL_2483;
                            }
                            v1937 = MethodType.methodType();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_2483;
                            }
                            v1911 = env;
                            if (Object.class == 0) {
                                // goto LABEL_2482;
                            }
                            v1939 = NativeSupport.raw(a1, 3, Object.class, 0, v1930, v1919);
                            v1939[0] = v1909;
                            v1939[1] = "c";
                            v1939[2] = v1937;
                            if (InternalUtil.class == 0) {
                                // goto LABEL_2483;
                            }
                            if (InternalUtil.invokeMethodHandle == 0) {
                                // goto LABEL_2483;
                            }
                            v3702 = InternalUtil.invokeMethodHandle();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_2483;
                            }
                            if (InternalUtil.spreadOf == 0) {
                                // goto LABEL_2483;
                            }
                            v3702 = InternalUtil.spreadOf();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_2483;
                            }
                            v1945 = NewGlobalRef(v3702);
                            v3702 = sub_46EF4360ED20(a1, 37049, v1945);
                        }
                        v1911 = env;
                        if (Object.class == 0) {
                            // goto LABEL_2482;
                        }
                        v1947 = NativeSupport.raw(a1, 2, Object.class, 0);
                        if (Integer.class == 0) {
                            // goto LABEL_2483;
                        }
                        if (Integer.class == 0) {
                            // goto LABEL_2483;
                        }
                        if (Integer.valueOf == 0) {
                            // goto LABEL_2483;
                        }
                        v1951 = Integer.valueOf();
                        v1947[0] = v1951;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_2483;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_2483;
                        }
                        if (Long.class == 0) {
                            // goto LABEL_2483;
                        }
                        if (Long.valueOf == 0) {
                            // goto LABEL_2483;
                        }
                        v1955 = Long.valueOf();
                        v1947[1] = v1955;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_2483;
                        }
                        // label LABEL_2483:
                        v2444 = NativeSupport.exceptionOccurred();
                        // goto LABEL_2756;
                        v1601 = v2779 ^ 0xC1FBE0F219915FD;
                        v1605 = v3712;
                        if (v3215 != 0) {
                            // label LABEL_2031:
                            if (((int)(NativeSupport.raw(37053, v3702))) == 0) {
                                if (Object.class == 0) {
                                    // goto LABEL_2480;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_2480;
                                }
                                v1962 = Object.lookup();
                                // goto LABEL_2480;
                                v1964 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_2479;
                                }
                                v1965 = NativeSupport.raw(a1, 3, Class.class, 0);
                                v1964 = env;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_2479;
                                }
                                NativeSupport.raw(a1, v1965, 0, MethodHandles.Lookup.class);
                                v1964 = env;
                                if (String.class == 0) {
                                    // goto LABEL_2479;
                                }
                                NativeSupport.raw(a1, v1965, 1, String.class);
                                v1964 = env;
                                if (MethodType.class == 0) {
                                    // goto LABEL_2479;
                                }
                                NativeSupport.raw(a1, v1965, 2, MethodType.class);
                                if (MethodType.methodType == 0) {
                                    // goto LABEL_2480;
                                }
                                v1972 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_2480;
                                }
                                // goto LABEL_2480;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_2480;
                                }
                                v1974 = env;
                                if (self.findStatic == 0) {
                                    // goto LABEL_2477;
                                }
                                v3646 = NativeSupport.raw(a1, aBxes);
                                v1962.findStatic();
                                // goto LABEL_2480;
                                v1964 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_2479;
                                }
                                v1978 = NativeSupport.raw(a1, 3, Class.class, 0, v3646, v1972);
                                v1964 = env;
                                if (Object.class == 0) {
                                    // goto LABEL_2479;
                                }
                                NativeSupport.raw(a1, v1978, 0, Object.class);
                                if (Long.class == 0) {
                                    // goto LABEL_2480;
                                }
                                v1983 = env;
                                if (Long.TYPE == 0) {
                                    // goto LABEL_2478;
                                }
                                v1985 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                v1978[1] = v1985;
                                v1978[2] = Long.TYPE;
                                if (MethodType.class == 0) {
                                    // goto LABEL_2480;
                                }
                                v1988 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_2480;
                                }
                                v1964 = env;
                                if (Object.class == 0) {
                                    // goto LABEL_2479;
                                }
                                v1990 = NativeSupport.raw(a1, 3, Object.class, 0, v1978);
                                v1990[0] = v1962;
                                v1990[1] = "\u00cf";
                                v1990[2] = v1988;
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_2480;
                                }
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    // goto LABEL_2480;
                                }
                                v3702 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_2480;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    // goto LABEL_2480;
                                }
                                v3702 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_2480;
                                }
                                v1996 = NewGlobalRef(v3702);
                                v3702 = sub_46EF4360ED20(a1, 37053, v1996);
                            }
                            v1964 = env;
                            if (Object.class == 0) {
                                // goto LABEL_2479;
                            }
                            v1998 = NativeSupport.raw(a1, 3, Object.class, 0);
                            v1998[0] = v3709;
                            if (Long.class == 0) {
                                // goto LABEL_2480;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_2480;
                            }
                            if (Long.valueOf == 0) {
                                // goto LABEL_2480;
                            }
                            v2003 = Long.valueOf();
                            v1998[1] = v2003;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_2480;
                            }
                            v2004 = Long.valueOf();
                            v1998[2] = v2004;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_2480;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_2480;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_2480;
                            }
                            if (InternalUtil.invokeSpread == 0) {
                                // goto LABEL_2480;
                            }
                            v2008 = InternalUtil.invokeSpread();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_2480;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_2480;
                            }
                            if (self == 0) {
                                v1983 = env;
                                if (NullPointerException.class == 0) {
                                    // goto LABEL_2478;
                                }
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_2480;
                                }
                            }
                            if (hr.class == 0) {
                                // goto LABEL_2480;
                            }
                            if (self.j == 0) {
                                // goto LABEL_2480;
                            }
                            self.j = v2008;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_2480;
                            }
                            v3704 = 23499;
                            if (((int)(NativeSupport.raw(37056, v3702))) == 0) {
                                if (Object.class == 0) {
                                    // goto LABEL_2480;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_2480;
                                }
                                v2012 = Object.lookup();
                                // goto LABEL_2480;
                                v1964 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_2479;
                                }
                                v2014 = NativeSupport.raw(a1, 3, Class.class, 0);
                                v1964 = env;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_2479;
                                }
                                NativeSupport.raw(a1, v2014, 0, MethodHandles.Lookup.class);
                                v1964 = env;
                                if (String.class == 0) {
                                    // goto LABEL_2479;
                                }
                                NativeSupport.raw(a1, v2014, 1, String.class);
                                v1964 = env;
                                if (MethodType.class == 0) {
                                    // goto LABEL_2479;
                                }
                                NativeSupport.raw(a1, v2014, 2, MethodType.class);
                                if (MethodType.methodType == 0) {
                                    // goto LABEL_2480;
                                }
                                v2021 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_2480;
                                }
                                // goto LABEL_2480;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_2480;
                                }
                                v1974 = env;
                                if (self.findStatic == 0) {
                                    // goto LABEL_2477;
                                }
                                NativeSupport.raw(a1, "a");
                                v2012.findStatic();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_2480;
                                }
                                if (Integer.class == 0) {
                                    // goto LABEL_2480;
                                }
                                v1983 = env;
                                if (Integer.TYPE == 0) {
                                    // goto LABEL_2478;
                                }
                                NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                                v1964 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_2479;
                                }
                                v2030 = NativeSupport.raw(a1, 2, Class.class, 0);
                                v2030[0] = Integer.TYPE;
                                if (Long.class == 0) {
                                    // goto LABEL_2480;
                                }
                                v1983 = env;
                                if (Long.TYPE == 0) {
                                    // label LABEL_2478:
                                    v2443 = NativeSupport.raw(a1);
                                    // goto LABEL_2800;
                                }
                                v2035 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                v2030[1] = v2035;
                                if (MethodType.class == 0) {
                                    // goto LABEL_2480;
                                }
                                v2037 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_2480;
                                }
                                v1964 = env;
                                if (Object.class == 0) {
                                    // goto LABEL_2479;
                                }
                                v2039 = NativeSupport.raw(a1, 3, Object.class, 0, v2030, v2021);
                                v2039[0] = v2012;
                                v2039[1] = "c";
                                v2039[2] = v2037;
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_2480;
                                }
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    // goto LABEL_2480;
                                }
                                v3702 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_2480;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    // goto LABEL_2480;
                                }
                                v3702 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_2480;
                                }
                                v2045 = NewGlobalRef(v3702);
                                v3702 = sub_46EF4360ED20(a1, 37056, v2045);
                            }
                            v1964 = env;
                            if (Object.class == 0) {
                                // goto LABEL_2479;
                            }
                            v2047 = NativeSupport.raw(a1, 2, Object.class, 0);
                            if (Integer.class == 0) {
                                // goto LABEL_2480;
                            }
                            if (Integer.class == 0) {
                                // goto LABEL_2480;
                            }
                            if (Integer.valueOf == 0) {
                                // goto LABEL_2480;
                            }
                            v2051 = Integer.valueOf();
                            v2047[0] = v2051;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_2480;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_2480;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_2480;
                            }
                            if (Long.valueOf == 0) {
                                // goto LABEL_2480;
                            }
                            v2055 = Long.valueOf();
                            v2047[1] = v2055;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_2480;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_2480;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_2480;
                            }
                            if (InternalUtil.invokeSpread == 0) {
                                // goto LABEL_2480;
                            }
                            v2059 = InternalUtil.invokeSpread();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_2480;
                            }
                            if (Integer.class == 0) {
                                // goto LABEL_2480;
                            }
                            if (self.intValue == 0) {
                                // goto LABEL_2480;
                            }
                            v3704 = v2059.intValue();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_2480;
                            }
                            if (self == 0) {
                                v1983 = env;
                                if (NullPointerException.class == 0) {
                                    // goto LABEL_2478;
                                }
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_2480;
                                }
                            }
                            if (hr.class == 0) {
                                // goto LABEL_2480;
                            }
                            if (self.b == 0) {
                                // goto LABEL_2480;
                            }
                            self.b = (int)v3704;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_2480;
                            }
                            if (self == 0) {
                                v1983 = env;
                                if (NullPointerException.class == 0) {
                                    // goto LABEL_2478;
                                }
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_2480;
                                }
                            }
                            if (self.n == 0) {
                                // goto LABEL_2480;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_2480;
                            }
                            if (((int)(NativeSupport.raw(37061, v3702))) == 0) {
                                if (Object.class == 0) {
                                    // goto LABEL_2480;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_2480;
                                }
                                v2066 = Object.lookup();
                                // goto LABEL_2480;
                                v1964 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_2479;
                                }
                                v2068 = NativeSupport.raw(a1, 3, Class.class, 0);
                                v1964 = env;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_2479;
                                }
                                NativeSupport.raw(a1, v2068, 0, MethodHandles.Lookup.class);
                                v1964 = env;
                                if (String.class == 0) {
                                    // goto LABEL_2479;
                                }
                                NativeSupport.raw(a1, v2068, 1, String.class);
                                v1964 = env;
                                if (MethodType.class == 0) {
                                    // goto LABEL_2479;
                                }
                                NativeSupport.raw(a1, v2068, 2, MethodType.class);
                                if (MethodType.methodType == 0) {
                                    // goto LABEL_2480;
                                }
                                v2075 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_2480;
                                }
                                // goto LABEL_2480;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_2480;
                                }
                                v1974 = env;
                                if (self.findStatic == 0) {
                                    // label LABEL_2477:
                                    v2443 = NativeSupport.raw(a1);
                                    // goto LABEL_2800;
                                }
                                NativeSupport.raw(a1, aBxes);
                                v2066.findStatic();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_2480;
                                }
                                if (Void.class == 0) {
                                    // goto LABEL_2480;
                                }
                                v1983 = env;
                                if (Void.TYPE == 0) {
                                    // goto LABEL_2478;
                                }
                                NativeSupport.raw(a1, Void.class, Void.TYPE);
                                v1964 = env;
                                // label LABEL_2479:
                                v2443 = NativeSupport.raw(a1);
                                // goto LABEL_2800;
                                NativeSupport.raw(a1, v2083, 0, v2084);
                                if (Long.class == 0) {
                                    // goto LABEL_2480;
                                }
                                v1983 = env;
                                if (Long.TYPE == 0) {
                                    // goto LABEL_2478;
                                }
                                v2089 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                v2083[1] = v2089;
                                v2083[2] = Long.TYPE;
                                if (MethodType.class == 0) {
                                    // goto LABEL_2480;
                                }
                                v2092 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_2480;
                                }
                                v1964 = env;
                                if (Object.class == 0) {
                                    // goto LABEL_2479;
                                }
                                v2094 = NativeSupport.raw(a1, 3, Object.class, 0, v2083, v2075);
                                v2094[0] = v2066;
                                v2094[1] = "\u00cf";
                                v2094[2] = v2092;
                                // label LABEL_2480:
                                v2443 = NativeSupport.exceptionOccurred();
                                // goto LABEL_2800;
                                v2100 = NewGlobalRef(v3702);
                                v3702 = sub_46EF4360ED20(a1, 37061, v2100);
                            }
                            v1964 = env;
                            if (Object.class == 0) {
                                // goto LABEL_2479;
                            }
                            v2102 = NativeSupport.raw(a1, 3, Object.class, 0);
                            v2102[0] = self.n;
                            if (Long.class == 0) {
                                // goto LABEL_2480;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_2480;
                            }
                            if (Long.valueOf == 0) {
                                // goto LABEL_2480;
                            }
                            v2107 = Long.valueOf();
                            v2102[1] = v2107;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_2480;
                            }
                            v2108 = Long.valueOf();
                            v2102[2] = v2108;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_2480;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_2480;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_2480;
                            }
                            if (InternalUtil.invokeSpread == 0) {
                                // goto LABEL_2480;
                            }
                            InternalUtil.invokeSpread();
                            v2113 = env;
                            if (NativeSupport.hasException()) {
                                v2443 = NativeSupport.raw(a1);
                                // label LABEL_2800:
                                v2447 = env;
                                if ((NativeSupport.raw(a1, v2443, Pl.class)) != 0) {
                                    if (((int)(NativeSupport.raw(37065, v3702))) == 0) {
                                        v2782 = Object.lookup();
                                        v2784 = new Class[3];
                                        v2784[0] = MethodHandles.Lookup.class;
                                        v2784[1] = String.class;
                                        v2784[2] = MethodType.class;
                                        v2791 = MethodType.methodType();
                                        v2782.findStatic();
                                        v2796 = new Class[3];
                                        v2796[0] = Object.class;
                                        v2796[1] = Long.TYPE;
                                        v2796[2] = Long.TYPE;
                                        v2805 = MethodType.methodType();
                                        v2807 = new Object[3];
                                        v2807[0] = v2782;
                                        v2807[1] = "O";
                                        v2807[2] = v2805;
                                        v3702 = InternalUtil.invokeMethodHandle();
                                        v3702 = InternalUtil.spreadOf();
                                        v2813 = NewGlobalRef(v3702);
                                        v3702 = sub_46EF4360ED20(a1, 37065, v2813);
                                        // goto LABEL_2831;
                                        // goto LABEL_4;
                                    }
                                    // label LABEL_2831:
                                    if (Object.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v2815 = new Object[3];
                                    v2815[0] = v2443;
                                    if (Long.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (Long.valueOf == 0) {
                                        // goto LABEL_4;
                                    }
                                    v2820 = Long.valueOf();
                                    v2815[1] = v2820;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v2821 = Long.valueOf();
                                    v2815[2] = v2821;
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (InternalUtil.invokeSpread == 0) {
                                        // goto LABEL_4;
                                    }
                                    v2825 = InternalUtil.invokeSpread();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (v2825 == 0) {
                                        if (NullPointerException.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        // goto LABEL_3624;
                                    }
                                    // label LABEL_3607:
                                    Throw();
                                    // goto LABEL_4;
                                }
                                // goto LABEL_3635;
                                // label LABEL_3634:
                                NativeSupport.raw(a1);
                                // goto LABEL_3635;
                            }
                            if ((NativeSupport.raw(a1)) != 0) {
                                // goto LABEL_2480;
                            }
                            // label LABEL_2174:
                            if (self == 0) {
                                v2115 = env;
                                if (NullPointerException.class == 0) {
                                    v2826 = NativeSupport.raw(a1);
                                    // label LABEL_2845:
                                    v2828 = env;
                                    if (Pl.class == 0) {
                                        // goto LABEL_3275;
                                    }
                                    if ((NativeSupport.raw(a1, v2826, Pl.class)) == 0) {
                                        // goto LABEL_3635;
                                    }
                                    // goto LABEL_2854;
                                }
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_2848;
                                }
                            }
                            v2826 = NativeSupport.exceptionOccurred();
                            // goto LABEL_2845;
                            v3703 = NativeSupport.getField(self, v2116);
                            if (NativeSupport.hasException()) {
                                // label LABEL_2848:
                                v222 = NativeSupport.exceptionOccurred();
                                v2447 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_3634;
                                }
                                if ((NativeSupport.raw(a1, v222, Pl.class)) == 0) {
                                    // goto LABEL_3635;
                                }
                                // goto LABEL_2854;
                            }
                            if (v3215 != 0) {
                                // goto LABEL_2334;
                            }
                            if (((int)(NativeSupport.raw(37067, v3702))) == 0) {
                                if (Object.class == 0) {
                                    // goto LABEL_2467;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_2467;
                                }
                                v2118 = Object.lookup();
                                // goto LABEL_2467;
                                v2120 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_2474;
                                }
                                v2121 = NativeSupport.raw(a1, 3, Class.class, 0);
                                v2120 = env;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_2474;
                                }
                                NativeSupport.raw(a1, v2121, 0, MethodHandles.Lookup.class);
                                v2120 = env;
                                if (String.class == 0) {
                                    // goto LABEL_2474;
                                }
                                NativeSupport.raw(a1, v2121, 1, String.class);
                                v2120 = env;
                                if (MethodType.class == 0) {
                                    // goto LABEL_2474;
                                }
                                NativeSupport.raw(a1, v2121, 2, MethodType.class);
                                if (MethodType.methodType == 0) {
                                    // goto LABEL_2467;
                                }
                                v2128 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_2467;
                                }
                                // goto LABEL_2467;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_2467;
                                }
                                v2130 = env;
                                if (self.findStatic != 0) {
                                    NativeSupport.raw(a1, aBxes);
                                    v2118.findStatic();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_2467;
                                    }
                                    if (Boolean.class == 0) {
                                        // goto LABEL_2467;
                                    }
                                    v2136 = env;
                                    if (Boolean.TYPE == 0) {
                                        // goto LABEL_2484;
                                    }
                                    NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                                    v2120 = env;
                                    NativeSupport.raw(a1, v2138, 0, v2139);
                                    if (Long.class == 0) {
                                        // goto LABEL_2467;
                                    }
                                    v2136 = env;
                                    if (Long.TYPE != 0) {
                                        v2144 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                        v2138[1] = v2144;
                                        v2138[2] = Long.TYPE;
                                        v2147 = MethodType.methodType();
                                        v2120 = env;
                                        if (Object.class == 0) {
                                            // goto LABEL_2474;
                                        }
                                        v2149 = NativeSupport.raw(a1, 3, Object.class, 0, v2138, v2128);
                                        v2149[0] = v2118;
                                        v2149[1] = "\u00cf";
                                        v2149[2] = v2147;
                                        v3702 = InternalUtil.invokeMethodHandle();
                                        v3702 = InternalUtil.spreadOf();
                                        v2155 = NewGlobalRef(v3702);
                                        v3702 = sub_46EF4360ED20(a1, 37067, v2155);
                                        // goto LABEL_2211;
                                        // label LABEL_2467:
                                        v2438 = NativeSupport.exceptionOccurred();
                                    } else {
                                        // label LABEL_2484:
                                        v2438 = NativeSupport.raw(a1);
                                    }
                                } else {
                                    v2438 = NativeSupport.raw(a1);
                                }
                                v2831 = env;
                                if (Pl.class == 0) {
                                    // label LABEL_3551:
                                    NativeSupport.raw(a1);
                                    // label LABEL_3564:
                                    // goto LABEL_3635;
                                }
                                if ((NativeSupport.raw(a1, v2438, Pl.class)) == 0) {
                                    if ((v2438 instanceof Pl) == 0) {
                                        // goto LABEL_3635;
                                    }
                                    // goto LABEL_2874;
                                }
                                // goto LABEL_2854;
                            }
                            // label LABEL_2211:
                            v2157 = env;
                            if (Object.class == 0) {
                                v2439 = NativeSupport.raw(a1);
                                // label LABEL_2470:
                                v228 = env;
                                if ((NativeSupport.raw(a1, v2439, Pl.class)) == 0) {
                                    if ((v2439 instanceof Pl) == 0) {
                                        // goto LABEL_3635;
                                    }
                                    // goto LABEL_2874;
                                }
                                // label LABEL_2854:
                                if (((int)(NativeSupport.raw(37070, v3702))) != 0) {
                                    // goto LABEL_3121;
                                }
                                v2834 = Object.lookup();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_2869;
                                }
                                // goto LABEL_3271;
                                v2836 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_3134;
                                }
                                v2837 = NativeSupport.raw(a1, 3, Class.class, 0);
                                v2836 = env;
                                // label LABEL_3134:
                                v3032 = NativeSupport.raw(a1);
                                // goto LABEL_3272;
                                NativeSupport.raw(a1, v2837, 2, v2840);
                                if (methodType == 0) {
                                    // goto LABEL_3271;
                                }
                                v2844 = Object.methodType();
                                if (NativeSupport.hasException()) {
                                    // label LABEL_2869:
                                    v2445 = NativeSupport.exceptionOccurred();
                                    // goto LABEL_2870;
                                }
                                v2846 = env;
                                if (self.findStatic == 0) {
                                    v3032 = NativeSupport.raw(a1);
                                    // label LABEL_3272:
                                    v2828 = env;
                                    if (Pl.class == 0) {
                                        // goto LABEL_3275;
                                    }
                                    if ((NativeSupport.raw(a1, v3032, Pl.class)) == 0) {
                                        // goto LABEL_3635;
                                    }
                                    // goto LABEL_2875;
                                }
                                v3655 = NativeSupport.raw(a1, aBxes);
                                v2834.findStatic();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_2869;
                                }
                                if (Pl.class == 0) {
                                    // goto LABEL_1373;
                                }
                                v3036 = env;
                                NativeSupport.raw(a1, v3037, 0, v3038);
                                v3042 = env;
                                if (Long.TYPE == 0) {
                                    v3056 = NativeSupport.raw(a1);
                                    // goto LABEL_3089;
                                }
                                v3044 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                v3037[1] = v3044;
                                v3037[2] = Long.TYPE;
                                v3047 = Object.methodType();
                                v3049 = env;
                                if (Object.class == 0) {
                                    v3056 = NativeSupport.raw(a1);
                                    // goto LABEL_3089;
                                }
                                v3050 = NativeSupport.raw(a1, 3, Object.class, 0, v3037);
                                v3050[0] = v2834;
                                v3050[1] = "O";
                                v3050[2] = v3047;
                                v3702 = InternalUtil.invokeMethodHandle();
                                v3702 = InternalUtil.spreadOf();
                                v3071 = NewGlobalRef(v3702);
                                v3702 = sub_46EF4360ED20(a1, 37070, v3071);
                                // label LABEL_3121:
                                v2836 = env;
                                v3073 = NativeSupport.raw(a1, 3, Object.class, 0);
                                v3073[0] = v3032;
                                v3079 = Long.valueOf();
                                v3073[1] = v3079;
                                v3080 = Long.valueOf();
                                v3073[2] = v3080;
                                v3084 = InternalUtil.invokeSpread();
                                if (v3084 != 0) {
                                    Throw();
                                } else {
                                    v3225 = env;
                                    if (NullPointerException.class == 0) {
                                        v3032 = NativeSupport.raw(a1);
                                        // goto LABEL_3272;
                                    }
                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                }
                                // goto LABEL_3271;
                                // goto LABEL_3134;
                                v3056 = NativeSupport.exceptionOccurred();
                                // label LABEL_3089:
                                if ((v3056 instanceof Pl) == 0) {
                                    // goto LABEL_3622;
                                }
                                // goto LABEL_2875;
                                v3058 = NativeSupport.exceptionOccurred();
                                if ((v3058 instanceof Pl) == 0) {
                                    // goto LABEL_3622;
                                }
                                // goto LABEL_2875;
                                // label LABEL_3271:
                                v3032 = NativeSupport.exceptionOccurred();
                                // goto LABEL_3272;
                                // label LABEL_3511:
                                NativeSupport.raw(a1);
                                // goto LABEL_3512;
                            }
                            v2158 = NativeSupport.raw(a1, 3, Object.class, 0);
                            v2158[0] = v3058;
                            if (Long.class == 0) {
                                // goto LABEL_2469;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_2469;
                            }
                            if (Long.valueOf == 0) {
                                // goto LABEL_2469;
                            }
                            v2163 = Long.valueOf();
                            v2158[1] = v2163;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_2467;
                            }
                            v2164 = Long.valueOf();
                            v2158[2] = v2164;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_2467;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_2469;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_2469;
                            }
                            if (InternalUtil.invokeSpread == 0) {
                                // goto LABEL_2469;
                            }
                            v2168 = InternalUtil.invokeSpread();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_2467;
                            }
                            // label LABEL_2469:
                            v2439 = NativeSupport.exceptionOccurred();
                            // goto LABEL_2470;
                            v3703 = (int)(v2168.method());
                            if (NativeSupport.hasException()) {
                                // goto LABEL_2467;
                            }
                            if (((int)v3703) == 0) {
                                if (self == 0) {
                                    v2171 = env;
                                    if (NullPointerException.class == 0) {
                                        // goto LABEL_2485;
                                    }
                                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_2466;
                                    }
                                }
                                if (hr.class == 0) {
                                    // goto LABEL_2869;
                                }
                                if (self.n == 0) {
                                    // goto LABEL_2869;
                                }
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_2466;
                                }
                                // goto LABEL_2234;
                                v2171 = env;
                                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_2466;
                                }
                                // label LABEL_2234:
                                if (self.g == 0) {
                                    // goto LABEL_2869;
                                }
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_2466;
                                }
                                if (((int)(NativeSupport.raw(37071, v3702))) == 0) {
                                    if (Object.class == 0) {
                                        // goto LABEL_2466;
                                    }
                                    if (lookup == 0) {
                                        // goto LABEL_2466;
                                    }
                                    v2176 = Object.lookup();
                                    // goto LABEL_2466;
                                    v2178 = env;
                                    if (Class.class == 0) {
                                        // goto LABEL_2468;
                                    }
                                    v2179 = NativeSupport.raw(a1, 3, Class.class, 0);
                                    v2178 = env;
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_2468;
                                    }
                                    NativeSupport.raw(a1, v2179, 0, MethodHandles.Lookup.class);
                                    v2178 = env;
                                    if (String.class == 0) {
                                        // goto LABEL_2468;
                                    }
                                    NativeSupport.raw(a1, v2179, 1, String.class);
                                    v2178 = env;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_2468;
                                    }
                                    NativeSupport.raw(a1, v2179, 2, MethodType.class);
                                    if (MethodType.methodType == 0) {
                                        // goto LABEL_2466;
                                    }
                                    v2186 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_2466;
                                    }
                                    // goto LABEL_2466;
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_2466;
                                    }
                                    v2188 = env;
                                    if (self.findStatic == 0) {
                                        // goto LABEL_2486;
                                    }
                                    NativeSupport.raw(a1, aBxes);
                                    v2176.findStatic();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_2466;
                                    }
                                    if (Integer.class == 0) {
                                        // goto LABEL_2466;
                                    }
                                    v2194 = env;
                                    if (Integer.TYPE == 0) {
                                        // goto LABEL_2475;
                                    }
                                    NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                                    v2178 = env;
                                    if (Class.class == 0) {
                                        // goto LABEL_2468;
                                    }
                                    v2196 = NativeSupport.raw(a1, 3, Class.class, 0);
                                    v2178 = env;
                                    if (Object.class == 0) {
                                        // goto LABEL_2468;
                                    }
                                    NativeSupport.raw(a1, v2196, 0, Object.class);
                                    if (Long.class == 0) {
                                        // goto LABEL_2466;
                                    }
                                    v2194 = env;
                                    if (Long.TYPE == 0) {
                                        // label LABEL_2475:
                                        v2437 = NativeSupport.raw(a1);
                                        // goto LABEL_2487;
                                    }
                                    v2202 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                    v2196[1] = v2202;
                                    v2196[2] = Long.TYPE;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_2466;
                                    }
                                    v2205 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_2466;
                                    }
                                    v2178 = env;
                                    if (Object.class == 0) {
                                        // goto LABEL_2468;
                                    }
                                    v2207 = NativeSupport.raw(a1, 3, Object.class, 0, v2196, v2186);
                                    v2207[0] = v2176;
                                    v2207[1] = "\u00cf";
                                    v2207[2] = v2205;
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_2466;
                                    }
                                    if (InternalUtil.invokeMethodHandle == 0) {
                                        // goto LABEL_2466;
                                    }
                                    v3702 = InternalUtil.invokeMethodHandle();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_2466;
                                    }
                                    if (InternalUtil.spreadOf == 0) {
                                        // goto LABEL_2466;
                                    }
                                    v3702 = InternalUtil.spreadOf();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_2466;
                                    }
                                    v2213 = NewGlobalRef(v3702);
                                    v3702 = sub_46EF4360ED20(a1, 37071, v2213);
                                }
                                v2215 = env;
                                if (Object.class == 0) {
                                    // goto LABEL_2490;
                                }
                                v2216 = NativeSupport.raw(a1, 3, Object.class, 0);
                                v2216[0] = self.g;
                                if (Long.class == 0) {
                                    // goto LABEL_2869;
                                }
                                if (Long.class == 0) {
                                    // goto LABEL_2869;
                                }
                                if (Long.valueOf == 0) {
                                    // goto LABEL_2869;
                                }
                                v2221 = Long.valueOf();
                                v2216[1] = v2221;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_2466;
                                }
                                v2222 = Long.valueOf();
                                v2216[2] = v2222;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_2466;
                                }
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_2869;
                                }
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_2869;
                                }
                                if (InternalUtil.invokeSpread == 0) {
                                    // goto LABEL_2869;
                                }
                                v2226 = InternalUtil.invokeSpread();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_2466;
                                }
                                if (Integer.class == 0) {
                                    // goto LABEL_2869;
                                }
                                if (self.intValue == 0) {
                                    // goto LABEL_2869;
                                }
                                v3704 = v2226.intValue();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_2466;
                                }
                                if (((int)(NativeSupport.raw(37072, v3702))) != 0) {
                                    // goto LABEL_2311;
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_2466;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_2466;
                                }
                                v2229 = Object.lookup();
                                // goto LABEL_2466;
                                v2178 = env;
                                if (Class.class == 0) {
                                    // goto LABEL_2468;
                                }
                                v2231 = NativeSupport.raw(a1, 3, Class.class, 0);
                                v2178 = env;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_2468;
                                }
                                NativeSupport.raw(a1, v2231, 0, MethodHandles.Lookup.class);
                                v2178 = env;
                                if (String.class == 0) {
                                    // goto LABEL_2468;
                                }
                                NativeSupport.raw(a1, v2231, 1, String.class);
                                v2178 = env;
                                if (MethodType.class == 0) {
                                    // goto LABEL_2468;
                                }
                                NativeSupport.raw(a1, v2231, 2, MethodType.class);
                                if (MethodType.methodType == 0) {
                                    // goto LABEL_2466;
                                }
                                v2238 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_2466;
                                }
                                // goto LABEL_2466;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_2466;
                                }
                                v2188 = env;
                                NativeSupport.raw(a1, aBxes);
                                v2229.findStatic();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_2466;
                                }
                                if (Boolean.class == 0) {
                                    // goto LABEL_2466;
                                }
                                v2194 = env;
                                if (Boolean.TYPE == 0) {
                                    // goto LABEL_2475;
                                }
                                NativeSupport.raw(a1, Boolean.class, Boolean.TYPE);
                                v2178 = env;
                                // label LABEL_2468:
                                v2437 = NativeSupport.raw(a1);
                                // goto LABEL_2487;
                                NativeSupport.raw(a1, v2245, 0, v2246);
                                if (Integer.class == 0) {
                                    // goto LABEL_2466;
                                }
                                v2194 = env;
                                if (Integer.TYPE == 0) {
                                    // goto LABEL_2475;
                                }
                                v2250 = NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                                v2245[1] = v2250;
                                if (Long.class == 0) {
                                    // goto LABEL_2466;
                                }
                                v2194 = env;
                                if (Long.TYPE == 0) {
                                    // goto LABEL_2475;
                                }
                                v2255 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                v2245[2] = v2255;
                                v2245[3] = Long.TYPE;
                                if (MethodType.class == 0) {
                                    // goto LABEL_2466;
                                }
                                v2258 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_2466;
                                }
                                v2178 = env;
                                if (Object.class == 0) {
                                    // goto LABEL_2468;
                                }
                                v2260 = NativeSupport.raw(a1, 3, Object.class, 0, v2245, v2238);
                                v2260[0] = v2229;
                                v2260[1] = "\u00cf";
                                v2260[2] = v2258;
                                // label LABEL_2466:
                                v2437 = NativeSupport.exceptionOccurred();
                                // goto LABEL_2487;
                                v2266 = NewGlobalRef(v3702);
                                v3702 = sub_46EF4360ED20(a1, 37072, v2266);
                                // label LABEL_2311:
                                v2215 = env;
                                v2268 = NativeSupport.raw(a1, 4, Object.class, 0);
                                v2268[0] = self.n;
                                if (Integer.class == 0) {
                                    // goto LABEL_2869;
                                }
                                if (Integer.class == 0) {
                                    // goto LABEL_2869;
                                }
                                if (Integer.valueOf == 0) {
                                    // goto LABEL_2869;
                                }
                                v2272 = Integer.valueOf();
                                v2268[1] = v2272;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_2466;
                                }
                                if (Long.class == 0) {
                                    // goto LABEL_2869;
                                }
                                if (Long.class == 0) {
                                    // goto LABEL_2869;
                                }
                                if (Long.valueOf == 0) {
                                    // goto LABEL_2869;
                                }
                                v2278 = Long.valueOf();
                                v2268[2] = v2278;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_2466;
                                }
                                v2279 = Long.valueOf();
                                v2268[3] = v2279;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_2466;
                                }
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_2869;
                                }
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_2869;
                                }
                                if (InternalUtil.invokeSpread == 0) {
                                    // goto LABEL_2869;
                                }
                                v2283 = InternalUtil.invokeSpread();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_2466;
                                }
                                if (Boolean.class == 0) {
                                    // goto LABEL_2869;
                                }
                                if (self.booleanValue == 0) {
                                    // goto LABEL_2869;
                                }
                                v3703 = (int)(v2283.booleanValue());
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_2466;
                                }
                                // goto LABEL_2328;
                                // label LABEL_2490:
                                v2445 = NativeSupport.raw(a1);
                                // goto LABEL_2870;
                                // label LABEL_2486:
                                v2437 = NativeSupport.raw(a1);
                                // label LABEL_2487:
                                v2447 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_3634;
                                }
                                if ((NativeSupport.raw(a1, v2437, Pl.class)) == 0) {
                                    // goto LABEL_3635;
                                }
                                // label LABEL_2874:
                                // label LABEL_2875:
                                if (((int)(NativeSupport.raw(37074, v3702))) == 0) {
                                    if (Object.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (lookup == 0) {
                                        // goto LABEL_4;
                                    }
                                    v2851 = Object.lookup();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    // goto LABEL_4;
                                    if (Class.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v2853 = new Class[3];
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v2853[0] = MethodHandles.Lookup.class;
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v2853[1] = String.class;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v2853[2] = MethodType.class;
                                    if (MethodType.methodType == 0) {
                                        // goto LABEL_4;
                                    }
                                    v2860 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    // goto LABEL_4;
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.findStatic == 0) {
                                        // goto LABEL_4;
                                    }
                                    v2851.findStatic();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    // goto LABEL_4;
                                    if (Class.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v2865 = new Class[3];
                                    if (Object.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v2865[0] = Object.class;
                                    if (Long.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (Long.TYPE == 0) {
                                        // goto LABEL_4;
                                    }
                                    v2865[1] = Long.TYPE;
                                    v2865[2] = Long.TYPE;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v2874 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (Object.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    v2876 = new Object[3];
                                    v2876[0] = v2851;
                                    v2876[1] = "O";
                                    v2876[2] = v2874;
                                    if (InternalUtil.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (InternalUtil.invokeMethodHandle == 0) {
                                        // goto LABEL_4;
                                    }
                                    v3702 = InternalUtil.invokeMethodHandle();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    if (InternalUtil.spreadOf == 0) {
                                        // goto LABEL_4;
                                    }
                                    v3702 = InternalUtil.spreadOf();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v2882 = NewGlobalRef(v3702);
                                    v3702 = sub_46EF4360ED20(a1, 37074, v2882);
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_4;
                                }
                                v2884 = new Object[3];
                                v2884[0] = v2437;
                                if (Long.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (Long.valueOf == 0) {
                                    // goto LABEL_4;
                                }
                                v2889 = Long.valueOf();
                                v2884[1] = v2889;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v2890 = Long.valueOf();
                                v2884[2] = v2890;
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (InternalUtil.invokeSpread == 0) {
                                    // goto LABEL_4;
                                }
                                v2894 = InternalUtil.invokeSpread();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (v2894 != 0) {
                                    // goto LABEL_3607;
                                }
                                // label LABEL_2914:
                                // label LABEL_2915:
                                if (NullPointerException.class == 0) {
                                    // goto LABEL_4;
                                }
                                // label LABEL_3624:
                                // goto LABEL_4;
                                // label LABEL_2485:
                                v2445 = NativeSupport.raw(a1);
                                // label LABEL_2870:
                                v2828 = env;
                                if (Pl.class == 0) {
                                    // goto LABEL_3275;
                                }
                                if ((NativeSupport.raw(a1, v2445, Pl.class)) == 0) {
                                    // goto LABEL_3635;
                                }
                                // goto LABEL_2874;
                            }
                            // label LABEL_2328:
                            if (self == 0) {
                                if (NullPointerException.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                            }
                            if (hr.class == 0) {
                                // goto LABEL_4;
                            }
                            if (self.n == 0) {
                                // goto LABEL_4;
                            }
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            // label LABEL_2334:
                            if (((int)(NativeSupport.raw(37075, v3702))) == 0) {
                                if (Object.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_4;
                                }
                                v2288 = Object.lookup();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                // goto LABEL_4;
                                if (Class.class == 0) {
                                    // goto LABEL_4;
                                }
                                v2290 = new Class[3];
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_4;
                                }
                                v2290[0] = MethodHandles.Lookup.class;
                                if (String.class == 0) {
                                    // goto LABEL_4;
                                }
                                v2290[1] = String.class;
                                if (MethodType.class == 0) {
                                    // goto LABEL_4;
                                }
                                v2290[2] = MethodType.class;
                                if (MethodType.methodType == 0) {
                                    // goto LABEL_4;
                                }
                                v2297 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                // goto LABEL_4;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (self.findStatic == 0) {
                                    // goto LABEL_4;
                                }
                                v2288.findStatic();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (Boolean.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (Boolean.TYPE == 0) {
                                    // goto LABEL_4;
                                }
                                if (Class.class == 0) {
                                    // goto LABEL_4;
                                }
                                v2305 = new Class[3];
                                if (Object.class == 0) {
                                    // goto LABEL_4;
                                }
                                v2305[0] = Object.class;
                                if (Long.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (Long.TYPE == 0) {
                                    // goto LABEL_4;
                                }
                                v2305[1] = Long.TYPE;
                                v2305[2] = Long.TYPE;
                                if (MethodType.class == 0) {
                                    // goto LABEL_4;
                                }
                                v2314 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_4;
                                }
                                v2316 = new Object[3];
                                v2316[0] = v2288;
                                v2316[1] = "\u00cf";
                                v2316[2] = v2314;
                                if (InternalUtil.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    // goto LABEL_4;
                                }
                                v3702 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    // goto LABEL_4;
                                }
                                v3702 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v2322 = NewGlobalRef(v3702);
                                v3702 = sub_46EF4360ED20(a1, 37075, v2322);
                            }
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            v2324 = new Object[3];
                            v2324[0] = self.n;
                            if (Long.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Long.valueOf == 0) {
                                // goto LABEL_4;
                            }
                            v2329 = Long.valueOf();
                            v2324[1] = v2329;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            v2330 = Long.valueOf();
                            v2324[2] = v2330;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_4;
                            }
                            if (InternalUtil.invokeSpread == 0) {
                                // goto LABEL_4;
                            }
                            v2334 = InternalUtil.invokeSpread();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (Boolean.class == 0) {
                                // goto LABEL_4;
                            }
                            if (self.booleanValue == 0) {
                                // goto LABEL_4;
                            }
                            v3703 = (int)(v2334.booleanValue());
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (v3215 != 0) {
                                // goto LABEL_4;
                            }
                            if (((int)v3215) != 0) {
                                v3704 = 19494;
                                if (((int)(NativeSupport.raw(37079, v3702))) == 0) {
                                    if (Object.class == 0) {
                                        // goto LABEL_2922;
                                    }
                                    if (lookup == 0) {
                                        // goto LABEL_2922;
                                    }
                                    v2337 = Object.lookup();
                                    // goto LABEL_2922;
                                    v2339 = env;
                                    if (Class.class == 0) {
                                        // goto LABEL_2921;
                                    }
                                    v2340 = NativeSupport.raw(a1, 3, Class.class, 0);
                                    v2339 = env;
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_2921;
                                    }
                                    NativeSupport.raw(a1, v2340, 0, MethodHandles.Lookup.class);
                                    v2339 = env;
                                    if (String.class == 0) {
                                        // goto LABEL_2921;
                                    }
                                    NativeSupport.raw(a1, v2340, 1, String.class);
                                    v2339 = env;
                                    if (MethodType.class == 0) {
                                        // goto LABEL_2921;
                                    }
                                    NativeSupport.raw(a1, v2340, 2, MethodType.class);
                                    if (MethodType.methodType == 0) {
                                        // goto LABEL_2922;
                                    }
                                    v2347 = MethodType.methodType();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_2922;
                                    }
                                    // goto LABEL_2922;
                                    if (MethodHandles.Lookup.class == 0) {
                                        // goto LABEL_2922;
                                    }
                                    v2349 = env;
                                    if (self.findStatic != 0) {
                                        NativeSupport.raw(a1, "a");
                                        v2337.findStatic();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_2922;
                                        }
                                        if (Integer.class == 0) {
                                            // goto LABEL_2922;
                                        }
                                        v2355 = env;
                                        if (Integer.TYPE == 0) {
                                            // goto LABEL_2920;
                                        }
                                        NativeSupport.raw(a1, Integer.class, Integer.TYPE);
                                        v2339 = env;
                                        if (Class.class != 0) {
                                            v2358 = NativeSupport.raw(a1, 2, Class.class, 0);
                                            v2358[0] = Integer.TYPE;
                                            if (Long.class == 0) {
                                                // goto LABEL_2922;
                                            }
                                            v2355 = env;
                                            v2363 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                                            v2358[1] = v2363;
                                            if (MethodType.class == 0) {
                                                // goto LABEL_2922;
                                            }
                                            v2365 = MethodType.methodType();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_2922;
                                            }
                                            v2339 = env;
                                            if (Object.class == 0) {
                                                // goto LABEL_2921;
                                            }
                                            v2367 = NativeSupport.raw(a1, 3, Object.class, 0, v2358, v2347);
                                            v2367[0] = v2337;
                                            v2367[1] = "c";
                                            v2367[2] = v2365;
                                            if (InternalUtil.class == 0) {
                                                // goto LABEL_2922;
                                            }
                                            if (InternalUtil.invokeMethodHandle == 0) {
                                                // goto LABEL_2922;
                                            }
                                            v3702 = InternalUtil.invokeMethodHandle();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_2922;
                                            }
                                            if (InternalUtil.spreadOf == 0) {
                                                // goto LABEL_2922;
                                            }
                                            v3702 = InternalUtil.spreadOf();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_2922;
                                            }
                                            v2373 = NewGlobalRef(v3702);
                                            v3702 = sub_46EF4360ED20(a1, 37079, v2373);
                                            // goto LABEL_2406;
                                            // label LABEL_2920:
                                            v2895 = NativeSupport.raw(a1);
                                        } else {
                                            // label LABEL_2921:
                                            v2895 = NativeSupport.raw(a1);
                                        }
                                    } else {
                                        v2895 = NativeSupport.raw(a1);
                                    }
                                    // label LABEL_2923:
                                    v2828 = env;
                                    if ((NativeSupport.raw(a1, v2895, Pl.class)) == 0) {
                                        // goto LABEL_3635;
                                    }
                                    if (((int)(NativeSupport.raw(37080, v3702))) == 0) {
                                        if (Object.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (lookup == 0) {
                                            // goto LABEL_4;
                                        }
                                        v2898 = Object.lookup();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        // goto LABEL_4;
                                        if (Class.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v2900 = new Class[3];
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v2900[0] = MethodHandles.Lookup.class;
                                        if (String.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v2900[1] = String.class;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v2900[2] = MethodType.class;
                                        if (MethodType.methodType == 0) {
                                            // goto LABEL_4;
                                        }
                                        v2907 = MethodType.methodType();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        // goto LABEL_4;
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (self.findStatic == 0) {
                                            // goto LABEL_4;
                                        }
                                        v2898.findStatic();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        // goto LABEL_4;
                                        if (Class.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v2912 = new Class[3];
                                        if (Object.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v2912[0] = Object.class;
                                        if (Long.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (Long.TYPE == 0) {
                                            // goto LABEL_4;
                                        }
                                        v2912[1] = Long.TYPE;
                                        v2912[2] = Long.TYPE;
                                        if (MethodType.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v2921 = MethodType.methodType();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (Object.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        v2923 = new Object[3];
                                        v2923[0] = v2898;
                                        v2923[1] = "O";
                                        v2923[2] = v2921;
                                        if (InternalUtil.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        if (InternalUtil.invokeMethodHandle == 0) {
                                            // goto LABEL_4;
                                        }
                                        v3702 = InternalUtil.invokeMethodHandle();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        if (InternalUtil.spreadOf == 0) {
                                            // goto LABEL_4;
                                        }
                                        v3702 = InternalUtil.spreadOf();
                                        if (NativeSupport.hasException()) {
                                            // goto LABEL_4;
                                        }
                                        v2929 = NewGlobalRef(v3702);
                                        v3702 = sub_46EF4360ED20(a1, 37080, v2929);
                                    }
                                    v2931 = new Object[3];
                                    v2931[0] = v2895;
                                    v2936 = Long.valueOf();
                                    v2931[1] = v2936;
                                    v2937 = Long.valueOf();
                                    v2931[2] = v2937;
                                    v2941 = InternalUtil.invokeSpread();
                                    if (v2941 == 0) {
                                        if (NullPointerException.class == 0) {
                                            // goto LABEL_4;
                                        }
                                        // goto LABEL_3624;
                                    }
                                    // goto LABEL_3607;
                                    // goto LABEL_4;
                                    // label LABEL_3275:
                                    NativeSupport.raw(a1);
                                    // goto LABEL_3635;
                                }
                                // label LABEL_2406:
                                v2339 = env;
                                if (Object.class == 0) {
                                    // goto LABEL_2921;
                                }
                                v2375 = NativeSupport.raw(a1, 2, Object.class, 0);
                                v2379 = Integer.valueOf();
                                v2375[0] = v2379;
                                v2383 = Long.valueOf();
                                v2375[1] = v2383;
                                v2387 = InternalUtil.invokeSpread();
                                v3704 = v2387.intValue();
                                v1601 = v2941 ^ v3704;
                                // goto LABEL_2465;
                                // label LABEL_2922:
                                v2895 = NativeSupport.exceptionOccurred();
                                // goto LABEL_2923;
                            }
                            v3703 = 0;
                            v3704 = 14310;
                            if (((int)(NativeSupport.raw(37077, v3702))) == 0) {
                                if (Object.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (lookup == 0) {
                                    // goto LABEL_4;
                                }
                                v2390 = Object.lookup();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                // goto LABEL_4;
                                if (Class.class == 0) {
                                    // goto LABEL_4;
                                }
                                v2392 = new Class[3];
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_4;
                                }
                                v2392[0] = MethodHandles.Lookup.class;
                                if (String.class == 0) {
                                    // goto LABEL_4;
                                }
                                v2392[1] = String.class;
                                if (MethodType.class == 0) {
                                    // goto LABEL_4;
                                }
                                v2392[2] = MethodType.class;
                                if (MethodType.methodType == 0) {
                                    // goto LABEL_4;
                                }
                                v2399 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                // goto LABEL_4;
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (self.findStatic == 0) {
                                    // goto LABEL_4;
                                }
                                v2390.findStatic();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (Integer.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (Integer.TYPE == 0) {
                                    // goto LABEL_4;
                                }
                                if (Class.class == 0) {
                                    // goto LABEL_4;
                                }
                                v2408 = new Class[2];
                                v2408[0] = Integer.TYPE;
                                if (Long.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (Long.TYPE == 0) {
                                    // goto LABEL_4;
                                }
                                v2408[1] = Long.TYPE;
                                if (MethodType.class == 0) {
                                    // goto LABEL_4;
                                }
                                v2415 = MethodType.methodType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (Object.class == 0) {
                                    // goto LABEL_4;
                                }
                                v2417 = new Object[3];
                                v2417[0] = v2390;
                                v2417[1] = "c";
                                v2417[2] = v2415;
                                if (InternalUtil.invokeMethodHandle == 0) {
                                    // goto LABEL_4;
                                }
                                v3702 = InternalUtil.invokeMethodHandle();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (InternalUtil.spreadOf == 0) {
                                    // goto LABEL_4;
                                }
                                v3702 = InternalUtil.spreadOf();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v2421 = NewGlobalRef(v3702);
                                v3702 = sub_46EF4360ED20(a1, 37077, v2421);
                            }
                            if (Object.class == 0) {
                                // goto LABEL_4;
                            }
                            v2423 = new Object[2];
                            if (Integer.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Integer.valueOf == 0) {
                                // goto LABEL_4;
                            }
                            v2427 = Integer.valueOf();
                            v2423[0] = v2427;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Long.valueOf == 0) {
                                // goto LABEL_4;
                            }
                            v2431 = Long.valueOf();
                            v2423[1] = v2431;
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (InternalUtil.class == 0) {
                                // goto LABEL_4;
                            }
                            if (InternalUtil.invokeSpread == 0) {
                                // goto LABEL_4;
                            }
                            v2435 = InternalUtil.invokeSpread();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (Integer.class == 0) {
                                // goto LABEL_4;
                            }
                            if (self.intValue == 0) {
                                // goto LABEL_4;
                            }
                            v3704 = v2435.intValue();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            v1601 = v3703 ^ v3704;
                            // label LABEL_2465:
                            v1605 = v3712;
                        }
                    }
                    continue;
                    // label LABEL_2674:
                    v2442 = NativeSupport.raw(a1);
                    // label LABEL_2675:
                    v2447 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_3634;
                    }
                    if ((NativeSupport.raw(a1, v2442, Pl.class)) == 0) {
                        // goto LABEL_3635;
                    }
                    if (((int)(NativeSupport.raw(37035, v3702))) != 0) {
                        // goto LABEL_3057;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_3112;
                    }
                    if (lookup == 0) {
                        // goto LABEL_3112;
                    }
                    v2642 = Object.lookup();
                    // goto LABEL_3112;
                    v2644 = env;
                    if (Class.class == 0) {
                        // goto LABEL_3070;
                    }
                    v2645 = NativeSupport.raw(a1, 3, Class.class, 0);
                    v2644 = env;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_3070;
                    }
                    NativeSupport.raw(a1, v2645, 0, MethodHandles.Lookup.class);
                    v2644 = env;
                    if (String.class == 0) {
                        // goto LABEL_3070;
                    }
                    NativeSupport.raw(a1, v2645, 1, String.class);
                    v2644 = env;
                    if (MethodType.class == 0) {
                        // goto LABEL_3070;
                    }
                    NativeSupport.raw(a1, v2645, 2, MethodType.class);
                    if (MethodType.methodType == 0) {
                        // goto LABEL_3112;
                    }
                    v2652 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_3112;
                    }
                    // goto LABEL_3112;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_3112;
                    }
                    v2654 = env;
                    if (self.findStatic == 0) {
                        // goto LABEL_3071;
                    }
                    v3651 = NativeSupport.raw(a1, aBxes);
                    v2642.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_3112;
                    }
                    if (Pl.class == 0) {
                        // goto LABEL_1373;
                    }
                    v2660 = env;
                    v2661 = NativeSupport.raw(a1, 3, Class.class, 0, v3651, v2652);
                    v2660 = env;
                    NativeSupport.raw(a1, v2661, 0, Object.class);
                    if (Long.class == 0) {
                        // goto LABEL_2705;
                    }
                    v2666 = env;
                    if (Long.TYPE == 0) {
                        v2679 = NativeSupport.raw(a1);
                        // label LABEL_3015:
                        if ((v2679 instanceof Pl) != 0) {
                            // goto LABEL_3017;
                        }
                        // goto LABEL_3622;
                    }
                    v2668 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                    v2661[1] = v2668;
                    v2661[2] = Long.TYPE;
                    // label LABEL_2705:
                    // goto LABEL_3015;
                    v2660 = env;
                    v2673 = NativeSupport.raw(a1, 3, Object.class, 0, v2661);
                    v2673[0] = v2642;
                    v2673[1] = "O";
                    v2673[2] = v2671;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_2705;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_2705;
                    }
                    v3702 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_2705;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_2705;
                    }
                    v3702 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_2705;
                    }
                    v3018 = NewGlobalRef(v3702);
                    v3702 = sub_46EF4360ED20(a1, 37035, v3018);
                    // label LABEL_3057:
                    v2644 = env;
                    if (Object.class == 0) {
                        // goto LABEL_3070;
                    }
                    v3020 = NativeSupport.raw(a1, 3, Object.class, 0);
                    v3020[0] = v2679;
                    if (Long.class == 0) {
                        // goto LABEL_3112;
                    }
                    if (Long.class == 0) {
                        // goto LABEL_3112;
                    }
                    if (Long.valueOf == 0) {
                        // goto LABEL_3112;
                    }
                    v3026 = Long.valueOf();
                    v3020[1] = v3026;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_3112;
                    }
                    v3027 = Long.valueOf();
                    v3020[2] = v3027;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_3112;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_3112;
                    }
                    if (InternalUtil.class == 0) {
                        // goto LABEL_3112;
                    }
                    if (InternalUtil.invokeSpread == 0) {
                        // goto LABEL_3112;
                    }
                    v3031 = InternalUtil.invokeSpread();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_3112;
                    }
                    if (NativeSupport.hasException()) {
                        // goto LABEL_3112;
                    }
                    if (v3031 != 0) {
                        Throw();
                        // goto LABEL_3112;
                    }
                    v2681 = env;
                    NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                    // goto LABEL_3112;
                    // label LABEL_3264:
                    v2733 = NativeSupport.raw(a1);
                    // label LABEL_3265:
                    v2447 = env;
                    if (Pl.class == 0) {
                        // goto LABEL_3634;
                    }
                    if ((NativeSupport.raw(a1, v2733, Pl.class)) == 0) {
                        // goto LABEL_3635;
                    }
                    // label LABEL_3017:
                    if (((int)(NativeSupport.raw(37043, v3702))) == 0) {
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        if (lookup == 0) {
                            // goto LABEL_4;
                        }
                        v2974 = Object.lookup();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        // goto LABEL_4;
                        if (Class.class == 0) {
                            // goto LABEL_4;
                        }
                        v2976 = new Class[3];
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_4;
                        }
                        v2976[0] = MethodHandles.Lookup.class;
                        if (String.class == 0) {
                            // goto LABEL_4;
                        }
                        v2976[1] = String.class;
                        if (MethodType.class == 0) {
                            // goto LABEL_4;
                        }
                        v2976[2] = MethodType.class;
                        if (MethodType.methodType == 0) {
                            // goto LABEL_4;
                        }
                        v2983 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        // goto LABEL_4;
                        if (MethodHandles.Lookup.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.findStatic == 0) {
                            // goto LABEL_4;
                        }
                        v2974.findStatic();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        // goto LABEL_4;
                        if (Class.class == 0) {
                            // goto LABEL_4;
                        }
                        v2988 = new Class[3];
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        v2988[0] = Object.class;
                        if (Long.class == 0) {
                            // goto LABEL_4;
                        }
                        if (Long.TYPE == 0) {
                            // goto LABEL_4;
                        }
                        v2988[1] = Long.TYPE;
                        v2988[2] = Long.TYPE;
                        if (MethodType.class == 0) {
                            // goto LABEL_4;
                        }
                        v2997 = MethodType.methodType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (Object.class == 0) {
                            // goto LABEL_4;
                        }
                        v2999 = new Object[3];
                        v2999[0] = v2974;
                        v2999[1] = "O";
                        v2999[2] = v2997;
                        if (InternalUtil.class == 0) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.invokeMethodHandle == 0) {
                            // goto LABEL_4;
                        }
                        v3702 = InternalUtil.invokeMethodHandle();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (InternalUtil.spreadOf == 0) {
                            // goto LABEL_4;
                        }
                        v3702 = InternalUtil.spreadOf();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v3005 = NewGlobalRef(v3702);
                        v3702 = sub_46EF4360ED20(a1, 37043, v3005);
                    }
                    v3007 = new Object[3];
                    v3007[0] = v2733;
                    v3012 = Long.valueOf();
                    v3007[1] = v3012;
                    v3013 = Long.valueOf();
                    v3007[2] = v3013;
                    v3017 = InternalUtil.invokeSpread();
                    // label LABEL_3209:
                    if (v3017 == 0) {
                        if (NullPointerException.class == 0) {
                            // goto LABEL_4;
                        }
                        // goto LABEL_3624;
                    }
                    // goto LABEL_3607;
                    // label LABEL_4:
                    if (0 != 0) {
                        PopLocalFrame(0);
                    }
                    return;
                    v2679 = NativeSupport.raw(a1);
                    // goto LABEL_3015;
                case 4:
                    // goto LABEL_2628;
                case 5:
                    // goto LABEL_2031;
                default:
                    // goto LABEL_2914;
            }
        }
        v731 = NativeSupport.raw(a1);
        // label LABEL_785:
        v228 = env;
        if (Pl.class == 0) {
            // goto LABEL_3511;
        }
        if ((NativeSupport.raw(a1, v731, Pl.class)) == 0) {
            if ((v731 instanceof Pl) == 0) {
                // goto LABEL_3635;
            }
            // goto LABEL_932;
        }
        // label LABEL_787:
        if (((int)(NativeSupport.raw(36973, v3702))) != 0) {
            // goto LABEL_875;
        }
        if (Object.class == 0) {
            // goto LABEL_880;
        }
        if (lookup == 0) {
            // goto LABEL_880;
        }
        v742 = Object.lookup();
        // goto LABEL_880;
        v744 = env;
        if (Class.class == 0) {
            // goto LABEL_818;
        }
        v745 = NativeSupport.raw(a1, 3, Class.class, 0);
        v744 = env;
        // label LABEL_818:
        v780 = NativeSupport.raw(a1);
        // goto LABEL_881;
        NativeSupport.raw(a1, v745, 2, v748);
        if (methodType == 0) {
            // goto LABEL_880;
        }
        v752 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_880;
        }
        // goto LABEL_880;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_880;
        }
        v754 = env;
        if (self.findStatic == 0) {
            v780 = NativeSupport.raw(a1);
            // goto LABEL_881;
        }
        v3623 = NativeSupport.raw(a1, aBxes);
        v742.findStatic();
        if (NativeSupport.hasException()) {
            // label LABEL_880:
            v780 = NativeSupport.exceptionOccurred();
            // label LABEL_881:
            v558 = env;
            if ((NativeSupport.raw(a1, v780, Pl.class)) == 0) {
                // goto LABEL_3635;
            }
            // goto LABEL_932;
            // label LABEL_2976:
            NativeSupport.raw(a1);
            // goto LABEL_3635;
        }
        v760 = env;
        v761 = NativeSupport.raw(a1, 3, Class.class, 0, v3623, v752);
        v760 = env;
        NativeSupport.raw(a1, v761, 0, Object.class);
        if (Long.class == 0) {
            // label LABEL_815:
            v779 = NativeSupport.exceptionOccurred();
            // goto LABEL_872;
        }
        v766 = env;
        if (Long.TYPE == 0) {
            v779 = NativeSupport.raw(a1);
            // label LABEL_872:
            if ((v779 instanceof Pl) != 0) {
                // goto LABEL_933;
            }
            // label LABEL_3622:
            Throw(v779);
            // goto LABEL_4;
        }
        v768 = NativeSupport.raw(a1, Long.class, Long.TYPE);
        v761[1] = v768;
        v761[2] = Long.TYPE;
        if (MethodType.class == 0) {
            // goto LABEL_815;
        }
        v771 = Object.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_815;
        }
        v760 = env;
        v773 = NativeSupport.raw(a1, 3, Object.class, 0, v761);
        v773[0] = v742;
        v773[1] = "O";
        v773[2] = v771;
        if (InternalUtil.class == 0) {
            // goto LABEL_815;
        }
        if (InternalUtil.invokeMethodHandle == 0) {
            // goto LABEL_815;
        }
        v3702 = InternalUtil.invokeMethodHandle();
        if (NativeSupport.hasException()) {
            // goto LABEL_815;
        }
        if (InternalUtil.spreadOf == 0) {
            // goto LABEL_815;
        }
        v3702 = InternalUtil.spreadOf();
        if (NativeSupport.hasException()) {
            // goto LABEL_815;
        }
        v838 = NewGlobalRef(v3702);
        v3702 = sub_46EF4360ED20(a1, 36973, v838);
        // label LABEL_875:
        v840 = env;
        if (Object.class == 0) {
            v941 = NativeSupport.raw(a1);
            // goto LABEL_999;
        }
        v841 = NativeSupport.raw(a1, 3, Object.class, 0);
        v841[0] = v779;
        v847 = Long.valueOf();
        v841[1] = v847;
        if (NativeSupport.hasException()) {
            // goto LABEL_880;
        }
        v942 = Long.valueOf();
        v841[2] = v942;
        v946 = InternalUtil.invokeSpread();
        if (v946 != 0) {
            Throw();
        } else {
            v960 = env;
            if (NullPointerException.class == 0) {
                v941 = NativeSupport.raw(a1);
                // label LABEL_999:
                v558 = env;
                if ((NativeSupport.raw(a1, v941, Pl.class)) == 0) {
                    // goto LABEL_3635;
                }
                // label LABEL_933:
                if (((int)(NativeSupport.raw(36979, v3702))) == 0) {
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    if (lookup == 0) {
                        // goto LABEL_4;
                    }
                    v897 = Object.lookup();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    v899 = new Class[3];
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_4;
                    }
                    v899[0] = MethodHandles.Lookup.class;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    v899[1] = String.class;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v899[2] = MethodType.class;
                    if (MethodType.methodType == 0) {
                        // goto LABEL_4;
                    }
                    v906 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (MethodHandles.Lookup.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.findStatic == 0) {
                        // goto LABEL_4;
                    }
                    v897.findStatic();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_4;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    v911 = new Class[3];
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v911[0] = Object.class;
                    if (Long.class == 0) {
                        // goto LABEL_4;
                    }
                    if (Long.TYPE == 0) {
                        // goto LABEL_4;
                    }
                    v911[1] = Long.TYPE;
                    v911[2] = Long.TYPE;
                    if (MethodType.class == 0) {
                        // goto LABEL_4;
                    }
                    v920 = MethodType.methodType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (Object.class == 0) {
                        // goto LABEL_4;
                    }
                    v922 = new Object[3];
                    v922[0] = v897;
                    v922[1] = "O";
                    v922[2] = v920;
                    if (InternalUtil.class == 0) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.invokeMethodHandle == 0) {
                        // goto LABEL_4;
                    }
                    v3702 = InternalUtil.invokeMethodHandle();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (InternalUtil.spreadOf == 0) {
                        // goto LABEL_4;
                    }
                    v3702 = InternalUtil.spreadOf();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    v928 = NewGlobalRef(v3702);
                    v3702 = sub_46EF4360ED20(a1, 36979, v928);
                }
                if (Object.class == 0) {
                    // goto LABEL_4;
                }
                v930 = new Object[3];
                v930[0] = v941;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.valueOf == 0) {
                    // goto LABEL_4;
                }
                v935 = Long.valueOf();
                v930[1] = v935;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v936 = Long.valueOf();
                v930[2] = v936;
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (InternalUtil.class == 0) {
                    // goto LABEL_4;
                }
                if (InternalUtil.invokeSpread == 0) {
                    // goto LABEL_4;
                }
                v940 = InternalUtil.invokeSpread();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                // label LABEL_559:
                if (v940 == 0) {
                    if (NullPointerException.class == 0) {
                        // goto LABEL_4;
                    }
                    // goto LABEL_3624;
                }
                // goto LABEL_3607;
                // goto LABEL_2976;
            }
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        }
        v941 = NativeSupport.exceptionOccurred();
        // goto LABEL_999;
        v779 = NativeSupport.raw(a1);
        // goto LABEL_872;
        // goto LABEL_1373;
        v556 = NativeSupport.exceptionOccurred();
        // goto LABEL_504;
        v218 = NativeSupport.raw(a1);
        // label LABEL_499:
        v352 = env;
        if ((NativeSupport.raw(a1, v218, Pl.class)) == 0) {
            // goto LABEL_3635;
        }
        // goto LABEL_787;
        // label LABEL_341:
        NativeSupport.raw(a1);
        // goto LABEL_3635;
        v226 = NativeSupport.exceptionOccurred();
        // goto LABEL_199;
        v221 = NativeSupport.raw(a1);
        // label LABEL_193:
        v224 = env;
        if (Pl.class == 0) {
            // goto LABEL_1271;
        }
        if ((NativeSupport.raw(a1, v221, Pl.class)) == 0) {
            if ((v221 instanceof Pl) == 0) {
                // goto LABEL_3635;
            }
            // goto LABEL_300;
        }
        // goto LABEL_201;
    }

    // native EA: 0x46ef3a8d90b0  (()La/AQ;)
    // lift confidence: high
    public AQ X() {
            return self.h;
    }

    // native EA: 0x46ef3a8d91b0  (()La/bN;)
    // lift confidence: high
    public bN d() {
            return self.g;
    }

    // native EA: 0x46ef3a8d92b0  (()La/wX;)
    // lift confidence: high
    public wX F() {
            return self.j;
    }

    // native EA: 0x46ef3a8d93b0  (()Z)
    // lift confidence: high
    public boolean C() {
            return (self.b != 0);
    }

    // native EA: 0x46ef3a8d94b0  (()La/dp;)
    // lift confidence: high
    public dp i() {
            return self.n;
    }

    // native EA: 0x46ef3a8d95b0  ((La/lz;SCII)La/dY;)
    // lift confidence: medium
    private static dY lambda$onTick$0(lz arg0, short arg1, char arg2, int arg3, int arg4) {
            long v9;
            long v14;
            long v15;
            long v19;
            long v22;
            long v27;
            long v28;
            long v32;
            long v34;
            long v39;
            long v40;
            long v44;
            long v47;
            long v52;
            long v57;
            long v58;
            long v63;
            long v66;
            long v74;
            long v78;
            long v84;
            long v87;
            long v89;
            long v95;
            long v97;
            long v99;
            long v102;
            long v107;
            long v113;
            long v116;
            long v124;
            long v126;
            long v130;
            long v132;
            long v134;
            long v137;
            long v142;
            long v148;
            long v154;
            long v157;
            long v159;
            long v163;
            long v166;
            long v169;
            long v174;
            long v177;
            long v180;
            long v193;
            long v195;
            long v199;
            long v210;
            long v211;
            long v212;
            long v213;

        if (((int)(NativeSupport.raw(36912, v210))) == 0) {
            v63 = Object.lookup();
            v66 = new Class[3];
            v66[0] = MethodHandles.Lookup.class;
            v66[1] = String.class;
            v66[2] = MethodType.class;
            v74 = MethodType.methodType();
            v211 = v63.findStatic();
            return null;
            v78 = new Class[2];
            v84 = GetStaticObjectField(Long.class);
            v78[0] = v84;
            v78[1] = Long.TYPE;
            v87 = MethodType.methodType();
            v89 = new Object[3];
            v89[0] = v63;
            v89[1] = "O";
            v89[2] = v87;
            v210 = InternalUtil.invokeMethodHandle();
            v210 = InternalUtil.spreadOf();
            v95 = NewGlobalRef(v210);
            v210 = sub_46EF4360ED20(a1, 36912, v95);
        }
        v9 = new Object[2];
        v14 = Long.valueOf();
        v9[0] = v14;
        v15 = Long.valueOf();
        v9[1] = v15;
        v19 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(36913, v210))) == 0) {
            v97 = Object.lookup();
            return null;
            v99 = new Class[3];
            v102 = env;
            NativeSupport.raw(a1, v99, 0, MethodHandles.Lookup.class);
            v99[1] = String.class;
            v99[2] = MethodType.class;
            v107 = MethodType.methodType();
            v97.findStatic();
            return null;
            v113 = new Class[3];
            v116 = env;
            NativeSupport.raw(a1, v113, 0, Object.class);
            v113[1] = Long.TYPE;
            v113[2] = Long.TYPE;
            v124 = MethodType.methodType();
            v126 = new Object[3];
            v126[0] = v97;
            v126[1] = "\u00cf";
            v126[2] = v124;
            v210 = InternalUtil.invokeMethodHandle();
            v210 = InternalUtil.spreadOf();
            v130 = NewGlobalRef(v210);
            v210 = sub_46EF4360ED20(a1, 36913, v130);
        }
        v22 = new Object[3];
        v22[0] = v19;
        v27 = Long.valueOf();
        v22[1] = v27;
        v28 = Long.valueOf();
        v22[2] = v28;
        v32 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(36914, v210))) == 0) {
            v132 = Object.lookup();
            return null;
            v134 = new Class[3];
            v137 = env;
            NativeSupport.raw(a1, v134, 0, MethodHandles.Lookup.class);
            v134[1] = String.class;
            v134[2] = MethodType.class;
            v142 = MethodType.methodType();
            v211 = v132.findStatic();
            return null;
            v148 = new Class[2];
            v154 = GetStaticObjectField(Long.class);
            v148[0] = v154;
            v148[1] = Long.TYPE;
            v157 = MethodType.methodType();
            v159 = new Object[3];
            v159[0] = v132;
            v159[1] = "\u00cd";
            v159[2] = v157;
            v210 = InternalUtil.invokeMethodHandle();
            v210 = InternalUtil.spreadOf();
            v163 = NewGlobalRef(v210);
            v210 = sub_46EF4360ED20(a1, 36914, v163);
        }
        v34 = new Object[2];
        v39 = Long.valueOf();
        v34[0] = v39;
        v40 = Long.valueOf();
        v34[1] = v40;
        v44 = InternalUtil.invokeSpread();
        if (((int)(NativeSupport.raw(36915, v210))) == 0) {
            v212 = Object.lookup();
            return null;
            v166 = new Class[3];
            v169 = env;
            NativeSupport.raw(a1, v166, 0, MethodHandles.Lookup.class);
            v166[1] = String.class;
            v166[2] = MethodType.class;
            v174 = MethodType.methodType();
            return null;
            v213 = v212.findStatic();
            v177 = new Class[6];
            v177[0] = Object.class;
            v177[1] = Object.class;
            v180 = env;
            NativeSupport.raw(a1, v177, 2, Object.class);
            v177[3] = Integer.TYPE;
            v177[4] = Long.TYPE;
            v177[5] = Long.TYPE;
            v193 = MethodType.methodType();
            v195 = new Object[3];
            v195[0] = v212;
            v195[1] = "\u00cf";
            v195[2] = v193;
            v210 = InternalUtil.invokeMethodHandle();
            v210 = InternalUtil.spreadOf();
            v199 = NewGlobalRef(v210);
            v210 = sub_46EF4360ED20(a1, 36915, v199);
        }
        v47 = new Object[6];
        v47[0] = v32;
        v47[1] = v44;
        v47[2] = arg0;
        v52 = Integer.valueOf();
        v47[3] = v52;
        v57 = Long.valueOf();
        v47[4] = v57;
        v58 = Long.valueOf();
        v47[5] = v58;
        InternalUtil.invokeSpread();
    }

    static {
        // non-native static initializer (bytecode body in original jar)
    }

    // native EA: 0x46ef3a8db900  ((La/Pl;)La/Pl;)
    // lift confidence: high
    private static Pl a(Pl arg0) {
        return arg0;
    }

    // native EA: 0x46ef3a8db910  (([B)Ljava/lang/String;)
    // lift confidence: low
    private static String a(byte[] arg0) {
            long v7;
            int v8;
            int v9;
            int v12;
            long v14;
            long v17;
            int v19;
            long v20;
            int v21;
            long v23;
            long v24;
            Object v25;
            long v28;
            int v29;
            String v33;
            long v41;
            int v47;
            String v48;
            String v50;
            Object v52;
            Object v53;
            long v54;
            long v55;
            byte v56;
            Object[] v57 = new Object[11];
            int v64;
            long v70;
            long v71;
            long v72;

        if (arg0 == 0) {
            // goto LABEL_48;
        }
        v70 = arg0.length;
        if (arg0.length >= 0) {
            v7 = new char[(int)arg0.length];
            if (v7 == 0) {
                // goto LABEL_51;
            }
            v70 = 0;
            v71 = arg0.length;
            if (arg0.length > 0) {
                v64 = arg0.length - 2;
                while (1) {
                    v70 = 255;
                    v72 = 0;
                    if (arg0 == 0) {
                        // goto LABEL_48;
                    }
                    if ((((int)v72) >= arg0.length) || (((int)v72) < 0)) {
                        // goto LABEL_54;
                    }
                    v14 = GetPrimitiveArrayCritical(arg0, 0);
                    v71 = *(v14 + ((int)v72));
                    ReleasePrimitiveArrayCritical(arg0, v14, 2);
                    v70 = v70 v71;
                    if (((int)v70) <= 191) {
                        break;
                    }
                    if (((int)v70) <= 223) {
                        v71 = ++v9;
                        if ((((int)v71) >= arg0.length) || (((int)v71) < 0)) {
                            // goto LABEL_54;
                        }
                        v28 = GetPrimitiveArrayCritical(arg0, 0);
                        v70 = *(v28 + ((int)v71));
                        ReleasePrimitiveArrayCritical(arg0, v28, 2);
                        v29 = ((v70 & 0x1F) << 6) | (v70 & 0x3F);
                        v71 = 0;
                        v72 = v29;
                        if (v7 == 0) {
                            // goto LABEL_48;
                        }
                        v23 = (int)v71;
                        if ((((int)v71) >= v7.length) || (((int)v71) < 0)) {
                            // label LABEL_54:
                            // goto LABEL_49;
                        }
                        ++v12;
                        v24 = env;
                        v25 = v72;
                        // goto LABEL_32;
                    }
                    v70 = 0;
                    v72 = 2;
                    v71 = v64;
                    if (0 < v64) {
                        v71 = 0 + 1;
                        if (((int)v71) >= arg0.length) {
                            // goto LABEL_54;
                        }
                        if (((int)v71) < 0) {
                            // goto LABEL_54;
                        }
                        v17 = GetPrimitiveArrayCritical(arg0, 0);
                        v70 = *(v17 + ((int)v71));
                        ReleasePrimitiveArrayCritical(arg0, v17, 2);
                        v72 = 6;
                        v71 = 2;
                        if ((((int)v71) >= arg0.length) || (((int)v71) < 0)) {
                            // goto LABEL_54;
                        }
                        v19 = ((v70 & 0x3F) << 6) | ((int)(v70 << 12));
                        v20 = GetPrimitiveArrayCritical(arg0, 0);
                        v70 = *(v20 + ((int)v71));
                        ReleasePrimitiveArrayCritical(arg0, v20, 2);
                        v21 = v19 | (v70 & 0x3F);
                        v71 = 0;
                        v72 = v21;
                        if (v7 == 0) {
                            // goto LABEL_48;
                        }
                        v23 = (int)v71;
                        if ((((int)v71) >= v7.length) || (((int)v71) < 0)) {
                            // goto LABEL_54;
                        }
                        ++v12;
                        v24 = env;
                        v25 = v72;
                        // label LABEL_32:
                        NativeSupport.raw(a1, v7, v23, 1, v25);
                    }
                    if (0 < 0xFF) {
                        ++v8;
        }
                    v70 = 2 + 1;
                    v71 = arg0.length;
                    ++v9;
                    if ((2 + 1) >= arg0.length) {
                        // goto LABEL_41;
                    }
                }
                v71 = 0;
                v72 = v70;
                if (v7 == 0) {
                    // goto LABEL_48;
                }
                v23 = (int)v71;
                if ((((int)v71) >= v7.length) || (((int)v71) < 0)) {
                    // goto LABEL_54;
                }
                ++v12;
                v24 = env;
                v25 = v72;
                // goto LABEL_32;
            }
            // label LABEL_41:
            if (String.class == 0) {
                // goto LABEL_51;
            }
            v41 = new String();
            // label LABEL_51:
            if (0 == 0) {
                return null;
            }
            // goto LABEL_52;
            if (v71 != 0) {
                super.method(v72);
                if (0 != 0) {
                    PopLocalFrame(v41);
                }
                return null;
                // goto LABEL_51;
            }
            // label LABEL_48:
            // label LABEL_49:
            // goto LABEL_51;
        }
        if (NegativeArraySizeException.class == 0) {
            // goto LABEL_51;
        }
        if (arg0.length < 0) {
            v47 = -arg0.length;
            v48 = v56;
            do {
                *v48 = (v47 - (10 * 0xA)) | 0x30;
                v50 = --v48;
            } while (v47 > 9);
            *v50 = 45;
        } else {
            do {
                *(--v33) = (arg0.length - (10 * 0xA)) | 0x30;
            } while (arg0.length > 9);
        }
        if ((stack) == (stack)) {
            *((&0) + 1) = 15;
            LOBYTE(0) = 0;
            v53 = &0;
        } else {
            v52 = &0;
            sub_46EF43749FB0(&0, stack, (stack) - (stack));
            if ((*((&0) + 1)) >= 0x10) {
            }
        }
        if ((*((&0) + 1)) >= 0x10) {
            if (((long)((*((&0) + 1)) + 1)) < 0x1000) {
                v55 = (*((&0) + 1)) + 1;
            } else {
                v54 = *(0 - 8);
                if (((long)((0 - 8) - v54)) >= 0x20) {
                    sub_46EF43B3873C(0, 0, 0, 0);
                    __debugbreak();
                }
                v55 = (*((&0) + 1)) + 40;
            }
            NativeSupport.raw(v54, v55);
        }
        0 = 0;
        *((&0) + 1) = 15;
        LOBYTE(0) = 0;
        if (0 != 0) {
            // label LABEL_52:
            PopLocalFrame(0);
        }
    }

    // native EA: 0x46ef3a8dc200  ((IJ)I)
    // lift confidence: low
    private static int a(int arg0, long arg1) {
            int v6;
            long v9;
            byte v17;
            long v20;
            long v25;
            long v27;
            long v29;
            long v31;
            long v40;
            long v42;
            long v47;
            long v49;
            long v51;
            long v53;
            long v72;
            long v73;
            byte v87;
            long v93;
            long v95;
            long v97;
            long v99;
            long v112;
            long v114;
            long v119;
            long v121;
            long v122;
            long v123;
            long v125;
            long v130;
            long v137;
            long v141;
            long v144;
            long v148;
            long v149;
            long v150;
            long v153;
            long v155;
            long v158;
            long v159;
            long v160;
            long v161;
            long v180;
            long v181;
            long v182;
            long v183;
            Object[] v190 = new Object[4];

        v6 = (arg0 ^ (arg1 & 0x7FFF)) ^ 0x6E47;
        v158 = v6;
        v9 = new UUID();
        if (v9 == 0) {
            return 0;
        }
        super.<init>(v6);
        if (hr.f == 0) {
            // goto LABEL_206;
        }
        v158 = hr.f.get(v9);
        if (v158 != 0) {
            // goto LABEL_13;
        }
        v158 = 8;
        v20 = new byte[8];
        if (v20 == 0) {
            return 0;
        }
        v160 = 0;
        v161 = (int)(SHIBYTE(arg1));
        if (((int)v160) >= v20.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v160, 1, v161);
        v160 = 1;
        v161 = (int)(SBYTE6(arg1));
        if (((int)v160) >= v20.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v160, 1, v161);
        v160 = 2;
        v161 = (int)(SBYTE5(arg1));
        if (((int)v160) >= v20.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v160, 1, v161);
        v160 = 3;
        v25 = (int)(arg1 >>> 32);
        v25 = SBYTE4(arg1);
        if (((int)v160) >= v20.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v160, 1, v25);
        v160 = 4;
        v27 = arg1 >> 24;
        v27 = SBYTE3(arg1);
        if (((int)v160) >= v20.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v160, 1, v27);
        v160 = 5;
        v29 = arg1 >> 16;
        v29 = SBYTE2(arg1);
        if (((int)v160) >= v20.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v160, 1, v29);
        v160 = 6;
        v31 = arg1 >> 8;
        v31 = SBYTE1(arg1);
        if (((int)v160) >= v20.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v160, 1, v31);
        v160 = 7;
        v161 = (int)(((int)(arg1 >>> 32)) >>> 32);
        v161 = (byte)arg1;
        if ((((int)v160) >= v20.length) || (((int)v160) < 0)) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v20, (int)v160, 1, v161);
        v159 = v6;
        if (hr.d == 0) {
            // goto LABEL_206;
        }
        if ((((int)v159) >= hr.d.length) || (((int)v159) < 0)) {
            // goto LABEL_129;
        }
        v40 = GetPrimitiveArrayCritical(hr.d, 0);
        v158 = *(v40 + (8 * ((int)v159)));
        ReleasePrimitiveArrayCritical(hr.d, v40, 2);
        v158 = 8;
        v42 = new byte[8];
        if (v42 == 0) {
            return 0;
        }
        v160 = 0;
        v161 = (int)(SHIBYTE(v158));
        if (((int)v160) >= v42.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v160, 1, v161);
        v160 = 1;
        v161 = (int)(SBYTE6(v158));
        if (((int)v160) >= v42.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v160, 1, v161);
        v160 = 2;
        v161 = (int)(SBYTE5(v158));
        if (((int)v160) >= v42.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v160, 1, v161);
        v160 = 3;
        v47 = (int)(v158 >>> 32);
        v47 = SBYTE4(v158);
        if (((int)v160) >= v42.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v160, 1, v47);
        v160 = 4;
        v49 = v158 >> 24;
        v49 = SBYTE3(v158);
        if (((int)v160) >= v42.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v160, 1, v49);
        v160 = 5;
        v51 = v158 >> 16;
        v51 = SBYTE2(v158);
        if (((int)v160) >= v42.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v160, 1, v51);
        v160 = 6;
        v53 = v158 >> 8;
        v53 = SBYTE1(v158);
        if (((int)v160) >= v42.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v160, 1, v53);
        v160 = 7;
        v161 = (int)(((int)(v158 >>> 32)) >>> 32);
        v161 = (byte)v158;
        if ((((int)v160) >= v42.length) || (((int)v160) < 0)) {
            // goto LABEL_129;
        }
        NativeSupport.setByteArrayRegion(v42, (int)v160, 1, v161);
        v158 = Thread.currentThread();
        if (v158 == 0) {
            // goto LABEL_206;
        }
        v158 = v158.threadId();
        v158 = Long.valueOf(v158);
        if (hr.k == 0) {
            // label LABEL_206:
            // label LABEL_207:
            return 0;
        }
        v158 = hr.k.get(v158);
        if ((v158 instanceof Object[]) == 0) {
            // goto LABEL_131;
        }
        if (v158 == 0) {
            v158 = 3;
            if (Object.class == 0) {
                // goto LABEL_185;
            }
            v112 = new Object[(int)v158];
            if (v112 == 0) {
                // goto LABEL_185;
            }
            v159 = 0;
            if (((int)(NativeSupport.raw(36918, v183))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v180 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_185;
                }
                if (self.intern == 0) {
                    // goto LABEL_185;
                }
                v183 = v180.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_185;
                }
                v119 = NewGlobalRef(v183);
                v114 = sub_46EF4360ED20(a1, 36918, v119);
            }
            if (Cipher.class == 0) {
                // goto LABEL_185;
            }
            if (Cipher.class == 0) {
                // goto LABEL_185;
            }
            v121 = env;
            if (Cipher.getInstance == 0) {
                // goto LABEL_188;
            }
            v160 = NativeSupport.raw(a1, Cipher.class, Cipher.getInstance, v114);
            if (NativeSupport.hasException()) {
                // goto LABEL_185;
            }
            if (v112 == 0) {
                // goto LABEL_182;
            }
            v112[(int)v159] = v160;
            if (NativeSupport.hasException()) {
                // goto LABEL_185;
            }
            v159 = 1;
            if (((int)(NativeSupport.raw(36921, v182))) != 0) {
            } else {
                __rdtsc();
                v123 = NativeSupport.newString(&4522052);
                if (String.class == 0) {
                    // goto LABEL_185;
                }
                if (self.intern == 0) {
                    // goto LABEL_185;
                }
                v182 = v123.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_185;
                }
                v125 = NewGlobalRef(v182);
                v122 = sub_46EF4360ED20(a1, 36921, v125);
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_185;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_185;
            }
            v121 = env;
            if (SecretKeyFactory.getInstance == 0) {
                // label LABEL_188:
                v141 = NativeSupport.raw(a1);
                // label LABEL_189:
                v144 = env;
                if (Exception.class != 0) {
                    if ((NativeSupport.raw(a1, v141, Exception.class)) != 0) {
                        v148 = new RuntimeException();
                        if (v148 == 0) {
                            return 0;
                        }
                        if (((int)(NativeSupport.raw(36924, v181))) != 0) {
                        } else {
                            __rdtsc();
                            v153 = NativeSupport.newString(&0x720068002F0061);
                            v181 = v153.intern();
                            v155 = NewGlobalRef(v181);
                            v149 = sub_46EF4360ED20(a1, 36924, v155);
                        }
                        if (v148 == 0) {
                            // goto LABEL_206;
                        }
                        super.<init>(v149);
                        v150 = env;
                        // label LABEL_197:
                        NativeSupport.raw(a1, v148);
                        return 0;
                    }
                } else {
                    NativeSupport.raw(a1);
                }
                v150 = env;
                // goto LABEL_197;
            }
            v160 = NativeSupport.raw(a1, SecretKeyFactory.class, SecretKeyFactory.getInstance, v149);
            if (NativeSupport.hasException()) {
                // goto LABEL_185;
            }
            if (v148 == 0) {
                // goto LABEL_182;
            }
            v148[(int)v148] = v160;
            if (NativeSupport.hasException()) {
                // goto LABEL_185;
            }
            v159 = 2;
            v72 = env;
            if (IvParameterSpec.class == 0) {
                // label LABEL_187:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v130 = NativeSupport.raw(a1, IvParameterSpec.class);
            if (v130 == 0) {
                // goto LABEL_185;
            }
            // goto LABEL_185;
            if (IvParameterSpec.class == 0) {
                // goto LABEL_185;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_185;
            }
            if (self. >= init>) {
                // goto LABEL_185;
            }
            if (v130 == 0) {
                // goto LABEL_182;
            }
            super.<init>(new byte[8]);
            if (NativeSupport.hasException()) {
                // goto LABEL_185;
            }
            if (v112 == 0) {
                // goto LABEL_182;
            }
            v112[(int)v159] = v130;
            if (NativeSupport.hasException()) {
                // goto LABEL_185;
            }
            if (hr.class == 0) {
                // goto LABEL_185;
            }
            if (hr.class == 0) {
                // goto LABEL_185;
            }
            v137 = env;
            if (hr.k == 0) {
                // label LABEL_186:
                v141 = NativeSupport.raw(a1);
                // goto LABEL_189;
            }
            v158 = NativeSupport.raw(a1, hr.class, hr.k);
            if (NativeSupport.hasException()) {
                // goto LABEL_185;
            }
            if (Map.class == 0) {
                // goto LABEL_185;
            }
            if (self.put == 0) {
                // goto LABEL_185;
            }
            if (v158 == 0) {
                // goto LABEL_182;
            }
            v158 = v158.put(v158);
            if (NativeSupport.hasException()) {
                // goto LABEL_185;
            }
        }
        v72 = env;
        if (DESKeySpec.class == 0) {
            // goto LABEL_187;
        }
        v73 = NativeSupport.raw(a1, DESKeySpec.class);
        if (v73 == 0) {
            // goto LABEL_185;
        }
        if (DESKeySpec.class == 0) {
            // goto LABEL_185;
        }
        if (DESKeySpec.class == 0) {
            // goto LABEL_185;
        }
        if (self. >= init>) {
            // goto LABEL_185;
        }
        if (v73 == 0) {
            // goto LABEL_182;
        }
        super.<init>(v20);
        if (NativeSupport.hasException()) {
            // goto LABEL_185;
        }
        v159 = 1;
        if ((((int)v159) >= v112.length) || (((int)v159) < 0)) {
            // goto LABEL_137;
        }
        v158 = v112[v159];
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_185;
        }
        if ((v158 instanceof SecretKeyFactory) == 0) {
            // label LABEL_138:
            // label LABEL_140:
            // goto LABEL_183;
        }
        if (SecretKeyFactory.class == 0) {
            // goto LABEL_185;
        }
        if (self.generateSecret == 0) {
            // goto LABEL_185;
        }
        if (v158 == 0) {
            // label LABEL_182:
            // label LABEL_183:
            v137 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_185;
            // goto LABEL_186;
        }
        v158 = v158.generateSecret(v73);
        if (NativeSupport.hasException()) {
            // goto LABEL_185;
        }
        v159 = 0;
        if ((((int)v159) >= v112.length) || (((int)v159) < 0)) {
            // goto LABEL_137;
        }
        v158 = v112[v159];
        if (Cipher.class == 0) {
            // label LABEL_185:
            v141 = NativeSupport.exceptionOccurred();
            // goto LABEL_189;
        }
        if ((v158 instanceof Cipher) == 0) {
            // goto LABEL_138;
        }
        v159 = 2;
        if ((((int)2) >= v112.length) || (((int)2) < 0)) {
            // label LABEL_137:
            // goto LABEL_183;
        }
        if (IvParameterSpec.class == 0) {
            // goto LABEL_185;
        }
        v87 = v112[2] instanceof IvParameterSpec;
        if (v87 == 0) {
            // goto LABEL_140;
        }
        if (Cipher.class == 0) {
            // goto LABEL_185;
        }
        if (self.init == 0) {
            // goto LABEL_185;
        }
        if (v158 == 0) {
            // goto LABEL_182;
        }
        v158.init(v159);
        if (NativeSupport.hasException()) {
            // goto LABEL_185;
        }
        if (self.doFinal == 0) {
            // goto LABEL_185;
        }
        if (v158 == 0) {
            // goto LABEL_182;
        }
        v158 = v158.doFinal(v42);
        if (NativeSupport.hasException()) {
            // goto LABEL_185;
        }
        v159 = 4;
        if (v158 == 0) {
            // goto LABEL_206;
        }
        if (((int)v159) >= v158.length) {
            // goto LABEL_129;
        }
        if (((int)v159) < 0) {
            // goto LABEL_129;
        }
        v93 = GetPrimitiveArrayCritical(v158, 0);
        v158 = *(v93 + ((int)v159));
        ReleasePrimitiveArrayCritical(v158, v93, 2);
        v158 = ((int)v158) << 24;
        v160 = 5;
        if (((int)v160) >= v158.length) {
            // goto LABEL_129;
        }
        if (((int)v160) < 0) {
            // goto LABEL_129;
        }
        v95 = GetPrimitiveArrayCritical(v158, 0);
        v159 = *(v95 + ((int)v160));
        ReleasePrimitiveArrayCritical(v158, v95, 2);
        v158 = (((int)v159) << 16) | v158;
        v160 = 6;
        if ((((((int)v160) >= v158.length) || (((int)v160) < 0)) || (v97 = GetPrimitiveArrayCritical(v158, 0), v159 = *(v97 + ((int)v160)), ReleasePrimitiveArrayCritical(v158, v97, 2), v158 = ((int)(((int)v159) << 8)) | ((int)v158), , v160 = 7, , ((int)v160) >= v158.length)) || (((int)v160) < 0)) {
            // label LABEL_129:
            // goto LABEL_207;
        }
        v99 = GetPrimitiveArrayCritical(v158, 0);
        v159 = *(v99 + ((int)v160));
        ReleasePrimitiveArrayCritical(v158, v99, 2);
        v160 = 255;
        v159 = (int)v159;
        v158 = ((int)v159) | ((int)v158);
        v158 = Integer.valueOf(v158);
        if (hr.f == 0) {
            // goto LABEL_206;
        }
        v158 = hr.f.putIfAbsent(v9);
        if (v158 == 0) {
        }
        // label LABEL_13:
        v17 = v158 instanceof Integer;
        if (v17 == 0) {
            // label LABEL_131:
            // goto LABEL_207;
        }
        if (v158 != 0) {
            v158 = v158.intValue();
            return 0;
        }
        // goto LABEL_206;
    }

    // native EA: 0x46ef3a8de510  ((IJIIJ)I)
    // lift confidence: low
    private static int a(int arg0, long arg1, int arg2, int arg3, long arg4) {
            long v10;

        if ((arg0 != arg3) || (arg1 != arg4)) {
            v10 = new IllegalArgumentException();
            if (v10 != 0) {
                super.<init>();
                Throw(v10);
            }
        }
            return Throw(v10);
    }

    // native EA: 0x46ef3a8de5e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;[Ljava/lang/Object;)I)
    // lift confidence: low
    private static int a(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, Object[] arg3) {
            byte v10;
            byte v16;
            long v32;
            long v38;
            long v52;
            long v54;
            long v70;
            long v73;
            long v74;
            long v76;

        v74 = 0;
        if (arg3 == 0) {
            // goto LABEL_55;
        }
        if (arg3.length <= 0) {
            // goto LABEL_56;
        }
        v10 = arg3[0] instanceof Integer;
        if (v10 == 0) {
            // label LABEL_57:
            // label LABEL_58:
            return 0;
        }
        if (arg3[0] == 0) {
            // label LABEL_55:
            // goto LABEL_58;
        }
        v73 = arg3[0].intValue();
        v74 = 1;
        if ((((int)v74) >= arg3.length) || (((int)v74) < 0)) {
            // label LABEL_56:
            // goto LABEL_58;
        }
        v73 = arg3[v74];
        v16 = v73 instanceof Long;
        if (v16 == 0) {
            // goto LABEL_57;
        }
        if (v73 == 0) {
            // goto LABEL_55;
        }
        v73 = v73.longValue();
        v73 = v73;
        v73 = hr.a(v73);
        v32 = new Class[5];
        v32[0] = Integer.TYPE;
        v38 = env;
        NativeSupport.raw(a1, v32, 1, Long.TYPE);
        v32[2] = Integer.TYPE;
        v32[3] = Integer.TYPE;
        v32[4] = Long.TYPE;
        v70 = (int)(((int)(v32 >>> 32)) >>> 32);
        v52 = MethodType.methodType();
        v70 = 6;
        v74 = MethodHandleNatives.linkMethodHandleConstant();
        v76 = 3;
        v54 = new Object[(int)v76];
        if (v54 != 0) {
            v54[0] = Integer.valueOf(v73);
            v54[1] = Long.valueOf(v73);
            v54[2] = Integer.valueOf(v73);
            v74 = Object.insertArguments(v74);
            arg1.setTarget(v74);
            return 0;
            // goto LABEL_55;
        }
    }

    // native EA: 0x46ef3a8df1e0  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite a(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
            long v10;
            long v14;
            long v16;
            long v18;
            long v21;
            long v23;
            long v24;
            long v26;
            long v28;
            long v33;
            long v34;
            long v35;
            long v36;
            long v38;
            long v41;
            long v44;
            long v46;
            long v48;
            long v51;
            long v60;
            long v63;
            long v65;
            long v67;
            long v71;
            long v79;
            long v81;
            long v83;
            long v84;
            long v86;
            long v88;
            long v92;
            long v93;
            long v94;
            long v98;
            long v99;
            long v100;
            Object[] v112 = new Object[9];

        v10 = new MutableCallSite();
        if (v10 == 0) {
            return null;
        }
        if (v10 == 0) {
            // label LABEL_63:
            return null;
        }
        super.<init>(arg2);
        v35 = NativeSupport.exceptionOccurred();
        // goto LABEL_21;
        v21 = env;
        if (TYPE == 0) {
            v35 = NativeSupport.raw(a1);
            // goto LABEL_21;
        }
        NativeSupport.raw(a1, v18, TYPE);
        v23 = env;
        if (Class.class == 0) {
            v35 = NativeSupport.raw(a1);
            // label LABEL_21:
            v38 = env;
            if (Exception.class == 0) {
                // goto LABEL_102;
            }
            // goto LABEL_22;
        }
        v24 = NativeSupport.raw(a1, 4, Class.class, 0);
        v26 = env;
        NativeSupport.raw(a1, v24, 0, MethodHandles.Lookup.class);
        v28 = env;
        NativeSupport.raw(a1, v24, 1, MutableCallSite.class);
        v28 = env;
        NativeSupport.raw(a1, v24, 2, String.class);
        v28 = env;
        NativeSupport.raw(a1, v24, 3, Object[].class);
        if (MethodType.class == 0) {
            // goto LABEL_19;
        }
        if (MethodType.methodType == 0) {
            // goto LABEL_19;
        }
        v33 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        v67 = env;
        if (hr.class == 0) {
            v34 = NativeSupport.raw(a1);
            // goto LABEL_99;
        }
        v88 = NativeSupport.raw(a1, "a");
        v92 = v16.method();
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        if (self.parameterCount == 0) {
            // goto LABEL_19;
        }
        if (arg2 == 0) {
            // goto LABEL_111;
        }
        v94 = arg2.parameterCount();
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        if (MethodHandle.class == 0) {
            // goto LABEL_19;
        }
        if (self.asCollector == 0) {
            // goto LABEL_19;
        }
        if (v92 == 0) {
            // label LABEL_111:
            v83 = env;
            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
            // goto LABEL_19;
            v34 = NativeSupport.raw(a1);
            // label LABEL_99:
            v38 = env;
            if ((NativeSupport.raw(a1, v34, Exception.class)) != 0) {
                // goto LABEL_24;
            }
            // label LABEL_103:
            v60 = env;
            // label LABEL_104:
            NativeSupport.raw(a1, v34);
            return null;
            // label LABEL_102:
            NativeSupport.raw(a1);
            // goto LABEL_103;
        }
        v92 = v92.asCollector(Object[].class);
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        v93 = 0;
        v94 = 3;
        if (Object.class == 0) {
            // goto LABEL_19;
        }
        v71 = new Object[(int)v94];
        if (v71 == 0) {
            // goto LABEL_19;
        }
        v71[0] = arg0;
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        v71[0] = /*value unresolved*/ null;
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        v71[2] = arg1;
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        if (Object.class == 0) {
            // goto LABEL_19;
        }
        if (Object.class == 0) {
            // goto LABEL_19;
        }
        v28 = env;
        v92 = NativeSupport.raw(a1, Object.class, insertArguments, v92);
        if (NativeSupport.hasException()) {
            // label LABEL_19:
            v34 = NativeSupport.exceptionOccurred();
            // goto LABEL_99;
        }
        v28 = env;
        v92 = NativeSupport.raw(a1, Object.class, explicitCastArguments, v92);
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        if (MutableCallSite.class == 0) {
            // goto LABEL_19;
        }
        if (self.setTarget == 0) {
            // goto LABEL_19;
        }
        if (v34 != 0) {
            v34.setTarget(v92);
            return null;
            // goto LABEL_19;
        }
        // goto LABEL_111;
        v34 = NativeSupport.raw(a1);
        // goto LABEL_99;
        v36 = NativeSupport.raw(a1);
        v38 = env;
        if (Exception.class == 0) {
            // goto LABEL_102;
        }
        // label LABEL_22:
        if ((NativeSupport.raw(a1, v36, Exception.class)) == 0) {
            // goto LABEL_103;
        }
        // label LABEL_24:
        v41 = new RuntimeException();
        if (v41 == 0) {
            return null;
        }
        v44 = new StringBuilder();
        if (v44 == 0) {
            return null;
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        super.<init>();
        if (((int)(NativeSupport.raw(36929, v100))) != 0) {
        } else {
            __rdtsc();
            v63 = NativeSupport.newString(stack);
            v100 = v63.intern();
            v65 = NewGlobalRef(v100);
            v46 = sub_46EF4360ED20(a1, 36929, v65);
        }
        if (v44 == 0) {
            // goto LABEL_63;
        }
        v93 = v44.append(v46);
        if (((int)(NativeSupport.raw(36930, v99))) != 0) {
        } else {
            __rdtsc();
            v79 = NativeSupport.newString(&3801120);
            v99 = v79.intern();
            v81 = NewGlobalRef(v99);
            v48 = sub_46EF4360ED20(a1, 36930, v81);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v48);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(arg1);
        if (((int)(NativeSupport.raw(36931, v98))) != 0) {
        } else {
            __rdtsc();
            v84 = NativeSupport.newString(&3801120);
            v98 = v84.intern();
            v86 = NewGlobalRef(v98);
            v51 = sub_46EF4360ED20(a1, 36931, v86);
        }
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v51);
        if (arg2 == 0) {
            // goto LABEL_63;
        }
        v94 = arg2.toString();
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.append(v94);
        if (v93 == 0) {
            // goto LABEL_63;
        }
        v93 = v93.toString();
        if (v41 != 0) {
            super.<init>(v93, v14, v88, v33);
            v60 = env;
            // goto LABEL_104;
        }
        // goto LABEL_63;
    }

    // native EA: 0x46ef3a8e0450  ((JJ)I)
    // lift confidence: low
    private static int a(long arg0, long arg1) {
            long v5;
            int v6;
            long v16;
            int v19;
            int v22;
            byte v26;
            int v32;
            int v33;
            int v38;
            long v40;
            long v41;
            long v50;
            long v55;
            int v57;
            int v62;
            int v63;
            int v64;

        v5 = arg0 ^ (arg1 | (arg1 << 48));
        v6 = v5 >> 46;
        if (hr.class == 0) {
            // goto LABEL_138;
        }
        if (hr.o == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (hr.o == 0) {
            // goto LABEL_135;
        }
        if (v6 >= hr.o.length) {
            // label LABEL_122:
            // goto LABEL_136;
        }
        if (hr.o[0] != 0) {
            // goto LABEL_7;
        }
        if (hr.class == 0) {
            // goto LABEL_138;
        }
        if (hr.l == 0) {
            // goto LABEL_138;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_138;
        }
        if (hr.l == 0) {
            // label LABEL_135:
            // label LABEL_136:
            // goto LABEL_138;
        }
        if (v6 >= hr.l.length) {
            // goto LABEL_122;
        }
        if (String.class == 0) {
            // goto LABEL_138;
        }
        if ((hr.l[0] != 0) && ((hr.l[0] instanceof String) != 0)) {
            switch ((v5 >> 42) & 0x3F) {
                case 0:
                    break;
                case 1:
                    break;
                case 2:
                    break;
                case 3:
                    break;
                case 4:
                    break;
                case 5:
                    break;
                case 6:
                    break;
                case 7:
                    break;
                case 8:
                    break;
                case 9:
                    break;
                case 0xA:
                    break;
                case 0xB:
                    break;
                case 0xC:
                    break;
                case 0xD:
                    break;
                case 0xE:
                    break;
                case 0xF:
                    break;
                case 0x10:
                    break;
                case 0x11:
                    break;
                case 0x12:
                    break;
                case 0x13:
                    break;
                case 0x14:
                    break;
                case 0x15:
                    break;
                case 0x16:
                    break;
                case 0x17:
                    break;
                case 0x18:
                    break;
                case 0x19:
                    break;
                case 0x1A:
                    break;
                case 0x1B:
                    break;
                case 0x1C:
                    break;
                case 0x1D:
                    break;
                case 0x1E:
                    break;
                case 0x1F:
                    break;
                case 0x20:
                    break;
                case 0x21:
                    break;
                case 0x22:
                    break;
                case 0x23:
                    break;
                case 0x24:
                    break;
                case 0x25:
                    break;
                case 0x26:
                    break;
                case 0x27:
                    break;
                case 0x28:
                    break;
                case 0x29:
                    break;
                case 0x2A:
                    break;
                case 0x2B:
                    break;
                case 0x2C:
                    break;
                case 0x2D:
                    break;
                case 0x2E:
                    break;
                case 0x2F:
                    break;
                case 0x30:
                    break;
                case 0x31:
                    break;
                case 0x32:
                    break;
                case 0x33:
                    break;
                case 0x34:
                    break;
                case 0x35:
                    break;
                case 0x36:
                    break;
                case 0x37:
                    break;
                case 0x38:
                    break;
                case 0x39:
                    break;
                case 0x3A:
                    break;
                case 0x3B:
                    break;
                case 0x3C:
                    break;
                case 0x3D:
                    break;
                case 0x3E:
                    break;
                case 0x3F:
                    break;
                default:
                    abort();
            }
            v16 = new int[6];
            if (v16 != 0) {
                while (1) {
                    if (0 >= 0xFF) {
                    } else {
                        v22 = 0 + 1;
                    }
                    v62 = ((-27) + ((v5 >> 35) & 0x7F)) + ((((-27) + ((v5 >> 35) & 0x7F)) >> 24) & 0x80);
                    if (v16 == 0) {
                        // goto LABEL_135;
                    }
                    if ((0 >= v16.length) || (0 < 0)) {
                        // goto LABEL_122;
                    }
                    NativeSupport.setIntArrayRegion(v16, (int)(v19++), 1, v62);
                    if (7 == (-7)) {
                        if (String.class == 0) {
                            break;
                        }
                        v26 = hr.l[0] instanceof String;
                        if (v26 == 0) {
                            // goto LABEL_136;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        if (self.toCharArray == 0) {
                            break;
                        }
                        if (hr.l[0] == 0) {
                            // goto LABEL_135;
                        }
                        v55 = hr.l[0].toCharArray();
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        if (v55 == 0) {
                            // goto LABEL_135;
                        }
                        if (v55.length > 0) {
                            while (1) {
                                if ((++v33) > 0xFF) {
                                    if (v16 == 0) {
                                        // goto LABEL_135;
                                    }
        }
                                if (v16.length == 0) {
                                    if (ArithmeticException.class == 0) {
                                        // goto LABEL_138;
                                    }
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_138;
                                    }
                                }
                                v38 = 0 == (-1) ? 0 : 0 % 0;
                                if (v16 == 0) {
                                    // goto LABEL_135;
                                }
                                if ((v38 >= v16.length) || (v38 < 0)) {
                                    // goto LABEL_122;
                                }
                                v40 = GetPrimitiveArrayCritical(v16, 0);
                                v57 = *(v40 + (4 * v38));
                                ReleasePrimitiveArrayCritical(v16, v40, 2);
                                if (v57 == 0) {
                                    // goto LABEL_125;
                                }
                                if (v55 == 0) {
                                    // goto LABEL_135;
                                }
                                if (0 >= v55.length) {
                                    // goto LABEL_122;
                                }
                                if (0 < 0) {
                                    // goto LABEL_122;
                                }
                                v41 = GetPrimitiveArrayCritical(v55, 0);
                                v63 = *(v41 + (2 * 0));
                                ReleasePrimitiveArrayCritical(v55, v41, 2);
                                v64 = v63 ^ v57;
                                if (0 >= v55.length) {
                                    // goto LABEL_122;
                                }
                                NativeSupport.setCharArrayRegion(v55, (int)(v32++), 1, v64);
                                if (0 >= v55.length) {
                                    // goto LABEL_125;
                                }
                            }
                        }
                        // label LABEL_125:
                        if (hr.class == 0) {
                            break;
                        }
                        if (hr.o == 0) {
                            break;
                        }
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        if (String.class == 0) {
                            break;
                        }
                        v50 = new String();
                        if (v50 == 0) {
                            break;
                        }
                        if (self. >= init>) {
                            break;
                        }
                        super.<init>(v55);
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        if (hr.o == 0) {
                            // goto LABEL_135;
                        }
                        hr.o[(int)v6] = v50;
                        if (NativeSupport.hasException()) {
                            break;
                        }
                        // goto LABEL_7;
                    }
                }
            }
            // label LABEL_138:
            if (0 == 0) {
                return 0;
            }
            // goto LABEL_139;
        }
        // label LABEL_7:
        if (0 == 0) {
            return 0;
        }
        // label LABEL_139:
        PopLocalFrame(0);
    }

    // native EA: 0x46ef3a8e1310  (()V)
    // lift confidence: low
    private static void a() {
            long v35;
            long v37;
            long v39;
            long v41;
            long v42;
            long v44;
            long v45;
            long v47;
            long v48;
            long v50;
            long v51;
            long v53;
            long v54;
            long v56;
            long v57;
            long v59;
            long v60;
            long v62;
            long v63;
            long v65;
            long v66;
            long v68;
            long v69;
            long v71;
            long v72;
            long v74;
            long v75;
            long v77;
            long v78;
            long v80;
            long v81;
            long v83;
            long v85;
            long v87;
            long v96;
            long v98;
            long v100;
            long v102;
            long v104;
            long v106;
            long v108;
            long v110;
            long v112;
            long v114;
            long v116;
            long v118;
            long v127;
            long v129;
            long v131;
            long v133;
            long v135;
            long v137;
            long v139;
            long v141;
            long v143;
            long v145;
            long v147;
            long v149;
            long v151;
            long v153;
            long v155;
            long v157;
            long v159;
            long v161;
            long v163;
            long v165;
            long v167;
            long v169;
            long v171;
            long v173;
            long v175;
            long v177;
            long v179;
            long v181;
            long v183;
            long v185;
            long v187;
            long v189;
            long v191;
            long v193;
            long v195;
            long v197;
            long v199;
            long v201;
            long v203;
            long v205;
            long v207;
            long v209;
            long v211;
            long v213;
            long v215;
            long v217;
            long v219;
            long v221;
            long v223;
            long v225;
            long v227;
            long v229;
            long v231;
            long v233;
            long v235;
            long v237;
            long v239;
            long v241;
            long v243;
            long v245;
            long v247;
            long v249;
            long v251;
            long v253;
            long v255;
            long v257;
            long v259;
            long v261;
            long v263;
            long v265;
            long v267;
            long v269;
            long v271;
            long v273;
            long v275;
            long v277;
            long v279;
            long v281;
            long v283;
            long v285;
            long v287;
            long v289;
            long v291;
            long v293;
            long v295;
            long v297;
            long v299;
            long v301;
            long v303;
            long v305;
            long v307;
            long v309;
            long v311;
            long v313;
            long v315;
            long v317;
            long v319;
            long v321;
            long v323;
            long v325;
            long v327;
            long v329;
            long v331;
            long v333;
            long v335;
            long v336;
            long v337;
            long v338;
            long v339;
            long v340;
            long v341;
            long v342;
            long v343;
            long v344;
            long v345;
            long v346;
            long v347;
            long v348;
            long v349;
            long v350;
            long v351;
            long v352;
            long v353;
            long v354;
            long v355;
            long v356;
            long v357;
            long v358;
            long v359;
            long v360;
            long v361;
            long v362;
            long v363;
            long v364;
            long v365;
            long v366;
            long v367;
            long v368;
            long v369;
            long v370;
            long v371;
            long v372;
            long v373;
            long v374;
            long v375;
            long v376;
            long v377;
            long v378;
            long v379;
            long v380;
            long v381;
            long v382;
            long v383;
            long v384;
            long v385;
            long v386;
            long v387;
            long v388;
            long v389;
            long v390;
            long v391;
            long v392;
            long v393;
            long v394;
            long v395;
            long v396;
            long v397;
            long v398;
            long v399;
            long v400;
            long v401;
            long v402;
            long v403;
            long v404;
            long v405;
            long v406;
            long v407;
            long v408;
            long v409;
            Object[] v517 = new Object[3];
            Object[] v519 = new Object[4];
            Object[] v521 = new Object[4];
            Object[] v523 = new Object[5];
            Object[] v526 = new Object[5];
            Object[] v529 = new Object[5];
            Object[] v532 = new Object[5];
            Object[] v534 = new Object[5];
            Object[] v536 = new Object[5];
            Object[] v568 = new Object[8];
            Object[] v571 = new Object[8];
            Object[] v574 = new Object[8];
            Object[] v607 = new Object[8];
            Object[] v610 = new Object[8];
            Object[] v613 = new Object[8];
            Object[] v616 = new Object[4];
            Object[] v617 = new Object[4];
            Object[] v618 = new Object[4];
            Object[] v619 = new Object[8];
            Object[] v621 = new Object[8];
            Object[] v623 = new Object[3];
            Object[] v629 = new Object[6];
            Object[] v630 = new Object[6];
            Object[] v631 = new Object[6];
            Object[] v632 = new Object[6];
            Object[] v633 = new Object[6];
            Object[] v634 = new Object[6];
            Object[] v635 = new Object[6];
            Object[] v636 = new Object[6];
            Object[] v637 = new Object[6];
            Object[] v638 = new Object[6];
            Object[] v639 = new Object[6];
            Object[] v640 = new Object[6];
            Object[] v641 = new Object[6];
            Object[] v642 = new Object[6];
            Object[] v643 = new Object[6];
            Object[] v644 = new Object[14];
            Object[] v646 = new Object[15];

        if (((int)(NativeSupport.raw(36933, v409))) != 0) {
            if (hr.l != 0) {
                // goto LABEL_7;
            }
        } else {
            __rdtsc();
            v35 = NativeSupport.newString(&0x2C0041005B0045);
            v409 = v35.intern();
            v37 = NewGlobalRef(v409);
            v409 = sub_46EF4360ED20(env, 36933, v37);
            if (hr.l != 0) {
                // label LABEL_7:
                hr.l[0] = v409;
                hr.l[1] = Void.TYPE;
                if (((int)(NativeSupport.raw(36934, v408))) != 0) {
                    if (hr.o != 0) {
                        // goto LABEL_17;
                    }
                } else {
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    __rdtsc();
                    v39 = NativeSupport.newString(stack);
                    v408 = v39.intern();
                    v41 = NewGlobalRef(v408);
                    v408 = sub_46EF4360ED20(env, 36934, v41);
                    if (hr.o != 0) {
                        // label LABEL_17:
                        hr.o[1] = v408;
                        if (((int)(NativeSupport.raw(36936, v407))) != 0) {
                        } else {
                            __rdtsc();
                            v42 = NativeSupport.newString(&0x1E0023007B0071);
                            v407 = v42.intern();
                            v44 = NewGlobalRef(v407);
                            v407 = sub_46EF4360ED20(env, 36936, v44);
                        }
                        hr.l[2] = v407;
                        hr.l[3] = Double.TYPE;
                        if (((int)(NativeSupport.raw(36937, v406))) != 0) {
                            if (hr.o != 0) {
                                // label LABEL_30:
                                hr.o[3] = v406;
                                if (((int)(NativeSupport.raw(36938, v405))) != 0) {
                                } else {
                                    __rdtsc();
                                    v48 = NativeSupport.newString(&0x13006200440004);
                                    v405 = v48.intern();
                                    v50 = NewGlobalRef(v405);
                                    v405 = sub_46EF4360ED20(env, 36938, v50);
                                }
                                hr.l[4] = v405;
                                if (((int)(NativeSupport.raw(36939, v404))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v51 = NativeSupport.newString(stack);
                                    v404 = v51.intern();
                                    v53 = NewGlobalRef(v404);
                                    v404 = sub_46EF4360ED20(env, 36939, v53);
                                }
                                hr.l[5] = v404;
                                if (((int)(NativeSupport.raw(36941, v403))) != 0) {
                                } else {
                                    __rdtsc();
                                    v54 = NativeSupport.newString(&0x26007A00680076);
                                    v403 = v54.intern();
                                    v56 = NewGlobalRef(v403);
                                    v403 = sub_46EF4360ED20(env, 36941, v56);
                                }
                                hr.l[6] = v403;
                                if (((int)(NativeSupport.raw(36942, v402))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v57 = NativeSupport.newString(stack);
                                    v402 = v57.intern();
                                    v59 = NewGlobalRef(v402);
                                    v402 = sub_46EF4360ED20(env, 36942, v59);
                                }
                                hr.l[7] = v402;
                                if (((int)(NativeSupport.raw(36943, v401))) != 0) {
                                } else {
                                    __rdtsc();
                                    v60 = NativeSupport.newString(&0x18002C00390070);
                                    v401 = v60.intern();
                                    v62 = NewGlobalRef(v401);
                                    v401 = sub_46EF4360ED20(env, 36943, v62);
                                }
                                hr.l[8] = v401;
                                if (((int)(NativeSupport.raw(36944, v400))) != 0) {
                                } else {
                                    __rdtsc();
                                    v63 = NativeSupport.newString(&4063354);
                                    v400 = v63.intern();
                                    v65 = NewGlobalRef(v400);
                                    v400 = sub_46EF4360ED20(env, 36944, v65);
                                }
                                hr.l[9] = v400;
                                if (((int)(NativeSupport.raw(36945, v399))) != 0) {
                                } else {
                                    __rdtsc();
                                    v66 = NativeSupport.newString(&0x28000E00670066);
                                    v399 = v66.intern();
                                    v68 = NewGlobalRef(v399);
                                    v399 = sub_46EF4360ED20(env, 36945, v68);
                                }
                                hr.l[10] = v399;
                                if (((int)(NativeSupport.raw(36947, v398))) != 0) {
                                } else {
                                    __rdtsc();
                                    v69 = NativeSupport.newString(&0x33004A0027007E);
                                    v398 = v69.intern();
                                    v71 = NewGlobalRef(v398);
                                    v398 = sub_46EF4360ED20(env, 36947, v71);
                                }
                                hr.l[11] = v398;
                                if (((int)(NativeSupport.raw(36948, v397))) != 0) {
                                } else {
                                    __rdtsc();
                                    v72 = NativeSupport.newString(&0x5D005E00560059);
                                    v397 = v72.intern();
                                    v74 = NewGlobalRef(v397);
                                    v397 = sub_46EF4360ED20(env, 36948, v74);
                                }
                                hr.l[12] = v397;
                                if (((int)(NativeSupport.raw(36949, v396))) != 0) {
                                } else {
                                    __rdtsc();
                                    v75 = NativeSupport.newString(&0x62004D0021005E);
                                    v396 = v75.intern();
                                    v77 = NewGlobalRef(v396);
                                    v396 = sub_46EF4360ED20(env, 36949, v77);
                                }
                                hr.l[13] = v396;
                                if (((int)(NativeSupport.raw(36951, v395))) != 0) {
                                } else {
                                    __rdtsc();
                                    v78 = NativeSupport.newString(&0x54006B000D0024);
                                    v395 = v78.intern();
                                    v80 = NewGlobalRef(v395);
                                    v395 = sub_46EF4360ED20(env, 36951, v80);
                                }
                                hr.l[14] = v395;
                                if (((int)(NativeSupport.raw(36952, v394))) != 0) {
                                } else {
                                    __rdtsc();
                                    __rdtsc();
                                    v81 = NativeSupport.newString(&0x59001800140064);
                                    v394 = v81.intern();
                                    v83 = NewGlobalRef(v394);
                                    v394 = sub_46EF4360ED20(env, 36952, v83);
                                }
                                hr.l[15] = v394;
                                if (((int)(NativeSupport.raw(36953, v393))) != 0) {
                                } else {
                                    __rdtsc();
                                    v85 = NativeSupport.newString(&0x340079005A006D);
                                    v393 = v85.intern();
                                    v87 = NewGlobalRef(v393);
                                    v393 = sub_46EF4360ED20(env, 36953, v87);
                                }
                                hr.l[16] = v393;
                                hr.l[17] = Boolean.TYPE;
                                if (((int)(NativeSupport.raw(36954, v392))) == 0) {
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    __rdtsc();
                                    v96 = NativeSupport.newString(stack);
                                    v392 = v96.intern();
                                    v98 = NewGlobalRef(v392);
                                    v392 = sub_46EF4360ED20(env, 36954, v98);
                                }
                                if (hr.o != 0) {
                                    hr.o[17] = v392;
                                    if (((int)(NativeSupport.raw(36957, v391))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v100 = NativeSupport.newString(&0x6C0027004E004D);
                                        v391 = v100.intern();
                                        v102 = NewGlobalRef(v391);
                                        v391 = sub_46EF4360ED20(env, 36957, v102);
                                    }
                                    hr.l[18] = v391;
                                    if (((int)(NativeSupport.raw(36958, v390))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v104 = NativeSupport.newString(&0x4600790050003E);
                                        v390 = v104.intern();
                                        v106 = NewGlobalRef(v390);
                                        v390 = sub_46EF4360ED20(env, 36958, v106);
                                    }
                                    hr.l[19] = v390;
                                    if (((int)(NativeSupport.raw(36959, v389))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v108 = NativeSupport.newString(&0x5D0051004F0001);
                                        v389 = v108.intern();
                                        v110 = NewGlobalRef(v389);
                                        v389 = sub_46EF4360ED20(env, 36959, v110);
                                    }
                                    hr.l[20] = v389;
                                    if (((int)(NativeSupport.raw(36961, v388))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v112 = NativeSupport.newString(&0x7200290065003D);
                                        v388 = v112.intern();
                                        v114 = NewGlobalRef(v388);
                                        v388 = sub_46EF4360ED20(env, 36961, v114);
                                    }
                                    hr.l[21] = v388;
                                    if (((int)(NativeSupport.raw(36962, v387))) != 0) {
                                    } else {
                                        __rdtsc();
                                        v116 = NativeSupport.newString(&0x7000580031004C);
                                        v387 = v116.intern();
                                        v118 = NewGlobalRef(v387);
                                        v387 = sub_46EF4360ED20(env, 36962, v118);
                                    }
                                    hr.l[22] = v387;
                                    hr.l[23] = Integer.TYPE;
                                    if (((int)(NativeSupport.raw(36963, v386))) == 0) {
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        __rdtsc();
                                        v127 = NativeSupport.newString(stack);
                                        v386 = v127.intern();
                                        v129 = NewGlobalRef(v386);
                                        v386 = sub_46EF4360ED20(env, 36963, v129);
                                    }
                                    if (hr.o != 0) {
                                        hr.o[23] = v386;
                                        if (((int)(NativeSupport.raw(36965, v385))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v131 = NativeSupport.newString(&0x42002E00530057);
                                            v385 = v131.intern();
                                            v133 = NewGlobalRef(v385);
                                            v385 = sub_46EF4360ED20(env, 36965, v133);
                                        }
                                        hr.l[24] = v385;
                                        if (((int)(NativeSupport.raw(36966, v384))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v135 = NativeSupport.newString(&6553627);
                                            v384 = v135.intern();
                                            v137 = NewGlobalRef(v384);
                                            v384 = sub_46EF4360ED20(env, 36966, v137);
                                        }
                                        hr.l[25] = v384;
                                        if (((int)(NativeSupport.raw(36967, v383))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v139 = NativeSupport.newString(&0x420075004F0007);
                                            v383 = v139.intern();
                                            v141 = NewGlobalRef(v383);
                                            v383 = sub_46EF4360ED20(env, 36967, v141);
                                        }
                                        hr.l[26] = v383;
                                        if (((int)(NativeSupport.raw(36968, v382))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v143 = NativeSupport.newString(&0x4A00700007004B);
                                            v382 = v143.intern();
                                            v145 = NewGlobalRef(v382);
                                            v382 = sub_46EF4360ED20(env, 36968, v145);
                                        }
                                        hr.l[27] = v382;
                                        if (((int)(NativeSupport.raw(36969, v381))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v147 = NativeSupport.newString(&0x1300050023004B);
                                            v381 = v147.intern();
                                            v149 = NewGlobalRef(v381);
                                            v381 = sub_46EF4360ED20(env, 36969, v149);
                                        }
                                        hr.l[28] = v381;
                                        if (((int)(NativeSupport.raw(36970, v380))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v151 = NativeSupport.newString(&0x120017006A0040);
                                            v380 = v151.intern();
                                            v153 = NewGlobalRef(v380);
                                            v380 = sub_46EF4360ED20(env, 36970, v153);
                                        }
                                        hr.l[29] = v380;
                                        if (((int)(NativeSupport.raw(36971, v379))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v155 = NativeSupport.newString(&0x33006D000A002D);
                                            v379 = v155.intern();
                                            v157 = NewGlobalRef(v379);
                                            v379 = sub_46EF4360ED20(env, 36971, v157);
                                        }
                                        hr.l[30] = v379;
                                        if (((int)(NativeSupport.raw(36972, v378))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v159 = NativeSupport.newString(&0x37002D004E0068);
                                            v378 = v159.intern();
                                            v161 = NewGlobalRef(v378);
                                            v378 = sub_46EF4360ED20(env, 36972, v161);
                                        }
                                        hr.l[31] = v378;
                                        if (((int)(NativeSupport.raw(36974, v377))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v163 = NativeSupport.newString(&0x22006F003A0005);
                                            v377 = v163.intern();
                                            v165 = NewGlobalRef(v377);
                                            v377 = sub_46EF4360ED20(env, 36974, v165);
                                        }
                                        hr.l[32] = v377;
                                        if (((int)(NativeSupport.raw(36975, v376))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v167 = NativeSupport.newString(&0x6E005E001B002D);
                                            v376 = v167.intern();
                                            v169 = NewGlobalRef(v376);
                                            v376 = sub_46EF4360ED20(env, 36975, v169);
                                        }
                                        hr.l[33] = v376;
                                        if (((int)(NativeSupport.raw(36976, v375))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v171 = NativeSupport.newString(stack);
                                            v375 = v171.intern();
                                            v173 = NewGlobalRef(v375);
                                            v375 = sub_46EF4360ED20(env, 36976, v173);
                                        }
                                        hr.l[34] = v375;
                                        if (((int)(NativeSupport.raw(36978, v374))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v175 = NativeSupport.newString(&0x4A004E0017002B);
                                            v374 = v175.intern();
                                            v177 = NewGlobalRef(v374);
                                            v374 = sub_46EF4360ED20(env, 36978, v177);
                                        }
                                        hr.l[35] = v374;
                                        if (((int)(NativeSupport.raw(36980, v373))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v179 = NativeSupport.newString(&0x5A007C0026001E);
                                            v373 = v179.intern();
                                            v181 = NewGlobalRef(v373);
                                            v373 = sub_46EF4360ED20(env, 36980, v181);
                                        }
                                        hr.l[36] = v373;
                                        if (((int)(NativeSupport.raw(36981, v372))) != 0) {
                                        } else {
                                            __rdtsc();
                                            v183 = NativeSupport.newString(&0x8005500780051);
                                            v372 = v183.intern();
                                            v185 = NewGlobalRef(v372);
                                            v372 = sub_46EF4360ED20(env, 36981, v185);
                                        }
                                        hr.l[37] = v372;
                                        if (((int)(NativeSupport.raw(36983, v371))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v187 = NativeSupport.newString(stack);
                                            v371 = v187.intern();
                                            v189 = NewGlobalRef(v371);
                                            v371 = sub_46EF4360ED20(env, 36983, v189);
                                        }
                                        hr.l[38] = v371;
                                        if (((int)(NativeSupport.raw(36985, v370))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v191 = NativeSupport.newString(stack);
                                            v370 = v191.intern();
                                            v193 = NewGlobalRef(v370);
                                            v370 = sub_46EF4360ED20(env, 36985, v193);
                                        }
                                        hr.l[39] = v370;
                                        if (((int)(NativeSupport.raw(36987, v369))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v195 = NativeSupport.newString(stack);
                                            v369 = v195.intern();
                                            v197 = NewGlobalRef(v369);
                                            v369 = sub_46EF4360ED20(env, 36987, v197);
                                        }
                                        hr.l[40] = v369;
                                        if (((int)(NativeSupport.raw(36989, v368))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v199 = NativeSupport.newString(stack);
                                            v368 = v199.intern();
                                            v201 = NewGlobalRef(v368);
                                            v368 = sub_46EF4360ED20(env, 36989, v201);
                                        }
                                        hr.l[41] = v368;
                                        if (((int)(NativeSupport.raw(36991, v367))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v203 = NativeSupport.newString(stack);
                                            v367 = v203.intern();
                                            v205 = NewGlobalRef(v367);
                                            v367 = sub_46EF4360ED20(env, 36991, v205);
                                        }
                                        hr.l[42] = v367;
                                        if (((int)(NativeSupport.raw(36993, v366))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v207 = NativeSupport.newString(stack);
                                            v366 = v207.intern();
                                            v209 = NewGlobalRef(v366);
                                            v366 = sub_46EF4360ED20(env, 36993, v209);
                                        }
                                        hr.l[43] = v366;
                                        if (((int)(NativeSupport.raw(36995, v365))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v211 = NativeSupport.newString(stack);
                                            v365 = v211.intern();
                                            v213 = NewGlobalRef(v365);
                                            v365 = sub_46EF4360ED20(env, 36995, v213);
                                        }
                                        hr.l[44] = v365;
                                        if (((int)(NativeSupport.raw(36997, v364))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v215 = NativeSupport.newString(stack);
                                            v364 = v215.intern();
                                            v217 = NewGlobalRef(v364);
                                            v364 = sub_46EF4360ED20(env, 36997, v217);
                                        }
                                        hr.l[45] = v364;
                                        if (((int)(NativeSupport.raw(36999, v363))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v219 = NativeSupport.newString(stack);
                                            v363 = v219.intern();
                                            v221 = NewGlobalRef(v363);
                                            v363 = sub_46EF4360ED20(env, 36999, v221);
                                        }
                                        hr.l[46] = v363;
                                        if (((int)(NativeSupport.raw(37000, v362))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v223 = NativeSupport.newString(stack);
                                            v362 = v223.intern();
                                            v225 = NewGlobalRef(v362);
                                            v362 = sub_46EF4360ED20(env, 37000, v225);
                                        }
                                        hr.l[47] = v362;
                                        if (((int)(NativeSupport.raw(37001, v361))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v227 = NativeSupport.newString(stack);
                                            v361 = v227.intern();
                                            v229 = NewGlobalRef(v361);
                                            v361 = sub_46EF4360ED20(env, 37001, v229);
                                        }
                                        hr.l[48] = v361;
                                        if (((int)(NativeSupport.raw(37003, v360))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v231 = NativeSupport.newString(stack);
                                            v360 = v231.intern();
                                            v233 = NewGlobalRef(v360);
                                            v360 = sub_46EF4360ED20(env, 37003, v233);
                                        }
                                        hr.l[49] = v360;
                                        if (((int)(NativeSupport.raw(37004, v359))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v235 = NativeSupport.newString(stack);
                                            v359 = v235.intern();
                                            v237 = NewGlobalRef(v359);
                                            v359 = sub_46EF4360ED20(env, 37004, v237);
                                        }
                                        hr.l[50] = v359;
                                        if (((int)(NativeSupport.raw(37006, v358))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v239 = NativeSupport.newString(stack);
                                            v358 = v239.intern();
                                            v241 = NewGlobalRef(v358);
                                            v358 = sub_46EF4360ED20(env, 37006, v241);
                                        }
                                        hr.l[51] = v358;
                                        if (((int)(NativeSupport.raw(37008, v357))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v243 = NativeSupport.newString(&0x7900440020004E);
                                            v357 = v243.intern();
                                            v245 = NewGlobalRef(v357);
                                            v357 = sub_46EF4360ED20(env, 37008, v245);
                                        }
                                        hr.l[52] = v357;
                                        if (((int)(NativeSupport.raw(37011, v356))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v247 = NativeSupport.newString(&0x6C007E0020007E);
                                            v356 = v247.intern();
                                            v249 = NewGlobalRef(v356);
                                            v356 = sub_46EF4360ED20(env, 37011, v249);
                                        }
                                        hr.l[53] = v356;
                                        if (((int)(NativeSupport.raw(37015, v355))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v251 = NativeSupport.newString(stack);
                                            v355 = v251.intern();
                                            v253 = NewGlobalRef(v355);
                                            v355 = sub_46EF4360ED20(env, 37015, v253);
                                        }
                                        hr.l[54] = v355;
                                        if (((int)(NativeSupport.raw(37017, v354))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v255 = NativeSupport.newString(stack);
                                            v354 = v255.intern();
                                            v257 = NewGlobalRef(v354);
                                            v354 = sub_46EF4360ED20(env, 37017, v257);
                                        }
                                        hr.l[55] = v354;
                                        if (((int)(NativeSupport.raw(37019, v353))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v259 = NativeSupport.newString(stack);
                                            v353 = v259.intern();
                                            v261 = NewGlobalRef(v353);
                                            v353 = sub_46EF4360ED20(env, 37019, v261);
                                        }
                                        hr.l[56] = v353;
                                        if (((int)(NativeSupport.raw(37021, v352))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v263 = NativeSupport.newString(stack);
                                            v352 = v263.intern();
                                            v265 = NewGlobalRef(v352);
                                            v352 = sub_46EF4360ED20(env, 37021, v265);
                                        }
                                        hr.l[57] = v352;
                                        if (((int)(NativeSupport.raw(37023, v351))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v267 = NativeSupport.newString(&0x30004400500028);
                                            v351 = v267.intern();
                                            v269 = NewGlobalRef(v351);
                                            v351 = sub_46EF4360ED20(env, 37023, v269);
                                        }
                                        hr.l[58] = v351;
                                        if (((int)(NativeSupport.raw(37027, v350))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v271 = NativeSupport.newString(stack);
                                            v350 = v271.intern();
                                            v273 = NewGlobalRef(v350);
                                            v350 = sub_46EF4360ED20(env, 37027, v273);
                                        }
                                        hr.l[59] = v350;
                                        if (((int)(NativeSupport.raw(37030, v349))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v275 = NativeSupport.newString(stack);
                                            v349 = v275.intern();
                                            v277 = NewGlobalRef(v349);
                                            v349 = sub_46EF4360ED20(env, 37030, v277);
                                        }
                                        hr.l[60] = v349;
                                        if (((int)(NativeSupport.raw(37031, v348))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v279 = NativeSupport.newString(stack);
                                            v348 = v279.intern();
                                            v281 = NewGlobalRef(v348);
                                            v348 = sub_46EF4360ED20(env, 37031, v281);
                                        }
                                        hr.l[61] = v348;
                                        if (((int)(NativeSupport.raw(37033, v347))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v283 = NativeSupport.newString(stack);
                                            v347 = v283.intern();
                                            v285 = NewGlobalRef(v347);
                                            v347 = sub_46EF4360ED20(env, 37033, v285);
                                        }
                                        hr.l[62] = v347;
                                        if (((int)(NativeSupport.raw(37034, v346))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v287 = NativeSupport.newString(stack);
                                            v346 = v287.intern();
                                            v289 = NewGlobalRef(v346);
                                            v346 = sub_46EF4360ED20(env, 37034, v289);
                                        }
                                        hr.l[63] = v346;
                                        if (((int)(NativeSupport.raw(37037, v345))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v291 = NativeSupport.newString(stack);
                                            v345 = v291.intern();
                                            v293 = NewGlobalRef(v345);
                                            v345 = sub_46EF4360ED20(env, 37037, v293);
                                        }
                                        hr.l[64] = v345;
                                        if (((int)(NativeSupport.raw(37041, v344))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v295 = NativeSupport.newString(stack);
                                            v344 = v295.intern();
                                            v297 = NewGlobalRef(v344);
                                            v344 = sub_46EF4360ED20(env, 37041, v297);
                                        }
                                        hr.l[65] = v344;
                                        if (((int)(NativeSupport.raw(37042, v343))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v299 = NativeSupport.newString(&0x5A000B00460052);
                                            v343 = v299.intern();
                                            v301 = NewGlobalRef(v343);
                                            v343 = sub_46EF4360ED20(env, 37042, v301);
                                        }
                                        hr.l[66] = v343;
                                        if (((int)(NativeSupport.raw(37045, v342))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v303 = NativeSupport.newString(&0x150030000F0032);
                                            v342 = v303.intern();
                                            v305 = NewGlobalRef(v342);
                                            v342 = sub_46EF4360ED20(env, 37045, v305);
                                        }
                                        hr.l[67] = v342;
                                        if (((int)(NativeSupport.raw(37048, v341))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v307 = NativeSupport.newString(stack);
                                            v341 = v307.intern();
                                            v309 = NewGlobalRef(v341);
                                            v341 = sub_46EF4360ED20(env, 37048, v309);
                                        }
                                        hr.l[68] = v341;
                                        if (((int)(NativeSupport.raw(37050, v340))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v311 = NativeSupport.newString(stack);
                                            v340 = v311.intern();
                                            v313 = NewGlobalRef(v340);
                                            v340 = sub_46EF4360ED20(env, 37050, v313);
                                        }
                                        hr.l[69] = v340;
                                        if (((int)(NativeSupport.raw(37051, v339))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v315 = NativeSupport.newString(stack);
                                            v339 = v315.intern();
                                            v317 = NewGlobalRef(v339);
                                            v339 = sub_46EF4360ED20(env, 37051, v317);
                                        }
                                        hr.l[70] = v339;
                                        if (((int)(NativeSupport.raw(37055, v338))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v319 = NativeSupport.newString(&0x690074001C0053);
                                            v338 = v319.intern();
                                            v321 = NewGlobalRef(v338);
                                            v338 = sub_46EF4360ED20(env, 37055, v321);
                                        }
                                        hr.l[71] = v338;
                                        if (((int)(NativeSupport.raw(37058, v337))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v323 = NativeSupport.newString(stack);
                                            v337 = v323.intern();
                                            v325 = NewGlobalRef(v337);
                                            v337 = sub_46EF4360ED20(env, 37058, v325);
                                        }
                                        hr.l[72] = v337;
                                        if (((int)(NativeSupport.raw(37059, v336))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v327 = NativeSupport.newString(stack);
                                            v336 = v327.intern();
                                            v329 = NewGlobalRef(v336);
                                            v336 = sub_46EF4360ED20(env, 37059, v329);
                                        }
                                        hr.l[73] = v336;
                                        if (((int)(NativeSupport.raw(37063, v335))) != 0) {
                                        } else {
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            __rdtsc();
                                            v331 = NativeSupport.newString(stack);
                                            v335 = v331.intern();
                                            v333 = NewGlobalRef(v335);
                                            v335 = sub_46EF4360ED20(env, 37063, v333);
                                        }
                                        hr.l[74] = v335;
                                        return;
                                    }
        }
                                // label LABEL_212:
                                return;
                            }
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v45 = NativeSupport.newString(stack);
                            v406 = v45.intern();
                            v47 = NewGlobalRef(v406);
                            v406 = sub_46EF4360ED20(env, 36937, v47);
                            if (hr.o != 0) {
                                // goto LABEL_30;
                            }
                        }
                        // goto LABEL_212;
                    }
                }
                // goto LABEL_212;
            }
        }
        // goto LABEL_212;
    }

    // native EA: 0x46ef3a8e8c60  ((JJ)Ljava/lang/Class;)
    // lift confidence: low
    private static Class b(long arg0, long arg1) {
            byte v15;
            long v19;
            long v25;
            long v38;
            long v41;
            long v45;
            long v49;
            long v53;
            long v54;

        v53 = hr.a(arg0);
        v54 = v53;
        if (hr.l == 0) {
            // label LABEL_54:
            // label LABEL_55:
            return null;
        }
        if ((((int)v54) >= hr.l.length) || (((int)v54) < 0)) {
            // goto LABEL_55;
        }
        if (String.class == 0) {
            // goto LABEL_41;
        }
        if ((hr.l[0] == 0) || (v15 = hr.l[0] instanceof String, v53 = v15 != 0, v15 == 0)) {
            if ((Class.class != 0) && ((hr.l[0] instanceof Class) == 0)) {
                // goto LABEL_55;
            }
            return null;
        }
        if (hr.class == 0) {
            // goto LABEL_41;
        }
        if (hr.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        if (hr.o == 0) {
            // goto LABEL_60;
        }
        v53 = NativeSupport.raw(a1, hr.class, hr.o);
        if (NativeSupport.hasException()) {
            // goto LABEL_41;
        }
        v54 = v53;
        if (v53 == 0) {
            // goto LABEL_37;
        }
        if ((((int)v54) >= v53.length) || (((int)v54) < 0)) {
            // label LABEL_39:
            v19 = env;
            NativeSupport.raw(a1, ArrayIndexOutOfBoundsException.class, unk_46EF43BC18C8);
            // goto LABEL_41;
            // goto LABEL_60;
        }
        v53 = v53[v54];
        v54 = 0;
        if (Class.class == 0) {
            // goto LABEL_41;
        }
        if (self.getClassLoader == 0) {
            // goto LABEL_41;
        }
        if (hr.class == 0) {
            // label LABEL_37:
            // goto LABEL_39;
        }
        if (NativeSupport.hasException()) {
            // label LABEL_41:
            v38 = NativeSupport.exceptionOccurred();
            // goto LABEL_42;
        }
        v25 = env;
        v53 = NativeSupport.raw(a1, Class.class, Class.forName, v53);
        if (NativeSupport.hasException()) {
            // goto LABEL_41;
        }
        if (hr.class == 0) {
            // goto LABEL_41;
        }
        if (hr.class == 0) {
            // goto LABEL_41;
        }
        v19 = env;
        v53 = NativeSupport.raw(a1, hr.class, hr.l);
        v54 = v53;
        if (v53 != 0) {
            v53[v53] = v53;
            return null;
            // goto LABEL_41;
        }
        // goto LABEL_37;
        // goto LABEL_41;
        // label LABEL_60:
        v38 = NativeSupport.raw(a1);
        // goto LABEL_42;
        v38 = NativeSupport.raw(a1);
        // label LABEL_42:
        v41 = env;
        if (Exception.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_58;
        }
        if ((NativeSupport.raw(a1, v38, Exception.class)) == 0) {
            // label LABEL_58:
            v49 = env;
            // goto LABEL_59;
        }
        v45 = new RuntimeException();
        if (v45 == 0) {
            return null;
        }
        if (v38 == 0) {
            // goto LABEL_54;
        }
        if (v45 != 0) {
            super.<init>(v38.toString());
            v49 = env;
            // label LABEL_59:
            NativeSupport.raw(a1, v45);
            return null;
        }
        // goto LABEL_54;
    }

    // native EA: 0x46ef3a8e9440  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field a(Class arg0, String arg1, Class arg2) {
            int v10;
            int v11;
            long v15;
            long v19;
            long v27;
            long v28;
            int v29;
            long v30;
            long v31;

        if (Class.class == 0) {
            // goto LABEL_34;
        }
        if (self.getDeclaredFields == 0) {
            // goto LABEL_34;
        }
        if (arg0 == 0) {
            // goto LABEL_31;
        }
        v27 = arg0.getDeclaredFields();
        if (v27 == 0) {
            // label LABEL_31:
            // label LABEL_32:
            // goto LABEL_34;
        }
        v31 = v27.length;
        if (((int)v31) > 0) {
            do {
                v31 = 0;
                if (v27 == 0) {
                    // goto LABEL_31;
                }
                if ((((int)v31) >= v27.length) || (((int)v31) < 0)) {
                    // goto LABEL_32;
                }
                v15 = v27[v31];
                if (Field.class == 0) {
                    // goto LABEL_34;
                }
                if (self.getName == 0) {
                    // goto LABEL_34;
                }
                if (v15 == 0) {
                    // goto LABEL_31;
                }
                v28 = v15.getName();
                if (NativeSupport.hasException()) {
                    // goto LABEL_34;
                }
                if (String.class == 0) {
                    // goto LABEL_34;
                }
                if (self.equals == 0) {
                    // goto LABEL_34;
                }
                if (v28 == 0) {
                    // goto LABEL_31;
                }
                v29 = v28.equals(arg1);
                if (NativeSupport.hasException()) {
                    // goto LABEL_34;
                }
                if (v29 != 0) {
                    if (Field.class == 0) {
                        // goto LABEL_34;
                    }
                    if (self.getType == 0) {
                        // goto LABEL_34;
                    }
                    v30 = v15.getType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_34;
                    }
                    if (v30 == arg2) {
                        if (0 == 0) {
                            return null;
                        }
                        v19 = env;
                        // goto LABEL_30;
                    }
                }
                if (0 >= 0xFF) {
                } else {
                    ++v10;
                }
                ++v11;
                v31 = v31;
            } while (v31 != 0);
        }
        if (0 != 0) {
            v19 = env;
            // label LABEL_30:
            NativeSupport.raw(a1, 0);
        }
    }

    // native EA: 0x46ef3a8e98c0  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field b(Class arg0, String arg1, Class arg2) {
            int v15;
            int v16;
            long v27;
            long v30;
            long v31;

        if (hr.class == 0) {
            // goto LABEL_4;
        }
        if (hr.a == 0) {
            // goto LABEL_4;
        }
        v30 = hr.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (v30 != 0) {
            return null;
        }
        if (Class.class == 0) {
            // goto LABEL_4;
        }
        if (self.getInterfaces == 0) {
            // goto LABEL_4;
        }
        if (arg0 == 0) {
            // label LABEL_25:
            // label LABEL_26:
            // goto LABEL_4;
        }
        v30 = arg0.getInterfaces();
        if (v30 != 0) {
            v30 = 0;
            while (1) {
                v31 = v30.length;
                if (((int)v30) >= ((int)v31)) {
                    if (0 == 0) {
                        return null;
                    }
                    v27 = env;
                    // goto LABEL_33;
                }
                v31 = 0;
                if ((((int)v31) >= v30.length) || (((int)v31) < 0)) {
                    // goto LABEL_26;
                }
                v30 = v30[v31];
                if (hr.class == 0) {
                    // goto LABEL_4;
                }
                if (hr.b == 0) {
                    // goto LABEL_4;
                }
                v30 = hr.b(v30);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (v30 != 0) {
                    break;
                }
                if (0 < 0xFF) {
                    ++v15;
        }
                v30 = ++v16;
                if (v30 == 0) {
                    // goto LABEL_25;
                }
            }
            if (0 == 0) {
                return null;
            }
            v27 = env;
            // label LABEL_33:
            NativeSupport.raw(a1, v30);
        }
    }

    // native EA: 0x46ef3a8e9ca0  ((JJ)Ljava/lang/reflect/Field;)
    // lift confidence: low
    private static Field c(long arg0, long arg1) {
            byte v16;
            int v33;
            long v57;
            int v65;
            int v73;
            long v80;
            long v91;
            long v92;
            long v94;
            int v97;
            byte v108;
            long v113;
            long v119;
            long v124;
            long v128;
            long v131;
            long v142;
            long v146;
            long v148;
            long v150;
            long v151;
            long v152;
            long v156;
            long v161;
            long v164;
            long v165;
            Object[] v197 = new Object[4];
            Object[] v198 = new Object[15];

        if (hr.class == 0) {
            // goto LABEL_4;
        }
        if (hr.a == 0) {
            // goto LABEL_4;
        }
        v150 = hr.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hr.l == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v151 = v150;
        if (hr.l == 0) {
            // goto LABEL_182;
        }
        if ((((int)v151) >= hr.l.length) || (((int)v151) < 0)) {
            // goto LABEL_107;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (hr.l[0] != 0) {
            v16 = hr.l[0] instanceof String;
            v150 = v16 != 0;
            if (v16 != 0) {
                if (hr.o == 0) {
                    // goto LABEL_4;
                }
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v151 = v150;
                if (hr.o == 0) {
                    // goto LABEL_182;
                }
                if ((((int)v151) < hr.o.length) && (((int)v151) >= 0)) {
                    v151 = 8;
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.indexOf == 0) {
                        // goto LABEL_4;
                    }
                    if (hr.o[0] != 0) {
                        v150 = hr.o[0].indexOf(v151);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v151 = 0;
                        v152 = v150;
                        if (self.substring == 0) {
                            // goto LABEL_4;
                        }
                        if (hr.o[0] != 0) {
                            v150 = hr.o[0].substring(v151);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            v151 = 36;
                            if (Long.class == 0) {
                                // goto LABEL_4;
                            }
                            if (Long.parseLong == 0) {
                                // goto LABEL_4;
                            }
                            v150 = Long.parseLong(v150);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (hr.class == 0) {
                                // goto LABEL_4;
                            }
                            if (hr.b == 0) {
                                // goto LABEL_4;
                            }
                            v150 = hr.b(v150);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            v33 = v150 + 1;
                            v151 = 8;
                            v152 = v33;
                            if (String.class == 0) {
                                // goto LABEL_4;
                            }
                            if (self.indexOf == 0) {
                                // goto LABEL_4;
                            }
                            if (hr.o[0] != 0) {
                                v150 = hr.o[0].indexOf(v151);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v151 = v33;
                                v152 = v150;
                                if (self.substring == 0) {
                                    // goto LABEL_4;
                                }
                                if (hr.o[0] != 0) {
                                    v150 = hr.o[0].substring(v151);
                                    v151 = v150 + 1;
                                    if (hr.o[0] != 0) {
                                        v150 = hr.o[0].substring(v151);
                                        v151 = 36;
                                        v150 = Long.parseLong(v150);
                                        v150 = hr.b(v150);
                                        while (1) {
                                            v156 = 0;
                                            if (hr.a == 0) {
                                                // goto LABEL_4;
                                            }
                                            v150 = hr.a(v150);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                if (hr.l == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v151 = v150;
                                                if (AbstractMap.SimpleImmutableEntry.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v124 = new AbstractMap.SimpleImmutableEntry();
                                                if (v124 == 0) {
                                                    // goto LABEL_4;
                                                }
                                                // label LABEL_133:
                                                if (self. >= init>) {
                                                    // goto LABEL_4;
                                                }
                                                if (v124 == 0) {
                                                    // goto LABEL_182;
                                                }
                                                super.<init>(v150, v150);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (hr.l == 0) {
                                                    // goto LABEL_182;
                                                }
                                                hr.l[(int)v151] = v124;
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (0 == 0) {
                                                    return null;
                                                }
                                                v113 = env;
                                                // goto LABEL_118;
                                            }
                                            if (Class.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.getInterfaces == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = v150.getInterfaces();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v57 = 0 & 0xFFFFFFFF00000000;
                                                v150 = 0;
                                                v151 = v150.length;
                                                if (((int)v150) < ((int)v151)) {
                                                    while (1) {
                                                        v161 = v156;
                                                        v151 = 0;
                                                        if ((((int)v151) >= v150.length) || (((int)v151) < 0)) {
                                                            // goto LABEL_107;
                                                        }
                                                        v150 = v150[v151];
                                                        if (hr.class == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (hr.b == 0) {
                                                            // goto LABEL_4;
                                                        }
                                                        v150 = hr.b(v150);
                                                        if (NativeSupport.hasException()) {
                                                            // goto LABEL_4;
                                                        }
                                                        if (v150 != 0) {
                                                            v151 = v150;
                                                            v119 = new AbstractMap.SimpleImmutableEntry();
                                                            if (v119 != 0) {
                                                                // goto LABEL_133;
                                                            }
                                                            // goto LABEL_4;
                                                        }
                                                        if (((int)v161) >= 0xFF) {
                                                        } else {
                                                            v73 = v161 + 1;
                                                        }
                                                        v150 = v57 + 1;
                                                        if (v150 == 0) {
                                                            // goto LABEL_182;
                                                        }
                                                        v65 = v57 + 1;
                                                        v80 = ((int)(v57 + 1)) | (v57 & 0xFFFFFFFF00000000);
                                                        v151 = v150.length;
                                                        if (((int)v150) >= v150.length) {
                                                            // goto LABEL_75;
                                                        }
                                                    }
                                                }
                                                // label LABEL_75:
        }
                                            if (Class.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.getName == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (hr.o[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = hr.o[0].getName();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)(NativeSupport.raw(36955, v165))) != 0) {
                                            } else {
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                __rdtsc();
                                                v92 = NativeSupport.newString(stack);
                                                if (String.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self.intern == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v165 = v92.intern();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v94 = NewGlobalRef(v165);
                                                v91 = sub_46EF4360ED20(a1, 36955, v94);
                                            }
                                            if (String.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.equals == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = v150.equals(v91);
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (((int)v150) != 0) {
                                                if (StringBuffer.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v128 = new StringBuffer();
                                                if (v128 == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (self. >= init>) {
                                                    // goto LABEL_4;
                                                }
                                                if (v128 == 0) {
                                                    // goto LABEL_182;
                                                }
                                                super.<init>();
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                if (((int)(NativeSupport.raw(36960, v164))) != 0) {
                                                } else {
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    __rdtsc();
                                                    v146 = NativeSupport.newString(stack);
                                                    if (String.class == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    if (self.intern == 0) {
                                                        // goto LABEL_4;
                                                    }
                                                    v164 = v146.intern();
                                                    if (NativeSupport.hasException()) {
                                                        // goto LABEL_4;
                                                    }
                                                    v148 = NewGlobalRef(v164);
                                                    v131 = sub_46EF4360ED20(a1, 36960, v148);
                                                }
                                                if (self.append == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (v128 != 0) {
                                                    v150 = v128.append(v131);
                                                    if (0 == 0) {
                                                        // goto LABEL_182;
                                                    }
                                                    v151 = 0.getName();
                                                    if (v150 == 0) {
                                                        // goto LABEL_182;
                                                    }
                                                    v150 = v150.append(v151);
                                                    v151 = 32;
                                                    if (v150 == 0) {
                                                        // goto LABEL_182;
                                                    }
                                                    v150 = v150.append(v151);
                                                    if (v150 == 0) {
                                                        // goto LABEL_182;
                                                    }
                                                    v151 = v150.getName();
                                                    if (v150 == 0) {
                                                        // goto LABEL_182;
                                                    }
                                                    v150 = v150.append(v151);
                                                    v151 = 32;
                                                    if (v150 == 0) {
                                                        // goto LABEL_182;
                                                    }
                                                    v150 = v150.append(v151);
                                                    if (v150 == 0) {
                                                        // goto LABEL_182;
                                                    }
                                                    v150 = v150.append(v150);
                                                    v142 = new RuntimeException();
                                                    if (v142 != 0) {
                                                        if (v128 == 0) {
                                                            // goto LABEL_182;
                                                        }
                                                        v152 = v128.toString();
                                                        if (v142 == 0) {
                                                            // goto LABEL_182;
                                                        }
                                                        super.<init>(v152);
                                                        Throw(v142);
                                                    }
                                                    // goto LABEL_4;
                                                }
                                                // goto LABEL_182;
                                            }
                                            if (Class.class == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (self.getSuperclass == 0) {
                                                // goto LABEL_4;
                                            }
                                            if (hr.o[0] == 0) {
                                                // goto LABEL_182;
                                            }
                                            v150 = hr.o[0].getSuperclass();
                                            if (NativeSupport.hasException()) {
                                                // goto LABEL_4;
                                            }
                                            if (v150 != 0) {
                                                v97 = hr.o[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // label LABEL_104:
                                                    // goto LABEL_105;
                                                }
                                            } else {
                                                if (hr.class == 0) {
                                                    // goto LABEL_4;
                                                }
                                                if (hr.b == 0) {
                                                    // goto LABEL_4;
                                                }
                                                v150 = hr.b(&0x155F1FFE4000D);
                                                if (NativeSupport.hasException()) {
                                                    // goto LABEL_4;
                                                }
                                                v97 = hr.o[0] + 1;
                                                if (v97 >= 0x100) {
                                                    // goto LABEL_104;
                                                }
                                            }
                                            // label LABEL_105:
                                            if (hr.class == 0) {
                                                // goto LABEL_4;
                                            }
                                        }
                                        // goto LABEL_4;
                                    }
                                    // goto LABEL_182;
                                    // label LABEL_4:
                                    if (0 != 0) {
                                        PopLocalFrame(0);
                                    }
                                    return null;
                                }
                            }
                        }
                    }
                    // label LABEL_182:
                    // label LABEL_183:
                    // goto LABEL_4;
                }
                // label LABEL_107:
                // goto LABEL_183;
            }
        }
        if (AbstractMap.SimpleImmutableEntry.class == 0) {
            // goto LABEL_4;
        }
        v108 = hr.l[0] instanceof AbstractMap.SimpleImmutableEntry;
        if (v108 == 0) {
            // label LABEL_120:
            // goto LABEL_183;
        }
        if (AbstractMap.SimpleImmutableEntry.class == 0) {
            // goto LABEL_4;
        }
        if (self.getKey == 0) {
            // goto LABEL_4;
        }
        if (hr.l[0] == 0) {
            // goto LABEL_182;
        }
        v150 = hr.l[0].getKey();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Field.class == 0) {
            // goto LABEL_4;
        }
        if ((v150 instanceof Field) == 0) {
            // goto LABEL_120;
        }
        if (0 != 0) {
            v113 = env;
            // label LABEL_118:
            NativeSupport.raw(a1, v150);
        }
    }

    // native EA: 0x46ef3a8ebc80  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method a(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v17;
            long v21;
            int v32;
            int v33;
            int v39;
            long v55;
            long v59;
            long v60;
            int v61;
            long v62;
            long v63;
            long v65;
            long v66;

        if (Class.class == 0) {
            // goto LABEL_51;
        }
        if (self.getDeclaredMethods == 0) {
            // goto LABEL_51;
        }
        if (arg0 == 0) {
            // goto LABEL_48;
        }
        v59 = arg0.getDeclaredMethods();
        if (v59 == 0) {
            // label LABEL_48:
            // label LABEL_49:
            // goto LABEL_51;
        }
        v66 = v59.length;
        if (v59.length > 0) {
            do {
                v66 = 0;
                if (v59 == 0) {
                    // goto LABEL_48;
                }
                if ((((int)v66) >= v59.length) || (((int)v66) < 0)) {
                    // label LABEL_57:
                    // goto LABEL_49;
                }
                v21 = v59[v66];
                if (Method.class == 0) {
                    // goto LABEL_51;
                }
                if (self.getName == 0) {
                    // goto LABEL_51;
                }
                if (v21 == 0) {
                    // goto LABEL_48;
                }
                v60 = v21.getName();
                if (NativeSupport.hasException()) {
                    // goto LABEL_51;
                }
                if (String.class == 0) {
                    // goto LABEL_51;
                }
                if (self.equals == 0) {
                    // goto LABEL_51;
                }
                if (v60 == 0) {
                    // goto LABEL_48;
                }
                v61 = v60.equals(arg1);
                if (NativeSupport.hasException()) {
                    // goto LABEL_51;
                }
                if (v61 != 0) {
                    if (Method.class == 0) {
                        // goto LABEL_51;
                    }
                    if (self.getReturnType == 0) {
                        // goto LABEL_51;
                    }
                    v62 = v21.getReturnType();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_51;
                    }
                    if (v62 == arg2) {
                        if (self.getParameterTypes == 0) {
                            // goto LABEL_51;
                        }
                        v63 = v21.getParameterTypes();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_51;
                        }
                        if (v63 == 0) {
                            // goto LABEL_48;
                        }
                        v66 = arg3;
                        if (v63.length == arg3) {
                            if (arg3 > 0) {
                                while (1) {
                                    v66 = 0;
                                    if (v63 == 0) {
                                        // goto LABEL_48;
                                    }
                                    if ((((int)v66) >= v63.length) || (((int)v66) < 0)) {
                                        // goto LABEL_57;
                                    }
                                    v65 = v63[v66];
                                    if (arg4 == 0) {
                                        // goto LABEL_48;
                                    }
                                    if ((0 >= arg4.length) || (0 < 0)) {
                                        // goto LABEL_57;
                                    }
                                    if (v65 != arg4[0]) {
                                        // goto LABEL_31;
                                    }
                                    if (0 >= 0xFF) {
                                    } else {
                                        ++v32;
                                    }
                                    ++v33;
                                    v66 = arg3;
                                    if (arg3 == 0) {
                                        // goto LABEL_59;
                                    }
                                }
                            }
                            // label LABEL_59:
                            if (0 != 0) {
                                v55 = env;
                                // goto LABEL_56;
                            }
                            return null;
                        }
                    }
                }
                // label LABEL_31:
                v39 = 0 + 1;
                if (v39 >= 0x100) {
        }
                v66 = v59.length;
                v17 = 0 + 1;
            } while ((0 + 1) != v59.length);
        }
        if (0 != 0) {
            v55 = env;
            // label LABEL_56:
            NativeSupport.raw(a1, 0);
        }
    }

    // native EA: 0x46ef3a8ec400  ((Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Class;I[Ljava/lang/Class;)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method b(Class arg0, String arg1, Class arg2, int arg3, Class[] arg4) {
            int v18;
            int v19;
            long v33;
            long v37;
            long v38;

        if (hr.class == 0) {
            // goto LABEL_4;
        }
        if (hr.a == 0) {
            // goto LABEL_4;
        }
        v37 = hr.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (v37 != 0) {
            return null;
        }
        if (Class.class == 0) {
            // goto LABEL_4;
        }
        if (self.getInterfaces == 0) {
            // goto LABEL_4;
        }
        if (arg0 == 0) {
            // label LABEL_25:
            // label LABEL_26:
            // goto LABEL_4;
        }
        v37 = arg0.getInterfaces();
        if (v37 != 0) {
            v37 = 0;
            while (1) {
                v38 = v37.length;
                if (((int)v37) >= ((int)v38)) {
                    if (0 == 0) {
                        return null;
                    }
                    v33 = env;
                    // goto LABEL_33;
                }
                v38 = 0;
                if ((((int)v38) >= v37.length) || (((int)v38) < 0)) {
                    // goto LABEL_26;
                }
                v37 = v37[v38];
                if (hr.class == 0) {
                    // goto LABEL_4;
                }
                if (hr.b == 0) {
                    // goto LABEL_4;
                }
                v37 = hr.b(v37);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (v37 != 0) {
                    break;
                }
                if (0 < 0xFF) {
                    ++v18;
        }
                v19 = 0 + 1;
                v37 = 0 + 1;
                if (v37 == 0) {
                    // goto LABEL_25;
                }
            }
            if (0 == 0) {
                return null;
            }
            v33 = env;
            // label LABEL_33:
            NativeSupport.raw(a1, v37);
        }
    }

    // native EA: 0x46ef3a8ec860  ((JJ)Ljava/lang/reflect/Method;)
    // lift confidence: low
    private static Method d(long arg0, long arg1) {
            byte v16;
            int v32;
            int v37;
            byte v41;
            int v48;
            int v56;
            long v59;
            int v67;
            int v78;
            long v102;
            long v103;
            long v105;
            int v108;
            long v118;
            long v120;
            long v138;
            int v152;
            long v169;
            long v170;
            long v172;
            int v176;
            long v188;
            long v192;
            long v194;
            long v195;
            long v197;
            int v216;
            int v217;
            long v220;
            long v221;
            long v223;
            int v225;
            long v232;
            Object[] v238 = new Object[4];
            Object[] v239 = new Object[4];
            Object[] v240 = new Object[4];
            Object[] v241 = new Object[6];
            long v303;
            long v304;
            long v305;
            long v306;
            long v308;
            long v310;
            long v312;
            long v313;
            long v314;
            long v315;
            long v316;
            long v317;
            long v318;
            long v321;

        if (hr.class == 0) {
            // goto LABEL_4;
        }
        if (hr.a == 0) {
            // goto LABEL_4;
        }
        v315 = hr.a(arg0);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hr.l == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (hr.l == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= hr.l.length) || (((int)v316) < 0)) {
            // goto LABEL_272;
        }
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if ((hr.l[0] == 0) || (v16 = hr.l[0] instanceof String, v315 = v16 != 0, v16 == 0)) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            v41 = hr.l[0] instanceof AbstractMap.SimpleImmutableEntry;
            if (v41 == 0) {
                // label LABEL_53:
                // goto LABEL_290;
            }
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_4;
            }
            if (self.getKey == 0) {
                // goto LABEL_4;
            }
            if (hr.l[0] != 0) {
                v315 = hr.l[0].getKey();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (Method.class == 0) {
                    // goto LABEL_4;
                }
                if ((v315 instanceof Method) != 0) {
                    return null;
                }
                // goto LABEL_53;
            }
            // label LABEL_289:
            // label LABEL_290:
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.o == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.o == 0) {
            // goto LABEL_289;
        }
        if ((((int)v316) >= AbstractMap.SimpleImmutableEntry.o.length) || (((int)v316) < 0)) {
            // label LABEL_272:
            // goto LABEL_290;
        }
        v316 = 8;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (self.indexOf == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.o[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.o[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 0;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.o[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.o[0].substring(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 36;
        if (Long.class == 0) {
            // goto LABEL_4;
        }
        if (Long.parseLong == 0) {
            // goto LABEL_4;
        }
        v315 = Long.parseLong(v315);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hr.class == 0) {
            // goto LABEL_4;
        }
        if (hr.b == 0) {
            // goto LABEL_4;
        }
        v315 = hr.b(v315);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v32 = v315 + 1;
        v316 = 8;
        v317 = v32;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        if (self.indexOf == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.o[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.o[0].indexOf(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v32;
        v317 = v315;
        if (self.substring == 0) {
            // goto LABEL_4;
        }
        if (AbstractMap.SimpleImmutableEntry.o[0] == 0) {
            // goto LABEL_289;
        }
        v315 = AbstractMap.SimpleImmutableEntry.o[0].substring(v316);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = 8;
        v313 = v315 + 1;
        v317 = v315 + 1;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            v321 = 0;
            if (self.indexOf == 0) {
                // goto LABEL_4;
            }
            if (AbstractMap.SimpleImmutableEntry.o[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.o[0].indexOf(v316);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v316 = (int)(((int)(v315 >>> 32)) >>> 32);
            v316 = -1;
            if (((int)v315) < 0) {
                break;
            }
            if (0 < 0xFF) {
                v48 = 0 + 1;
        }
            v316 = 8;
            v317 = v315 + 1;
            v37 = v321 - 1;
            if (String.class == 0) {
                // goto LABEL_4;
            }
        }
        v315 = ~((int)v321);
        v56 = ~((int)v321);
        if (((int)v321) >= 0) {
            sub_46EF43746ED0(stack, (int)v315);
            if (v238[3] >= 0x10) {
            }
            NativeSupport.raw(stack);
            // goto LABEL_4;
        }
        if ((Class.class == 0) || (v59 = new Class[(int)v315], , v59 == 0)) {
            // label LABEL_4:
            if (0 != 0) {
            }
            return null;
        }
        v310 = -((int)v321);
        if (((-((int)v321)) >= 0) && (((int)v321) != 0)) {
            while (1) {
                v321 = 0;
                v314 = 0;
                v316 = 8;
                v317 = v313;
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.indexOf == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.o[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.o[0].indexOf(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = v313;
                v317 = v315;
                if (self.substring == 0) {
                    // goto LABEL_4;
                }
                if (AbstractMap.SimpleImmutableEntry.o[0] == 0) {
                    // goto LABEL_289;
                }
                v315 = AbstractMap.SimpleImmutableEntry.o[0].substring(v316);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v316 = 36;
                if (Long.class == 0) {
                    // goto LABEL_4;
                }
                if (Long.parseLong == 0) {
                    // goto LABEL_4;
                }
                v315 = Long.parseLong(v315);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (hr.class == 0) {
                    // goto LABEL_4;
                }
                if (hr.b == 0) {
                    // goto LABEL_4;
                }
                v315 = hr.b(v315);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                if (((int)v321) < v56) {
                    v316 = v321;
                    if (v59 == 0) {
                        // goto LABEL_289;
                    }
                    v59[(int)v321] = v315;
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                }
                v316 = 1;
                v308 = v315 + 1;
                v315 = v315 + 1;
                if (((int)v314) >= 0xFF) {
                } else {
                    v78 = v314 + 1;
                }
                v67 = v321 + 1;
                v315 = v67;
                v316 = v310;
                if (((int)v310) == v67) {
                    // goto LABEL_94;
                }
            }
        }
        // label LABEL_94:
        v310 = v78;
        v318 = v56;
        if (hr.class == 0) {
            // goto LABEL_4;
        }
        while (1) {
            if (hr.a == 0) {
                // goto LABEL_4;
            }
            v315 = hr.a(&AbstractMap.SimpleImmutableEntry.o[0]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 != 0) {
                break;
            }
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            if (self.getName == 0) {
                // goto LABEL_4;
            }
            if (AbstractMap.SimpleImmutableEntry.o[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.o[0].getName();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(36988, v303))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v103 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v303 = v103.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v105 = NewGlobalRef(v303);
                v102 = sub_46EF4360ED20(a1, 36988, v105);
            }
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.equals == 0) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                // goto LABEL_289;
            }
            v315 = v315.equals(v102);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)v315) != 0) {
                // goto LABEL_138;
            }
            if (Class.class == 0) {
                // goto LABEL_4;
            }
            if (self.getSuperclass == 0) {
                // goto LABEL_4;
            }
            if (AbstractMap.SimpleImmutableEntry.o[0] == 0) {
                // goto LABEL_289;
            }
            v315 = AbstractMap.SimpleImmutableEntry.o[0].getSuperclass();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v315 == 0) {
                v315 = hr.b(&0x155F1FFE4000D);
                // label LABEL_138:
                while (1) {
                    if (self.getInterfaces == 0) {
                        // goto LABEL_4;
                    }
                    if (AbstractMap.SimpleImmutableEntry.o[0] == 0) {
                        // goto LABEL_289;
                    }
                    v315 = AbstractMap.SimpleImmutableEntry.o[0].getInterfaces();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (v315 != 0) {
                        v315 = 0;
                        v138 = 0 & 0xFFFFFFFF00000000;
                        v312 = 0;
                        while (1) {
                            v314 = v310;
                            v316 = v315.length;
                            if (((int)v315) >= ((int)v316)) {
                                // goto LABEL_158;
                            }
                            v316 = v312;
                            if ((((int)v316) >= v315.length) || (((int)v316) < 0)) {
                                // goto LABEL_272;
                            }
                            v315 = v315[v316];
                            v318 = v56;
                            if (hr.class == 0) {
                                // goto LABEL_4;
                            }
                            if (hr.b == 0) {
                                // goto LABEL_4;
                            }
                            v315 = hr.b(v315);
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            if (v315 != 0) {
                                break;
                            }
                            if (((int)v314) >= 0xFF) {
                            } else {
                                v152 = v314 + 1;
                            }
                            v138 = ((int)(v138 + 1)) | (v138 & 0xFFFFFFFF00000000);
                            v315 = v138 + 1;
                            v312 = v138 + 1;
                            if (v315 == 0) {
                                // goto LABEL_289;
                            }
                        }
                        if (hr.l == 0) {
                            // goto LABEL_4;
                        }
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v316 = v315;
                        if (AbstractMap.SimpleImmutableEntry.class == 0) {
                            // goto LABEL_4;
                        }
                        v188 = new AbstractMap.SimpleImmutableEntry();
                        if (v188 == 0) {
                            // goto LABEL_4;
                        }
                        if (self. >= init>) {
                            // goto LABEL_4;
                        }
                        if (v188 == 0) {
                            // goto LABEL_289;
                        }
                        super.<init>(v315);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (hr.l == 0) {
                            // goto LABEL_289;
                        }
                        hr.l[(int)v316] = v188;
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (0 == 0) {
                            return null;
                        }
                        v120 = env;
                        // goto LABEL_51;
                    }
                    // label LABEL_158:
                    v321 = v314;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.getName == 0) {
                        // goto LABEL_4;
                    }
                    if (0 == 0) {
                        // goto LABEL_289;
                    }
                    v315 = 0.getName();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (((int)(NativeSupport.raw(36990, v304))) != 0) {
                    } else {
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        __rdtsc();
                        v170 = NativeSupport.newString(stack);
                        if (String.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.intern == 0) {
                            // goto LABEL_4;
                        }
                        v304 = v170.intern();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v172 = NewGlobalRef(v304);
                        v169 = sub_46EF4360ED20(a1, 36990, v172);
                    }
                    if (String.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.equals == 0) {
                        // goto LABEL_4;
                    }
                    if (v315 == 0) {
                        // goto LABEL_289;
                    }
                    v315 = v315.equals(v169);
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (((int)v315) != 0) {
                        if (StringBuffer.class == 0) {
                            // goto LABEL_4;
                        }
                        v192 = new StringBuffer();
                        if (v192 == 0) {
                            // goto LABEL_4;
                        }
                        if (self. >= init>) {
                            // goto LABEL_4;
                        }
                        if (v192 == 0) {
                            // goto LABEL_289;
                        }
                        super.<init>();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (((int)(NativeSupport.raw(36994, v305))) != 0) {
                        } else {
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            __rdtsc();
                            v195 = NativeSupport.newString(stack);
                            if (String.class == 0) {
                                // goto LABEL_4;
                            }
                            if (self.intern == 0) {
                                // goto LABEL_4;
                            }
                            v305 = v195.intern();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_4;
                            }
                            v197 = NewGlobalRef(v305);
                            v194 = sub_46EF4360ED20(a1, 36994, v197);
                        }
                        if (self.append == 0) {
                            // goto LABEL_4;
                        }
                        if (v192 == 0) {
                            // goto LABEL_289;
                        }
                        v315 = v192.append(v194);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (Class.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.getName == 0) {
                            // goto LABEL_4;
                        }
                        if (hr.l[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = hr.l[0].getName();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (self.append == 0) {
                            // goto LABEL_4;
                        }
                        if (v315 == 0) {
                            // goto LABEL_289;
                        }
                        v315 = v315.append(v316);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v316 = 32;
                        if (self.append == 0) {
                            // goto LABEL_4;
                        }
                        if (v315 == 0) {
                            // goto LABEL_289;
                        }
                        v315 = v315.append(v316);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (Class.class == 0) {
                            // goto LABEL_4;
                        }
                        if (self.getName == 0) {
                            // goto LABEL_4;
                        }
                        if (hr.l[0] == 0) {
                            // goto LABEL_289;
                        }
                        v316 = hr.l[0].getName();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (self.append == 0) {
                            // goto LABEL_4;
                        }
                        if (v315 == 0) {
                            // goto LABEL_289;
                        }
                        v315 = v315.append(v316);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v316 = 32;
                        if (self.append == 0) {
                            // goto LABEL_4;
                        }
                        if (v315 == 0) {
                            // goto LABEL_289;
                        }
                        v315 = v315.append(v316);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (self.append == 0) {
                            // goto LABEL_4;
                        }
                        if (v315 == 0) {
                            // goto LABEL_289;
                        }
                        v315 = v315.append(v138);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v316 = 40;
                        if (self.append == 0) {
                            // goto LABEL_4;
                        }
                        if (v315 == 0) {
                            // goto LABEL_289;
                        }
                        v315 = v315.append(v316);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        if (v56 > 0) {
                            v317 = 0;
                            if (AbstractMap.SimpleImmutableEntry.o[0] == 0) {
                                // goto LABEL_289;
                            }
                            while (1) {
                                v308 = v321;
                                v217 = AbstractMap.SimpleImmutableEntry.o[0].length;
                                if ((((int)v317) >= v217) || (((int)v317) < 0)) {
                                    // goto LABEL_272;
                                }
                                v316 = AbstractMap.SimpleImmutableEntry.o[0][0];
                                if (Class.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (self.getName == 0) {
                                    // goto LABEL_4;
                                }
                                if (v316 == 0) {
                                    // goto LABEL_289;
                                }
                                v316 = v316.getName();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                if (StringBuffer.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (self.append == 0) {
                                    // goto LABEL_4;
                                }
                                if (v192 == 0) {
                                    // goto LABEL_289;
                                }
                                v315 = v192.append(v316);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v315 = ++v216;
                                v316 = v56;
                                if (v56 <= 0) {
                                    if (((int)(v308 - 255)) <= 0xFFFFFEFF) {
                                    }
                                    // goto LABEL_276;
                                }
                                if (((int)(NativeSupport.raw(36998, v306))) != 0) {
                                } else {
                                    __rdtsc();
                                    v221 = NativeSupport.newString(&2097196);
                                    if (String.class == 0) {
                                        // goto LABEL_4;
                                    }
                                    if (self.intern == 0) {
                                        // goto LABEL_4;
                                    }
                                    v306 = v221.intern();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_4;
                                    }
                                    v223 = NewGlobalRef(v306);
                                    v220 = sub_46EF4360ED20(a1, 36998, v223);
                                }
                                if (StringBuffer.class == 0) {
                                    // goto LABEL_4;
                                }
                                if (self.append == 0) {
                                    // goto LABEL_4;
                                }
                                if (v192 == 0) {
                                    // goto LABEL_289;
                                }
                                v315 = v192.append(v220);
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_4;
                                }
                                v225 = v308 + 1;
                                if (((int)(v308 + 1)) >= 0x100) {
        }
                                v321 = 0;
                                v317 = 0;
                                if (AbstractMap.SimpleImmutableEntry.o[0] == 0) {
                                    // goto LABEL_289;
                                }
                            }
                        }
                        // label LABEL_276:
                        v316 = 41;
                        if (AbstractMap.SimpleImmutableEntry.o[0] == 0) {
                            // goto LABEL_289;
                        }
                        v315 = AbstractMap.SimpleImmutableEntry.o[0].append(v316);
                        v232 = new RuntimeException();
                        if (v232 != 0) {
                            if (AbstractMap.SimpleImmutableEntry.o[0] == 0) {
                                // goto LABEL_289;
                            }
                            v317 = AbstractMap.SimpleImmutableEntry.o[0].toString();
                            if (v232 == 0) {
                                // goto LABEL_289;
                            }
                            super.<init>(v317);
                            Throw(v232);
                        }
                        // goto LABEL_4;
                    }
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                    if (self.getSuperclass == 0) {
                        // goto LABEL_4;
                    }
                    if (0 == 0) {
                        // goto LABEL_289;
                    }
                    v315 = 0.getSuperclass();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_4;
                    }
                    if (v315 != 0) {
                        v176 = v321 + 1;
                        if (((int)(v321 + 1)) >= 0x100) {
                            // label LABEL_187:
                            // goto LABEL_188;
                        }
                    } else {
                        if (hr.class == 0) {
                            // goto LABEL_4;
                        }
                        if (hr.b == 0) {
                            // goto LABEL_4;
                        }
                        v315 = hr.b(&0x155F1FFE4000D);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_4;
                        }
                        v176 = v321 + 1;
                        if (((int)(v321 + 1)) >= 0x100) {
                            // goto LABEL_187;
                        }
                    }
                    // label LABEL_188:
                    v313 = v176;
                    if (Class.class == 0) {
                        // goto LABEL_4;
                    }
                }
                // goto LABEL_4;
            }
            if (v310 >= 0xFF) {
            } else {
                v108 = v310 + 1;
            }
            v313 = v108;
            v318 = v56;
            if (hr.class == 0) {
                // goto LABEL_4;
            }
        }
        if (Class.l == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v316 = v315;
        if (AbstractMap.SimpleImmutableEntry.class == 0) {
            // goto LABEL_4;
        }
        v118 = new AbstractMap.SimpleImmutableEntry();
        if (v118 == 0) {
            // goto LABEL_4;
        }
        if (self. >= init>) {
            // goto LABEL_4;
        }
        if (v118 == 0) {
            // goto LABEL_289;
        }
        super.<init>(v315);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (Class.l == 0) {
            // goto LABEL_289;
        }
        Class.l[(int)v316] = v118;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (0 != 0) {
            v120 = env;
            // label LABEL_51:
            NativeSupport.raw(a1, v315);
        }
    }

    // native EA: 0x46ef3a8efd80  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;JJ)Ljava/lang/invoke/MethodHandle;)
    // lift confidence: low
    private static MethodHandle a(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, MethodType arg3, long arg4, long arg5) {
            long v16;
            long v20;
            long v21;
            long v25;
            long v28;
            long v35;
            long v40;
            long v46;
            long v47;
            long v50;
            byte v54;
            long v67;
            byte v71;
            long v91;
            long v93;
            long v94;
            long v96;
            long v102;
            long v106;
            long v109;
            long v111;
            long v112;
            long v114;
            long v120;
            long v124;
            long v130;
            long v134;
            long v139;
            long v140;
            long v141;
            long v143;
            long v144;
            long v145;
            long v146;
            long v147;

        v140 = 0;
        v139 = arg2.charAt(v140);
        if ((((int)(v139 - 164)) > 0x2D) || (, !(_bittest64(&0x220000000001, (int)(v139 + 92))))) {
            if (((int)v139) != 117) {
                if (hr.class == 0) {
                    // goto LABEL_19;
                }
                if (hr.class == 0) {
                    // goto LABEL_19;
                }
                v16 = env;
                if (hr.d == 0) {
                    // goto LABEL_45;
                }
                v139 = NativeSupport.raw(a1, hr.class, hr.d, arg4);
                if (NativeSupport.hasException()) {
                    // label LABEL_19:
                    v25 = NativeSupport.exceptionOccurred();
                    // goto LABEL_20;
                }
                v46 = env;
                if (hr.l == 0) {
                    // label LABEL_219:
                    v47 = NativeSupport.raw(a1);
                    // label LABEL_220:
                    v28 = env;
                    if ((NativeSupport.raw(a1, v47, Exception.class)) != 0) {
                        // goto LABEL_24;
                    }
                    // goto LABEL_224;
                    // goto LABEL_223;
                }
                v139 = NativeSupport.raw(a1, hr.class, hr.l);
                if (NativeSupport.hasException()) {
                    // label LABEL_48:
                    v47 = NativeSupport.exceptionOccurred();
                    // goto LABEL_220;
                }
                v67 = env;
                if (hr.a == 0) {
                    // goto LABEL_106;
                }
                v140 = NativeSupport.raw(a1, hr.class, hr.a, arg4);
                if (NativeSupport.hasException()) {
                    // goto LABEL_48;
                }
                if (v139 == 0) {
                    // goto LABEL_216;
                }
                if ((((int)v140) >= v139.length) || (((int)v140) < 0)) {
                    // goto LABEL_217;
                }
                v139 = v139[v140];
                if (AbstractMap.SimpleImmutableEntry.class == 0) {
                    // goto LABEL_48;
                }
                v71 = v139 instanceof AbstractMap.SimpleImmutableEntry;
                if (v71 != 0) {
                    if (AbstractMap.SimpleImmutableEntry.class == 0) {
                        // goto LABEL_48;
                    }
                    if (self.getValue == 0) {
                        // goto LABEL_48;
                    }
                    if (v139 == 0) {
                        // goto LABEL_216;
                    }
                    v139 = v139.getValue();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_48;
                    }
                    if (Class.class == 0) {
                        // goto LABEL_48;
                    }
                    if ((v139 instanceof Class) != 0) {
                        if (Method.class == 0) {
                            // goto LABEL_48;
                        }
                        if (self.getName == 0) {
                            // goto LABEL_48;
                        }
                        if (v139 != 0) {
                            v139 = v139.getName();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_48;
                            }
                            if (self.getReturnType == 0) {
                                // goto LABEL_48;
                            }
                            if (v139 != 0) {
                                v139 = v139.getReturnType();
                                if (NativeSupport.hasException()) {
                                    // goto LABEL_48;
                                }
                                if (self.getParameterTypes == 0) {
                                    // goto LABEL_48;
                                }
                                if (v139 != 0) {
                                    v140 = v139.getParameterTypes();
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_48;
                                    }
                                    if (MethodType.class == 0) {
                                        // goto LABEL_48;
                                    }
                                    if (MethodType.class == 0) {
                                        // goto LABEL_48;
                                    }
                                    v67 = env;
                                    v139 = NativeSupport.raw(a1, MethodType.class, MethodType.methodType, v139);
                                    if (NativeSupport.hasException()) {
                                        // goto LABEL_48;
                                    }
                                    if (v139 == 79) {
                                        if (MethodHandles.Lookup.class == 0) {
                                            // goto LABEL_48;
                                        }
                                    } else {
                                        if (v139 == 207) {
                                            if (MethodHandles.Lookup.class == 0) {
                                                // goto LABEL_48;
                                            }
                                        } else {
                                            if (MethodHandles.Lookup.class == 0) {
                                                // goto LABEL_48;
                                            }
                                        }
                                    }
                                    if (self.findSpecial == 0) {
                                        // goto LABEL_48;
                                    }
                                    v139 = arg0.findSpecial(v139);
                                    // goto LABEL_176;
                                    // goto LABEL_48;
                                    // goto LABEL_216;
                                    // label LABEL_106:
                                    v47 = NativeSupport.raw(a1);
                                    // goto LABEL_220;
                                }
                            }
                        }
                        // label LABEL_216:
                        // label LABEL_217:
                        v46 = env;
                        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                        // goto LABEL_48;
                        // goto LABEL_219;
                    }
        }
                // goto LABEL_217;
            }
        }
        if (hr.class == 0) {
            // goto LABEL_19;
        }
        if (hr.class == 0) {
            // goto LABEL_19;
        }
        v16 = env;
        v139 = NativeSupport.raw(a1, hr.class, hr.c, arg4);
        v20 = env;
        if (hr.l == 0) {
            // label LABEL_197:
            v21 = NativeSupport.raw(a1);
            // label LABEL_198:
            v28 = env;
            if ((NativeSupport.raw(a1, v21, Exception.class)) != 0) {
                // goto LABEL_23;
            }
            // label LABEL_224:
            v106 = env;
            // label LABEL_225:
            NativeSupport.raw(a1, v21);
            return null;
            // goto LABEL_223;
        }
        v139 = NativeSupport.raw(a1, hr.class, hr.l);
        if (NativeSupport.hasException()) {
            // label LABEL_14:
            v21 = NativeSupport.exceptionOccurred();
            // goto LABEL_198;
        }
        v50 = env;
        if (hr.a == 0) {
            v21 = NativeSupport.raw(a1);
            // goto LABEL_198;
        }
        v140 = NativeSupport.raw(a1, hr.class, hr.a, arg4);
        if (NativeSupport.hasException()) {
            // goto LABEL_14;
        }
        if (v139 == 0) {
            // goto LABEL_194;
        }
        if ((((int)v140) >= v139.length) || (((int)v140) < 0)) {
            // goto LABEL_195;
        }
        v139 = v139[v140];
        if (AbstractMap.SimpleImmutableEntry.class == 0) {
            // goto LABEL_14;
        }
        v54 = v139 instanceof AbstractMap.SimpleImmutableEntry;
        if (v54 != 0) {
            if (AbstractMap.SimpleImmutableEntry.class == 0) {
                // goto LABEL_14;
            }
            if (self.getValue == 0) {
                // goto LABEL_14;
            }
            if (v139 == 0) {
                // label LABEL_194:
                // label LABEL_195:
                v20 = env;
                NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                // goto LABEL_14;
                // goto LABEL_197;
            }
            v139 = v139.getValue();
            if (NativeSupport.hasException()) {
                // goto LABEL_14;
            }
            if (Class.class == 0) {
                // goto LABEL_14;
            }
            if ((v139 instanceof Class) != 0) {
                if (Field.class == 0) {
                    // goto LABEL_14;
                }
                if (self.getName == 0) {
                    // goto LABEL_14;
                }
                if (v139 != 0) {
                    v139 = v139.getName();
                    if (NativeSupport.hasException()) {
                        // goto LABEL_14;
                    }
                    if (self.getType == 0) {
                        // goto LABEL_14;
                    }
                    if (v139 != 0) {
                        v139 = v139.getType();
                        if (NativeSupport.hasException()) {
                            // goto LABEL_14;
                        }
                        switch (v139) {
                            case 209:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 205:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            case 117:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                            default:
                                if (MethodHandles.Lookup.class == 0) {
                                    // goto LABEL_14;
                                }
                                break;
                        }
                        if (self.findStaticSetter == 0) {
                            // goto LABEL_14;
                        }
                        v139 = arg0.findStaticSetter(v139);
                        if (NativeSupport.hasException()) {
                            // goto LABEL_14;
                        }
                        // label LABEL_176:
                        if (MethodType.class == 0) {
                            // goto LABEL_203;
                        }
                        if (self.parameterCount == 0) {
                            // goto LABEL_203;
                        }
                        if (arg3 != 0) {
                            v140 = arg3.parameterCount();
                            if (NativeSupport.hasException()) {
                                // goto LABEL_203;
                            }
                            v140 = v140 - 2;
                            v141 = 2;
                            if (Class.class == 0) {
                                // goto LABEL_203;
                            }
                            v120 = new Class[(int)v141];
                            if (v120 == 0) {
                                // goto LABEL_203;
                            }
                            v143 = 0;
                            if (Long.class == 0) {
                                // goto LABEL_203;
                            }
                            if (Long.class == 0) {
                                // goto LABEL_203;
                            }
                            v124 = env;
                            v144 = NativeSupport.raw(a1, Long.class, Long.TYPE);
                            v120[(int)v143] = v144;
                            v143 = 1;
                            v120[(int)v143] = Long.TYPE;
                            v130 = env;
                            v139 = NativeSupport.raw(a1, Object.class, dropArguments, v139);
                            return null;
                            // goto LABEL_203;
                            v134 = NativeSupport.raw(a1);
                            // label LABEL_204:
                            v28 = env;
                            if ((NativeSupport.raw(a1, v134, Exception.class)) != 0) {
                                // goto LABEL_24;
                            }
                            // goto LABEL_224;
                            // label LABEL_223:
                            NativeSupport.raw(a1);
                            // goto LABEL_224;
                            // label LABEL_203:
                            v134 = NativeSupport.exceptionOccurred();
                            // goto LABEL_204;
                        } else {
                            v124 = env;
                            NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
                            // goto LABEL_203;
                        }
                        v134 = NativeSupport.raw(a1);
                        // goto LABEL_204;
                    }
                }
                // goto LABEL_194;
            }
        }
        // goto LABEL_195;
        // goto LABEL_19;
        // label LABEL_45:
        v25 = NativeSupport.raw(a1);
        // label LABEL_20:
        v28 = env;
        if (Exception.class == 0) {
            // goto LABEL_223;
        }
        if ((NativeSupport.raw(a1, v25, Exception.class)) == 0) {
            // goto LABEL_224;
        }
        // label LABEL_23:
        // label LABEL_24:
        v35 = new StringBuilder();
        if (v35 == 0) {
            return null;
        }
        if (v35 == 0) {
            // goto LABEL_156;
        }
        super.<init>();
        v140 = sub_46EF4360F4C0(a1, v25);
        if (v140 == 0) {
            // goto LABEL_156;
        }
        v140 = v140.getName();
        if (v35 == 0) {
            // goto LABEL_156;
        }
        v139 = v35.append(v140);
        if (((int)(NativeSupport.raw(37022, v147))) != 0) {
        } else {
            __rdtsc();
            v91 = NativeSupport.newString(&3801120);
            v147 = v91.intern();
            v93 = NewGlobalRef(v147);
            v40 = sub_46EF4360ED20(a1, 37022, v93);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v40);
        if (0 != 0) {
        } else {
            if (0 == 0) {
                if (((int)(NativeSupport.raw(37024, v146))) != 0) {
                } else {
                    __rdtsc();
                    __rdtsc();
                    v109 = NativeSupport.newString(&0x6C0075006E0020);
                    v146 = v109.intern();
                    v111 = NewGlobalRef(v146);
                    v94 = sub_46EF4360ED20(a1, 37024, v111);
                }
                // goto LABEL_129;
            }
        }
        if (v94 == 0) {
            // goto LABEL_156;
        }
        v140 = v94.toString();
        // label LABEL_129:
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v140);
        if (((int)(NativeSupport.raw(37025, v145))) != 0) {
        } else {
            __rdtsc();
            v112 = NativeSupport.newString(&3801120);
            v145 = v112.intern();
            v114 = NewGlobalRef(v145);
            v96 = sub_46EF4360ED20(a1, 37025, v114);
        }
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v96);
        if (v25 == 0) {
            // goto LABEL_156;
        }
        v140 = v25.toString();
        if (v139 == 0) {
            // goto LABEL_156;
        }
        v139 = v139.append(v140);
        v102 = new RuntimeException();
        if (v102 == 0) {
            return null;
        }
        if (v35 == 0) {
            // goto LABEL_156;
        }
        v141 = v35.toString();
        if (v102 != 0) {
            super.<init>(v141);
            v106 = env;
            // goto LABEL_225;
        }
        // goto LABEL_156;
    }

    // native EA: 0x46ef3a8f1b90  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/invoke/MutableCallSite;Ljava/lang/String;Ljava/lang/invoke/MethodType;[Ljava/lang/Object;)Ljava/lang/Object;)
    // lift confidence: low
    private static Object a(MethodHandles.Lookup arg0, MutableCallSite arg1, String arg2, MethodType arg3, Object[] arg4) {
            int v11;
            long v12;
            byte v14;
            long v18;
            int v19;
            long v20;
            long v21;
            long v33;
            long v42;
            long v43;
            long v44;
            long v45;

        if (arg4 == 0) {
            // goto LABEL_35;
        }
        v43 = 2;
        v11 = arg4.length - 2;
        if (((arg4.length - 2) >= arg4.length) || (v11 < 0)) {
            // goto LABEL_36;
        }
        v12 = arg4[(int)v11];
        v14 = v12 instanceof Long;
        if (v14 != 0) {
            if (v12 != 0) {
                v18 = v12.longValue();
                v19 = arg4.length - 1;
                if (v19 < arg4.length) {
                    v20 = arg4[(int)v19];
                    if ((v20 instanceof Long) != 0) {
                        if (v20 != 0) {
                            v21 = v20.longValue();
                            v42 = hr.a(arg0);
                            v43 = Object.explicitCastArguments(v42);
                            arg1.setTarget(v43);
                            v44 = arg4.length;
                            if (v42 != 0) {
                                v42 = v42.asSpreader(Object[].class);
                                v43 = (int)(((int)(arg4 >>> 32)) >>> 32);
                                v43 = 1;
                                v33 = new Object[(int)v43];
                                if (v33 != 0) {
                                    v45 = 0;
                                    v33[0] = arg4;
                                    v42 = InternalUtil.invokeMethodHandle(v42);
                                }
                                return null;
                            }
                        }
                        // goto LABEL_35;
                    }
                    // goto LABEL_41;
                }
                // label LABEL_36:
                // goto LABEL_37;
            }
            // label LABEL_35:
            // goto LABEL_37;
        }
        // label LABEL_41:
        // label LABEL_37:
    }

    // native EA: 0x46ef3a8f2210  ((Ljava/lang/invoke/MethodHandles$Lookup;Ljava/lang/String;Ljava/lang/invoke/MethodType;)Ljava/lang/invoke/CallSite;)
    // lift confidence: low
    private static CallSite b(MethodHandles.Lookup arg0, String arg1, MethodType arg2) {
            long v10;
            long v20;
            long v21;
            long v29;
            long v30;
            long v33;
            long v36;
            long v39;
            long v41;
            long v43;
            long v46;
            long v55;
            long v58;
            long v60;
            long v62;
            long v65;
            long v72;
            long v74;
            long v76;
            long v77;
            long v79;
            long v81;
            long v85;
            long v86;
            long v87;
            long v91;
            long v92;
            long v93;
            Object[] v105 = new Object[9];

        v10 = new MutableCallSite();
        if (v10 == 0) {
            return null;
        }
        if (v10 == 0) {
            // label LABEL_61:
            return null;
        }
        super.<init>(arg2);
        if (hr.class == 0) {
            // goto LABEL_19;
        }
        if (MethodHandleNatives.class == 0) {
            // goto LABEL_19;
        }
        if (MethodHandleNatives.linkMethodHandleConstant == 0) {
            // goto LABEL_19;
        }
        if (Object.class == 0) {
            // goto LABEL_19;
        }
        v20 = env;
        if (Class.class == 0) {
            // goto LABEL_96;
        }
        v21 = NativeSupport.raw(a1, 5, Class.class, 0);
        v20 = env;
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_96;
        }
        NativeSupport.raw(a1, v21, 0, MethodHandles.Lookup.class);
        v20 = env;
        if (MutableCallSite.class == 0) {
            // goto LABEL_96;
        }
        NativeSupport.raw(a1, v21, 1, MutableCallSite.class);
        v20 = env;
        if (String.class == 0) {
            // goto LABEL_96;
        }
        NativeSupport.raw(a1, v21, 2, String.class);
        v20 = env;
        if (MethodType.class == 0) {
            // goto LABEL_96;
        }
        NativeSupport.raw(a1, v21, 3, MethodType.class);
        v20 = env;
        if (Object[].class == 0) {
            // goto LABEL_96;
        }
        NativeSupport.raw(a1, v21, 4, Object[].class);
        if (MethodType.class == 0) {
            // goto LABEL_19;
        }
        if (MethodType.methodType == 0) {
            // goto LABEL_19;
        }
        v29 = MethodType.methodType();
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        v62 = env;
        if (hr.class == 0) {
            v30 = NativeSupport.raw(a1);
            // goto LABEL_20;
        }
        v81 = NativeSupport.raw(a1, "a");
        v85 = MethodHandleNatives.linkMethodHandleConstant();
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        if (self.parameterCount == 0) {
            // goto LABEL_19;
        }
        v87 = arg2.parameterCount();
        if (NativeSupport.hasException()) {
            // goto LABEL_19;
        }
        if (MethodHandle.class == 0) {
            // goto LABEL_19;
        }
        if (self.asCollector == 0) {
            // goto LABEL_19;
        }
        if (v85 != 0) {
            v85 = v85.asCollector(Object[].class);
            if (NativeSupport.hasException()) {
                // goto LABEL_19;
            }
            v86 = 0;
            v87 = 4;
            v65 = new Object[4];
            if (v65 == 0) {
                // goto LABEL_19;
            }
            v65[0] = arg0;
            if (NativeSupport.hasException()) {
                // goto LABEL_19;
            }
            v65[1] = v10;
            if (NativeSupport.hasException()) {
                // goto LABEL_19;
            }
            v65[2] = arg1;
            if (NativeSupport.hasException()) {
                // goto LABEL_19;
            }
            v65[3] = arg2;
            if (NativeSupport.hasException()) {
                // goto LABEL_19;
            }
            if (Object.class == 0) {
                // goto LABEL_19;
            }
            if (Object.class == 0) {
                // goto LABEL_19;
            }
            v20 = env;
            v85 = NativeSupport.raw(a1, Object.class, insertArguments, v85);
            if (NativeSupport.hasException()) {
                // label LABEL_19:
                v30 = NativeSupport.exceptionOccurred();
                // goto LABEL_20;
            }
            v20 = env;
            v85 = NativeSupport.raw(a1, Object.class, explicitCastArguments, v85);
            if (NativeSupport.hasException()) {
                // goto LABEL_19;
            }
            if (MutableCallSite.class == 0) {
                // goto LABEL_19;
            }
            if (self.setTarget == 0) {
                // goto LABEL_19;
            }
            if (v10 != 0) {
                v10.setTarget(v85);
                return null;
                // goto LABEL_19;
            }
            // goto LABEL_102;
            // label LABEL_96:
            v30 = NativeSupport.raw(a1);
            // goto LABEL_20;
        }
        // label LABEL_102:
        v76 = env;
        NativeSupport.raw(a1, NullPointerException.class, unk_46EF43BC18C8);
        // goto LABEL_19;
        v30 = NativeSupport.raw(a1);
        // label LABEL_20:
        v33 = env;
        if (Exception.class == 0) {
            NativeSupport.raw(a1);
            // goto LABEL_64;
        }
        if ((NativeSupport.raw(a1, v30, Exception.class)) == 0) {
            // label LABEL_64:
            v55 = env;
            // label LABEL_65:
            NativeSupport.raw(a1, v30);
            return null;
        }
        v36 = new RuntimeException();
        if (v36 == 0) {
            return null;
        }
        v39 = new StringBuilder();
        if (v39 == 0) {
            return null;
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        super.<init>();
        if (((int)(NativeSupport.raw(37036, v93))) != 0) {
        } else {
            __rdtsc();
            v58 = NativeSupport.newString(stack);
            v93 = v58.intern();
            v60 = NewGlobalRef(v93);
            v41 = sub_46EF4360ED20(a1, 37036, v60);
        }
        if (v39 == 0) {
            // goto LABEL_61;
        }
        v86 = v39.append(v41);
        if (((int)(NativeSupport.raw(37038, v92))) != 0) {
        } else {
            __rdtsc();
            v72 = NativeSupport.newString(&3801120);
            v92 = v72.intern();
            v74 = NewGlobalRef(v92);
            v43 = sub_46EF4360ED20(a1, 37038, v74);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v43);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(arg1);
        if (((int)(NativeSupport.raw(37039, v91))) != 0) {
        } else {
            __rdtsc();
            v77 = NativeSupport.newString(&3801120);
            v91 = v77.intern();
            v79 = NewGlobalRef(v91);
            v46 = sub_46EF4360ED20(a1, 37039, v79);
        }
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v46);
        if (arg2 == 0) {
            // goto LABEL_61;
        }
        v87 = arg2.toString();
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.append(v87);
        if (v86 == 0) {
            // goto LABEL_61;
        }
        v86 = v86.toString();
        if (v36 != 0) {
            super.<init>(v86, hr.class, v81, v29);
            v55 = env;
            // goto LABEL_65;
        }
        // goto LABEL_61;
    }

    // native EA: 0x46ef3a8f33c0  (()V)
    // lift confidence: low
    private static void _db58613da41656bf46cb6035b57374f7() {
            long v23;
            long v24;
            long v29;
            long v33;
            long v35;
            int v39;
            long v42;
            long v44;
            long v45;
            long v47;
            int v49;
            int v52;
            long v59;
            long v64;
            long v65;
            int v76;
            long v77;
            long v79;
            long v80;
            long v82;
            long v90;
            long v95;
            long v96;
            long v98;
            long v103;
            long v104;
            long v106;
            long v110;
            long v114;
            int v115;
            int v116;
            long v122;
            int v125;
            long v133;
            long v138;
            long v140;
            long v141;
            long v143;
            long v154;
            long v155;
            long v157;
            long v161;
            long v163;
            long v165;
            long v167;
            long v169;
            long v171;
            long v173;
            long v175;
            long v177;
            int v178;
            int v186;
            int v191;
            int v193;
            int v195;
            long v197;
            int v198;
            long v200;
            int v201;
            long v203;
            int v204;
            long v206;
            int v207;
            int v209;
            int v213;
            long v214;
            int v215;
            long v216;
            int v217;
            long v218;
            int v219;
            long v220;
            int v221;
            long v222;
            int v223;
            long v224;
            int v225;
            long v226;
            int v227;
            long v228;
            int v233;
            long v240;
            long v245;
            long v247;
            long v249;
            long v250;
            long v252;
            long v255;
            long v257;
            long v259;
            long v261;
            long v263;
            long v265;
            long v267;
            long v269;
            int v273;
            int v277;
            long v286;
            long v293;
            long v294;
            long v295;
            long v296;
            long v312;
            long v313;
            long v314;
            long v317;
            long v318;
            long v319;
            long v320;
            long v321;
            long v322;
            long v323;
            long v324;
            long v325;
            long v326;
            int v373;
            int v376;
            Object[] v377 = new Object[2];
            Object[] v379 = new Object[2];
            Object[] v381 = new Object[2];
            Object[] v383 = new Object[2];
            Object[] v384 = new Object[4];
            Object[] v386 = new Object[4];
            Object[] v387 = new Object[6];
            Object[] v388 = new Object[65];

        if (Object.class == 0) {
            // goto LABEL_4;
        }
        if (lookup == 0) {
            // goto LABEL_4;
        }
        v293 = Object.lookup();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (MethodHandles.Lookup.class == 0) {
            // goto LABEL_4;
        }
        if (self.lookupClass == 0) {
            // goto LABEL_4;
        }
        if (v293 == 0) {
            // goto LABEL_317;
        }
        v293 = v293.lookupClass();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (odd.class == 0) {
            // goto LABEL_4;
        }
        if (odd.pz == 0) {
            // goto LABEL_4;
        }
        v293 = odd.pz(v293);
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hr.class == 0) {
            // goto LABEL_4;
        }
        if (hr.a == 0) {
            // goto LABEL_4;
        }
        hr.a = v293;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v293 = 75;
        if (Object.class == 0) {
            // goto LABEL_4;
        }
        v293 = new Object[(int)v293];
        if (v293 == 0) {
            // goto LABEL_4;
        }
        if (hr.l == 0) {
            // goto LABEL_4;
        }
        hr.l = v293;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v293 = 75;
        if (String.class == 0) {
            // goto LABEL_4;
        }
        v293 = new String[(int)v293];
        if (v293 == 0) {
            // goto LABEL_4;
        }
        if (hr.o == 0) {
            // goto LABEL_4;
        }
        hr.o = v293;
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hr.a == 0) {
            // goto LABEL_4;
        }
        hr.a();
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        if (hr.a == 0) {
            // goto LABEL_4;
        }
        if (NativeSupport.hasException()) {
            // goto LABEL_4;
        }
        v23 = hr.a ^ 0x797EEE8EC05A;
        if (((int)(NativeSupport.raw(37054, v326))) != 0) {
        } else {
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            __rdtsc();
            v42 = NativeSupport.newString(stack);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v326 = v42.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v44 = NewGlobalRef(v326);
            v24 = sub_46EF4360ED20(env, 37054, v44);
        }
        v293 = Cipher.getInstance(v24);
        v294 = (int)(((int)(v293 >>> 32)) >>> 32);
        v294 = 2;
        if (((int)(NativeSupport.raw(37057, v325))) != 0) {
        } else {
            __rdtsc();
            v45 = NativeSupport.newString(&4522052);
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            v325 = v45.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v47 = NewGlobalRef(v325);
            v29 = sub_46EF4360ED20(env, 37057, v47);
        }
        v295.m256i_i64[0] = v29;
        v295.m256i_i64[0] = SecretKeyFactory.getInstance(v295);
        v295.m256i_i32[2] = 8;
        v33 = new byte[8];
        v295.m256i_i64[1] = v33;
        if (v33 != 0) {
            v295.m256i_i64[2] = v33;
            v295.m256i_i32[6] = 0;
            v35 = HIBYTE(hr.a);
            v296 = (int)(((int)(v35 >>> 32)) >>> 32);
            v314 = (byte)v35;
            v296 = (byte)v35;
            if ((v295.m256i_i32[6] >= v33.length) || (v295.m256i_i32[6] < 0)) {
                // goto LABEL_305;
            }
            NativeSupport.setByteArrayRegion(v33, v295.m256i_u32[6], 1, v296);
            do {
                v295.m256i_i64[2] = v295.m256i_i64[1];
                v295.m256i_i32[6] = 1;
                v296 = (int)((byte)(((long)(v23 << 8)) >> 56));
                if (v295.m256i_i64[1] == 0) {
                    // goto LABEL_317;
                }
                v52 = v295.m256i_i64[1].length;
                if ((v295.m256i_i32[6] >= v52) || (v295.m256i_i32[6] < 0)) {
                    // goto LABEL_305;
                }
                NativeSupport.setByteArrayRegion(v295.m256i_i64[1], v295.m256i_u32[6], 1, v296);
                if (0 >= 0xFF) {
                    v376 = *v295.m256i_i8;
                    *v295.m256i_i8 = v376;
                } else {
                    v49 = 0 + 1;
                }
                v295.m256i_i32[4] = ++v39;
                v295.m256i_i32[6] = 8;
            } while (8 != 64);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v295.m256i_i64[2] = new DESKeySpec();
            if (v295.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v295.m256i_u64[2]) = *(v295.m256i_u64[1]);
            v295.m256i_i64[1] = v295.m256i_i64[3];
            v295.m256i_i64[2] = v295.m256i_i64[3];
            v295.m256i_i64[3] = v295.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v295.m256i_i64[2] == 0) {
                // goto LABEL_317;
            }
            super.<init>(v295.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v295.m256i_i64[0] == 0) {
                // goto LABEL_317;
            }
            v295.m256i_i64[0] = v295.m256i_i64[0].generateSecret(v295.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v59 = new IvParameterSpec();
            v295.m256i_i64[1] = v59;
            if (v59 == 0) {
                // goto LABEL_4;
            }
            v295.m256i_i64[2] = v59;
            v295.m256i_i32[6] = 8;
            v295.m256i_i64[3] = new byte[8];
            if (v295.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v295.m256i_i64[2] == 0) {
                // goto LABEL_317;
            }
            super.<init>(v295.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v293 == 0) {
                // goto LABEL_317;
            }
            v293.init(v294);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(37060, v324))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                v77 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v324 = v77.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v79 = NewGlobalRef(v324);
                v64 = sub_46EF4360ED20(env, 37060, v79);
            }
            v294 = -1;
            if (((int)(NativeSupport.raw(37062, v323))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v80 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v323 = v80.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v82 = NewGlobalRef(v323);
                v65 = sub_46EF4360ED20(env, 37062, v82);
            }
            v295.m256i_i64[0] = v65;
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.getBytes == 0) {
                // goto LABEL_4;
            }
            if (v64 == 0) {
                // goto LABEL_317;
            }
            v294 = v64.getBytes(v295);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v295.m256i_i64[0] = v294;
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.doFinal == 0) {
                // goto LABEL_4;
            }
            if (v293 == 0) {
                // goto LABEL_317;
            }
            v294 = v293.doFinal(v295);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (hr.class == 0) {
                // goto LABEL_4;
            }
            if (hr.a == 0) {
                // goto LABEL_4;
            }
            v294 = hr.a(v294);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (String.class == 0) {
                // goto LABEL_4;
            }
            if (self.intern == 0) {
                // goto LABEL_4;
            }
            if (v294 == 0) {
                // goto LABEL_317;
            }
            v294 = v294.intern();
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (v49 == 255) {
            } else {
                v76 = v49 + 1;
            }
            if (hr.class == 0) {
                // goto LABEL_4;
            }
            if (hr.c == 0) {
                // goto LABEL_4;
            }
            hr.c = v294;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (HashMap.class == 0) {
                // goto LABEL_4;
            }
            v90 = new HashMap();
            if (v90 == 0) {
                // goto LABEL_4;
            }
            v295.m256i_i32[0] = 13;
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v90 == 0) {
                // goto LABEL_317;
            }
            super.<init>(v295);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (hr.class == 0) {
                // goto LABEL_4;
            }
            if (hr.k == 0) {
                // goto LABEL_4;
            }
            hr.k = v90;
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (((int)(NativeSupport.raw(37064, v322))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v96 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v322 = v96.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v98 = NewGlobalRef(v322);
                v95 = sub_46EF4360ED20(env, 37064, v98);
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (Cipher.getInstance == 0) {
                // goto LABEL_4;
            }
            v293 = Cipher.getInstance(v95);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v294 = (int)(((int)(v293 >>> 32)) >>> 32);
            v294 = 2;
            if (((int)(NativeSupport.raw(37066, v321))) != 0) {
            } else {
                __rdtsc();
                v104 = NativeSupport.newString(&4522052);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v321 = v104.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v106 = NewGlobalRef(v321);
                v103 = sub_46EF4360ED20(env, 37066, v106);
            }
            v295.m256i_i64[0] = v103;
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.getInstance == 0) {
                // goto LABEL_4;
            }
            v295.m256i_i64[0] = SecretKeyFactory.getInstance(v295);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v295.m256i_i32[2] = 8;
            v110 = new byte[8];
            v295.m256i_i64[1] = v110;
            if (v110 == 0) {
                // goto LABEL_4;
            }
            v295.m256i_i64[2] = v110;
            v295.m256i_i32[6] = 0;
            v296 = __PAIR64__((int)(v35 >>> 32), v314);
            if ((v295.m256i_i32[6] >= v110.length) || (v295.m256i_i32[6] < 0)) {
                // label LABEL_305:
                // goto LABEL_318;
            }
            NativeSupport.setByteArrayRegion(v110, v295.m256i_u32[6], 1, v296);
            do {
                v295.m256i_i64[2] = v295.m256i_i64[1];
                v295.m256i_i32[6] = 1;
                v122 = ((long)(v23 << 8)) >> 56;
                v296 = (int)(((int)(v122 >>> 32)) >>> 32);
                v296 = (byte)v122;
                if (v295.m256i_i64[1] == 0) {
                    // goto LABEL_317;
                }
                v125 = v295.m256i_i64[1].length;
                if ((v295.m256i_i32[6] >= v125) || (v295.m256i_i32[6] < 0)) {
                    // goto LABEL_305;
                }
                NativeSupport.setByteArrayRegion(v295.m256i_i64[1], v295.m256i_u32[6], 1, v296);
                if (v76 >= 0xFF) {
                    v373 = *v295.m256i_i8;
                    *v295.m256i_i8 = v373;
                } else {
                    ++v116;
                }
                v295.m256i_i32[4] = ++v115;
                v295.m256i_i32[6] = 8;
                v114 = 8 + 8;
            } while (8 != 56);
            if (DESKeySpec.class == 0) {
                // goto LABEL_4;
            }
            v295.m256i_i64[2] = new DESKeySpec();
            if (v295.m256i_i64[2] == 0) {
                // goto LABEL_4;
            }
            *(v295.m256i_u64[2]) = *(v295.m256i_u64[1]);
            v295.m256i_i64[1] = v295.m256i_i64[3];
            v295.m256i_i64[2] = v295.m256i_i64[3];
            v295.m256i_i64[3] = v295.m256i_i64[2];
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v295.m256i_i64[2] == 0) {
                // goto LABEL_317;
            }
            super.<init>(v295.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (SecretKeyFactory.class == 0) {
                // goto LABEL_4;
            }
            if (self.generateSecret == 0) {
                // goto LABEL_4;
            }
            if (v295.m256i_i64[0] == 0) {
                // goto LABEL_317;
            }
            v295.m256i_i64[0] = v295.m256i_i64[0].generateSecret(v295.m256i_u64[1]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            v133 = new IvParameterSpec();
            v295.m256i_i64[1] = v133;
            if (v133 == 0) {
                // goto LABEL_4;
            }
            v295.m256i_i64[2] = v133;
            v295.m256i_i32[6] = 8;
            v295.m256i_i64[3] = new byte[8];
            if (v295.m256i_i64[3] == 0) {
                // goto LABEL_4;
            }
            if (IvParameterSpec.class == 0) {
                // goto LABEL_4;
            }
            if (self. >= init>) {
                // goto LABEL_4;
            }
            if (v295.m256i_i64[2] == 0) {
                // goto LABEL_317;
            }
            super.<init>(v295.m256i_u64[3]);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            if (Cipher.class == 0) {
                // goto LABEL_4;
            }
            if (self.init == 0) {
                // goto LABEL_4;
            }
            if (v293 == 0) {
                // goto LABEL_317;
            }
            v293.init(v294);
            if (NativeSupport.hasException()) {
                // goto LABEL_4;
            }
            v293 = 30;
            v138 = new long[30];
            if (v138 == 0) {
                // goto LABEL_4;
            }
            v293 = 0;
            if (((int)(NativeSupport.raw(37069, v320))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v141 = NativeSupport.newString(stack);
                if (String.class == 0) {
                    // goto LABEL_4;
                }
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v320 = v141.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v143 = NewGlobalRef(v320);
                v140 = sub_46EF4360ED20(env, 37069, v143);
            }
            v293 = sub_46EF4360F510(env, v140);
            v294 = 0;
            v295.m256i_i32[0] = 8;
            // label LABEL_178:
            v312 = v293;
            v313 = 8;
            if (v140 == 0) {
                // goto LABEL_317;
            }
            v293 = v140.substring(v294);
            if (((int)(NativeSupport.raw(37073, v319))) != 0) {
            } else {
                __rdtsc();
                __rdtsc();
                __rdtsc();
                v155 = NativeSupport.newString(stack);
                if (self.intern == 0) {
                    // goto LABEL_4;
                }
                v319 = v155.intern();
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v157 = NewGlobalRef(v319);
                v154 = sub_46EF4360ED20(env, 37073, v157);
            }
            if (v293 != 0) {
                v293 = v293.getBytes(v154);
                if (NativeSupport.hasException()) {
                    // goto LABEL_4;
                }
                v294 = 0;
                v295.m256i_i64[0] = v293;
                v295.m256i_i32[2] = 0;
                if (v293 != 0) {
                    if ((v295.m256i_i32[2] < v293.length) && (v295.m256i_i32[2] >= 0)) {
                        v161 = GetPrimitiveArrayCritical(v293, 0);
                        v295.m256i_i32[0] = *(v161 + v295.m256i_i32[2]);
                        ReleasePrimitiveArrayCritical(v293, v161, 2);
                        v295.m256i_i64[0] = ((long)v295.m256i_u32[0]) << 56;
                        v295.m256i_i64[1] = v293;
                        v295.m256i_i32[4] = 1;
                        if ((v295.m256i_i32[4] < v293.length) && (v295.m256i_i32[4] >= 0)) {
                            v163 = GetPrimitiveArrayCritical(v293, 0);
                            v295.m256i_i32[2] = *(v163 + v295.m256i_i32[4]);
                            ReleasePrimitiveArrayCritical(v293, v163, 2);
                            v295.m256i_i64[2] = 2;
                            v295.m256i_i64[0] = ((long)v295.m256i_u8[8]) << 48;
                            v295.m256i_i64[1] = v293;
                            if ((v295.m256i_i32[4] < v293.length) && (v295.m256i_i32[4] >= 0)) {
                                v165 = GetPrimitiveArrayCritical(v293, 0);
                                v295.m256i_i32[2] = *(v165 + v295.m256i_i32[4]);
                                ReleasePrimitiveArrayCritical(v293, v165, 2);
                                v295.m256i_i64[2] = 3;
                                v295.m256i_i64[0] = ((long)v295.m256i_u8[8]) << 40;
                                v295.m256i_i64[1] = v293;
                                if ((v295.m256i_i32[4] < v293.length) && (v295.m256i_i32[4] >= 0)) {
                                    v167 = GetPrimitiveArrayCritical(v293, 0);
                                    v295.m256i_i32[2] = *(v167 + v295.m256i_i32[4]);
                                    ReleasePrimitiveArrayCritical(v293, v167, 2);
                                    v295.m256i_i64[2] = 4;
                                    v295.m256i_i64[0] = ((long)v295.m256i_u8[8]) << 32;
                                    v295.m256i_i64[1] = v293;
                                    if ((v295.m256i_i32[4] < v293.length) && (v295.m256i_i32[4] >= 0)) {
                                        v169 = GetPrimitiveArrayCritical(v293, 0);
                                        v295.m256i_i32[2] = *(v169 + v295.m256i_i32[4]);
                                        ReleasePrimitiveArrayCritical(v293, v169, 2);
                                        v295.m256i_i64[2] = 5;
                                        v295.m256i_i64[0] = (int)(v295.m256i_i32[2] << 24);
                                        v295.m256i_i64[1] = v293;
                                        if ((v295.m256i_i32[4] < v293.length) && (v295.m256i_i32[4] >= 0)) {
                                            v171 = GetPrimitiveArrayCritical(v293, 0);
                                            v295.m256i_i32[2] = *(v171 + v295.m256i_i32[4]);
                                            ReleasePrimitiveArrayCritical(v293, v171, 2);
                                            v295.m256i_i64[2] = 6;
                                            v295.m256i_i64[0] = v295.m256i_u8[8] << 16;
                                            v295.m256i_i64[1] = v293;
                                            if ((v295.m256i_i32[4] < v293.length) && (v295.m256i_i32[4] >= 0)) {
                                                v173 = GetPrimitiveArrayCritical(v293, 0);
                                                v295.m256i_i32[2] = *(v173 + v295.m256i_i32[4]);
                                                ReleasePrimitiveArrayCritical(v293, v173, 2);
                                                v295.m256i_i64[2] = 7;
                                                v295.m256i_i64[0] = (int)(v295.m256i_i16[4] << 8);
                                                v295.m256i_i64[1] = v293;
                                                if ((v295.m256i_i32[4] < v293.length) && (v295.m256i_i32[4] >= 0)) {
                                                    v175 = GetPrimitiveArrayCritical(v293, 0);
                                                    v295.m256i_i32[2] = *(v175 + v295.m256i_i32[4]);
                                                    ReleasePrimitiveArrayCritical(v293, v175, 2);
                                                    v295.m256i_i64[0] = v295.m256i_u8[8];
                                                    v295.m256i_i64[1] = 0xFFFFFFFF;
                                                    *(v295.m256i_u64[1]) = *v295.m256i_i8;
                                                    v295.m256i_i64[0] = v295.m256i_i64[2];
                                                    v295.m256i_i32[2] = 8;
                                                    v177 = new byte[8];
                                                    v295.m256i_i64[1] = v177;
                                                    if (v177 != 0) {
                                                        v178 = 0 + 1;
                                                        while (1) {
                                                            v314 = v313;
                                                            v312 = v312;
                                                            v295.m256i_i64[2] = v177;
                                                            v295.m256i_i32[6] = 0;
                                                            v296 = (int)(SHIBYTE(v295.m256i_i64[1]));
                                                            v191 = jni_558(env);
                                                            if (v295.m256i_i32[6] >= v191) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v295.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v177, v295.m256i_u32[6], 1, v296, String.class);
                                                            v295.m256i_i64[2] = v295.m256i_i64[1];
                                                            v295.m256i_i32[6] = 1;
                                                            v296 = (int)(SBYTE6(v295.m256i_i64[1]));
                                                            v193 = v295.m256i_i64[1].length;
                                                            if (v295.m256i_i32[6] >= v193) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v295.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v295.m256i_i64[1], v295.m256i_u32[6], 1, v296);
                                                            v295.m256i_i64[2] = v295.m256i_i64[1];
                                                            v295.m256i_i32[6] = 2;
                                                            v296 = (int)(SBYTE5(v295.m256i_i64[1]));
                                                            v195 = v295.m256i_i64[1].length;
                                                            if (v295.m256i_i32[6] >= v195) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v295.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v295.m256i_i64[1], v295.m256i_u32[6], 1, v296);
                                                            v295.m256i_i64[2] = v295.m256i_i64[1];
                                                            v295.m256i_i32[6] = 3;
                                                            v197 = (int)(v295.m256i_i64[1] >>> 32);
                                                            v197 = SBYTE4(v295.m256i_i64[1]);
                                                            v198 = v295.m256i_i64[1].length;
                                                            if (v295.m256i_i32[6] >= v198) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v295.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v295.m256i_i64[1], v295.m256i_u32[6], 1, v197);
                                                            v295.m256i_i64[2] = v295.m256i_i64[1];
                                                            v295.m256i_i32[6] = 4;
                                                            v200 = v295.m256i_i64[1] >> 24;
                                                            v200 = SBYTE3(v295.m256i_i64[1]);
                                                            v201 = v295.m256i_i64[1].length;
                                                            if (v295.m256i_i32[6] >= v201) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v295.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v295.m256i_i64[1], v295.m256i_u32[6], 1, v200);
                                                            v295.m256i_i64[2] = v295.m256i_i64[1];
                                                            v295.m256i_i32[6] = 5;
                                                            v203 = v295.m256i_i64[1] >> 16;
                                                            v203 = SBYTE2(v295.m256i_i64[1]);
                                                            v204 = v295.m256i_i64[1].length;
                                                            if (v295.m256i_i32[6] >= v204) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v295.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v295.m256i_i64[1], v295.m256i_u32[6], 1, v203);
                                                            v295.m256i_i64[2] = v295.m256i_i64[1];
                                                            v295.m256i_i32[6] = 6;
                                                            v206 = v295.m256i_i64[1] >> 8;
                                                            v206 = SBYTE1(v295.m256i_i64[1]);
                                                            v207 = v295.m256i_i64[1].length;
                                                            if (v295.m256i_i32[6] >= v207) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v295.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v295.m256i_i64[1], v295.m256i_u32[6], 1, v206);
                                                            v295.m256i_i64[2] = v295.m256i_i64[1];
                                                            v295.m256i_i32[6] = 7;
                                                            v296 = (int)(((int)(v295.m256i_i64[1] >>> 32)) >>> 32);
                                                            v296 = (byte)v295.m256i_i64[1];
                                                            v209 = v295.m256i_i64[1].length;
                                                            if ((v295.m256i_i32[6] >= v209) || (v295.m256i_i32[6] < 0)) {
                                                                // goto LABEL_305;
                                                            }
                                                            NativeSupport.setByteArrayRegion(v295.m256i_i64[1], v295.m256i_u32[6], 1, v296);
                                                            v295.m256i_i64[1] = v293;
                                                            v295.m256i_i64[2] = v295.m256i_i64[1];
                                                            if (Cipher.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.doFinal == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v295.m256i_i64[1] == 0) {
                                                                // goto LABEL_317;
                                                            }
                                                            v295.m256i_i64[1] = v295.m256i_i64[1].doFinal(v295.m256i_u64[2]);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v295.m256i_i32[4] = 0;
                                                            if (v295.m256i_i64[1] == 0) {
                                                                // goto LABEL_317;
                                                            }
                                                            v213 = v295.m256i_i64[1].length;
                                                            if (v295.m256i_i32[4] >= v213) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v295.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v214 = GetPrimitiveArrayCritical(v295.m256i_i64[1], 0);
                                                            v295.m256i_i32[2] = *(v214 + v295.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v295.m256i_i64[1], v214, 2);
                                                            v295.m256i_i64[1] = ((long)v295.m256i_u32[2]) << 56;
                                                            v295.m256i_i64[2] = v295.m256i_i64[1];
                                                            v295.m256i_i32[6] = 1;
                                                            v215 = v295.m256i_i64[1].length;
                                                            if (v295.m256i_i32[6] >= v215) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v295.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v216 = GetPrimitiveArrayCritical(v295.m256i_i64[1], 0);
                                                            v295.m256i_i32[4] = *(v216 + v295.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v295.m256i_i64[1], v216, 2);
                                                            v295.m256i_i64[3] = 2;
                                                            v295.m256i_i64[1] = ((long)v295.m256i_u8[16]) << 48;
                                                            v295.m256i_i64[2] = v295.m256i_i64[1];
                                                            v217 = v295.m256i_i64[1].length;
                                                            if (v295.m256i_i32[6] >= v217) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v295.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v218 = GetPrimitiveArrayCritical(v295.m256i_i64[1], 0);
                                                            v295.m256i_i32[4] = *(v218 + v295.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v295.m256i_i64[1], v218, 2);
                                                            v295.m256i_i64[3] = 3;
                                                            v295.m256i_i64[1] = ((long)v295.m256i_u8[16]) << 40;
                                                            v295.m256i_i64[2] = v295.m256i_i64[1];
                                                            v219 = v295.m256i_i64[1].length;
                                                            if (v295.m256i_i32[6] >= v219) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v295.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v220 = GetPrimitiveArrayCritical(v295.m256i_i64[1], 0);
                                                            v295.m256i_i32[4] = *(v220 + v295.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v295.m256i_i64[1], v220, 2);
                                                            v295.m256i_i64[3] = 4;
                                                            v295.m256i_i64[1] = ((long)v295.m256i_u8[16]) << 32;
                                                            v295.m256i_i64[2] = v295.m256i_i64[1];
                                                            v221 = v295.m256i_i64[1].length;
                                                            if (v295.m256i_i32[6] >= v221) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v295.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v222 = GetPrimitiveArrayCritical(v295.m256i_i64[1], 0);
                                                            v295.m256i_i32[4] = *(v222 + v295.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v295.m256i_i64[1], v222, 2);
                                                            v295.m256i_i64[3] = 5;
                                                            v295.m256i_i64[1] = (int)(v295.m256i_i32[4] << 24);
                                                            v295.m256i_i64[2] = v295.m256i_i64[1];
                                                            v223 = v295.m256i_i64[1].length;
                                                            if (v295.m256i_i32[6] >= v223) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v295.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v224 = GetPrimitiveArrayCritical(v295.m256i_i64[1], 0);
                                                            v295.m256i_i32[4] = *(v224 + v295.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v295.m256i_i64[1], v224, 2);
                                                            v295.m256i_i64[3] = 6;
                                                            v295.m256i_i64[1] = v295.m256i_u8[16] << 16;
                                                            v295.m256i_i64[2] = v295.m256i_i64[1];
                                                            v225 = v295.m256i_i64[1].length;
                                                            if (v295.m256i_i32[6] >= v225) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v295.m256i_i32[6] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v226 = GetPrimitiveArrayCritical(v295.m256i_i64[1], 0);
                                                            v295.m256i_i32[4] = *(v226 + v295.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v295.m256i_i64[1], v226, 2);
                                                            v295.m256i_i64[3] = 7;
                                                            v295.m256i_i64[1] = (int)(v295.m256i_i16[8] << 8);
                                                            v295.m256i_i64[2] = v295.m256i_i64[1];
                                                            v227 = v295.m256i_i64[1].length;
                                                            if ((v295.m256i_i32[6] >= v227) || (v295.m256i_i32[6] < 0)) {
                                                                // goto LABEL_305;
                                                            }
                                                            v228 = GetPrimitiveArrayCritical(v295.m256i_i64[1], 0);
                                                            v295.m256i_i32[4] = *(v228 + v295.m256i_i32[6]);
                                                            ReleasePrimitiveArrayCritical(v295.m256i_i64[1], v228, 2);
                                                            v295.m256i_i64[3] = 255;
                                                            v295.m256i_i64[1] = v295.m256i_u8[16];
                                                            *(v295.m256i_u64[1]) = *v295.m256i_i8;
                                                            v295.m256i_i64[0] = v295.m256i_i64[2];
                                                            if (0 >= 0xFF) {
                                                            } else {
                                                                v233 = 0 + 1;
                                                            }
                                                            if (v295.m256i_i32[2] != 0) {
                                                                if (v138 == 0) {
                                                                    // goto LABEL_317;
                                                                }
                                                                if ((((int)v294) >= v138.length) || (((int)v294) < 0)) {
                                                                    // goto LABEL_305;
                                                                }
                                                                SetLongArrayRegion(v138, (int)v294, 1, v295.m256i_i64[0], Cipher.class);
                                                                v293 = v314;
                                                                v294 = v312;
                                                                if (((int)v314) < ((int)v312)) {
                                                                    if (v233 == 255) {
                                                                    } else {
                                                                        v273 = v233 + 1;
                                                                    }
                                                                    v294 = v314;
                                                                    v277 = v314 + 8;
                                                                    v295.m256i_i32[0] = v314 + 8;
                                                                    // goto LABEL_178;
                                                                    // goto LABEL_4;
                                                                }
                                                                if (((int)(NativeSupport.raw(37076, v318))) != 0) {
                                                                } else {
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    __rdtsc();
                                                                    v245 = NativeSupport.newString(stack);
                                                                    if (String.class == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    if (self.intern == 0) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v318 = v245.intern();
                                                                    if (NativeSupport.hasException()) {
                                                                        // goto LABEL_4;
                                                                    }
                                                                    v247 = NewGlobalRef(v318);
                                                                    v240 = sub_46EF4360ED20(env, 37076, v247);
                                                                }
                                                                v293 = sub_46EF4360F510(env, v240);
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                            } else {
                                                                if (v293 == 0) {
                                                                    // goto LABEL_317;
                                                                }
                                                                if ((((int)v240) >= v293.length) || (((int)v240) < 0)) {
                                                                    // goto LABEL_305;
                                                                }
                                                                SetLongArrayRegion(v138, (int)v240, 1, v295.m256i_i64[0], String.class);
                                                                v293 = v314;
                                                                v294 = v312;
                                                                if (((int)v314) >= ((int)v312)) {
                                                                    hr.d = v138;
                                                                    v286 = new ConcurrentHashMap();
                                                                    if (v286 != 0) {
                                                                        if (v286 == 0) {
                                                                            // goto LABEL_317;
                                                                        }
                                                                        super.<init>();
                                                                        hr.f = v286;
                                                                    }
                                                                    // goto LABEL_4;
                                                                }
                                                                if (v233 == 255) {
                                                                    // goto LABEL_269;
                                                                }
                                                                ++v233;
                                                            }
                                                            // label LABEL_269:
                                                            v313 = 0;
                                                            v312 = v312;
                                                            v294 = v314;
                                                            v186 = v314 + 8;
                                                            v295.m256i_i32[0] = v186;
                                                            if (String.class == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (self.substring == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v140 == 0) {
                                                                // goto LABEL_317;
                                                            }
                                                            v293 = v140.substring(v294);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (((int)(NativeSupport.raw(37078, v317))) != 0) {
                                                            } else {
                                                                __rdtsc();
                                                                __rdtsc();
                                                                __rdtsc();
                                                                v250 = NativeSupport.newString(stack);
                                                                if (self.intern == 0) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v317 = v250.intern();
                                                                if (NativeSupport.hasException()) {
                                                                    // goto LABEL_4;
                                                                }
                                                                v252 = NewGlobalRef(v317);
                                                                v249 = sub_46EF4360ED20(env, 37078, v252);
                                                            }
                                                            if (self.getBytes == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                            if (v293 == 0) {
                                                                // goto LABEL_317;
                                                            }
                                                            v293 = v293.getBytes(v249);
                                                            if (NativeSupport.hasException()) {
                                                                // goto LABEL_4;
                                                            }
                                                            v294 = v178;
                                                            v295.m256i_i64[0] = v293;
                                                            v295.m256i_i32[2] = 0;
                                                            if (v293 == 0) {
                                                                // goto LABEL_317;
                                                            }
                                                            if (v295.m256i_i32[2] >= v293.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v295.m256i_i32[2] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v255 = GetPrimitiveArrayCritical(v293, 0);
                                                            v295.m256i_i32[0] = *(v255 + v295.m256i_i32[2]);
                                                            ReleasePrimitiveArrayCritical(v293, v255, 2);
                                                            v295.m256i_i64[0] = ((long)v295.m256i_u32[0]) << 56;
                                                            v295.m256i_i64[1] = v293;
                                                            v295.m256i_i32[4] = 1;
                                                            if (v295.m256i_i32[4] >= v293.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v295.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v257 = GetPrimitiveArrayCritical(v293, 0);
                                                            v295.m256i_i32[2] = *(v257 + v295.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v293, v257, 2);
                                                            v295.m256i_i64[2] = 2;
                                                            v295.m256i_i64[0] = ((long)v295.m256i_u8[8]) << 48;
                                                            v295.m256i_i64[1] = v293;
                                                            if (v295.m256i_i32[4] >= v293.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v295.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v259 = GetPrimitiveArrayCritical(v293, 0);
                                                            v295.m256i_i32[2] = *(v259 + v295.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v293, v259, 2);
                                                            v295.m256i_i64[2] = 3;
                                                            v295.m256i_i64[0] = ((long)v295.m256i_u8[8]) << 40;
                                                            v295.m256i_i64[1] = v293;
                                                            if (v295.m256i_i32[4] >= v293.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v295.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v261 = GetPrimitiveArrayCritical(v293, 0);
                                                            v295.m256i_i32[2] = *(v261 + v295.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v293, v261, 2);
                                                            v295.m256i_i64[2] = 4;
                                                            v295.m256i_i64[0] = ((long)v295.m256i_u8[8]) << 32;
                                                            v295.m256i_i64[1] = v293;
                                                            if (v295.m256i_i32[4] >= v293.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v295.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v263 = GetPrimitiveArrayCritical(v293, 0);
                                                            v295.m256i_i32[2] = *(v263 + v295.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v293, v263, 2);
                                                            v295.m256i_i64[2] = 5;
                                                            v295.m256i_i64[0] = (int)(v295.m256i_i32[2] << 24);
                                                            v295.m256i_i64[1] = v293;
                                                            if (v295.m256i_i32[4] >= v293.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v295.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v265 = GetPrimitiveArrayCritical(v293, 0);
                                                            v295.m256i_i32[2] = *(v265 + v295.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v293, v265, 2);
                                                            v295.m256i_i64[2] = 6;
                                                            v295.m256i_i64[0] = v295.m256i_u8[8] << 16;
                                                            v295.m256i_i64[1] = v293;
                                                            if (v295.m256i_i32[4] >= v293.length) {
                                                                // goto LABEL_305;
                                                            }
                                                            if (v295.m256i_i32[4] < 0) {
                                                                // goto LABEL_305;
                                                            }
                                                            v267 = GetPrimitiveArrayCritical(v293, 0);
                                                            v295.m256i_i32[2] = *(v267 + v295.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v293, v267, 2);
                                                            v295.m256i_i64[2] = 7;
                                                            v295.m256i_i64[0] = (int)(v295.m256i_i16[4] << 8);
                                                            v295.m256i_i64[1] = v293;
                                                            if ((v295.m256i_i32[4] >= v293.length) || (v295.m256i_i32[4] < 0)) {
                                                                // goto LABEL_305;
                                                            }
                                                            v269 = GetPrimitiveArrayCritical(v293, 0);
                                                            v295.m256i_i32[2] = *(v269 + v295.m256i_i32[4]);
                                                            ReleasePrimitiveArrayCritical(v293, v269, 2);
                                                            *v295.m256i_i8 = v295.m256i_u8[8] | ((int)v295.m256i_u64[0]);
                                                            *(v295.m256i_u64[1]) = *v295.m256i_i8;
                                                            v295.m256i_i64[0] = v295.m256i_i64[2];
                                                            v295.m256i_i32[2] = 8;
                                                            v295.m256i_i64[1] = new byte[8];
                                                            v178 = v178 + 1;
                                                            if (v295.m256i_i64[1] == 0) {
                                                                // goto LABEL_4;
                                                            }
                                                        }
                                                    }
                                                    // goto LABEL_4;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    // goto LABEL_305;
                }
            }
            // label LABEL_317:
            // label LABEL_318:
        }
        // label LABEL_4:
        if (0 != 0) {
            PopLocalFrame(0);
        }
    }

}
