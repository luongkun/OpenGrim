void __fastcall sub_46EF35CA54D0(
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
  void *v66; // [rsp+428h] [rbp+20h] BYREF

  v64 = *a3;
  if ( *a3 != 0 )
  {
    v65 = *a2;
    if ( *a2 != 0 )
    {
      ((void (__fastcall *)(unsigned __int64 *, _QWORD, __int64))unk_46EF43B5F730)(&STACK[0x6E8], 0, 280);
      v66 = &unk_46EF43E2F344;
      a5 = &unk_46EF43E323B9;
      a6 = sub_46EF422C2470;
      a7 = &unk_46EF43E2EDE8;
      a8 = &unk_46EF43E2EDDE;
      a9 = sub_46EF422C4310;
      a10 = &unk_46EF43E2F3F2;
      a11 = &unk_46EF43E47260;
      a12 = sub_46EF422C6550;
      a13 = &unk_46EF43E2E737;
      a14 = &unk_46EF43E47290;
      a15 = sub_46EF422C7CA0;
      a16 = &unk_46EF43E2E568;
      a17 = &unk_46EF43E472C0;
      a18 = sub_46EF422C9000;
      a19 = &unk_46EF43E2EDFF;
      a20 = &unk_46EF43E33450;
      a21 = sub_46EF422CA840;
      a22 = &unk_46EF43E2E711;
      a23 = &unk_46EF43E472E0;
      a24 = sub_46EF422CBBA0;
      a25 = &unk_46EF43E2E58F;
      a26 = &unk_46EF43E47300;
      a27 = sub_46EF422CCBD0;
      a28 = &unk_46EF43E2E56C;
      a29 = &unk_46EF43E4731D;
      a30 = sub_46EF422CDF30;
      a31 = &unk_46EF43E2E8A2;
      a32 = &unk_46EF43E32782;
      a33 = sub_46EF422D1830;
      a34 = &unk_46EF43E2E568;
      a35 = &unk_46EF43E32782;
      a36 = sub_46EF422D22D0;
      a37 = &unk_46EF43E2E81E;
      a38 = &unk_46EF43E33C20;
      a39 = sub_46EF422D2D70;
      a40 = &unk_46EF43E2E56A;
      a41 = &unk_46EF43E47330;
      a42 = sub_46EF422D3C10;
      a43 = &unk_46EF43E2F38B;
      a44 = &unk_46EF43E47360;
      a45 = sub_46EF422D5640;
      a46 = &unk_46EF43E2E227;
      a47 = &unk_46EF43E47380;
      a48 = sub_46EF422DD300;
      a49 = &unk_46EF43E2E719;
      a50 = &unk_46EF43E473AE;
      a51 = sub_46EF422E0D40;
      a52 = &unk_46EF43E2E58F;
      a53 = &unk_46EF43E473C0;
      a54 = sub_46EF422E0EC0;
      a55 = &unk_46EF43E2E85E;
      a56 = &unk_46EF43E3A3E1;
      a57 = sub_46EF422EA4C0;
      a58 = &unk_46EF43E2F340;
      a59 = &unk_46EF43E33C20;
      a60 = sub_46EF422F1300;
      a61 = &unk_46EF43E2F007;
      a62 = &unk_46EF43E2E210;
      a63 = sub_46EF422F1F80;
      a64 = &unk_46EF43E2F342;
      STACK[0x610] = (unsigned __int64)&unk_46EF43E2E210;
      STACK[0x618] = (unsigned __int64)sub_46EF422F72D0;
      STACK[0x620] = (unsigned __int64)&unk_46EF43E2E587;
      STACK[0x628] = (unsigned __int64)&unk_46EF43E2E210;
      STACK[0x630] = (unsigned __int64)sub_46EF422FFE50;
      STACK[0x638] = (unsigned __int64)&unk_46EF43E2F10D;
      STACK[0x640] = (unsigned __int64)&unk_46EF43E3E460;
      STACK[0x648] = (unsigned __int64)sub_46EF42303B80;
      STACK[0x650] = (unsigned __int64)&unk_46EF43E32400;
      STACK[0x658] = (unsigned __int64)&unk_46EF43E473E0;
      STACK[0x660] = (unsigned __int64)sub_46EF42304E60;
      STACK[0x668] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x670] = (unsigned __int64)&unk_46EF43E2E229;
      STACK[0x678] = (unsigned __int64)&unk_46EF42307D80;
      STACK[0x680] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x688] = (unsigned __int64)&unk_46EF43E2E591;
      STACK[0x690] = (unsigned __int64)sub_46EF42307D90;
      STACK[0x698] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x6A0] = (unsigned __int64)&unk_46EF43E2E597;
      STACK[0x6A8] = (unsigned __int64)sub_46EF4230A070;
      STACK[0x6B0] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x6B8] = (unsigned __int64)&unk_46EF43E2E5A0;
      STACK[0x6C0] = (unsigned __int64)sub_46EF4230A170;
      STACK[0x6C8] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x6D0] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0x6D8] = (unsigned __int64)sub_46EF4230AD70;
      STACK[0x6E0] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x6E8] = (unsigned __int64)&unk_46EF43E2E238;
      STACK[0x6F0] = (unsigned __int64)sub_46EF4230BFE0;
      STACK[0x6F8] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x700] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0x708] = (unsigned __int64)sub_46EF4230CEA0;
      STACK[0x710] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x718] = (unsigned __int64)&unk_46EF43E2E250;
      STACK[0x720] = (unsigned __int64)sub_46EF42316BF0;
      STACK[0x728] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x730] = (unsigned __int64)&unk_46EF43E2E270;
      STACK[0x738] = (unsigned __int64)sub_46EF423173D0;
      STACK[0x740] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x748] = (unsigned __int64)&unk_46EF43E2E270;
      STACK[0x750] = (unsigned __int64)sub_46EF42317850;
      STACK[0x758] = (unsigned __int64)&unk_46EF43E2E2C0;
      STACK[0x760] = (unsigned __int64)&unk_46EF43E2E2D0;
      STACK[0x768] = (unsigned __int64)sub_46EF42317C30;
      STACK[0x770] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x778] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0x780] = (unsigned __int64)sub_46EF42319C10;
      STACK[0x788] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x790] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0x798] = (unsigned __int64)sub_46EF4231A390;
      STACK[0x7A0] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x7A8] = (unsigned __int64)&unk_46EF43E2E380;
      STACK[0x7B0] = (unsigned __int64)sub_46EF4231A7F0;
      STACK[0x7B8] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x7C0] = (unsigned __int64)&unk_46EF43E2E420;
      STACK[0x7C8] = (unsigned __int64)sub_46EF4231C600;
      STACK[0x7D0] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x7D8] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0x7E0] = (unsigned __int64)sub_46EF4231CC80;
      STACK[0x7E8] = (unsigned __int64)&unk_46EF43E47400;
      STACK[0x7F0] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0x7F8] = (unsigned __int64)sub_46EF4231DE30;
      if ( (*(int (__fastcall **)(__int64, __int64, void **, __int64))(*(_QWORD *)v65 + 1720LL))(v65, v64, &v66, 41) < 0
        && (*(unsigned __int8 (__fastcall **)(__int64))(*(_QWORD *)v65 + 1824LL))(v65) != 0 )
      {
        (*(void (__fastcall **)(__int64))(*(_QWORD *)v65 + 128LL))(v65);
      }
    }
  }
}
