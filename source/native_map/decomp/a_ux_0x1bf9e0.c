__int64 *__fastcall sub_46EF35CAF9E0(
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
        void *a57,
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
  void *v67; // [rsp+418h] [rbp+20h] BYREF

  result = a2;
  v65 = *a3;
  if ( *a3 != 0 )
  {
    v66 = *result;
    if ( *result != 0 )
    {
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
      *(_OWORD *)&STACK[0x7A8] = 0;
      *(_OWORD *)&STACK[0x7B8] = 0;
      *(_OWORD *)&STACK[0x7C8] = 0;
      v67 = &unk_46EF43E2EDFF;
      a5 = &unk_46EF43E2E23E;
      a6 = sub_46EF41A96580;
      a7 = &unk_46EF43E2E978;
      a8 = &unk_46EF43E2E23E;
      a9 = sub_46EF41A96A60;
      a10 = &unk_46EF43E2EDEA;
      a11 = &unk_46EF43E3FCE2;
      a12 = sub_46EF41A96DB0;
      a13 = &unk_46EF43E2E587;
      a14 = &unk_46EF43E2EDDE;
      a15 = sub_46EF41A9A100;
      a16 = &unk_46EF43E2F33E;
      a17 = &unk_46EF43E333E6;
      a18 = sub_46EF41A9C960;
      a19 = &unk_46EF43E2E8A2;
      a20 = &unk_46EF43E2E210;
      a21 = sub_46EF41AAB580;
      a22 = &unk_46EF43E2EDFF;
      a23 = &unk_46EF43E2E980;
      a24 = sub_46EF41AAD010;
      a25 = &unk_46EF43E2E589;
      a26 = &unk_46EF43E2E980;
      a27 = sub_46EF41AAE5C0;
      a28 = &unk_46EF43E2EDEC;
      a29 = &unk_46EF43E2FD70;
      a30 = sub_46EF41AAFB10;
      a31 = &unk_46EF43E2F4EC;
      a32 = &unk_46EF43E2E210;
      a33 = sub_46EF41AB7330;
      a34 = &unk_46EF43E2E85E;
      a35 = &unk_46EF43E2E950;
      a36 = sub_46EF41AB9F20;
      a37 = &unk_46EF43E2EDEE;
      a38 = &unk_46EF43E2E950;
      a39 = sub_46EF41AC0040;
      a40 = &unk_46EF43E2E717;
      a41 = &unk_46EF43E2E210;
      a42 = sub_46EF41AC69B0;
      a43 = &unk_46EF43E3F00D;
      a44 = &unk_46EF43E3EA80;
      a45 = sub_46EF41ACD430;
      a46 = &unk_46EF43E3EA69;
      a47 = &unk_46EF43E3EA80;
      a48 = sub_46EF41ACFC80;
      a49 = &unk_46EF43E311B1;
      a50 = &unk_46EF43E3EA80;
      a51 = sub_46EF41AD24D0;
      a52 = &unk_46EF43E2F7E8;
      a53 = &unk_46EF43E3EA80;
      a54 = sub_46EF41AD4D20;
      a55 = &unk_46EF43E2E227;
      a56 = &unk_46EF43E2E229;
      a57 = &unk_46EF41AD7570;
      a58 = &unk_46EF43E2E227;
      a59 = &unk_46EF43E2EC80;
      a60 = sub_46EF41AD7580;
      a61 = &unk_46EF43E2E227;
      a62 = &unk_46EF43E2ECA0;
      a63 = sub_46EF41AD7D10;
      a64 = &unk_46EF43E2E227;
      STACK[0x600] = (unsigned __int64)&unk_46EF43E2ECC0;
      STACK[0x608] = (unsigned __int64)sub_46EF41AD9A10;
      STACK[0x610] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x618] = (unsigned __int64)&unk_46EF43E2ECF0;
      STACK[0x620] = (unsigned __int64)sub_46EF41AD9AE0;
      STACK[0x628] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x630] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0x638] = (unsigned __int64)sub_46EF41ADA620;
      STACK[0x640] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x648] = (unsigned __int64)&unk_46EF43E2E591;
      STACK[0x650] = (unsigned __int64)sub_46EF41ADB7D0;
      STACK[0x658] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x660] = (unsigned __int64)&unk_46EF43E2E597;
      STACK[0x668] = (unsigned __int64)sub_46EF41ADDAB0;
      STACK[0x670] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x678] = (unsigned __int64)&unk_46EF43E2E5A0;
      STACK[0x680] = (unsigned __int64)sub_46EF41ADDB80;
      STACK[0x688] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x690] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0x698] = (unsigned __int64)sub_46EF41ADE780;
      STACK[0x6A0] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x6A8] = (unsigned __int64)&unk_46EF43E2E238;
      STACK[0x6B0] = (unsigned __int64)sub_46EF41ADF9F0;
      STACK[0x6B8] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x6C0] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0x6C8] = (unsigned __int64)sub_46EF41AE08B0;
      STACK[0x6D0] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x6D8] = (unsigned __int64)&unk_46EF43E2E250;
      STACK[0x6E0] = (unsigned __int64)sub_46EF41AE6140;
      STACK[0x6E8] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x6F0] = (unsigned __int64)&unk_46EF43E2E270;
      STACK[0x6F8] = (unsigned __int64)sub_46EF41AE6920;
      STACK[0x700] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x708] = (unsigned __int64)&unk_46EF43E2E270;
      STACK[0x710] = (unsigned __int64)sub_46EF41AE6DA0;
      STACK[0x718] = (unsigned __int64)&unk_46EF43E2E2C0;
      STACK[0x720] = (unsigned __int64)&unk_46EF43E2E2D0;
      STACK[0x728] = (unsigned __int64)sub_46EF41AE7180;
      STACK[0x730] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x738] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0x740] = (unsigned __int64)sub_46EF41AE9160;
      STACK[0x748] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x750] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0x758] = (unsigned __int64)sub_46EF41AE98E0;
      STACK[0x760] = (unsigned __int64)&unk_46EF43E2E354;
      STACK[0x768] = (unsigned __int64)&unk_46EF43E2E360;
      STACK[0x770] = (unsigned __int64)sub_46EF41AE9D40;
      STACK[0x778] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x780] = (unsigned __int64)&unk_46EF43E2E380;
      STACK[0x788] = (unsigned __int64)sub_46EF41AED260;
      STACK[0x790] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x798] = (unsigned __int64)&unk_46EF43E2E420;
      STACK[0x7A0] = (unsigned __int64)sub_46EF41AEF080;
      STACK[0x7A8] = (unsigned __int64)&unk_46EF43E2E2C0;
      STACK[0x7B0] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0x7B8] = (unsigned __int64)sub_46EF41AEF700;
      STACK[0x7C0] = (unsigned __int64)&unk_46EF43E48030;
      STACK[0x7C8] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0x7D0] = (unsigned __int64)sub_46EF41AF08B0;
      result = (__int64 *)(*(__int64 (__fastcall **)(__int64, __int64, void **, __int64))(*(_QWORD *)v66 + 1720LL))(
                            v66,
                            v65,
                            &v67,
                            40);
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
