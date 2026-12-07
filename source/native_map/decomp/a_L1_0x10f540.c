__int64 *__fastcall sub_46EF35BFF540(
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
  void *v67; // [rsp+408h] [rbp+20h] BYREF

  result = a2;
  v65 = *a3;
  if ( *a3 != 0 )
  {
    v66 = *result;
    if ( *result != 0 )
    {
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
      *(_OWORD *)&STACK[0x798] = 0;
      v67 = &unk_46EF43E2E56A;
      a5 = &unk_46EF43E333D2;
      a6 = sub_46EF3BD11A80;
      a7 = &unk_46EF43E2E56E;
      a8 = &unk_46EF43E333DC;
      a9 = sub_46EF3BD17DC0;
      a10 = &unk_46EF43E2E75B;
      a11 = &unk_46EF43E333E6;
      a12 = sub_46EF3BD1DAE0;
      a13 = &unk_46EF43E2E242;
      a14 = &unk_46EF43E31DB0;
      a15 = sub_46EF3BD1DE90;
      a16 = &unk_46EF43E2EDEE;
      a17 = &unk_46EF43E333F0;
      a18 = sub_46EF3BD1E010;
      a19 = &unk_46EF43E2E781;
      a20 = &unk_46EF43E333FB;
      a21 = sub_46EF3BD1F1D0;
      a22 = &unk_46EF43E2E717;
      a23 = &unk_46EF43E2E564;
      a24 = sub_46EF3BD206E0;
      a25 = &unk_46EF43E2E978;
      a26 = &unk_46EF43E33406;
      a27 = sub_46EF3BD218A0;
      a28 = &unk_46EF43E2F340;
      a29 = &unk_46EF43E31BE2;
      a30 = sub_46EF3BD22A10;
      a31 = &unk_46EF43E2E587;
      a32 = &unk_46EF43E33410;
      a33 = sub_46EF3BD23B80;
      a34 = &unk_46EF43E2F09F;
      a35 = &unk_46EF43E33450;
      a36 = sub_46EF3BD24050;
      a37 = &unk_46EF43E2E711;
      a38 = &unk_46EF43E2E570;
      a39 = sub_46EF3BD25760;
      a40 = &unk_46EF43E2E8F7;
      a41 = &unk_46EF43E33470;
      a42 = sub_46EF3BD2B850;
      a43 = &unk_46EF43E2E75B;
      a44 = &unk_46EF43E33490;
      a45 = sub_46EF3BD2E830;
      a46 = &unk_46EF43E2E562;
      a47 = &unk_46EF43E2E570;
      a48 = sub_46EF3BD2F9C0;
      a49 = &unk_46EF43E2EDFF;
      a50 = &unk_46EF43E2FDD0;
      a51 = sub_46EF3BD323D0;
      a52 = &unk_46EF43E2E612;
      a53 = &unk_46EF43E334BC;
      a54 = sub_46EF3BD33AC0;
      a55 = &unk_46EF43E2E589;
      a56 = &unk_46EF43E334C6;
      a57 = sub_46EF3BD33BC0;
      a58 = &unk_46EF43E2E56E;
      a59 = &unk_46EF43E334CF;
      a60 = sub_46EF3BD33CC0;
      a61 = &unk_46EF43E334E0;
      a62 = &unk_46EF43E33500;
      a63 = sub_46EF3BD33DC0;
      a64 = &unk_46EF43E33540;
      STACK[0x5F0] = (unsigned __int64)&unk_46EF43E31BE2;
      STACK[0x5F8] = (unsigned __int64)sub_46EF3BD341F0;
      STACK[0x600] = (unsigned __int64)&unk_46EF43E33560;
      STACK[0x608] = (unsigned __int64)&unk_46EF43E33406;
      STACK[0x610] = (unsigned __int64)sub_46EF3BD343D0;
      STACK[0x618] = (unsigned __int64)&unk_46EF43E33580;
      STACK[0x620] = (unsigned __int64)&unk_46EF43E33596;
      STACK[0x628] = (unsigned __int64)sub_46EF3BD345B0;
      STACK[0x630] = (unsigned __int64)&unk_46EF43E335B0;
      STACK[0x638] = (unsigned __int64)&unk_46EF43E335D0;
      STACK[0x640] = (unsigned __int64)sub_46EF3BD36710;
      STACK[0x648] = (unsigned __int64)&unk_46EF43E335F0;
      STACK[0x650] = (unsigned __int64)&unk_46EF43E333F0;
      STACK[0x658] = (unsigned __int64)sub_46EF3BD36980;
      STACK[0x660] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x668] = (unsigned __int64)&unk_46EF43E2F8D0;
      STACK[0x670] = (unsigned __int64)&unk_46EF3BD36B60;
      STACK[0x678] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x680] = (unsigned __int64)&unk_46EF43E2E238;
      STACK[0x688] = (unsigned __int64)sub_46EF3BD36B70;
      STACK[0x690] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x698] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0x6A0] = (unsigned __int64)sub_46EF3BD37A30;
      STACK[0x6A8] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x6B0] = (unsigned __int64)&unk_46EF43E2E250;
      STACK[0x6B8] = (unsigned __int64)sub_46EF3BD3AB90;
      STACK[0x6C0] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x6C8] = (unsigned __int64)&unk_46EF43E2E270;
      STACK[0x6D0] = (unsigned __int64)sub_46EF3BD3B370;
      STACK[0x6D8] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x6E0] = (unsigned __int64)&unk_46EF43E2E270;
      STACK[0x6E8] = (unsigned __int64)sub_46EF3BD3B7F0;
      STACK[0x6F0] = (unsigned __int64)&unk_46EF43E2E2C0;
      STACK[0x6F8] = (unsigned __int64)&unk_46EF43E2E2D0;
      STACK[0x700] = (unsigned __int64)sub_46EF3BD3BBD0;
      STACK[0x708] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x710] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0x718] = (unsigned __int64)sub_46EF3BD3DBE0;
      STACK[0x720] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x728] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0x730] = (unsigned __int64)sub_46EF3BD3E360;
      STACK[0x738] = (unsigned __int64)&unk_46EF43E2E354;
      STACK[0x740] = (unsigned __int64)&unk_46EF43E2E360;
      STACK[0x748] = (unsigned __int64)sub_46EF3BD3E7C0;
      STACK[0x750] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x758] = (unsigned __int64)&unk_46EF43E2E380;
      STACK[0x760] = (unsigned __int64)sub_46EF3BD41CE0;
      STACK[0x768] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x770] = (unsigned __int64)&unk_46EF43E2E420;
      STACK[0x778] = (unsigned __int64)sub_46EF3BD43AF0;
      STACK[0x780] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x788] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0x790] = (unsigned __int64)sub_46EF3BD44170;
      STACK[0x798] = (unsigned __int64)&unk_46EF43E33610;
      STACK[0x7A0] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0x7A8] = (unsigned __int64)sub_46EF3BD45320;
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
