void __fastcall sub_46EF35C5C6E0(
        __int64 a1,
        __int64 *a2,
        __int64 *a3,
        __int64 a4,
        void *a5,
        __int64 (__fastcall *a6)(),
        void *a7,
        void *a8,
        __int64 (__fastcall *a9)(),
        void *a10,
        void *a11,
        __int64 (__fastcall *a12)(),
        void *a13,
        void *a14,
        __int64 (__fastcall *a15)(),
        void *a16,
        void *a17,
        void *a18,
        void *a19,
        void *a20,
        __int64 (__fastcall *a21)(),
        void *a22,
        void *a23,
        __int64 (__fastcall *a24)(),
        void *a25,
        void *a26,
        __int64 (__fastcall *a27)(),
        void *a28,
        void *a29,
        __int64 (__fastcall *a30)(),
        void *a31,
        void *a32,
        __int64 (__fastcall *a33)(),
        void *a34,
        void *a35,
        __int64 (__fastcall *a36)(),
        void *a37,
        void *a38,
        __int64 (__fastcall *a39)(),
        void *a40,
        void *a41,
        __int64 (__fastcall *a42)(),
        void *a43,
        void *a44,
        __int64 (__fastcall *a45)(),
        void *a46,
        void *a47,
        __int64 (__fastcall *a48)(),
        void *a49,
        void *a50,
        __int64 (__fastcall *a51)(),
        void *a52,
        void *a53,
        __int64 (__fastcall *a54)(),
        void *a55,
        void *a56,
        __int64 (__fastcall *a57)(),
        void *a58,
        void *a59,
        __int64 (__fastcall *a60)(),
        void *a61,
        void *a62,
        __int64 (__fastcall *a63)(),
        void *a64)
{
  __int64 v64; // rdi
  __int64 v65; // rsi
  void *v66; // [rsp+5A8h] [rbp+20h] BYREF

  v64 = *a3;
  if ( *a3 != 0 )
  {
    v65 = *a2;
    if ( *a2 != 0 )
    {
      ((void (__fastcall *)(unsigned __int64 *, _QWORD, __int64))unk_46EF43B5F730)(&STACK[0x868], 0, 616);
      v66 = &unk_46EF43E2E8A2;
      a5 = &unk_46EF43E3CD17;
      a6 = sub_46EF3A09A6F0;
      a7 = &unk_46EF43E2E58D;
      a8 = &unk_46EF43E2E564;
      a9 = sub_46EF3A09AFF0;
      a10 = &unk_46EF43E2E719;
      a11 = &unk_46EF43E2E564;
      a12 = sub_46EF3A09BAC0;
      a13 = &unk_46EF43E2E8F7;
      a14 = &unk_46EF43E2E564;
      a15 = sub_46EF3A09BD20;
      a16 = &unk_46EF43E2E6CD;
      a17 = &unk_46EF43E2E564;
      a18 = &unk_46EF3A09D360;
      a19 = &unk_46EF43E2E978;
      a20 = &unk_46EF43E34DC2;
      a21 = sub_46EF3A09D370;
      a22 = &unk_46EF43E2E8F7;
      a23 = &unk_46EF43E2EFFD;
      a24 = sub_46EF3A09FFD0;
      a25 = &unk_46EF43E2F344;
      a26 = &unk_46EF43E3F7E2;
      a27 = sub_46EF3A0A4C10;
      a28 = &unk_46EF43E2E997;
      a29 = &unk_46EF43E3F7E2;
      a30 = sub_46EF3A0B62B0;
      a31 = &unk_46EF43E2F340;
      a32 = &unk_46EF43E3F7EC;
      a33 = sub_46EF3A0BB450;
      a34 = &unk_46EF43E2E58D;
      a35 = &unk_46EF43E2F350;
      a36 = sub_46EF3A0C0EC0;
      a37 = &unk_46EF43E2F007;
      a38 = &unk_46EF43E2E570;
      a39 = sub_46EF3A0C3900;
      a40 = &unk_46EF43E2E354;
      a41 = &unk_46EF43E3F7F6;
      a42 = sub_46EF3A0CA1A0;
      a43 = &unk_46EF43E2F33C;
      a44 = &unk_46EF43E3F7FD;
      a45 = sub_46EF3A0CDE70;
      a46 = &unk_46EF43E2EDD2;
      a47 = &unk_46EF43E2E570;
      a48 = sub_46EF3A0D1880;
      a49 = &unk_46EF43E2F007;
      a50 = &unk_46EF43E34010;
      a51 = sub_46EF3A0DD800;
      a52 = &unk_46EF43E2EFFB;
      a53 = &unk_46EF43E346F7;
      a54 = sub_46EF3A0DED10;
      a55 = &unk_46EF43E2F33C;
      a56 = &unk_46EF43E3E576;
      a57 = sub_46EF3A0DEE10;
      a58 = &unk_46EF43E2E56A;
      a59 = &unk_46EF43E3E576;
      a60 = sub_46EF3A0DEF10;
      a61 = &unk_46EF43E2E85E;
      a62 = &unk_46EF43E3E576;
      a63 = sub_46EF3A0DF010;
      a64 = &unk_46EF43E2F3F2;
      STACK[0x790] = (unsigned __int64)&unk_46EF43E3F52D;
      STACK[0x798] = (unsigned __int64)sub_46EF3A0DF110;
      STACK[0x7A0] = (unsigned __int64)&unk_46EF43E2E717;
      STACK[0x7A8] = (unsigned __int64)&unk_46EF43E3799B;
      STACK[0x7B0] = (unsigned __int64)sub_46EF3A0DF210;
      STACK[0x7B8] = (unsigned __int64)&unk_46EF43E2E999;
      STACK[0x7C0] = (unsigned __int64)&unk_46EF43E3F52D;
      STACK[0x7C8] = (unsigned __int64)sub_46EF3A0DF310;
      STACK[0x7D0] = (unsigned __int64)&unk_46EF43E2EDEC;
      STACK[0x7D8] = (unsigned __int64)&unk_46EF43E3E947;
      STACK[0x7E0] = (unsigned __int64)sub_46EF3A0DF410;
      STACK[0x7E8] = (unsigned __int64)&unk_46EF43E2E1FF;
      STACK[0x7F0] = (unsigned __int64)&unk_46EF43E3E950;
      STACK[0x7F8] = (unsigned __int64)sub_46EF3A0DF510;
      STACK[0x800] = (unsigned __int64)&unk_46EF43E2F340;
      STACK[0x808] = (unsigned __int64)&unk_46EF43E3E950;
      STACK[0x810] = (unsigned __int64)sub_46EF3A0DF610;
      STACK[0x818] = (unsigned __int64)&unk_46EF43E2E58F;
      STACK[0x820] = (unsigned __int64)&unk_46EF43E346F7;
      STACK[0x828] = (unsigned __int64)sub_46EF3A0DF710;
      STACK[0x830] = (unsigned __int64)&unk_46EF43E2F3F2;
      STACK[0x838] = (unsigned __int64)&unk_46EF43E3E576;
      STACK[0x840] = (unsigned __int64)sub_46EF3A0DF810;
      STACK[0x848] = (unsigned __int64)&unk_46EF43E2E8F7;
      STACK[0x850] = (unsigned __int64)&unk_46EF43E3E576;
      STACK[0x858] = (unsigned __int64)sub_46EF3A0DF910;
      STACK[0x860] = (unsigned __int64)&unk_46EF43E2E85E;
      STACK[0x868] = (unsigned __int64)&unk_46EF43E37D4C;
      STACK[0x870] = (unsigned __int64)sub_46EF3A0DFA10;
      STACK[0x878] = (unsigned __int64)&unk_46EF43E2E589;
      STACK[0x880] = (unsigned __int64)&unk_46EF43E3F810;
      STACK[0x888] = (unsigned __int64)sub_46EF3A0DFB10;
      STACK[0x890] = (unsigned __int64)&unk_46EF43E2EFFB;
      STACK[0x898] = (unsigned __int64)&unk_46EF43E3F810;
      STACK[0x8A0] = (unsigned __int64)sub_46EF3A0DFC10;
      STACK[0x8A8] = (unsigned __int64)&unk_46EF43E2E711;
      STACK[0x8B0] = (unsigned __int64)&unk_46EF43E3F840;
      STACK[0x8B8] = (unsigned __int64)sub_46EF3A0DFD10;
      STACK[0x8C0] = (unsigned __int64)&unk_46EF43E3F00D;
      STACK[0x8C8] = (unsigned __int64)&unk_46EF43E3EA80;
      STACK[0x8D0] = (unsigned __int64)sub_46EF3A0DFE10;
      STACK[0x8D8] = (unsigned __int64)&unk_46EF43E3EA69;
      STACK[0x8E0] = (unsigned __int64)&unk_46EF43E3F860;
      STACK[0x8E8] = (unsigned __int64)sub_46EF3A0E2F20;
      STACK[0x8F0] = (unsigned __int64)&unk_46EF43E311B1;
      STACK[0x8F8] = (unsigned __int64)&unk_46EF43E3F87C;
      STACK[0x900] = (unsigned __int64)sub_46EF3A0E5BA0;
      STACK[0x908] = (unsigned __int64)&unk_46EF43E2F7E8;
      STACK[0x910] = (unsigned __int64)&unk_46EF43E3F887;
      STACK[0x918] = (unsigned __int64)sub_46EF3A0FAC90;
      STACK[0x920] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x928] = (unsigned __int64)&unk_46EF43E2E229;
      STACK[0x930] = (unsigned __int64)&unk_46EF3A0FCA10;
      STACK[0x938] = (unsigned __int64)&unk_46EF43E2E2C0;
      STACK[0x940] = (unsigned __int64)&unk_46EF43E2E591;
      STACK[0x948] = (unsigned __int64)sub_46EF3A0FCA20;
      STACK[0x950] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x958] = (unsigned __int64)&unk_46EF43E2E597;
      STACK[0x960] = (unsigned __int64)sub_46EF3A0FED00;
      STACK[0x968] = (unsigned __int64)&unk_46EF43E2E2C0;
      STACK[0x970] = (unsigned __int64)&unk_46EF43E2E5A0;
      STACK[0x978] = (unsigned __int64)sub_46EF3A0FEE00;
      STACK[0x980] = (unsigned __int64)&unk_46EF43E2E2C0;
      STACK[0x988] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0x990] = (unsigned __int64)sub_46EF3A0FFA00;
      STACK[0x998] = (unsigned __int64)&unk_46EF43E2E999;
      STACK[0x9A0] = (unsigned __int64)&unk_46EF43E2E238;
      STACK[0x9A8] = (unsigned __int64)sub_46EF3A100C70;
      STACK[0x9B0] = (unsigned __int64)&unk_46EF43E2E568;
      STACK[0x9B8] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0x9C0] = (unsigned __int64)sub_46EF3A101B30;
      STACK[0x9C8] = (unsigned __int64)&unk_46EF43E2F33C;
      STACK[0x9D0] = (unsigned __int64)&unk_46EF43E2E250;
      STACK[0x9D8] = (unsigned __int64)sub_46EF3A112DD0;
      STACK[0x9E0] = (unsigned __int64)&unk_46EF43E2E562;
      STACK[0x9E8] = (unsigned __int64)&unk_46EF43E2E270;
      STACK[0x9F0] = (unsigned __int64)sub_46EF3A1135B0;
      STACK[0x9F8] = (unsigned __int64)&unk_46EF43E2E56A;
      STACK[0xA00] = (unsigned __int64)&unk_46EF43E2E270;
      STACK[0xA08] = (unsigned __int64)sub_46EF3A113A30;
      STACK[0xA10] = (unsigned __int64)&unk_46EF43E2E997;
      STACK[0xA18] = (unsigned __int64)&unk_46EF43E2E2D0;
      STACK[0xA20] = (unsigned __int64)sub_46EF3A113E10;
      STACK[0xA28] = (unsigned __int64)&unk_46EF43E2E562;
      STACK[0xA30] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0xA38] = (unsigned __int64)sub_46EF3A115DF0;
      STACK[0xA40] = (unsigned __int64)&unk_46EF43E2E56A;
      STACK[0xA48] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0xA50] = (unsigned __int64)sub_46EF3A116570;
      STACK[0xA58] = (unsigned __int64)&unk_46EF43E2F007;
      STACK[0xA60] = (unsigned __int64)&unk_46EF43E2E360;
      STACK[0xA68] = (unsigned __int64)sub_46EF3A1169D0;
      STACK[0xA70] = (unsigned __int64)&unk_46EF43E2E354;
      STACK[0xA78] = (unsigned __int64)&unk_46EF43E2E380;
      STACK[0xA80] = (unsigned __int64)sub_46EF3A119EF0;
      STACK[0xA88] = (unsigned __int64)&unk_46EF43E2E354;
      STACK[0xA90] = (unsigned __int64)&unk_46EF43E2E420;
      STACK[0xA98] = (unsigned __int64)sub_46EF3A11BD00;
      STACK[0xAA0] = (unsigned __int64)&unk_46EF43E2E612;
      STACK[0xAA8] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0xAB0] = (unsigned __int64)sub_46EF3A11C380;
      STACK[0xAB8] = (unsigned __int64)&unk_46EF43E3F8A0;
      STACK[0xAC0] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0xAC8] = (unsigned __int64)sub_46EF3A11D530;
      if ( (*(int (__fastcall **)(__int64, __int64, void **, __int64))(*(_QWORD *)v65 + 1720LL))(v65, v64, &v66, 55) < 0
        && (*(unsigned __int8 (__fastcall **)(__int64))(*(_QWORD *)v65 + 1824LL))(v65) != 0 )
      {
        (*(void (__fastcall **)(__int64))(*(_QWORD *)v65 + 128LL))(v65);
      }
    }
  }
}
