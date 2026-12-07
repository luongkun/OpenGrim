__int64 *__fastcall sub_46EF35BE83E0(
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
        __int64 (__fastcall *a33)())
{
  __int64 *result; // rax
  __int64 v34; // rdx
  __int64 v35; // rsi
  void *v36; // [rsp+138h] [rbp+20h] BYREF

  result = a2;
  v34 = *a3;
  if ( *a3 != 0 )
  {
    v35 = *result;
    if ( *result != 0 )
    {
      v36 = &unk_46EF43E2EF48;
      a5 = &unk_46EF43E2EF60;
      a6 = sub_46EF38913570;
      a7 = &unk_46EF43E2EF75;
      a8 = &unk_46EF43E2E713;
      a9 = sub_46EF38914310;
      a10 = &unk_46EF43E2EF7E;
      a11 = &unk_46EF43E2EF90;
      a12 = sub_46EF38915140;
      a13 = &unk_46EF43E3034B;
      a14 = &unk_46EF43E3034E;
      a15 = sub_46EF38915FC0;
      a16 = &unk_46EF43E30357;
      a17 = &unk_46EF43E2EFA9;
      a18 = sub_46EF389160C0;
      a19 = &unk_46EF43E3035A;
      a20 = &unk_46EF43E3035D;
      a21 = sub_46EF389161C0;
      a22 = &unk_46EF43E30366;
      a23 = &unk_46EF43E2EFA9;
      a24 = sub_46EF389162C0;
      a25 = &unk_46EF43E30369;
      a26 = &unk_46EF43E2E64E;
      a27 = sub_46EF389163C0;
      a28 = &unk_46EF43E3036C;
      a29 = &unk_46EF43E3036F;
      a30 = sub_46EF389164D0;
      a31 = &unk_46EF43E30379;
      a32 = &unk_46EF43E30380;
      a33 = sub_46EF389165D0;
      result = (__int64 *)(*(__int64 (__fastcall **)(__int64, __int64, void **, __int64))(*(_QWORD *)v35 + 1720LL))(
                            v35,
                            v34,
                            &v36,
                            10);
      if ( (int)result < 0 )
      {
        result = (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v35 + 1824LL))(v35);
        if ( (_BYTE)result != 0 )
          return (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v35 + 128LL))(v35);
      }
    }
  }
  return result;
}
