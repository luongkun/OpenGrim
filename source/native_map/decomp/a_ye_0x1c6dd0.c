__int64 *__fastcall sub_46EF35CB6DD0(
        __int64 a1,
        __int64 *a2,
        __int64 *a3,
        __int64 a4,
        void *a5,
        __int64 (__fastcall *a6)(),
        void *a7,
        void *a8,
        void *a9,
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
        void *a54,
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
  void *v67; // [rsp+3E8h] [rbp+20h] BYREF

  result = a2;
  v65 = *a3;
  if ( *a3 != 0 )
  {
    v66 = *result;
    if ( *result != 0 )
    {
      *(_OWORD *)&STACK[0x6A8] = 0;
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
      v67 = &unk_46EF43E2E58B;
      a5 = &unk_46EF43E2E713;
      a6 = sub_46EF42E03BC0;
      a7 = &unk_46EF43E2F344;
      a8 = &unk_46EF43E2E564;
      a9 = &unk_46EF42E04F60;
      a10 = &unk_46EF43E2EDFF;
      a11 = &unk_46EF43E305CD;
      a12 = sub_46EF42E04F70;
      a13 = &unk_46EF43E2E64C;
      a14 = &unk_46EF43E48930;
      a15 = sub_46EF42E07090;
      a16 = &unk_46EF43E2F3F2;
      a17 = &unk_46EF43E32410;
      a18 = sub_46EF42E0A300;
      a19 = &unk_46EF43E2E354;
      a20 = &unk_46EF43E2E23E;
      a21 = sub_46EF42E11AA0;
      a22 = &unk_46EF43E2EDEA;
      a23 = &unk_46EF43E2E23E;
      a24 = sub_46EF42E13AB0;
      a25 = &unk_46EF43E2EDEE;
      a26 = &unk_46EF43E2F580;
      a27 = sub_46EF42E1ABC0;
      a28 = &unk_46EF43E2E737;
      a29 = &unk_46EF43E2E210;
      a30 = sub_46EF42E238F0;
      a31 = &unk_46EF43E2F33E;
      a32 = &unk_46EF43E2E210;
      a33 = sub_46EF42E25450;
      a34 = &unk_46EF43E2E227;
      a35 = &unk_46EF43E2E210;
      a36 = sub_46EF42E275F0;
      a37 = &unk_46EF43E48950;
      a38 = &unk_46EF43E48970;
      a39 = sub_46EF42E279A0;
      a40 = &unk_46EF43E489B0;
      a41 = &unk_46EF43E489D0;
      a42 = sub_46EF42E28540;
      a43 = &unk_46EF43E489FE;
      a44 = &unk_46EF43E305D2;
      a45 = sub_46EF42E2AC90;
      a46 = &unk_46EF43E35F81;
      a47 = &unk_46EF43E31DF0;
      a48 = sub_46EF42E2BCF0;
      a49 = &unk_46EF43E2E242;
      a50 = &unk_46EF43E2E713;
      a51 = sub_46EF42E2BE80;
      a52 = &unk_46EF43E2E227;
      a53 = &unk_46EF43E31B80;
      a54 = &unk_46EF42E2BF50;
      a55 = &unk_46EF43E2E227;
      a56 = &unk_46EF43E2E591;
      a57 = sub_46EF42E2BF60;
      a58 = &unk_46EF43E2E227;
      a59 = &unk_46EF43E2E597;
      a60 = sub_46EF42E2E240;
      a61 = &unk_46EF43E2E227;
      a62 = &unk_46EF43E2E5A0;
      a63 = sub_46EF42E2E340;
      a64 = &unk_46EF43E2E227;
      STACK[0x5D0] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0x5D8] = (unsigned __int64)sub_46EF42E2EF40;
      STACK[0x5E0] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x5E8] = (unsigned __int64)&unk_46EF43E33185;
      STACK[0x5F0] = (unsigned __int64)sub_46EF42E301B0;
      STACK[0x5F8] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x600] = (unsigned __int64)&unk_46EF43E3318B;
      STACK[0x608] = (unsigned __int64)sub_46EF42E32690;
      STACK[0x610] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x618] = (unsigned __int64)&unk_46EF43E331A0;
      STACK[0x620] = (unsigned __int64)sub_46EF42E32760;
      STACK[0x628] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x630] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0x638] = (unsigned __int64)sub_46EF42E33360;
      STACK[0x640] = (unsigned __int64)&unk_46EF43E2E587;
      STACK[0x648] = (unsigned __int64)&unk_46EF43E2E238;
      STACK[0x650] = (unsigned __int64)sub_46EF42E345D0;
      STACK[0x658] = (unsigned __int64)&unk_46EF43E2E2C0;
      STACK[0x660] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0x668] = (unsigned __int64)sub_46EF42E35490;
      STACK[0x670] = (unsigned __int64)&unk_46EF43E2E612;
      STACK[0x678] = (unsigned __int64)&unk_46EF43E2E250;
      STACK[0x680] = (unsigned __int64)sub_46EF42E384C0;
      STACK[0x688] = (unsigned __int64)&unk_46EF43E2E2C0;
      STACK[0x690] = (unsigned __int64)&unk_46EF43E2E270;
      STACK[0x698] = (unsigned __int64)sub_46EF42E38CA0;
      STACK[0x6A0] = (unsigned __int64)&unk_46EF43E2E354;
      STACK[0x6A8] = (unsigned __int64)&unk_46EF43E2E270;
      STACK[0x6B0] = (unsigned __int64)sub_46EF42E39120;
      STACK[0x6B8] = (unsigned __int64)&unk_46EF43E2E562;
      STACK[0x6C0] = (unsigned __int64)&unk_46EF43E2E2D0;
      STACK[0x6C8] = (unsigned __int64)sub_46EF42E39500;
      STACK[0x6D0] = (unsigned __int64)&unk_46EF43E2E2C0;
      STACK[0x6D8] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0x6E0] = (unsigned __int64)sub_46EF42E3B4E0;
      STACK[0x6E8] = (unsigned __int64)&unk_46EF43E2E354;
      STACK[0x6F0] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0x6F8] = (unsigned __int64)sub_46EF42E3BC60;
      STACK[0x700] = (unsigned __int64)&unk_46EF43E2E56A;
      STACK[0x708] = (unsigned __int64)&unk_46EF43E2E360;
      STACK[0x710] = (unsigned __int64)sub_46EF42E3C0C0;
      STACK[0x718] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x720] = (unsigned __int64)&unk_46EF43E2E380;
      STACK[0x728] = (unsigned __int64)sub_46EF42E3F5E0;
      STACK[0x730] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x738] = (unsigned __int64)&unk_46EF43E2E420;
      STACK[0x740] = (unsigned __int64)sub_46EF42E413F0;
      STACK[0x748] = (unsigned __int64)&unk_46EF43E2E354;
      STACK[0x750] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0x758] = (unsigned __int64)sub_46EF42E41A70;
      STACK[0x760] = (unsigned __int64)&unk_46EF43E48A10;
      STACK[0x768] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0x770] = (unsigned __int64)sub_46EF42E42C20;
      result = (__int64 *)(*(__int64 (__fastcall **)(__int64, __int64, void **, __int64))(*(_QWORD *)v66 + 1720LL))(
                            v66,
                            v65,
                            &v67,
                            38);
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
