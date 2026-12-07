__int64 *__fastcall sub_46EF35CC56C0(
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
  void *v67; // [rsp+2B8h] [rbp+20h] BYREF

  result = a2;
  v65 = *a3;
  if ( *a3 != 0 )
  {
    v66 = *result;
    if ( *result != 0 )
    {
      v67 = &unk_46EF43E2E85E;
      a5 = &unk_46EF43E338E2;
      a6 = sub_46EF42F224F0;
      a7 = &unk_46EF43E2E56C;
      a8 = &unk_46EF43E2E210;
      a9 = sub_46EF42F25E40;
      a10 = &unk_46EF43E2E56E;
      a11 = &unk_46EF43E2E713;
      a12 = sub_46EF42F28630;
      a13 = &unk_46EF43E2EDD2;
      a14 = &unk_46EF43E2F350;
      a15 = sub_46EF42F29B50;
      a16 = &unk_46EF43E2E58D;
      a17 = &unk_46EF43E2E210;
      a18 = sub_46EF42F2B0A0;
      a19 = &unk_46EF43E2EDE8;
      a20 = &unk_46EF43E2E210;
      a21 = sub_46EF42F2BE20;
      a22 = &unk_46EF43E2E997;
      a23 = &unk_46EF43E351E2;
      a24 = sub_46EF42F2DFB0;
      a25 = &unk_46EF43E2F33C;
      a26 = &unk_46EF43E351E2;
      a27 = sub_46EF42F32310;
      a28 = &unk_46EF43E2F3F2;
      a29 = &unk_46EF43E2FF70;
      a30 = sub_46EF42F33850;
      a31 = &unk_46EF43E2EDFF;
      a32 = &unk_46EF43E429BB;
      a33 = sub_46EF42F33950;
      a34 = &unk_46EF43E2E719;
      a35 = &unk_46EF43E429BB;
      a36 = sub_46EF42F33A50;
      a37 = &unk_46EF43E2E999;
      a38 = &unk_46EF43E2F350;
      a39 = sub_46EF42F33B50;
      a40 = &unk_46EF43E2E227;
      a41 = &unk_46EF43E2E229;
      a42 = &unk_46EF42F33C50;
      a43 = &unk_46EF43E2E227;
      a44 = &unk_46EF43E2E238;
      a45 = sub_46EF42F33C60;
      a46 = &unk_46EF43E2E227;
      a47 = &unk_46EF43E2E23E;
      a48 = sub_46EF42F34B20;
      a49 = &unk_46EF43E2E242;
      a50 = &unk_46EF43E2E250;
      a51 = sub_46EF42F37A60;
      a52 = &unk_46EF43E2E227;
      a53 = &unk_46EF43E2E270;
      a54 = sub_46EF42F38240;
      a55 = &unk_46EF43E2E242;
      a56 = &unk_46EF43E2E270;
      a57 = sub_46EF42F386C0;
      a58 = &unk_46EF43E2E2C0;
      a59 = &unk_46EF43E2E2D0;
      a60 = sub_46EF42F38AA0;
      a61 = &unk_46EF43E2E227;
      a62 = &unk_46EF43E2E2F0;
      a63 = sub_46EF42F3AA80;
      a64 = &unk_46EF43E2E242;
      STACK[0x4A0] = (unsigned __int64)&unk_46EF43E2E2F0;
      STACK[0x4A8] = (unsigned __int64)sub_46EF42F3B200;
      STACK[0x4B0] = (unsigned __int64)&unk_46EF43E2E354;
      STACK[0x4B8] = (unsigned __int64)&unk_46EF43E2E360;
      STACK[0x4C0] = (unsigned __int64)sub_46EF42F3B660;
      STACK[0x4C8] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x4D0] = (unsigned __int64)&unk_46EF43E2E380;
      STACK[0x4D8] = (unsigned __int64)sub_46EF42F3EB80;
      STACK[0x4E0] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x4E8] = (unsigned __int64)&unk_46EF43E2E420;
      STACK[0x4F0] = (unsigned __int64)sub_46EF42F409A0;
      STACK[0x4F8] = (unsigned __int64)&unk_46EF43E2E227;
      STACK[0x500] = (unsigned __int64)&unk_46EF43E2E4C0;
      STACK[0x508] = (unsigned __int64)sub_46EF42F41020;
      STACK[0x510] = (unsigned __int64)&unk_46EF43E49F80;
      STACK[0x518] = (unsigned __int64)&unk_46EF43E2E23E;
      STACK[0x520] = (unsigned __int64)sub_46EF42F421D0;
      result = (__int64 *)(*(__int64 (__fastcall **)(__int64, __int64, void **, __int64))(*(_QWORD *)v66 + 1720LL))(
                            v66,
                            v65,
                            &v67,
                            26);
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
