void __fastcall sub_46EF35CA2160(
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
  void *v66; // [rsp+538h] [rbp+20h] BYREF

  v64 = *a3;
  if ( *a3 != 0 )
  {
    v65 = *a2;
    if ( *a2 != 0 )
    {
      ((void (__fastcall *)(unsigned __int64 *, _QWORD, __int64))unk_46EF43B5F730)(&STACK[0x7F8], 0, 544);
      v66 = &unk_46EF43E2E85E;
      a5 = &unk_46EF43E46DB2;
      a6 = sub_46EF4053AAA0;
      a7 = &unk_46EF43E2E978;
      a8 = &unk_46EF43E46DBE;
      a9 = sub_46EF4054B0F0;
      a10 = &unk_46EF43E2F007;
      a11 = &unk_46EF43E2E23E;
      a12 = sub_46EF405513E0;
      a13 = &unk_46EF43E2EDD2;
      a14 = &unk_46EF43E2E23E;
      a15 = sub_46EF40552D30;
      a16 = &unk_46EF43E2F4EC;
      a17 = &unk_46EF43E2E23E;
      a18 = sub_46EF405BAF00;
      a19 = &unk_46EF43E2E56A;
      a20 = &unk_46EF43E2F009;
      a21 = sub_46EF405BE3C0;
      a22 = &unk_46EF43E2EDEA;
      a23 = &unk_46EF43E35791;
      a24 = sub_46EF405BFEB0;
      a25 = &unk_46EF43E2F33E;
      a26 = &unk_46EF43E2F009;
      a27 = sub_46EF405C1AF0;
      a28 = &unk_46EF43E2F340;
      a29 = &unk_46EF43E328A2;
      a30 = sub_46EF405C43C0;
      a31 = &unk_46EF43E2F4EC;
      a32 = &unk_46EF43E2E210;
      a33 = sub_46EF405CA110;
      a34 = &unk_46EF43E2EDE8;
      a35 = &unk_46EF43E2F009;
      a36 = sub_46EF405CD6F0;
      a37 = &unk_46EF43E2E612;
      a38 = &unk_46EF43E2E210;
      a39 = sub_46EF405CF520;
      a40 = &unk_46EF43E2F3A1;
      a41 = &unk_46EF43E2E210;
      a42 = sub_46EF405D2A20;
      a43 = &unk_46EF43E2EDFF;
      a44 = &unk_46EF43E2E210;
      a45 = sub_46EF405D3720;
      a46 = &unk_46EF43E2E56C;
      a47 = &unk_46EF43E2E210;
      a48 = sub_46EF405D5830;
      a49 = &unk_46EF43E2F340;
      a50 = &unk_46EF43E2F009;
      a51 = sub_46EF405D7930;
      a52 = &unk_46EF43E2E737;
      a53 = &unk_46EF43E3F5CF;
      a54 = sub_46EF405D9340;
      a55 = &unk_46EF43E2E8A2;
      a56 = &unk_46EF43E3F5CF;
      a57 = sub_46EF405DACA0;
      a58 = &unk_46EF43E2F10D;
      a59 = &unk_46EF43E3F5CF;
      a60 = sub_46EF405DCEB0;
      a61 = &unk_46EF43E2F33C;
      a62 = &unk_46EF43E328A2;
      a63 = sub_46EF405DF0C0;
      a64 = &unk_46EF43E2E354;
      STACK[0x720] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0x728] = (unsigned __int64)sub_46EF405E0D00;
      STACK[0x730] = (unsigned __int64)&unk_46EF43E2E2C0;
      STACK[0x738] = (unsigned __int64)&unk_46EF43E2E210;
      STACK[0x740] = (unsigned __int64)&unk_46EF405E1400;
      STACK[0x748] = (unsigned __int64)&unk_46EF43E2E997;
      STACK[0x750] = (unsigned __int64)&unk_46EF43E357A0;
      STACK[0x758] = (unsigned __int64)sub_46EF405E1410;
      STACK[0x760] = (unsigned __int64)&unk_46EF43E2E8A2;
      STACK[0x768] = (unsigned __int64)&unk_46EF43E2E210;
      STACK[0x770] = (unsigned __int64)sub_46EF405E2380;
      STACK[0x778] = (unsigned __int64)&unk_46EF43E2E997;
      STACK[0x780] = (unsigned __int64)&unk_46EF43E2E210;
      STACK[0x788] = (unsigned __int64)sub_46EF405EA680;
      STACK[0x790] = (unsigned __int64)&unk_46EF43E2E589;
      STACK[0x798] = (unsigned __int64)&unk_46EF43E2E210;
      STACK[0x7A0] = (unsigned __int64)sub_46EF405F0370;
      STACK[0x7A8] = (unsigned __int64)&unk_46EF43E2F344;
      STACK[0x7B0] = (unsigned __int64)&unk_46EF43E2E210;
      STACK[0x7B8] = (unsigned __int64)sub_46EF405F2B30;
      STACK[0x7C0] = (unsigned __int64)&unk_46EF43E2E8D8;
      STACK[0x7C8] = (unsigned __int64)&unk_46EF43E2E210;
      STACK[0x7D0] = (unsigned __int64)sub_46EF405F5030;
      STACK[0x7D8] = (unsigned __int64)&unk_46EF43E2E81E;
      STACK[0x7E0] = (unsigned __int64)&unk_46EF43E2E210;
      STACK[0x7E8] = (unsigned __int64)sub_46EF405FBEA0;
      STACK[0x7F0] = (unsigned __int64)&unk_46EF43E2E8F7;
      STACK[0x7F8] = (unsigned __int64)&unk_46EF43E357A0;
      STACK[0x800] = (unsigned __int64)sub_46EF405FE230;
      STACK[0x808] = (unsigned __int64)&unk_46EF43E2EFFB;
      STACK[0x810] = (unsigned __int64)&unk_46EF43E2E980;
      STACK[0x818] = (unsigned __int64)sub_46EF406035C0;
      STACK[0x820] = (unsigned __int64)&unk_46EF43E2E997;
      STACK[0x828] = (unsigned __int64)&unk_46EF43E46DD0;
      STACK[0x830] = (unsigned __int64)sub_46EF40606170;
      STACK[0x838] = (unsigned __int64)&unk_46EF43E46DEC;
      STACK[0x840] = (unsigned __int64)&unk_46EF43E46E00;
      STACK[0x848] = (unsigned __int64)sub_46EF4060EAB0;
      STACK[0x850] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x858] = (unsigned __int64)&unk_46EF43E2E229;
      STACK[0x860] = (unsigned __int64)&unk_46EF4060ED00;
      STACK[0x868] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x870] = (unsigned __int64)&unk_46EF43E2EC80;
      STACK[0x878] = (unsigned __int64)sub_46EF4060ED10;
      STACK[0x880] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x888] = (unsigned __int64)&unk_46EF43E2E591;
      STACK[0x890] = (unsigned __int64)sub_46EF4060F4A0;
      STACK[0x898] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x8A0] = (unsigned __int64)&unk_46EF43E2E597;
      STACK[0x8A8] = (unsigned __int64)sub_46EF40611780;
      STACK[0x8B0] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x8B8] = (unsigned __int64)&unk_46EF43E2E5A0;
      STACK[0x8C0] = (unsigned __int64)sub_46EF40611880;
      STACK[0x8C8] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x8D0] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0x8D8] = (unsigned __int64)sub_46EF40612480;
      STACK[0x8E0] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x8E8] = (unsigned __int64)&unk_46EF43E2E238;
      STACK[0x8F0] = (unsigned __int64)sub_46EF406136F0;
      STACK[0x8F8] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x900] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0x908] = (unsigned __int64)sub_46EF406145B0;
      STACK[0x910] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x918] = (unsigned __int64)&unk_46EF43E2E250;
      STACK[0x920] = (unsigned __int64)sub_46EF4061B7A0;
      STACK[0x928] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x930] = (unsigned __int64)&unk_46EF43E2E270;
      STACK[0x938] = (unsigned __int64)sub_46EF4061BF80;
      STACK[0x940] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x948] = (unsigned __int64)&unk_46EF43E2E270;
      STACK[0x950] = (unsigned __int64)sub_46EF4061C400;
      STACK[0x958] = (unsigned __int64)&unk_46EF43E2E2C0;
      STACK[0x960] = (unsigned __int64)&unk_46EF43E2E2D0;
      STACK[0x968] = (unsigned __int64)sub_46EF4061C7E0;
      STACK[0x970] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x978] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0x980] = (unsigned __int64)sub_46EF4061E7C0;
      STACK[0x988] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x990] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0x998] = (unsigned __int64)sub_46EF4061EF40;
      STACK[0x9A0] = (unsigned __int64)&unk_46EF43E2E354;
      STACK[0x9A8] = (unsigned __int64)&unk_46EF43E2E360;
      STACK[0x9B0] = (unsigned __int64)sub_46EF4061F3A0;
      STACK[0x9B8] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x9C0] = (unsigned __int64)&unk_46EF43E2E380;
      STACK[0x9C8] = (unsigned __int64)sub_46EF406228C0;
      STACK[0x9D0] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x9D8] = (unsigned __int64)&unk_46EF43E2E420;
      STACK[0x9E0] = (unsigned __int64)sub_46EF406246D0;
      STACK[0x9E8] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x9F0] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0x9F8] = (unsigned __int64)sub_46EF40624D50;
      STACK[0xA00] = (unsigned __int64)&unk_46EF43E46E20;
      STACK[0xA08] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0xA10] = (unsigned __int64)sub_46EF40625F00;
      if ( (*(int (__fastcall **)(__int64, __int64, void **, __int64))(*(_QWORD *)v65 + 1720LL))(v65, v64, &v66, 52) < 0
        && (*(unsigned __int8 (__fastcall **)(__int64))(*(_QWORD *)v65 + 1824LL))(v65) != 0 )
      {
        (*(void (__fastcall **)(__int64))(*(_QWORD *)v65 + 128LL))(v65);
      }
    }
  }
}
