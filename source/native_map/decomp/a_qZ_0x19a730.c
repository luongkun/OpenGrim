__int64 *__fastcall sub_46EF35C8A730(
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
  void *v67; // [rsp+398h] [rbp+20h] BYREF

  result = a2;
  v65 = *a3;
  if ( *a3 != 0 )
  {
    v66 = *result;
    if ( *result != 0 )
    {
      *(_OWORD *)&STACK[0x658] = 0;
      *(_OWORD *)&STACK[0x668] = 0;
      *(_OWORD *)&STACK[0x678] = 0;
      *(_OWORD *)&STACK[0x688] = 0;
      *(_OWORD *)&STACK[0x698] = 0;
      *(_OWORD *)&STACK[0x6A8] = 0;
      *(_OWORD *)&STACK[0x6B8] = 0;
      *(_OWORD *)&STACK[0x6C8] = 0;
      v67 = &unk_46EF43E2F2B4;
      a5 = &unk_46EF43E32A42;
      a6 = sub_46EF3F92D430;
      a7 = &unk_46EF43E2E8A2;
      a8 = &unk_46EF43E44952;
      a9 = sub_46EF3F94A8D0;
      a10 = &unk_46EF43E2E8D8;
      a11 = &unk_46EF43E4495C;
      a12 = sub_46EF3F955C00;
      a13 = &unk_46EF43E2E562;
      a14 = &unk_46EF43E2E23E;
      a15 = sub_46EF3F95A660;
      a16 = &unk_46EF43E2E997;
      a17 = &unk_46EF43E44970;
      a18 = sub_46EF3F95B190;
      a19 = &unk_46EF43E2EDEE;
      a20 = &unk_46EF43E44970;
      a21 = sub_46EF3F95BDD0;
      a22 = &unk_46EF43E2E85E;
      a23 = &unk_46EF43E2E570;
      a24 = sub_46EF3F9762C0;
      a25 = &unk_46EF43E2F2B4;
      a26 = &unk_46EF43E2E210;
      a27 = sub_46EF3F97C3A0;
      a28 = &unk_46EF43E2E997;
      a29 = &unk_46EF43E2E980;
      a30 = sub_46EF3F97C600;
      a31 = &unk_46EF43E2E562;
      a32 = &unk_46EF43E2E980;
      a33 = sub_46EF3F97FDA0;
      a34 = &unk_46EF43E2E737;
      a35 = &unk_46EF43E2F2E0;
      a36 = sub_46EF3F9977C0;
      a37 = &unk_46EF43E2E562;
      a38 = &unk_46EF43E2E210;
      a39 = sub_46EF3F998540;
      a40 = &unk_46EF43E2F09F;
      a41 = &unk_46EF43E2E210;
      a42 = sub_46EF3F9A5E30;
      a43 = &unk_46EF43E2E8F7;
      a44 = &unk_46EF43E2E210;
      a45 = sub_46EF3F9B4D70;
      a46 = &unk_46EF43E2EDD2;
      a47 = &unk_46EF43E2E570;
      a48 = sub_46EF3F9C4520;
      a49 = &unk_46EF43E2E568;
      a50 = &unk_46EF43E2E570;
      a51 = sub_46EF3F9C8E60;
      a52 = &unk_46EF43E2E227;
      a53 = &unk_46EF43E2E229;
      a54 = &unk_46EF3F9CDCD0;
      a55 = &unk_46EF43E2E242;
      a56 = &unk_46EF43E2EC80;
      a57 = sub_46EF3F9CDCE0;
      a58 = &unk_46EF43E2E242;
      a59 = &unk_46EF43E2E591;
      a60 = sub_46EF3F9CE470;
      a61 = &unk_46EF43E2E242;
      a62 = &unk_46EF43E2E597;
      a63 = sub_46EF3F9D0750;
      a64 = &unk_46EF43E2E242;
      STACK[0x580] = (unsigned __int64)&unk_46EF43E2E5A0;
      STACK[0x588] = (unsigned __int64)sub_46EF3F9D0850;
      STACK[0x590] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x598] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0x5A0] = (unsigned __int64)sub_46EF3F9D1450;
      STACK[0x5A8] = (unsigned __int64)&unk_46EF43E2E587;
      STACK[0x5B0] = (unsigned __int64)&unk_46EF43E2E238;
      STACK[0x5B8] = (unsigned __int64)sub_46EF3F9D26C0;
      STACK[0x5C0] = (unsigned __int64)&unk_46EF43E2E2C0;
      STACK[0x5C8] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0x5D0] = (unsigned __int64)sub_46EF3F9D3580;
      STACK[0x5D8] = (unsigned __int64)&unk_46EF43E2E612;
      STACK[0x5E0] = (unsigned __int64)&unk_46EF43E2E250;
      STACK[0x5E8] = (unsigned __int64)sub_46EF3F9D9780;
      STACK[0x5F0] = (unsigned __int64)&unk_46EF43E2E2C0;
      STACK[0x5F8] = (unsigned __int64)&unk_46EF43E2E270;
      STACK[0x600] = (unsigned __int64)sub_46EF3F9D9F60;
      STACK[0x608] = (unsigned __int64)&unk_46EF43E2E354;
      STACK[0x610] = (unsigned __int64)&unk_46EF43E2E270;
      STACK[0x618] = (unsigned __int64)sub_46EF3F9DA3E0;
      STACK[0x620] = (unsigned __int64)&unk_46EF43E2E562;
      STACK[0x628] = (unsigned __int64)&unk_46EF43E2E2D0;
      STACK[0x630] = (unsigned __int64)sub_46EF3F9DA7C0;
      STACK[0x638] = (unsigned __int64)&unk_46EF43E2E2C0;
      STACK[0x640] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0x648] = (unsigned __int64)sub_46EF3F9DC7A0;
      STACK[0x650] = (unsigned __int64)&unk_46EF43E2E354;
      STACK[0x658] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0x660] = (unsigned __int64)sub_46EF3F9DCF20;
      STACK[0x668] = (unsigned __int64)&unk_46EF43E2E56A;
      STACK[0x670] = (unsigned __int64)&unk_46EF43E2E360;
      STACK[0x678] = (unsigned __int64)sub_46EF3F9DD380;
      STACK[0x680] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x688] = (unsigned __int64)&unk_46EF43E2E380;
      STACK[0x690] = (unsigned __int64)sub_46EF3F9E08A0;
      STACK[0x698] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x6A0] = (unsigned __int64)&unk_46EF43E2E420;
      STACK[0x6A8] = (unsigned __int64)sub_46EF3F9E26C0;
      STACK[0x6B0] = (unsigned __int64)&unk_46EF43E2E354;
      STACK[0x6B8] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0x6C0] = (unsigned __int64)sub_46EF3F9E2D40;
      STACK[0x6C8] = (unsigned __int64)&unk_46EF43E44990;
      STACK[0x6D0] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0x6D8] = (unsigned __int64)sub_46EF3F9E3EF0;
      result = (__int64 *)(*(__int64 (__fastcall **)(__int64, __int64, void **, __int64))(*(_QWORD *)v66 + 1720LL))(
                            v66,
                            v65,
                            &v67,
                            35);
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
