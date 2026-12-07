__int64 *__fastcall sub_46EF35C79580(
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
        void *a33,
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
        __int64 (__fastcall *a63)())
{
  __int64 *result; // rax
  __int64 v64; // rdx
  __int64 v65; // rsi
  void *v66; // [rsp+228h] [rbp+20h] BYREF

  result = a2;
  v64 = *a3;
  if ( *a3 != 0 )
  {
    v65 = *result;
    if ( *result != 0 )
    {
      v66 = &unk_46EF43E2F432;
      a5 = &unk_46EF43E426A2;
      a6 = sub_46EF3BDA9270;
      a7 = &unk_46EF43E2F443;
      a8 = &unk_46EF43E426B0;
      a9 = sub_46EF3BDA9430;
      a10 = &unk_46EF43E2F10D;
      a11 = &unk_46EF43E2E570;
      a12 = sub_46EF3BDA9580;
      a13 = &unk_46EF43E2F340;
      a14 = &unk_46EF43E35440;
      a15 = sub_46EF3BDB2560;
      a16 = &unk_46EF43E2E2C0;
      a17 = &unk_46EF43E426D0;
      a18 = sub_46EF3BDB9060;
      a19 = &unk_46EF43E2F3F2;
      a20 = &unk_46EF43E426E0;
      a21 = sub_46EF3BDC4640;
      a22 = &unk_46EF43E2E711;
      a23 = &unk_46EF43E2E570;
      a24 = sub_46EF3BDCBC30;
      a25 = &unk_46EF43E2EDEA;
      a26 = &unk_46EF43E426E0;
      a27 = sub_46EF3BDD25A0;
      a28 = &unk_46EF43E2F344;
      a29 = &unk_46EF43E42700;
      a30 = sub_46EF3BDDE620;
      a31 = &unk_46EF43E2E227;
      a32 = &unk_46EF43E32630;
      a33 = &unk_46EF3BDDECC0;
      a34 = &unk_46EF43E2E227;
      a35 = &unk_46EF43E2EC80;
      a36 = sub_46EF3BDDECD0;
      a37 = &unk_46EF43E2E227;
      a38 = &unk_46EF43E2E238;
      a39 = sub_46EF3BDDF460;
      a40 = &unk_46EF43E2E227;
      a41 = &unk_46EF43E2E23E;
      a42 = sub_46EF3BDE0320;
      a43 = &unk_46EF43E2E227;
      a44 = &unk_46EF43E2E270;
      a45 = sub_46EF3BDE64B0;
      a46 = &unk_46EF43E2E2C0;
      a47 = &unk_46EF43E2E2D0;
      a48 = sub_46EF3BDE6930;
      a49 = &unk_46EF43E2E227;
      a50 = &unk_46EF43E2E2F0;
      a51 = sub_46EF3BDE8940;
      a52 = &unk_46EF43E2E227;
      a53 = &unk_46EF43E2E380;
      a54 = sub_46EF3BDE90C0;
      a55 = &unk_46EF43E2E227;
      a56 = &unk_46EF43E2E420;
      a57 = sub_46EF3BDEAEE0;
      a58 = &unk_46EF43E2E227;
      a59 = &unk_46EF43E2E4C0;
      a60 = sub_46EF3BDEB560;
      a61 = &unk_46EF43E42720;
      a62 = &unk_46EF43E2E23E;
      a63 = sub_46EF3BDEC710;
      result = (__int64 *)(*(__int64 (__fastcall **)(__int64, __int64, void **, __int64))(*(_QWORD *)v65 + 1720LL))(
                            v65,
                            v64,
                            &v66,
                            20);
      if ( (int)result < 0 )
      {
        result = (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v65 + 1824LL))(v65);
        if ( (_BYTE)result != 0 )
          return (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v65 + 128LL))(v65);
      }
    }
  }
  return result;
}
