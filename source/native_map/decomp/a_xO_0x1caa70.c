void __fastcall sub_46EF35CBAA70(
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
  void *v66; // [rsp+4F8h] [rbp+20h] BYREF

  v64 = *a3;
  if ( *a3 != 0 )
  {
    v65 = *a2;
    if ( *a2 != 0 )
    {
      ((void (__fastcall *)(unsigned __int64 *, _QWORD, __int64))unk_46EF43B5F730)(&STACK[0x7B8], 0, 472);
      v66 = &unk_46EF43E2E978;
      a5 = &unk_46EF43E2E23E;
      a6 = sub_46EF42A01840;
      a7 = &unk_46EF43E2EDEC;
      a8 = &unk_46EF43E323B9;
      a9 = sub_46EF42A02450;
      a10 = &unk_46EF43E2E2C0;
      a11 = &unk_46EF43E2E210;
      a12 = sub_46EF42A16FF0;
      a13 = &unk_46EF43E2E2C0;
      a14 = &unk_46EF43E32410;
      a15 = sub_46EF42A1E820;
      a16 = &unk_46EF43E2E56C;
      a17 = &unk_46EF43E2E570;
      a18 = sub_46EF42A21E70;
      a19 = &unk_46EF43E2E8F7;
      a20 = &unk_46EF43E32410;
      a21 = sub_46EF42A2BDE0;
      a22 = &unk_46EF43E2F38B;
      a23 = &unk_46EF43E48E42;
      a24 = sub_46EF42A2FD60;
      a25 = &unk_46EF43E2E58F;
      a26 = &unk_46EF43E48E50;
      a27 = sub_46EF42A33D20;
      a28 = &unk_46EF43E2F33C;
      a29 = &unk_46EF43E2E570;
      a30 = sub_46EF42A53780;
      a31 = &unk_46EF43E2E354;
      a32 = &unk_46EF43E2E210;
      a33 = sub_46EF42A67F50;
      a34 = &unk_46EF43E2E612;
      a35 = &unk_46EF43E2E570;
      a36 = sub_46EF42A70630;
      a37 = &unk_46EF43E2F4EC;
      a38 = &unk_46EF43E48E70;
      a39 = sub_46EF42A76480;
      a40 = &unk_46EF43E48E90;
      a41 = &unk_46EF43E48EB0;
      a42 = sub_46EF42A7CFA0;
      a43 = &unk_46EF43E48ED0;
      a44 = &unk_46EF43E48EE5;
      a45 = sub_46EF42A7D050;
      a46 = &unk_46EF43E48EF0;
      a47 = &unk_46EF43E32410;
      a48 = sub_46EF42A7F610;
      a49 = &unk_46EF43E32400;
      a50 = &unk_46EF43E48F10;
      a51 = sub_46EF42A80280;
      a52 = &unk_46EF43E40A60;
      a53 = &unk_46EF43E3EA80;
      a54 = sub_46EF42A817B0;
      a55 = &unk_46EF43E40A6D;
      a56 = &unk_46EF43E3EA80;
      a57 = sub_46EF42A82440;
      a58 = &unk_46EF43E3F00D;
      a59 = &unk_46EF43E48F30;
      a60 = sub_46EF42A854E0;
      a61 = &unk_46EF43E3EA69;
      a62 = &unk_46EF43E3EA80;
      a63 = sub_46EF42A885B0;
      a64 = &unk_46EF43E311B1;
      STACK[0x6E0] = (unsigned __int64)&unk_46EF43E3EA80;
      STACK[0x6E8] = (unsigned __int64)sub_46EF42A8B650;
      STACK[0x6F0] = (unsigned __int64)&unk_46EF43E2F7E8;
      STACK[0x6F8] = (unsigned __int64)&unk_46EF43E48F50;
      STACK[0x700] = (unsigned __int64)sub_46EF42A8E6F0;
      STACK[0x708] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x710] = (unsigned __int64)&unk_46EF43E2E229;
      STACK[0x718] = (unsigned __int64)&unk_46EF42A8F3A0;
      STACK[0x720] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x728] = (unsigned __int64)&unk_46EF43E2EC80;
      STACK[0x730] = (unsigned __int64)sub_46EF42A8F3B0;
      STACK[0x738] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x740] = (unsigned __int64)&unk_46EF43E2ECA0;
      STACK[0x748] = (unsigned __int64)sub_46EF42A8FB40;
      STACK[0x750] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x758] = (unsigned __int64)&unk_46EF43E2ECC0;
      STACK[0x760] = (unsigned __int64)sub_46EF42A91840;
      STACK[0x768] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x770] = (unsigned __int64)&unk_46EF43E2ECF0;
      STACK[0x778] = (unsigned __int64)sub_46EF42A91910;
      STACK[0x780] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x788] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0x790] = (unsigned __int64)sub_46EF42A92450;
      STACK[0x798] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x7A0] = (unsigned __int64)&unk_46EF43E2E591;
      STACK[0x7A8] = (unsigned __int64)sub_46EF42A93600;
      STACK[0x7B0] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x7B8] = (unsigned __int64)&unk_46EF43E2E597;
      STACK[0x7C0] = (unsigned __int64)sub_46EF42A958E0;
      STACK[0x7C8] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x7D0] = (unsigned __int64)&unk_46EF43E2E5A0;
      STACK[0x7D8] = (unsigned __int64)sub_46EF42A959B0;
      STACK[0x7E0] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x7E8] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0x7F0] = (unsigned __int64)sub_46EF42A965B0;
      STACK[0x7F8] = (unsigned __int64)&unk_46EF43E2E2C0;
      STACK[0x800] = (unsigned __int64)&unk_46EF43E33185;
      STACK[0x808] = (unsigned __int64)sub_46EF42A97820;
      STACK[0x810] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x818] = (unsigned __int64)&unk_46EF43E3318B;
      STACK[0x820] = (unsigned __int64)sub_46EF42A99D00;
      STACK[0x828] = (unsigned __int64)&unk_46EF43E2E2C0;
      STACK[0x830] = (unsigned __int64)&unk_46EF43E331A0;
      STACK[0x838] = (unsigned __int64)sub_46EF42A99DD0;
      STACK[0x840] = (unsigned __int64)&unk_46EF43E2E2C0;
      STACK[0x848] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0x850] = (unsigned __int64)sub_46EF42A9A9D0;
      STACK[0x858] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x860] = (unsigned __int64)&unk_46EF43E2E238;
      STACK[0x868] = (unsigned __int64)sub_46EF42A9BC40;
      STACK[0x870] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x878] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0x880] = (unsigned __int64)sub_46EF42A9CB00;
      STACK[0x888] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x890] = (unsigned __int64)&unk_46EF43E2E250;
      STACK[0x898] = (unsigned __int64)sub_46EF42AA6A10;
      STACK[0x8A0] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x8A8] = (unsigned __int64)&unk_46EF43E2E270;
      STACK[0x8B0] = (unsigned __int64)sub_46EF42AA71F0;
      STACK[0x8B8] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x8C0] = (unsigned __int64)&unk_46EF43E2E270;
      STACK[0x8C8] = (unsigned __int64)sub_46EF42AA7670;
      STACK[0x8D0] = (unsigned __int64)&unk_46EF43E2E2C0;
      STACK[0x8D8] = (unsigned __int64)&unk_46EF43E2E2D0;
      STACK[0x8E0] = (unsigned __int64)sub_46EF42AA7A50;
      STACK[0x8E8] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x8F0] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0x8F8] = (unsigned __int64)sub_46EF42AA9A30;
      STACK[0x900] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x908] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0x910] = (unsigned __int64)sub_46EF42AAA1B0;
      STACK[0x918] = (unsigned __int64)&unk_46EF43E2E354;
      STACK[0x920] = (unsigned __int64)&unk_46EF43E2E360;
      STACK[0x928] = (unsigned __int64)sub_46EF42AAA610;
      STACK[0x930] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x938] = (unsigned __int64)&unk_46EF43E2E380;
      STACK[0x940] = (unsigned __int64)sub_46EF42AADB30;
      STACK[0x948] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x950] = (unsigned __int64)&unk_46EF43E2E420;
      STACK[0x958] = (unsigned __int64)sub_46EF42AAF950;
      STACK[0x960] = (unsigned __int64)&unk_46EF43E2E354;
      STACK[0x968] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0x970] = (unsigned __int64)sub_46EF42AAFFD0;
      STACK[0x978] = (unsigned __int64)&unk_46EF43E48F70;
      STACK[0x980] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0x988] = (unsigned __int64)sub_46EF42AB1180;
      if ( (*(int (__fastcall **)(__int64, __int64, void **, __int64))(*(_QWORD *)v65 + 1720LL))(v65, v64, &v66, 49) < 0
        && (*(unsigned __int8 (__fastcall **)(__int64))(*(_QWORD *)v65 + 1824LL))(v65) != 0 )
      {
        (*(void (__fastcall **)(__int64))(*(_QWORD *)v65 + 128LL))(v65);
      }
    }
  }
}
