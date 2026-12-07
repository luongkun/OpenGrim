void __fastcall sub_46EF35C64950(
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
  void *v66; // [rsp+4D8h] [rbp+20h] BYREF

  v64 = *a3;
  if ( *a3 != 0 )
  {
    v65 = *a2;
    if ( *a2 != 0 )
    {
      ((void (__fastcall *)(unsigned __int64 *, _QWORD, __int64))unk_46EF43B5F730)(&STACK[0x798], 0, 448);
      v66 = &unk_46EF43E2EDFF;
      a5 = &unk_46EF43E2E23E;
      a6 = sub_46EF3A6640D0;
      a7 = &unk_46EF43E2E978;
      a8 = &unk_46EF43E2E23E;
      a9 = sub_46EF3A665150;
      a10 = &unk_46EF43E2EDEA;
      a11 = &unk_46EF43E323B9;
      a12 = sub_46EF3A6656B0;
      a13 = &unk_46EF43E2E81E;
      a14 = &unk_46EF43E2E210;
      a15 = sub_46EF3A677720;
      a16 = &unk_46EF43E2F4EC;
      a17 = &unk_46EF43E2E210;
      a18 = sub_46EF3A67D980;
      a19 = &unk_46EF43E2EDFF;
      a20 = &unk_46EF43E2E570;
      a21 = sub_46EF3A67FA70;
      a22 = &unk_46EF43E2E781;
      a23 = &unk_46EF43E2E210;
      a24 = sub_46EF3A693040;
      a25 = &unk_46EF43E2F33E;
      a26 = &unk_46EF43E2E210;
      a27 = sub_46EF3A69E760;
      a28 = &unk_46EF43E2F09F;
      a29 = &unk_46EF43E2E570;
      a30 = sub_46EF3A6ADDB0;
      a31 = &unk_46EF43E2E58F;
      a32 = &unk_46EF43E2E570;
      a33 = sub_46EF3A6BBB60;
      a34 = &unk_46EF43E2E562;
      a35 = &unk_46EF43E2E210;
      a36 = sub_46EF3A6D2EE0;
      a37 = &unk_46EF43E2F33C;
      a38 = &unk_46EF43E3799B;
      a39 = sub_46EF3A6D3C30;
      a40 = &unk_46EF43E2EDFF;
      a41 = &unk_46EF43E346EE;
      a42 = sub_46EF3A6D3D30;
      a43 = &unk_46EF43E2E56A;
      a44 = &unk_46EF43E3799B;
      a45 = sub_46EF3A6D3E30;
      a46 = &unk_46EF43E2E562;
      a47 = &unk_46EF43E3E92C;
      a48 = sub_46EF3A6D3F30;
      a49 = &unk_46EF43E2E612;
      a50 = &unk_46EF43E3E92C;
      a51 = sub_46EF3A6D4030;
      a52 = &unk_46EF43E2E589;
      a53 = &unk_46EF43E3799B;
      a54 = sub_46EF3A6D4130;
      a55 = &unk_46EF43E2E64C;
      a56 = &unk_46EF43E3799B;
      a57 = sub_46EF3A6D4230;
      a58 = &unk_46EF43E2F4EC;
      a59 = &unk_46EF43E3799B;
      a60 = sub_46EF3A6D4330;
      a61 = &unk_46EF43E2E58F;
      a62 = &unk_46EF43E37D4C;
      a63 = sub_46EF3A6D4430;
      a64 = &unk_46EF43E2E2C0;
      STACK[0x6C0] = (unsigned __int64)&unk_46EF43E3799B;
      STACK[0x6C8] = (unsigned __int64)sub_46EF3A6D4530;
      STACK[0x6D0] = (unsigned __int64)&unk_46EF43E2E58F;
      STACK[0x6D8] = (unsigned __int64)&unk_46EF43E330DC;
      STACK[0x6E0] = (unsigned __int64)sub_46EF3A6D4630;
      STACK[0x6E8] = (unsigned __int64)&unk_46EF43E2F4EC;
      STACK[0x6F0] = (unsigned __int64)&unk_46EF43E330DC;
      STACK[0x6F8] = (unsigned __int64)sub_46EF3A6D4730;
      STACK[0x700] = (unsigned __int64)&unk_46EF43E40710;
      STACK[0x708] = (unsigned __int64)&unk_46EF43E3E882;
      STACK[0x710] = (unsigned __int64)sub_46EF3A6D4830;
      STACK[0x718] = (unsigned __int64)&unk_46EF43E40730;
      STACK[0x720] = (unsigned __int64)&unk_46EF43E3E882;
      STACK[0x728] = (unsigned __int64)sub_46EF3A6D6DA0;
      STACK[0x730] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x738] = (unsigned __int64)&unk_46EF43E2E229;
      STACK[0x740] = (unsigned __int64)&unk_46EF3A6D8910;
      STACK[0x748] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x750] = (unsigned __int64)&unk_46EF43E2EC80;
      STACK[0x758] = (unsigned __int64)sub_46EF3A6D8920;
      STACK[0x760] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x768] = (unsigned __int64)&unk_46EF43E2ECA0;
      STACK[0x770] = (unsigned __int64)sub_46EF3A6D90B0;
      STACK[0x778] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x780] = (unsigned __int64)&unk_46EF43E2ECC0;
      STACK[0x788] = (unsigned __int64)sub_46EF3A6DADB0;
      STACK[0x790] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x798] = (unsigned __int64)&unk_46EF43E2ECF0;
      STACK[0x7A0] = (unsigned __int64)sub_46EF3A6DAE80;
      STACK[0x7A8] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x7B0] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0x7B8] = (unsigned __int64)sub_46EF3A6DB9C0;
      STACK[0x7C0] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x7C8] = (unsigned __int64)&unk_46EF43E2E591;
      STACK[0x7D0] = (unsigned __int64)sub_46EF3A6DCB70;
      STACK[0x7D8] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x7E0] = (unsigned __int64)&unk_46EF43E2E597;
      STACK[0x7E8] = (unsigned __int64)sub_46EF3A6DEE50;
      STACK[0x7F0] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x7F8] = (unsigned __int64)&unk_46EF43E2E5A0;
      STACK[0x800] = (unsigned __int64)sub_46EF3A6DEF20;
      STACK[0x808] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x810] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0x818] = (unsigned __int64)sub_46EF3A6DFB20;
      STACK[0x820] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x828] = (unsigned __int64)&unk_46EF43E2E238;
      STACK[0x830] = (unsigned __int64)sub_46EF3A6E0D90;
      STACK[0x838] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x840] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0x848] = (unsigned __int64)sub_46EF3A6E1C50;
      STACK[0x850] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x858] = (unsigned __int64)&unk_46EF43E2E250;
      STACK[0x860] = (unsigned __int64)sub_46EF3A6F06E0;
      STACK[0x868] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x870] = (unsigned __int64)&unk_46EF43E2E270;
      STACK[0x878] = (unsigned __int64)sub_46EF3A6F0EC0;
      STACK[0x880] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x888] = (unsigned __int64)&unk_46EF43E2E270;
      STACK[0x890] = (unsigned __int64)sub_46EF3A6F1340;
      STACK[0x898] = (unsigned __int64)&unk_46EF43E2E2C0;
      STACK[0x8A0] = (unsigned __int64)&unk_46EF43E2E2D0;
      STACK[0x8A8] = (unsigned __int64)sub_46EF3A6F1720;
      STACK[0x8B0] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x8B8] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0x8C0] = (unsigned __int64)sub_46EF3A6F3700;
      STACK[0x8C8] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x8D0] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0x8D8] = (unsigned __int64)sub_46EF3A6F3E80;
      STACK[0x8E0] = (unsigned __int64)&unk_46EF43E2E354;
      STACK[0x8E8] = (unsigned __int64)&unk_46EF43E2E360;
      STACK[0x8F0] = (unsigned __int64)sub_46EF3A6F42E0;
      STACK[0x8F8] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x900] = (unsigned __int64)&unk_46EF43E2E380;
      STACK[0x908] = (unsigned __int64)sub_46EF3A6F7800;
      STACK[0x910] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x918] = (unsigned __int64)&unk_46EF43E2E420;
      STACK[0x920] = (unsigned __int64)sub_46EF3A6F9620;
      STACK[0x928] = (unsigned __int64)&unk_46EF43E2E2C0;
      STACK[0x930] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0x938] = (unsigned __int64)sub_46EF3A6F9CA0;
      STACK[0x940] = (unsigned __int64)&unk_46EF43E40750;
      STACK[0x948] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0x950] = (unsigned __int64)sub_46EF3A6FAE50;
      if ( (*(int (__fastcall **)(__int64, __int64, void **, __int64))(*(_QWORD *)v65 + 1720LL))(v65, v64, &v66, 48) < 0
        && (*(unsigned __int8 (__fastcall **)(__int64))(*(_QWORD *)v65 + 1824LL))(v65) != 0 )
      {
        (*(void (__fastcall **)(__int64))(*(_QWORD *)v65 + 128LL))(v65);
      }
    }
  }
}
