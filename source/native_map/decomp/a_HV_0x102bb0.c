__int64 *__fastcall sub_46EF35BF2BB0(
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
  void *v67; // [rsp+348h] [rbp+20h] BYREF

  result = a2;
  v65 = *a3;
  if ( *a3 != 0 )
  {
    v66 = *result;
    if ( *result != 0 )
    {
      *(_OWORD *)&STACK[0x608] = 0;
      *(_OWORD *)&STACK[0x618] = 0;
      *(_OWORD *)&STACK[0x628] = 0;
      *(_OWORD *)&STACK[0x638] = 0;
      v67 = &unk_46EF43E2F33E;
      a5 = &unk_46EF43E31FC0;
      a6 = sub_46EF3AD33250;
      a7 = &unk_46EF43E2E978;
      a8 = &unk_46EF43E2E570;
      a9 = sub_46EF3AD33350;
      a10 = &unk_46EF43E2F10D;
      a11 = &unk_46EF43E2E210;
      a12 = sub_46EF3AD346D0;
      a13 = &unk_46EF43E2E56E;
      a14 = &unk_46EF43E2E210;
      a15 = sub_46EF3AD33450;
      a16 = &unk_46EF43E2E75B;
      a17 = &unk_46EF43E2E570;
      a18 = sub_46EF3AD3DED0;
      a19 = &unk_46EF43E2E58B;
      a20 = &unk_46EF43E2F950;
      a21 = sub_46EF3AD45190;
      a22 = &unk_46EF43E2E717;
      a23 = &unk_46EF43E2F950;
      a24 = sub_46EF3AD460C0;
      a25 = &unk_46EF43E2E56C;
      a26 = &unk_46EF43E2E570;
      a27 = sub_46EF3AD499D0;
      a28 = &unk_46EF43E2E562;
      a29 = &unk_46EF43E2E210;
      a30 = sub_46EF3AD50620;
      a31 = &unk_46EF43E2E56E;
      a32 = &unk_46EF43E2E570;
      a33 = sub_46EF3AD516A0;
      a34 = &unk_46EF43E2E8D8;
      a35 = &unk_46EF43E2E210;
      a36 = sub_46EF3AD55360;
      a37 = &unk_46EF43E2EDE8;
      a38 = &unk_46EF43E2E570;
      a39 = sub_46EF3AD5CA40;
      a40 = &unk_46EF43E2F09F;
      a41 = &unk_46EF43E2F950;
      a42 = sub_46EF3AD67670;
      a43 = &unk_46EF43E2F3F2;
      a44 = &unk_46EF43E2E210;
      a45 = sub_46EF3AD6F330;
      a46 = &unk_46EF43E2E227;
      a47 = &unk_46EF43E2E229;
      a48 = &unk_46EF3AD71EF0;
      a49 = &unk_46EF43E2E227;
      a50 = &unk_46EF43E2E591;
      a51 = sub_46EF3AD71F00;
      a52 = &unk_46EF43E2E227;
      a53 = &unk_46EF43E2E597;
      a54 = sub_46EF3AD741E0;
      a55 = &unk_46EF43E2E227;
      a56 = &unk_46EF43E2E5A0;
      a57 = sub_46EF3AD742E0;
      a58 = &unk_46EF43E2E227;
      a59 = &unk_46EF43E2E4C0;
      a60 = sub_46EF3AD74EE0;
      a61 = &unk_46EF43E2E227;
      a62 = &unk_46EF43E2E238;
      a63 = sub_46EF3AD76150;
      a64 = &unk_46EF43E2E227;
      STACK[0x530] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0x538] = (unsigned __int64)sub_46EF3AD77010;
      STACK[0x540] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x548] = (unsigned __int64)&unk_46EF43E2E250;
      STACK[0x550] = (unsigned __int64)sub_46EF3AD79670;
      STACK[0x558] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x560] = (unsigned __int64)&unk_46EF43E2E270;
      STACK[0x568] = (unsigned __int64)sub_46EF3AD79E50;
      STACK[0x570] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x578] = (unsigned __int64)&unk_46EF43E2E270;
      STACK[0x580] = (unsigned __int64)sub_46EF3AD7A2D0;
      STACK[0x588] = (unsigned __int64)&unk_46EF43E2E2C0;
      STACK[0x590] = (unsigned __int64)&unk_46EF43E2E2D0;
      STACK[0x598] = (unsigned __int64)sub_46EF3AD7A6B0;
      STACK[0x5A0] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x5A8] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0x5B0] = (unsigned __int64)sub_46EF3AD7C690;
      STACK[0x5B8] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x5C0] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0x5C8] = (unsigned __int64)sub_46EF3AD7CE10;
      STACK[0x5D0] = (unsigned __int64)&unk_46EF43E2E354;
      STACK[0x5D8] = (unsigned __int64)&unk_46EF43E2E360;
      STACK[0x5E0] = (unsigned __int64)sub_46EF3AD7D270;
      STACK[0x5E8] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x5F0] = (unsigned __int64)&unk_46EF43E2E380;
      STACK[0x5F8] = (unsigned __int64)sub_46EF3AD80790;
      STACK[0x600] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x608] = (unsigned __int64)&unk_46EF43E2E420;
      STACK[0x610] = (unsigned __int64)sub_46EF3AD825B0;
      STACK[0x618] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x620] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0x628] = (unsigned __int64)sub_46EF3AD82C30;
      STACK[0x630] = (unsigned __int64)&unk_46EF43E31FE0;
      STACK[0x638] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0x640] = (unsigned __int64)sub_46EF3AD83DE0;
      result = (__int64 *)(*(__int64 (__fastcall **)(__int64, __int64, void **, __int64))(*(_QWORD *)v66 + 1720LL))(
                            v66,
                            v65,
                            &v67,
                            32);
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
