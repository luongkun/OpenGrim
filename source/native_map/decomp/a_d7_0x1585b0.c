__int64 *__fastcall sub_46EF35C485B0(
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
      v36 = &unk_46EF43E2F432;
      a5 = &unk_46EF43E3C562;
      a6 = sub_46EF37E662D0;
      a7 = &unk_46EF43E2F443;
      a8 = &unk_46EF43E3C570;
      a9 = sub_46EF37E66490;
      a10 = &unk_46EF43E2E2C0;
      a11 = &unk_46EF43E2EF60;
      a12 = sub_46EF37E665E0;
      a13 = &unk_46EF43E2EDFF;
      a14 = &unk_46EF43E3C562;
      a15 = sub_46EF37E666E0;
      a16 = &unk_46EF43E2E227;
      a17 = &unk_46EF43E2EC80;
      a18 = sub_46EF37E68050;
      a19 = &unk_46EF43E2E227;
      a20 = &unk_46EF43E2E591;
      a21 = sub_46EF37E687E0;
      a22 = &unk_46EF43E2E227;
      a23 = &unk_46EF43E2E597;
      a24 = sub_46EF37E6AAF0;
      a25 = &unk_46EF43E2E227;
      a26 = &unk_46EF43E2E5A0;
      a27 = sub_46EF37E6ABF0;
      a28 = &unk_46EF43E2E227;
      a29 = &unk_46EF43E2E4C0;
      a30 = sub_46EF37E6B7F0;
      a31 = &unk_46EF43E3C590;
      a32 = &unk_46EF43E2E23E;
      a33 = sub_46EF37E6CA60;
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
