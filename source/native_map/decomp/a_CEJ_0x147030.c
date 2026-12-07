__int64 *__fastcall sub_46EF35C37030(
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
        __int64 (__fastcall *a27)())
{
  __int64 *result; // rax
  __int64 v28; // rdx
  __int64 v29; // rsi
  void *v30; // [rsp+108h] [rbp+20h] BYREF

  result = a2;
  v28 = *a3;
  if ( *a3 != 0 )
  {
    v29 = *result;
    if ( *result != 0 )
    {
      v30 = &unk_46EF43E2EDEA;
      a5 = &unk_46EF43E39D90;
      a6 = sub_46EF3701F570;
      a7 = &unk_46EF43E2F3A1;
      a8 = &unk_46EF43E39DA0;
      a9 = sub_46EF3701F670;
      a10 = &unk_46EF43E2E56A;
      a11 = &unk_46EF43E39DA0;
      a12 = sub_46EF3701F770;
      a13 = &unk_46EF43E2E81E;
      a14 = &unk_46EF43E39DA0;
      a15 = sub_46EF3701F870;
      a16 = &unk_46EF43E2EDE8;
      a17 = &unk_46EF43E39DA0;
      a18 = sub_46EF3701F970;
      a19 = &unk_46EF43E2F38B;
      a20 = &unk_46EF43E39DA0;
      a21 = sub_46EF3701FA70;
      a22 = &unk_46EF43E2F38B;
      a23 = &unk_46EF43E39DB0;
      a24 = sub_46EF3701FB70;
      a25 = &unk_46EF43E2E978;
      a26 = &unk_46EF43E39DC0;
      a27 = sub_46EF3701FC70;
      result = (__int64 *)(*(__int64 (__fastcall **)(__int64, __int64, void **, __int64))(*(_QWORD *)v29 + 1720LL))(
                            v29,
                            v28,
                            &v30,
                            8);
      if ( (int)result < 0 )
      {
        result = (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v29 + 1824LL))(v29);
        if ( (_BYTE)result != 0 )
          return (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v29 + 128LL))(v29);
      }
    }
  }
  return result;
}
