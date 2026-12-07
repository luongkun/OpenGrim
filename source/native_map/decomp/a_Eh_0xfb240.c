__int64 *__fastcall sub_46EF35BEB240(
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
        void *a18,
        void *a19,
        void *a20,
        void *a21,
        void *a22,
        void *a23,
        void *a24,
        void *a25,
        void *a26,
        __int64 (__fastcall *a27)(),
        void *a28,
        void *a29,
        __int64 (__fastcall *a30)(),
        void *a31,
        void *a32,
        void *a33,
        void *a34,
        void *a35,
        __int64 (__fastcall *a36)(),
        void *a37,
        void *a38,
        void *a39,
        void *a40,
        void *a41,
        __int64 (__fastcall *a42)(),
        void *a43,
        void *a44,
        void *a45,
        void *a46,
        void *a47,
        __int64 (__fastcall *a48)(),
        void *a49,
        void *a50,
        void *a51,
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
  void *v67; // [rsp+318h] [rbp+20h] BYREF

  result = a2;
  v65 = *a3;
  if ( *a3 != 0 )
  {
    v66 = *result;
    if ( *result != 0 )
    {
      *(_OWORD *)&STACK[0x5D8] = 0;
      v67 = &unk_46EF43E2EDEA;
      a5 = &unk_46EF43E308F2;
      a6 = sub_46EF3851B660;
      a7 = &unk_46EF43E2F33C;
      a8 = &unk_46EF43E30900;
      a9 = sub_46EF385310E0;
      a10 = &unk_46EF43E30920;
      a11 = &unk_46EF43E30932;
      a12 = sub_46EF385311C0;
      a13 = &unk_46EF43E30950;
      a14 = &unk_46EF43E30970;
      a15 = sub_46EF385328B0;
      a16 = &unk_46EF43E30990;
      a17 = &unk_46EF43E309B0;
      a18 = &unk_46EF38535760;
      a19 = &unk_46EF43E309E0;
      a20 = &unk_46EF43E2F009;
      a21 = &unk_46EF38535770;
      a22 = &unk_46EF43E30A00;
      a23 = &unk_46EF43E2E23E;
      a24 = &unk_46EF38535780;
      a25 = &unk_46EF43E30A20;
      a26 = &unk_46EF43E30A31;
      a27 = sub_46EF38535790;
      a28 = &unk_46EF43E30A40;
      a29 = &unk_46EF43E30A51;
      a30 = sub_46EF38536310;
      a31 = &unk_46EF43E30A60;
      a32 = &unk_46EF43E2E23E;
      a33 = &unk_46EF38537140;
      a34 = &unk_46EF43E30A80;
      a35 = &unk_46EF43E30A91;
      a36 = sub_46EF38537150;
      a37 = &unk_46EF43E30AA0;
      a38 = &unk_46EF43E2E23E;
      a39 = &unk_46EF38537E20;
      a40 = &unk_46EF43E30AC0;
      a41 = &unk_46EF43E30AD1;
      a42 = sub_46EF38537E30;
      a43 = &unk_46EF43E30AE0;
      a44 = &unk_46EF43E30AF1;
      a45 = &unk_46EF38538B80;
      a46 = &unk_46EF43E30B00;
      a47 = &unk_46EF43E30B20;
      a48 = sub_46EF38538B90;
      a49 = &unk_46EF43E30B30;
      a50 = &unk_46EF43E309B0;
      a51 = &unk_46EF3853A430;
      a52 = &unk_46EF43E30B50;
      a53 = &unk_46EF43E2E23E;
      a54 = &unk_46EF3853A440;
      a55 = &unk_46EF43E2E227;
      a56 = &unk_46EF43E2E238;
      a57 = sub_46EF3853A450;
      a58 = &unk_46EF43E2E227;
      a59 = &unk_46EF43E2E23E;
      a60 = sub_46EF3853B310;
      a61 = &unk_46EF43E2E242;
      a62 = &unk_46EF43E2E250;
      a63 = sub_46EF3853EE80;
      a64 = &unk_46EF43E2E227;
      STACK[0x500] = (unsigned __int64)&unk_46EF43E2E270;
      STACK[0x508] = (unsigned __int64)sub_46EF3853F660;
      STACK[0x510] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x518] = (unsigned __int64)&unk_46EF43E2E270;
      STACK[0x520] = (unsigned __int64)sub_46EF3853FAE0;
      STACK[0x528] = (unsigned __int64)&unk_46EF43E2E2C0;
      STACK[0x530] = (unsigned __int64)&unk_46EF43E2E2D0;
      STACK[0x538] = (unsigned __int64)sub_46EF3853FEC0;
      STACK[0x540] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x548] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0x550] = (unsigned __int64)sub_46EF38541EA0;
      STACK[0x558] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x560] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0x568] = (unsigned __int64)sub_46EF38542620;
      STACK[0x570] = (unsigned __int64)&unk_46EF43E2E354;
      STACK[0x578] = (unsigned __int64)&unk_46EF43E2E360;
      STACK[0x580] = (unsigned __int64)sub_46EF38542A80;
      STACK[0x588] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x590] = (unsigned __int64)&unk_46EF43E2E380;
      STACK[0x598] = (unsigned __int64)sub_46EF38545FA0;
      STACK[0x5A0] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x5A8] = (unsigned __int64)&unk_46EF43E2E420;
      STACK[0x5B0] = (unsigned __int64)sub_46EF38547DF0;
      STACK[0x5B8] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x5C0] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0x5C8] = (unsigned __int64)sub_46EF385484A0;
      STACK[0x5D0] = (unsigned __int64)&unk_46EF43E30B70;
      STACK[0x5D8] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0x5E0] = (unsigned __int64)sub_46EF38549650;
      result = (__int64 *)(*(__int64 (__fastcall **)(__int64, __int64, void **, __int64))(*(_QWORD *)v66 + 1720LL))(
                            v66,
                            v65,
                            &v67,
                            30);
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
