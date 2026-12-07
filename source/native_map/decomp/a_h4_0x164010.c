__int64 *__fastcall sub_46EF35C54010(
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
        void *a48,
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
  void *v67; // [rsp+378h] [rbp+20h] BYREF

  result = a2;
  v65 = *a3;
  if ( *a3 != 0 )
  {
    v66 = *result;
    if ( *result != 0 )
    {
      *(_OWORD *)&STACK[0x638] = 0;
      *(_OWORD *)&STACK[0x648] = 0;
      *(_OWORD *)&STACK[0x658] = 0;
      *(_OWORD *)&STACK[0x668] = 0;
      *(_OWORD *)&STACK[0x678] = 0;
      v67 = &unk_46EF43E2E978;
      a5 = &unk_46EF43E2E23E;
      a6 = sub_46EF3969B520;
      a7 = &unk_46EF43E2E1FF;
      a8 = &unk_46EF43E2EDDE;
      a9 = sub_46EF3969BA00;
      a10 = &unk_46EF43E2E75B;
      a11 = &unk_46EF43E314C6;
      a12 = sub_46EF396AD4F0;
      a13 = &unk_46EF43E2F4EC;
      a14 = &unk_46EF43E3E562;
      a15 = sub_46EF3969BCC0;
      a16 = &unk_46EF43E2F3A1;
      a17 = &unk_46EF43E3E56C;
      a18 = sub_46EF396AD7B0;
      a19 = &unk_46EF43E2E978;
      a20 = &unk_46EF43E323B9;
      a21 = sub_46EF396B5570;
      a22 = &unk_46EF43E2E354;
      a23 = &unk_46EF43E2E210;
      a24 = sub_46EF396BC8D0;
      a25 = &unk_46EF43E2E717;
      a26 = &unk_46EF43E2E570;
      a27 = sub_46EF396C20C0;
      a28 = &unk_46EF43E2E2C0;
      a29 = &unk_46EF43E2E210;
      a30 = sub_46EF396C6430;
      a31 = &unk_46EF43E2EDEC;
      a32 = &unk_46EF43E2E210;
      a33 = sub_46EF396C87B0;
      a34 = &unk_46EF43E35F81;
      a35 = &unk_46EF43E3EA62;
      a36 = sub_46EF396CB200;
      a37 = &unk_46EF43E3EA69;
      a38 = &unk_46EF43E3EA80;
      a39 = sub_46EF396D4710;
      a40 = &unk_46EF43E311B1;
      a41 = &unk_46EF43E3EA80;
      a42 = sub_46EF396D85B0;
      a43 = &unk_46EF43E2F7E8;
      a44 = &unk_46EF43E3EA97;
      a45 = sub_46EF396DA430;
      a46 = &unk_46EF43E2E227;
      a47 = &unk_46EF43E2E229;
      a48 = &unk_46EF396DAF10;
      a49 = &unk_46EF43E2E227;
      a50 = &unk_46EF43E2EC80;
      a51 = sub_46EF396DAF20;
      a52 = &unk_46EF43E2E227;
      a53 = &unk_46EF43E2E591;
      a54 = sub_46EF396DB6B0;
      a55 = &unk_46EF43E2E227;
      a56 = &unk_46EF43E2E597;
      a57 = sub_46EF396DD990;
      a58 = &unk_46EF43E2E227;
      a59 = &unk_46EF43E2E5A0;
      a60 = sub_46EF396DDA60;
      a61 = &unk_46EF43E2E227;
      a62 = &unk_46EF43E2E4C0;
      a63 = sub_46EF396DE660;
      a64 = &unk_46EF43E2E227;
      STACK[0x560] = (unsigned __int64)&unk_46EF43E2E238;
      STACK[0x568] = (unsigned __int64)sub_46EF396DF8D0;
      STACK[0x570] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x578] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0x580] = (unsigned __int64)sub_46EF396E0790;
      STACK[0x588] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x590] = (unsigned __int64)&unk_46EF43E2E250;
      STACK[0x598] = (unsigned __int64)sub_46EF396E7C90;
      STACK[0x5A0] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x5A8] = (unsigned __int64)&unk_46EF43E2E270;
      STACK[0x5B0] = (unsigned __int64)sub_46EF396E8470;
      STACK[0x5B8] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x5C0] = (unsigned __int64)&unk_46EF43E2E270;
      STACK[0x5C8] = (unsigned __int64)sub_46EF396E88F0;
      STACK[0x5D0] = (unsigned __int64)&unk_46EF43E2E2C0;
      STACK[0x5D8] = (unsigned __int64)&unk_46EF43E2E2D0;
      STACK[0x5E0] = (unsigned __int64)sub_46EF396E8CD0;
      STACK[0x5E8] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x5F0] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0x5F8] = (unsigned __int64)sub_46EF396EACB0;
      STACK[0x600] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x608] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0x610] = (unsigned __int64)sub_46EF396EB430;
      STACK[0x618] = (unsigned __int64)&unk_46EF43E2E354;
      STACK[0x620] = (unsigned __int64)&unk_46EF43E2E360;
      STACK[0x628] = (unsigned __int64)sub_46EF396EB890;
      STACK[0x630] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x638] = (unsigned __int64)&unk_46EF43E2E380;
      STACK[0x640] = (unsigned __int64)sub_46EF396EEDB0;
      STACK[0x648] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x650] = (unsigned __int64)&unk_46EF43E2E420;
      STACK[0x658] = (unsigned __int64)sub_46EF396F0BD0;
      STACK[0x660] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x668] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0x670] = (unsigned __int64)sub_46EF396F1250;
      STACK[0x678] = (unsigned __int64)&unk_46EF43E3EAA0;
      STACK[0x680] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0x688] = (unsigned __int64)sub_46EF396F2400;
      result = (__int64 *)(*(__int64 (__fastcall **)(__int64, __int64, void **, __int64))(*(_QWORD *)v66 + 1720LL))(
                            v66,
                            v65,
                            &v67,
                            33);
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
