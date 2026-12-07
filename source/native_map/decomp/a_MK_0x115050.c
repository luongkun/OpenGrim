__int64 __fastcall sub_46EF35C05050(
        __int64 a1,
        __int64 *a2,
        __int64 *a3,
        __int64 a4,
        __int64 a5,
        void *a6,
        void *a7,
        __int64 (__fastcall *a8)(),
        void *a9,
        void *a10,
        __int64 (__fastcall *a11)(),
        void *a12,
        void *a13,
        __int64 (__fastcall *a14)(),
        void *a15,
        void *a16,
        __int64 (__fastcall *a17)(),
        void *a18,
        void *a19,
        __int64 (__fastcall *a20)(),
        void *a21,
        void *a22,
        __int64 (__fastcall *a23)(),
        void *a24,
        void *a25,
        __int64 (__fastcall *a26)(),
        void *a27,
        void *a28,
        __int64 (__fastcall *a29)(),
        void *a30,
        void *a31,
        __int64 (__fastcall *a32)(),
        void *a33,
        void *a34,
        __int64 (__fastcall *a35)(),
        void *a36,
        void *a37,
        __int64 (__fastcall *a38)(),
        void *a39,
        void *a40,
        __int64 (__fastcall *a41)(),
        void *a42,
        void *a43,
        __int64 (__fastcall *a44)(),
        void *a45,
        void *a46,
        __int64 (__fastcall *a47)(),
        void *a48,
        void *a49,
        __int64 (__fastcall *a50)(),
        void *a51,
        void *a52,
        __int64 (__fastcall *a53)(),
        void *a54,
        void *a55,
        __int64 (__fastcall *a56)(),
        void *a57,
        void *a58,
        __int64 (__fastcall *a59)(),
        void *a60,
        void *a61,
        __int64 (__fastcall *a62)(),
        void *a63,
        void *a64)
{
  __int64 result; // rax
  __int64 v65; // rsi
  __int64 v66; // [rsp+BC0h] [rbp+28h]

  result = *a3;
  if ( *a3 != 0 )
  {
    v65 = *a2;
    if ( *a2 != 0 )
    {
      v66 = *a3;
      ((void (__fastcall *)(unsigned __int64 *, _QWORD, __int64))unk_46EF43B5F730)(&STACK[0xE88], 0, 2152);
      a6 = &unk_46EF43E2E354;
      a7 = &unk_46EF43E2E713;
      a8 = sub_46EF3C2F0AF0;
      a9 = &unk_46EF43E2E8A2;
      a10 = &unk_46EF43E2E713;
      a11 = sub_46EF3C2F0BF0;
      a12 = &unk_46EF43E2E8A2;
      a13 = &unk_46EF43E2E564;
      a14 = sub_46EF3C2F1740;
      a15 = &unk_46EF43E2E562;
      a16 = &unk_46EF43E2E713;
      a17 = sub_46EF3C2F3F00;
      a18 = &unk_46EF43E2E999;
      a19 = &unk_46EF43E33D42;
      a20 = sub_46EF3C2F4AD0;
      a21 = &unk_46EF43E2E85E;
      a22 = &unk_46EF43E30C20;
      a23 = sub_46EF3C2F50E0;
      a24 = &unk_46EF43E2F2B4;
      a25 = &unk_46EF43E33D4B;
      a26 = sub_46EF3C2F7260;
      a27 = &unk_46EF43E2E1FF;
      a28 = &unk_46EF43E33D42;
      a29 = sub_46EF3C2F8640;
      a30 = &unk_46EF43E2E242;
      a31 = &unk_46EF43E33D60;
      a32 = sub_46EF3C2F8800;
      a33 = &unk_46EF43E2F10D;
      a34 = &unk_46EF43E2F950;
      a35 = sub_46EF3C30D370;
      a36 = &unk_46EF43E2F3F2;
      a37 = &unk_46EF43E33D7B;
      a38 = sub_46EF3C30F390;
      a39 = &unk_46EF43E2E568;
      a40 = &unk_46EF43E33D90;
      a41 = sub_46EF3C313EA0;
      a42 = &unk_46EF43E2E562;
      a43 = &unk_46EF43E33DB1;
      a44 = sub_46EF3C31C290;
      a45 = &unk_46EF43E2F10D;
      a46 = &unk_46EF43E2E570;
      a47 = sub_46EF3C360690;
      a48 = &unk_46EF43E2E781;
      a49 = &unk_46EF43E33DC0;
      a50 = sub_46EF3C370C40;
      a51 = &unk_46EF43E2E58F;
      a52 = &unk_46EF43E2E570;
      a53 = sub_46EF3C371060;
      a54 = &unk_46EF43E2E56E;
      a55 = &unk_46EF43E33DC0;
      a56 = sub_46EF3C381C20;
      a57 = &unk_46EF43E2F09F;
      a58 = &unk_46EF43E2E210;
      a59 = sub_46EF3C38EB80;
      a60 = &unk_46EF43E2E1FF;
      a61 = &unk_46EF43E2E570;
      a62 = sub_46EF3C3A17F0;
      a63 = &unk_46EF43E2F33E;
      a64 = &unk_46EF43E2E570;
      STACK[0xDA0] = (unsigned __int64)sub_46EF3C3A4540;
      STACK[0xDA8] = (unsigned __int64)&unk_46EF43E2F007;
      STACK[0xDB0] = (unsigned __int64)&unk_46EF43E2E570;
      STACK[0xDB8] = (unsigned __int64)sub_46EF3C3B86F0;
      STACK[0xDC0] = (unsigned __int64)&unk_46EF43E2F09F;
      STACK[0xDC8] = (unsigned __int64)&unk_46EF43E2E980;
      STACK[0xDD0] = (unsigned __int64)sub_46EF3C3C5B50;
      STACK[0xDD8] = (unsigned __int64)&unk_46EF43E2E737;
      STACK[0xDE0] = (unsigned __int64)&unk_46EF43E2E570;
      STACK[0xDE8] = (unsigned __int64)sub_46EF3C3C7280;
      STACK[0xDF0] = (unsigned __int64)&unk_46EF43E2E58B;
      STACK[0xDF8] = (unsigned __int64)&unk_46EF43E2E570;
      STACK[0xE00] = (unsigned __int64)sub_46EF3C3CB160;
      STACK[0xE08] = (unsigned __int64)&unk_46EF43E2E999;
      STACK[0xE10] = (unsigned __int64)&unk_46EF43E2E570;
      STACK[0xE18] = (unsigned __int64)sub_46EF3C3F9BE0;
      STACK[0xE20] = (unsigned __int64)&unk_46EF43E2E781;
      STACK[0xE28] = (unsigned __int64)&unk_46EF43E2E570;
      STACK[0xE30] = (unsigned __int64)sub_46EF3C3FCA70;
      STACK[0xE38] = (unsigned __int64)&unk_46EF43E2E58B;
      STACK[0xE40] = (unsigned __int64)&unk_46EF43E33DE0;
      STACK[0xE48] = (unsigned __int64)sub_46EF3C404820;
      STACK[0xE50] = (unsigned __int64)&unk_46EF43E2EDD2;
      STACK[0xE58] = (unsigned __int64)&unk_46EF43E33DC0;
      STACK[0xE60] = (unsigned __int64)sub_46EF3C405770;
      STACK[0xE68] = (unsigned __int64)&unk_46EF43E2F2B4;
      STACK[0xE70] = (unsigned __int64)&unk_46EF43E2E570;
      STACK[0xE78] = (unsigned __int64)sub_46EF3C433EC0;
      STACK[0xE80] = (unsigned __int64)&unk_46EF43E2E85E;
      STACK[0xE88] = (unsigned __int64)&unk_46EF43E2E570;
      STACK[0xE90] = (unsigned __int64)sub_46EF3C436900;
      STACK[0xE98] = (unsigned __int64)&unk_46EF43E2E737;
      STACK[0xEA0] = (unsigned __int64)&unk_46EF43E33DC0;
      STACK[0xEA8] = (unsigned __int64)sub_46EF3C44D4C0;
      STACK[0xEB0] = (unsigned __int64)&unk_46EF43E2E56C;
      STACK[0xEB8] = (unsigned __int64)&unk_46EF43E2E570;
      STACK[0xEC0] = (unsigned __int64)sub_46EF3C470E60;
      STACK[0xEC8] = (unsigned __int64)&unk_46EF43E2EDEE;
      STACK[0xED0] = (unsigned __int64)&unk_46EF43E2E570;
      STACK[0xED8] = (unsigned __int64)sub_46EF3C474BA0;
      STACK[0xEE0] = (unsigned __int64)&unk_46EF43E2EDFF;
      STACK[0xEE8] = (unsigned __int64)&unk_46EF43E2E570;
      STACK[0xEF0] = (unsigned __int64)sub_46EF3C4758E0;
      STACK[0xEF8] = (unsigned __int64)&unk_46EF43E2E587;
      STACK[0xF00] = (unsigned __int64)&unk_46EF43E33DC0;
      STACK[0xF08] = (unsigned __int64)sub_46EF3C479750;
      STACK[0xF10] = (unsigned __int64)&unk_46EF43E2E612;
      STACK[0xF18] = (unsigned __int64)&unk_46EF43E33DC0;
      STACK[0xF20] = (unsigned __int64)sub_46EF3C4AC860;
      STACK[0xF28] = (unsigned __int64)&unk_46EF43E2E612;
      STACK[0xF30] = (unsigned __int64)&unk_46EF43E2E570;
      STACK[0xF38] = (unsigned __int64)sub_46EF3C4B4E70;
      STACK[0xF40] = (unsigned __int64)&unk_46EF43E33DFC;
      STACK[0xF48] = (unsigned __int64)&unk_46EF43E2E570;
      STACK[0xF50] = (unsigned __int64)sub_46EF3C4C14A0;
      STACK[0xF58] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0xF60] = (unsigned __int64)&unk_46EF43E2E570;
      STACK[0xF68] = (unsigned __int64)sub_46EF3C4C47C0;
      STACK[0xF70] = (unsigned __int64)&unk_46EF43E2E58F;
      STACK[0xF78] = (unsigned __int64)&unk_46EF43E2F950;
      STACK[0xF80] = (unsigned __int64)sub_46EF3C4CC000;
      STACK[0xF88] = (unsigned __int64)&unk_46EF43E2E58F;
      STACK[0xF90] = (unsigned __int64)&unk_46EF43E33DC0;
      STACK[0xF98] = (unsigned __int64)sub_46EF3C4CDED0;
      STACK[0xFA0] = (unsigned __int64)&unk_46EF43E2E75B;
      STACK[0xFA8] = (unsigned __int64)&unk_46EF43E2E570;
      STACK[0xFB0] = (unsigned __int64)sub_46EF3C4D64E0;
      STACK[0xFB8] = (unsigned __int64)&unk_46EF43E2F4EC;
      STACK[0xFC0] = (unsigned __int64)&unk_46EF43E2F950;
      STACK[0xFC8] = (unsigned __int64)sub_46EF3C4E1060;
      STACK[0xFD0] = (unsigned __int64)&unk_46EF43E2E2C0;
      STACK[0xFD8] = (unsigned __int64)&unk_46EF43E2E570;
      STACK[0xFE0] = (unsigned __int64)sub_46EF3C4FFAC0;
      STACK[0xFE8] = (unsigned __int64)&unk_46EF43E2E8A2;
      STACK[0xFF0] = (unsigned __int64)&unk_46EF43E2E570;
      STACK[0xFF8] = (unsigned __int64)sub_46EF3C50EF00;
      STACK[0x1000] = (unsigned __int64)&unk_46EF43E2E354;
      STACK[0x1008] = (unsigned __int64)&unk_46EF43E2E570;
      STACK[0x1010] = (unsigned __int64)sub_46EF3C51DC90;
      STACK[0x1018] = (unsigned __int64)&unk_46EF43E2E56A;
      STACK[0x1020] = (unsigned __int64)&unk_46EF43E2E570;
      STACK[0x1028] = (unsigned __int64)sub_46EF3C5245B0;
      STACK[0x1030] = (unsigned __int64)&unk_46EF43E2F33E;
      STACK[0x1038] = (unsigned __int64)&unk_46EF43E30C20;
      STACK[0x1040] = (unsigned __int64)sub_46EF3C52FAB0;
      STACK[0x1048] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x1050] = (unsigned __int64)&unk_46EF43E2E570;
      STACK[0x1058] = (unsigned __int64)sub_46EF3C535250;
      STACK[0x1060] = (unsigned __int64)&unk_46EF43E2EDE8;
      STACK[0x1068] = (unsigned __int64)&unk_46EF43E2E570;
      STACK[0x1070] = (unsigned __int64)sub_46EF3C5407A0;
      STACK[0x1078] = (unsigned __int64)&unk_46EF43E2F3A1;
      STACK[0x1080] = (unsigned __int64)&unk_46EF43E2E570;
      STACK[0x1088] = (unsigned __int64)sub_46EF3C546320;
      STACK[0x1090] = (unsigned __int64)&unk_46EF43E2E711;
      STACK[0x1098] = (unsigned __int64)&unk_46EF43E2E570;
      STACK[0x10A0] = (unsigned __int64)sub_46EF3C573370;
      STACK[0x10A8] = (unsigned __int64)&unk_46EF43E2F342;
      STACK[0x10B0] = (unsigned __int64)&unk_46EF43E2E570;
      STACK[0x10B8] = (unsigned __int64)sub_46EF3C576DB0;
      STACK[0x10C0] = (unsigned __int64)&unk_46EF43E2E58F;
      STACK[0x10C8] = (unsigned __int64)&unk_46EF43E2E210;
      STACK[0x10D0] = (unsigned __int64)sub_46EF3C59F610;
      STACK[0x10D8] = (unsigned __int64)&unk_46EF43E2F340;
      STACK[0x10E0] = (unsigned __int64)&unk_46EF43E2E570;
      STACK[0x10E8] = (unsigned __int64)sub_46EF3C5AFD00;
      STACK[0x10F0] = (unsigned __int64)&unk_46EF43E2EDD2;
      STACK[0x10F8] = (unsigned __int64)&unk_46EF43E2E570;
      STACK[0x1100] = (unsigned __int64)sub_46EF3C5B6BC0;
      STACK[0x1108] = (unsigned __int64)&unk_46EF43E2E56A;
      STACK[0x1110] = (unsigned __int64)&unk_46EF43E2E980;
      STACK[0x1118] = (unsigned __int64)sub_46EF3C5C83F0;
      STACK[0x1120] = (unsigned __int64)&unk_46EF43E2E64C;
      STACK[0x1128] = (unsigned __int64)&unk_46EF43E2FA20;
      STACK[0x1130] = (unsigned __int64)sub_46EF3C5CCE90;
      STACK[0x1138] = (unsigned __int64)&unk_46EF43E2F33C;
      STACK[0x1140] = (unsigned __int64)&unk_46EF43E2E570;
      STACK[0x1148] = (unsigned __int64)sub_46EF3C5CEF20;
      STACK[0x1150] = (unsigned __int64)&unk_46EF43E2EDEC;
      STACK[0x1158] = (unsigned __int64)&unk_46EF43E2E570;
      STACK[0x1160] = (unsigned __int64)sub_46EF3C5D49A0;
      STACK[0x1168] = (unsigned __int64)&unk_46EF43E2EFFB;
      STACK[0x1170] = (unsigned __int64)&unk_46EF43E2E570;
      STACK[0x1178] = (unsigned __int64)sub_46EF3C626790;
      STACK[0x1180] = (unsigned __int64)&unk_46EF43E2E58D;
      STACK[0x1188] = (unsigned __int64)&unk_46EF43E2E570;
      STACK[0x1190] = (unsigned __int64)sub_46EF3C633690;
      STACK[0x1198] = (unsigned __int64)&unk_46EF43E2F09F;
      STACK[0x11A0] = (unsigned __int64)&unk_46EF43E2E570;
      STACK[0x11A8] = (unsigned __int64)sub_46EF3C643420;
      STACK[0x11B0] = (unsigned __int64)&unk_46EF43E2EDEE;
      STACK[0x11B8] = (unsigned __int64)&unk_46EF43E33DC0;
      STACK[0x11C0] = (unsigned __int64)sub_46EF3C65B540;
      STACK[0x11C8] = (unsigned __int64)&unk_46EF43E2E85E;
      STACK[0x11D0] = (unsigned __int64)&unk_46EF43E2F950;
      STACK[0x11D8] = (unsigned __int64)sub_46EF3C6601D0;
      STACK[0x11E0] = (unsigned __int64)&unk_46EF43E2E587;
      STACK[0x11E8] = (unsigned __int64)&unk_46EF43E30C20;
      STACK[0x11F0] = (unsigned __int64)sub_46EF3C66D040;
      STACK[0x11F8] = (unsigned __int64)&unk_46EF43E2EDEA;
      STACK[0x1200] = (unsigned __int64)&unk_46EF43E33DC0;
      STACK[0x1208] = (unsigned __int64)sub_46EF3C670380;
      STACK[0x1210] = (unsigned __int64)&unk_46EF43E2EDEA;
      STACK[0x1218] = (unsigned __int64)&unk_46EF43E2E570;
      STACK[0x1220] = (unsigned __int64)sub_46EF3C67C430;
      STACK[0x1228] = (unsigned __int64)&unk_46EF43E2F33C;
      STACK[0x1230] = (unsigned __int64)&unk_46EF43E33DC0;
      STACK[0x1238] = (unsigned __int64)sub_46EF3C681440;
      STACK[0x1240] = (unsigned __int64)&unk_46EF43E2E719;
      STACK[0x1248] = (unsigned __int64)&unk_46EF43E33DC0;
      STACK[0x1250] = (unsigned __int64)sub_46EF3C68A9D0;
      STACK[0x1258] = (unsigned __int64)&unk_46EF43E2F340;
      STACK[0x1260] = (unsigned __int64)&unk_46EF43E33DC0;
      STACK[0x1268] = (unsigned __int64)sub_46EF3C68AE40;
      STACK[0x1270] = (unsigned __int64)&unk_46EF43E2E719;
      STACK[0x1278] = (unsigned __int64)&unk_46EF43E2E570;
      STACK[0x1280] = (unsigned __int64)sub_46EF3C693EF0;
      STACK[0x1288] = (unsigned __int64)&unk_46EF43E2EFFB;
      STACK[0x1290] = (unsigned __int64)&unk_46EF43E2F950;
      STACK[0x1298] = (unsigned __int64)sub_46EF3C698EF0;
      STACK[0x12A0] = (unsigned __int64)&unk_46EF43E2E56E;
      STACK[0x12A8] = (unsigned __int64)&unk_46EF43E2E570;
      STACK[0x12B0] = (unsigned __int64)sub_46EF3C69C260;
      STACK[0x12B8] = (unsigned __int64)&unk_46EF43E2E6CD;
      STACK[0x12C0] = (unsigned __int64)&unk_46EF43E2E570;
      STACK[0x12C8] = (unsigned __int64)sub_46EF3C6A7F90;
      STACK[0x12D0] = (unsigned __int64)&unk_46EF43E2F3A1;
      STACK[0x12D8] = (unsigned __int64)&unk_46EF43E2F950;
      STACK[0x12E0] = (unsigned __int64)sub_46EF3C6ABE50;
      STACK[0x12E8] = (unsigned __int64)&unk_46EF43E2F3A1;
      STACK[0x12F0] = (unsigned __int64)&unk_46EF43E33DC0;
      STACK[0x12F8] = (unsigned __int64)sub_46EF3C6B0320;
      STACK[0x1300] = (unsigned __int64)&unk_46EF43E2E8F7;
      STACK[0x1308] = (unsigned __int64)&unk_46EF43E2E570;
      STACK[0x1310] = (unsigned __int64)sub_46EF3C714DA0;
      STACK[0x1318] = (unsigned __int64)&unk_46EF43E2EDE8;
      STACK[0x1320] = (unsigned __int64)&unk_46EF43E2FA20;
      STACK[0x1328] = (unsigned __int64)sub_46EF3C7199B0;
      STACK[0x1330] = (unsigned __int64)&unk_46EF43E2E587;
      STACK[0x1338] = (unsigned __int64)&unk_46EF43E2E570;
      STACK[0x1340] = (unsigned __int64)sub_46EF3C720DA0;
      STACK[0x1348] = (unsigned __int64)&unk_46EF43E2E568;
      STACK[0x1350] = (unsigned __int64)&unk_46EF43E2E570;
      STACK[0x1358] = (unsigned __int64)sub_46EF3C7C18C0;
      STACK[0x1360] = (unsigned __int64)&unk_46EF43E2E64C;
      STACK[0x1368] = (unsigned __int64)&unk_46EF43E2E570;
      STACK[0x1370] = (unsigned __int64)sub_46EF3C719CA0;
      STACK[0x1378] = (unsigned __int64)&unk_46EF43E2F10D;
      STACK[0x1380] = (unsigned __int64)&unk_46EF43E33DC0;
      STACK[0x1388] = (unsigned __int64)sub_46EF3C736B90;
      STACK[0x1390] = (unsigned __int64)&unk_46EF43E2E997;
      STACK[0x1398] = (unsigned __int64)&unk_46EF43E2E570;
      STACK[0x13A0] = (unsigned __int64)sub_46EF3C746660;
      STACK[0x13A8] = (unsigned __int64)&unk_46EF43E2E81E;
      STACK[0x13B0] = (unsigned __int64)&unk_46EF43E2E570;
      STACK[0x13B8] = (unsigned __int64)sub_46EF3C7565E0;
      STACK[0x13C0] = (unsigned __int64)&unk_46EF43E2F3F2;
      STACK[0x13C8] = (unsigned __int64)&unk_46EF43E2E570;
      STACK[0x13D0] = (unsigned __int64)sub_46EF3C76EA90;
      STACK[0x13D8] = (unsigned __int64)&unk_46EF43E2F33E;
      STACK[0x13E0] = (unsigned __int64)&unk_46EF43E33DC0;
      STACK[0x13E8] = (unsigned __int64)sub_46EF3C779290;
      STACK[0x13F0] = (unsigned __int64)&unk_46EF43E2E562;
      STACK[0x13F8] = (unsigned __int64)&unk_46EF43E2E570;
      STACK[0x1400] = (unsigned __int64)sub_46EF3C7B4A60;
      STACK[0x1408] = (unsigned __int64)&unk_46EF43E2E64C;
      STACK[0x1410] = (unsigned __int64)&unk_46EF43E33DC0;
      STACK[0x1418] = (unsigned __int64)sub_46EF3C7BAB50;
      STACK[0x1420] = (unsigned __int64)&unk_46EF43E2E978;
      STACK[0x1428] = (unsigned __int64)&unk_46EF43E33DC0;
      STACK[0x1430] = (unsigned __int64)sub_46EF3C7C5F40;
      STACK[0x1438] = (unsigned __int64)&unk_46EF43E2E612;
      STACK[0x1440] = (unsigned __int64)&unk_46EF43E2F950;
      STACK[0x1448] = (unsigned __int64)sub_46EF3C7D4080;
      STACK[0x1450] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x1458] = (unsigned __int64)&unk_46EF43E30C20;
      STACK[0x1460] = (unsigned __int64)sub_46EF3C7D7B50;
      STACK[0x1468] = (unsigned __int64)&unk_46EF43E2E562;
      STACK[0x1470] = (unsigned __int64)&unk_46EF43E33DC0;
      STACK[0x1478] = (unsigned __int64)sub_46EF3C7E2D60;
      STACK[0x1480] = (unsigned __int64)&unk_46EF43E2E56A;
      STACK[0x1488] = (unsigned __int64)&unk_46EF43E30C20;
      STACK[0x1490] = (unsigned __int64)sub_46EF3C7E46A0;
      STACK[0x1498] = (unsigned __int64)&unk_46EF43E2F09F;
      STACK[0x14A0] = (unsigned __int64)&unk_46EF43E30C20;
      STACK[0x14A8] = (unsigned __int64)sub_46EF3C7EF990;
      STACK[0x14B0] = (unsigned __int64)&unk_46EF43E2E56E;
      STACK[0x14B8] = (unsigned __int64)&unk_46EF43E30C20;
      STACK[0x14C0] = (unsigned __int64)sub_46EF3C8102B0;
      STACK[0x14C8] = (unsigned __int64)&unk_46EF43E2E978;
      STACK[0x14D0] = (unsigned __int64)&unk_46EF43E2E570;
      STACK[0x14D8] = (unsigned __int64)sub_46EF3C827F90;
      STACK[0x14E0] = (unsigned __int64)&unk_46EF43E2F4EC;
      STACK[0x14E8] = (unsigned __int64)&unk_46EF43E2E570;
      STACK[0x14F0] = (unsigned __int64)sub_46EF3C82D9B0;
      STACK[0x14F8] = (unsigned __int64)&unk_46EF43E33DFF;
      STACK[0x1500] = (unsigned __int64)&unk_46EF43E2E570;
      STACK[0x1508] = (unsigned __int64)sub_46EF3C832060;
      STACK[0x1510] = (unsigned __int64)&unk_46EF43E2E58B;
      STACK[0x1518] = (unsigned __int64)&unk_46EF43E33DC0;
      STACK[0x1520] = (unsigned __int64)sub_46EF3C840E40;
      STACK[0x1528] = (unsigned __int64)&unk_46EF43E33E02;
      STACK[0x1530] = (unsigned __int64)&unk_46EF43E2E570;
      STACK[0x1538] = (unsigned __int64)sub_46EF3C841230;
      STACK[0x1540] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x1548] = (unsigned __int64)&unk_46EF43E31A30;
      STACK[0x1550] = (unsigned __int64)&unk_46EF3C843C60;
      STACK[0x1558] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x1560] = (unsigned __int64)&unk_46EF43E2E591;
      STACK[0x1568] = (unsigned __int64)sub_46EF3C843C70;
      STACK[0x1570] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x1578] = (unsigned __int64)&unk_46EF43E2E597;
      STACK[0x1580] = (unsigned __int64)sub_46EF3C845F50;
      STACK[0x1588] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x1590] = (unsigned __int64)&unk_46EF43E2E5A0;
      STACK[0x1598] = (unsigned __int64)sub_46EF3C846050;
      STACK[0x15A0] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x15A8] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0x15B0] = (unsigned __int64)sub_46EF3C846C50;
      STACK[0x15B8] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x15C0] = (unsigned __int64)&unk_46EF43E2E238;
      STACK[0x15C8] = (unsigned __int64)sub_46EF3C847EC0;
      STACK[0x15D0] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x15D8] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0x15E0] = (unsigned __int64)sub_46EF3C848D80;
      STACK[0x15E8] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x15F0] = (unsigned __int64)&unk_46EF43E2E250;
      STACK[0x15F8] = (unsigned __int64)sub_46EF3C8588B0;
      STACK[0x1600] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x1608] = (unsigned __int64)&unk_46EF43E2E270;
      STACK[0x1610] = (unsigned __int64)sub_46EF3C859090;
      STACK[0x1618] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x1620] = (unsigned __int64)&unk_46EF43E2E270;
      STACK[0x1628] = (unsigned __int64)sub_46EF3C859510;
      STACK[0x1630] = (unsigned __int64)&unk_46EF43E2E2C0;
      STACK[0x1638] = (unsigned __int64)&unk_46EF43E2E2D0;
      STACK[0x1640] = (unsigned __int64)sub_46EF3C8598F0;
      STACK[0x1648] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x1650] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0x1658] = (unsigned __int64)sub_46EF3C85B8D0;
      STACK[0x1660] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x1668] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0x1670] = (unsigned __int64)sub_46EF3C85C050;
      STACK[0x1678] = (unsigned __int64)&unk_46EF43E2E354;
      STACK[0x1680] = (unsigned __int64)&unk_46EF43E2E360;
      STACK[0x1688] = (unsigned __int64)sub_46EF3C85C4B0;
      STACK[0x1690] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x1698] = (unsigned __int64)&unk_46EF43E2E380;
      STACK[0x16A0] = (unsigned __int64)sub_46EF3C85F9D0;
      STACK[0x16A8] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x16B0] = (unsigned __int64)&unk_46EF43E2E420;
      STACK[0x16B8] = (unsigned __int64)sub_46EF3C8617F0;
      STACK[0x16C0] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x16C8] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0x16D0] = (unsigned __int64)sub_46EF3C861E70;
      STACK[0x16D8] = (unsigned __int64)&unk_46EF43E33E10;
      STACK[0x16E0] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0x16E8] = (unsigned __int64)sub_46EF3C863020;
      result = (*(__int64 (__fastcall **)(__int64, __int64, void **, __int64))(*(_QWORD *)v65 + 1720LL))(
                 v65,
                 v66,
                 &a6,
                 119);
      if ( (int)result < 0 )
      {
        result = (*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v65 + 1824LL))(v65);
        if ( (_BYTE)result != 0 )
          return (*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v65 + 128LL))(v65);
      }
    }
  }
  return result;
}
