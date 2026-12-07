__int64 *__fastcall sub_46EF35C3F8E0(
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
        void *a42,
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
  void *v67; // [rsp+328h] [rbp+20h] BYREF

  result = a2;
  v65 = *a3;
  if ( *a3 != 0 )
  {
    v66 = *result;
    if ( *result != 0 )
    {
      *(_OWORD *)&STACK[0x5E8] = 0;
      v67 = &unk_46EF43E2E8A2;
      a5 = &unk_46EF43E3AEC2;
      a6 = sub_46EF362BE490;
      a7 = &unk_46EF43E2E354;
      a8 = &unk_46EF43E3AEC8;
      a9 = sub_46EF362BF240;
      a10 = &unk_46EF43E2E56C;
      a11 = &unk_46EF43E3AED2;
      a12 = sub_46EF362C0AC0;
      a13 = &unk_46EF43E2E568;
      a14 = &unk_46EF43E3AEDC;
      a15 = sub_46EF362C4160;
      a16 = &unk_46EF43E2F340;
      a17 = &unk_46EF43E3AEE2;
      a18 = sub_46EF362C4DD0;
      a19 = &unk_46EF43E2E56E;
      a20 = &unk_46EF43E30C90;
      a21 = sub_46EF362C5D70;
      a22 = &unk_46EF43E2F340;
      a23 = &unk_46EF43E2E23E;
      a24 = sub_46EF362C83B0;
      a25 = &unk_46EF43E2E997;
      a26 = &unk_46EF43E32782;
      a27 = sub_46EF362C8E30;
      a28 = &unk_46EF43E2E978;
      a29 = &unk_46EF43E32410;
      a30 = sub_46EF362C9AD0;
      a31 = &unk_46EF43E2E978;
      a32 = &unk_46EF43E3AEEC;
      a33 = sub_46EF362CA680;
      a34 = &unk_46EF43E2F3A1;
      a35 = &unk_46EF43E2E950;
      a36 = sub_46EF362CB200;
      a37 = &unk_46EF43E2E354;
      a38 = &unk_46EF43E3AF00;
      a39 = sub_46EF362CB630;
      a40 = &unk_46EF43E2E227;
      a41 = &unk_46EF43E2E229;
      a42 = &unk_46EF362CC550;
      a43 = &unk_46EF43E2E227;
      a44 = &unk_46EF43E2E591;
      a45 = sub_46EF362CC560;
      a46 = &unk_46EF43E2E227;
      a47 = &unk_46EF43E2E597;
      a48 = sub_46EF362CE840;
      a49 = &unk_46EF43E2E227;
      a50 = &unk_46EF43E2E5A0;
      a51 = sub_46EF362CE940;
      a52 = &unk_46EF43E2E227;
      a53 = &unk_46EF43E2E4C0;
      a54 = sub_46EF362CF540;
      a55 = &unk_46EF43E2E227;
      a56 = &unk_46EF43E2E238;
      a57 = sub_46EF362D07B0;
      a58 = &unk_46EF43E2E227;
      a59 = &unk_46EF43E2E23E;
      a60 = sub_46EF362D1670;
      a61 = &unk_46EF43E2E242;
      a62 = &unk_46EF43E2E250;
      a63 = sub_46EF362D5740;
      a64 = &unk_46EF43E2E227;
      STACK[0x510] = (unsigned __int64)&unk_46EF43E2E270;
      STACK[0x518] = (unsigned __int64)sub_46EF362D5F20;
      STACK[0x520] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x528] = (unsigned __int64)&unk_46EF43E2E270;
      STACK[0x530] = (unsigned __int64)sub_46EF362D63A0;
      STACK[0x538] = (unsigned __int64)&unk_46EF43E2E2C0;
      STACK[0x540] = (unsigned __int64)&unk_46EF43E2E2D0;
      STACK[0x548] = (unsigned __int64)sub_46EF362D6780;
      STACK[0x550] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x558] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0x560] = (unsigned __int64)sub_46EF362D8760;
      STACK[0x568] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x570] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0x578] = (unsigned __int64)sub_46EF362D8EE0;
      STACK[0x580] = (unsigned __int64)&unk_46EF43E2E354;
      STACK[0x588] = (unsigned __int64)&unk_46EF43E2E360;
      STACK[0x590] = (unsigned __int64)sub_46EF362D9340;
      STACK[0x598] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x5A0] = (unsigned __int64)&unk_46EF43E2E380;
      STACK[0x5A8] = (unsigned __int64)sub_46EF362DC860;
      STACK[0x5B0] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x5B8] = (unsigned __int64)&unk_46EF43E2E420;
      STACK[0x5C0] = (unsigned __int64)sub_46EF362DE680;
      STACK[0x5C8] = (unsigned __int64)&unk_46EF43E2E242;
      STACK[0x5D0] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0x5D8] = (unsigned __int64)sub_46EF362DED00;
      STACK[0x5E0] = (unsigned __int64)&unk_46EF43E3AF20;
      STACK[0x5E8] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0x5F0] = (unsigned __int64)sub_46EF362DFEB0;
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
