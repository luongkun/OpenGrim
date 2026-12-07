__int64 *__fastcall sub_46EF35C3E200(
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
  __int64 *result; // rax
  __int64 v65; // rdx
  __int64 v66; // rsi
  void *v67; // [rsp+3F8h] [rbp+20h] BYREF

  result = a2;
  v65 = *a3;
  if ( *a3 != 0 )
  {
    v66 = *result;
    if ( *result != 0 )
    {
      *(_OWORD *)&STACK[0x6B8] = 0;
      *(_OWORD *)&STACK[0x6C8] = 0;
      *(_OWORD *)&STACK[0x6D8] = 0;
      *(_OWORD *)&STACK[0x6E8] = 0;
      *(_OWORD *)&STACK[0x6F8] = 0;
      *(_OWORD *)&STACK[0x708] = 0;
      *(_OWORD *)&STACK[0x718] = 0;
      *(_OWORD *)&STACK[0x728] = 0;
      *(_OWORD *)&STACK[0x738] = 0;
      *(_OWORD *)&STACK[0x748] = 0;
      *(_OWORD *)&STACK[0x758] = 0;
      *(_OWORD *)&STACK[0x768] = 0;
      *(_OWORD *)&STACK[0x778] = 0;
      *(_OWORD *)&STACK[0x788] = 0;
      v67 = &unk_46EF43E2E242;
      a5 = &unk_46EF43E3AB12;
      a6 = sub_46EF37493E00;
      a7 = &unk_46EF43E2F3A1;
      a8 = &unk_46EF43E33C20;
      a9 = sub_46EF374A57B0;
      a10 = &unk_46EF43E2E737;
      a11 = &unk_46EF43E2EF90;
      a12 = sub_46EF374A7BA0;
      a13 = &unk_46EF43E2F340;
      a14 = &unk_46EF43E3AB30;
      a15 = sub_46EF374AA990;
      a16 = &unk_46EF43E2E568;
      a17 = &unk_46EF43E3AB60;
      a18 = sub_46EF374AB7F0;
      a19 = &unk_46EF43E2E58D;
      a20 = &unk_46EF43E323B9;
      a21 = sub_46EF374AD780;
      a22 = &unk_46EF43E2F340;
      a23 = &unk_46EF43E2EDDE;
      a24 = sub_46EF374B4750;
      a25 = &unk_46EF43E2E227;
      a26 = &unk_46EF43E2E210;
      a27 = sub_46EF374B5880;
      a28 = &unk_46EF43E2E719;
      a29 = &unk_46EF43E2E210;
      a30 = sub_46EF374BD580;
      a31 = &unk_46EF43E2E589;
      a32 = &unk_46EF43E2E570;
      a33 = sub_46EF374C0050;
      a34 = &unk_46EF43E2E56E;
      a35 = &unk_46EF43E2E210;
      a36 = sub_46EF374C0D40;
      a37 = &unk_46EF43E2E587;
      a38 = &unk_46EF43E2E210;
      a39 = sub_46EF374C44A0;
      a40 = &unk_46EF43E2E58F;
      a41 = &unk_46EF43E2E210;
      a42 = sub_46EF374C5490;
      a43 = &unk_46EF43E2E81E;
      a44 = &unk_46EF43E2E210;
      a45 = sub_46EF374C8070;
      a46 = &unk_46EF43E34BC0;
      a47 = &unk_46EF43E3AB88;
      a48 = sub_46EF374C8DC0;
      a49 = &unk_46EF43E34BE0;
      a50 = &unk_46EF43E3ABA0;
      a51 = sub_46EF374C91F0;
      a52 = &unk_46EF43E34C10;
      a53 = &unk_46EF43E3ABC0;
      a54 = sub_46EF374C9CF0;
      a55 = &unk_46EF43E323E0;
      a56 = &unk_46EF43E3ABD5;
      a57 = sub_46EF374C9DE0;
      a58 = &unk_46EF43E32400;
      a59 = &unk_46EF43E3ABDF;
      a60 = sub_46EF374C9EE0;
      a61 = &unk_46EF43E3ABF0;
      a62 = &unk_46EF43E3AC00;
      a63 = sub_46EF374CB250;
      a64 = &unk_46EF43E34D80;
      STACK[0x5E0] = (unsigned __int64)&unk_46EF43E3AC1D;
      STACK[0x5E8] = (unsigned __int64)sub_46EF374CC5C0;
      STACK[0x5F0] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x5F8] = (unsigned __int64)&unk_46EF43E31B80;
      STACK[0x600] = (unsigned __int64)&unk_46EF374CC950;
      STACK[0x608] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x610] = (unsigned __int64)&unk_46EF43E2E591;
      STACK[0x618] = (unsigned __int64)sub_46EF374CC960;
      STACK[0x620] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x628] = (unsigned __int64)&unk_46EF43E2E597;
      STACK[0x630] = (unsigned __int64)sub_46EF374CEC50;
      STACK[0x638] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x640] = (unsigned __int64)&unk_46EF43E2E5A0;
      STACK[0x648] = (unsigned __int64)sub_46EF374CED50;
      STACK[0x650] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x658] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0x660] = (unsigned __int64)sub_46EF374CF950;
      STACK[0x668] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x670] = (unsigned __int64)&unk_46EF43E2E238;
      STACK[0x678] = (unsigned __int64)sub_46EF374D0BC0;
      STACK[0x680] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x688] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0x690] = (unsigned __int64)sub_46EF374D1A80;
      STACK[0x698] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x6A0] = (unsigned __int64)&unk_46EF43E2E250;
      STACK[0x6A8] = (unsigned __int64)sub_46EF374D58C0;
      STACK[0x6B0] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x6B8] = (unsigned __int64)&unk_46EF43E2E270;
      STACK[0x6C0] = (unsigned __int64)sub_46EF374D60A0;
      STACK[0x6C8] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x6D0] = (unsigned __int64)&unk_46EF43E2E270;
      STACK[0x6D8] = (unsigned __int64)sub_46EF374D6520;
      STACK[0x6E0] = (unsigned __int64)&unk_46EF43E2E2C0;
      STACK[0x6E8] = (unsigned __int64)&unk_46EF43E2E2D0;
      STACK[0x6F0] = (unsigned __int64)sub_46EF374D6900;
      STACK[0x6F8] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x700] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0x708] = (unsigned __int64)sub_46EF374D88E0;
      STACK[0x710] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x718] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0x720] = (unsigned __int64)sub_46EF374D9060;
      STACK[0x728] = (unsigned __int64)&unk_46EF43E2E354;
      STACK[0x730] = (unsigned __int64)&unk_46EF43E2E360;
      STACK[0x738] = (unsigned __int64)sub_46EF374D94C0;
      STACK[0x740] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x748] = (unsigned __int64)&unk_46EF43E2E380;
      STACK[0x750] = (unsigned __int64)sub_46EF374DC9E0;
      STACK[0x758] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x760] = (unsigned __int64)&unk_46EF43E2E420;
      STACK[0x768] = (unsigned __int64)sub_46EF374DE800;
      STACK[0x770] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x778] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0x780] = (unsigned __int64)sub_46EF374DEE80;
      STACK[0x788] = (unsigned __int64)&unk_46EF43E3AC30;
      STACK[0x790] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0x798] = (unsigned __int64)sub_46EF374E0040;
      result = (__int64 *)(*(__int64 (__fastcall **)(__int64, __int64, void **, __int64))(*(_QWORD *)v66 + 1720LL))(
                            v66,
                            v65,
                            &v67,
                            39);
      if ( (int)result < 0 )
      {
        result = (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v66 + 1824LL))(v66);
        if ( (_BYTE)result != 0 )
          return (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v66 + 128LL))(v66);
      }
    }
  }
  return result;
}
