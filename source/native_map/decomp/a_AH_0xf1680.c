__int64 *__fastcall sub_46EF35BE1680(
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
      v66 = &unk_46EF43E2E227;
      a5 = &unk_46EF43E2F050;
      a6 = sub_46EF35D9E6F0;
      a7 = &unk_46EF43E2F09F;
      a8 = &unk_46EF43E2F0B0;
      a9 = sub_46EF35D9FF70;
      a10 = &unk_46EF43E2E354;
      a11 = &unk_46EF43E2F0E0;
      a12 = sub_46EF35DA0BC0;
      a13 = &unk_46EF43E2EDEE;
      a14 = &unk_46EF43E2F103;
      a15 = sub_46EF35DA1800;
      a16 = &unk_46EF43E2F10D;
      a17 = &unk_46EF43E2F110;
      a18 = sub_46EF35DA2420;
      a19 = &unk_46EF43E2E354;
      a20 = &unk_46EF43E2F110;
      a21 = sub_46EF35DA3BF0;
      a22 = &unk_46EF43E2E56A;
      a23 = &unk_46EF43E2F110;
      a24 = sub_46EF35DA53C0;
      a25 = &unk_46EF43E2E58B;
      a26 = &unk_46EF43E2F110;
      a27 = sub_46EF35DA6B90;
      a28 = &unk_46EF43E2E587;
      a29 = &unk_46EF43E2F110;
      a30 = sub_46EF35DA8360;
      a31 = &unk_46EF43E2F140;
      a32 = &unk_46EF43E2F160;
      a33 = sub_46EF35DA9B30;
      a34 = &unk_46EF43E2F190;
      a35 = &unk_46EF43E2F160;
      a36 = sub_46EF35DA9CA0;
      a37 = &unk_46EF43E2F1B0;
      a38 = &unk_46EF43E2F160;
      a39 = sub_46EF35DA9E10;
      a40 = &unk_46EF43E2F1D0;
      a41 = &unk_46EF43E2F160;
      a42 = sub_46EF35DA9F80;
      a43 = &unk_46EF43E2F1F0;
      a44 = &unk_46EF43E2F160;
      a45 = sub_46EF35DAA0F0;
      a46 = &unk_46EF43E2F210;
      a47 = &unk_46EF43E2F230;
      a48 = &unk_46EF35DAA260;
      a49 = &unk_46EF43E2E227;
      a50 = &unk_46EF43E2E591;
      a51 = sub_46EF35DAA270;
      a52 = &unk_46EF43E2E227;
      a53 = &unk_46EF43E2E597;
      a54 = sub_46EF35DAC580;
      a55 = &unk_46EF43E2E227;
      a56 = &unk_46EF43E2E5A0;
      a57 = sub_46EF35DAC680;
      a58 = &unk_46EF43E2E227;
      a59 = &unk_46EF43E2E4C0;
      a60 = sub_46EF35DAD280;
      a61 = &unk_46EF43E2F250;
      a62 = &unk_46EF43E2E23E;
      a63 = sub_46EF35DAE4F0;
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
