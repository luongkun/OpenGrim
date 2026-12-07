void __fastcall sub_46EF35C97840(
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
        __int64 (__fastcall *a18)(),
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
  void *v66; // [rsp+598h] [rbp+20h] BYREF

  v64 = *a3;
  if ( *a3 != 0 )
  {
    v65 = *a2;
    if ( *a2 != 0 )
    {
      ((void (__fastcall *)(unsigned __int64 *, _QWORD, __int64))unk_46EF43B5F730)(&STACK[0x858], 0, 640);
      v66 = &unk_46EF43E2E711;
      a5 = &unk_46EF43E2E23E;
      a6 = sub_46EF40767330;
      a7 = &unk_46EF43E2F4EC;
      a8 = &unk_46EF43E2E23E;
      a9 = sub_46EF40775C80;
      a10 = &unk_46EF43E2E6CD;
      a11 = &unk_46EF43E2E570;
      a12 = sub_46EF407767C0;
      a13 = &unk_46EF43E2F3F2;
      a14 = &unk_46EF43E2E210;
      a15 = sub_46EF407818F0;
      a16 = &unk_46EF43E2EDE8;
      a17 = &unk_46EF43E2E980;
      a18 = sub_46EF40798010;
      a19 = &unk_46EF43E2EDD2;
      a20 = &unk_46EF43E2E210;
      a21 = sub_46EF40799100;
      a22 = &unk_46EF43E2EFFB;
      a23 = &unk_46EF43E305D2;
      a24 = sub_46EF407ACF10;
      a25 = &unk_46EF43E2E354;
      a26 = &unk_46EF43E46310;
      a27 = sub_46EF407B0430;
      a28 = &unk_46EF43E2EDD2;
      a29 = &unk_46EF43E46330;
      a30 = sub_46EF407B3F30;
      a31 = &unk_46EF43E2E354;
      a32 = &unk_46EF43E46350;
      a33 = sub_46EF407B5510;
      a34 = &unk_46EF43E2F4EC;
      a35 = &unk_46EF43E2E210;
      a36 = sub_46EF407BBB50;
      a37 = &unk_46EF43E2E6CD;
      a38 = &unk_46EF43E2E210;
      a39 = sub_46EF407BF5F0;
      a40 = &unk_46EF43E2E717;
      a41 = &unk_46EF43E2E210;
      a42 = sub_46EF407E73F0;
      a43 = &unk_46EF43E2E719;
      a44 = &unk_46EF43E2E210;
      a45 = sub_46EF407E80F0;
      a46 = &unk_46EF43E2E56C;
      a47 = &unk_46EF43E2E210;
      a48 = sub_46EF407FF550;
      a49 = &unk_46EF43E2E85E;
      a50 = &unk_46EF43E2E210;
      a51 = sub_46EF408034F0;
      a52 = &unk_46EF43E2E568;
      a53 = &unk_46EF43E2E210;
      a54 = sub_46EF408045B0;
      a55 = &unk_46EF43E2E56E;
      a56 = &unk_46EF43E2E210;
      a57 = sub_46EF40809890;
      a58 = &unk_46EF43E2F38B;
      a59 = &unk_46EF43E2E210;
      a60 = sub_46EF4080BC30;
      a61 = &unk_46EF43E2E227;
      a62 = &unk_46EF43E2E210;
      a63 = sub_46EF4080C930;
      a64 = &unk_46EF43E2E589;
      STACK[0x780] = (unsigned __int64)&unk_46EF43E2E210;
      STACK[0x788] = (unsigned __int64)sub_46EF4080D630;
      STACK[0x790] = (unsigned __int64)&unk_46EF43E2F3A1;
      STACK[0x798] = (unsigned __int64)&unk_46EF43E2E210;
      STACK[0x7A0] = (unsigned __int64)sub_46EF4080F160;
      STACK[0x7A8] = (unsigned __int64)&unk_46EF43E2E781;
      STACK[0x7B0] = (unsigned __int64)&unk_46EF43E2E210;
      STACK[0x7B8] = (unsigned __int64)sub_46EF4080FE60;
      STACK[0x7C0] = (unsigned __int64)&unk_46EF43E2E8D8;
      STACK[0x7C8] = (unsigned __int64)&unk_46EF43E2E210;
      STACK[0x7D0] = (unsigned __int64)sub_46EF408155E0;
      STACK[0x7D8] = (unsigned __int64)&unk_46EF43E2F10D;
      STACK[0x7E0] = (unsigned __int64)&unk_46EF43E2E210;
      STACK[0x7E8] = (unsigned __int64)sub_46EF40817110;
      STACK[0x7F0] = (unsigned __int64)&unk_46EF43E2EDE8;
      STACK[0x7F8] = (unsigned __int64)&unk_46EF43E2E210;
      STACK[0x800] = (unsigned __int64)sub_46EF40817E10;
      STACK[0x808] = (unsigned __int64)&unk_46EF43E2E587;
      STACK[0x810] = (unsigned __int64)&unk_46EF43E35B40;
      STACK[0x818] = (unsigned __int64)sub_46EF40830B90;
      STACK[0x820] = (unsigned __int64)&unk_46EF43E2E75B;
      STACK[0x828] = (unsigned __int64)&unk_46EF43E46370;
      STACK[0x830] = (unsigned __int64)sub_46EF40832510;
      STACK[0x838] = (unsigned __int64)&unk_46EF43E2E568;
      STACK[0x840] = (unsigned __int64)&unk_46EF43E33E60;
      STACK[0x848] = (unsigned __int64)sub_46EF40834910;
      STACK[0x850] = (unsigned __int64)&unk_46EF43E2E781;
      STACK[0x858] = (unsigned __int64)&unk_46EF43E46390;
      STACK[0x860] = (unsigned __int64)sub_46EF40838CE0;
      STACK[0x868] = (unsigned __int64)&unk_46EF43E35B60;
      STACK[0x870] = (unsigned __int64)&unk_46EF43E34750;
      STACK[0x878] = (unsigned __int64)sub_46EF408418B0;
      STACK[0x880] = (unsigned __int64)&unk_46EF43E41000;
      STACK[0x888] = (unsigned __int64)&unk_46EF43E34750;
      STACK[0x890] = (unsigned __int64)sub_46EF4088D670;
      STACK[0x898] = (unsigned __int64)&unk_46EF43E41020;
      STACK[0x8A0] = (unsigned __int64)&unk_46EF43E34750;
      STACK[0x8A8] = (unsigned __int64)sub_46EF408EA7B0;
      STACK[0x8B0] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x8B8] = (unsigned __int64)&unk_46EF43E42DF0;
      STACK[0x8C0] = (unsigned __int64)&unk_46EF408E1440;
      STACK[0x8C8] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x8D0] = (unsigned __int64)&unk_46EF43E2EC80;
      STACK[0x8D8] = (unsigned __int64)sub_46EF408E1450;
      STACK[0x8E0] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x8E8] = (unsigned __int64)&unk_46EF43E2ECA0;
      STACK[0x8F0] = (unsigned __int64)sub_46EF408E1BE0;
      STACK[0x8F8] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x900] = (unsigned __int64)&unk_46EF43E2ECC0;
      STACK[0x908] = (unsigned __int64)sub_46EF408E38E0;
      STACK[0x910] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x918] = (unsigned __int64)&unk_46EF43E2ECF0;
      STACK[0x920] = (unsigned __int64)sub_46EF408E39E0;
      STACK[0x928] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x930] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0x938] = (unsigned __int64)sub_46EF408E4520;
      STACK[0x940] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x948] = (unsigned __int64)&unk_46EF43E2E591;
      STACK[0x950] = (unsigned __int64)sub_46EF408E56D0;
      STACK[0x958] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x960] = (unsigned __int64)&unk_46EF43E2E597;
      STACK[0x968] = (unsigned __int64)sub_46EF408E79B0;
      STACK[0x970] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x978] = (unsigned __int64)&unk_46EF43E2E5A0;
      STACK[0x980] = (unsigned __int64)sub_46EF408E7A80;
      STACK[0x988] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x990] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0x998] = (unsigned __int64)sub_46EF408E8680;
      STACK[0x9A0] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x9A8] = (unsigned __int64)&unk_46EF43E2E238;
      STACK[0x9B0] = (unsigned __int64)sub_46EF408E98F0;
      STACK[0x9B8] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x9C0] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0x9C8] = (unsigned __int64)sub_46EF408EBCF0;
      STACK[0x9D0] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x9D8] = (unsigned __int64)&unk_46EF43E2E250;
      STACK[0x9E0] = (unsigned __int64)sub_46EF408F8C20;
      STACK[0x9E8] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x9F0] = (unsigned __int64)&unk_46EF43E2E270;
      STACK[0x9F8] = (unsigned __int64)sub_46EF408F9400;
      STACK[0xA00] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0xA08] = (unsigned __int64)&unk_46EF43E2E270;
      STACK[0xA10] = (unsigned __int64)sub_46EF408F9880;
      STACK[0xA18] = (unsigned __int64)&unk_46EF43E2E2C0;
      STACK[0xA20] = (unsigned __int64)&unk_46EF43E2E2D0;
      STACK[0xA28] = (unsigned __int64)sub_46EF408F9C60;
      STACK[0xA30] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0xA38] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0xA40] = (unsigned __int64)sub_46EF408FBC40;
      STACK[0xA48] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0xA50] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0xA58] = (unsigned __int64)sub_46EF408FC3C0;
      STACK[0xA60] = (unsigned __int64)&unk_46EF43E2E354;
      STACK[0xA68] = (unsigned __int64)&unk_46EF43E2E360;
      STACK[0xA70] = (unsigned __int64)sub_46EF408FC820;
      STACK[0xA78] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0xA80] = (unsigned __int64)&unk_46EF43E2E380;
      STACK[0xA88] = (unsigned __int64)sub_46EF408FFD40;
      STACK[0xA90] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0xA98] = (unsigned __int64)&unk_46EF43E2E420;
      STACK[0xAA0] = (unsigned __int64)sub_46EF40901B50;
      STACK[0xAA8] = (unsigned __int64)&unk_46EF43E2E2C0;
      STACK[0xAB0] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0xAB8] = (unsigned __int64)sub_46EF409021D0;
      STACK[0xAC0] = (unsigned __int64)&unk_46EF43E463B0;
      STACK[0xAC8] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0xAD0] = (unsigned __int64)sub_46EF40903380;
      if ( (*(int (__fastcall **)(__int64, __int64, void **, __int64))(*(_QWORD *)v65 + 1720LL))(v65, v64, &v66, 56) < 0
        && (*(unsigned __int8 (__fastcall **)(__int64))(*(_QWORD *)v65 + 1824LL))(v65) != 0 )
      {
        (*(void (__fastcall **)(__int64))(*(_QWORD *)v65 + 128LL))(v65);
      }
    }
  }
}
