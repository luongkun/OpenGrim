__int64 *__fastcall sub_46EF35C2A1D0(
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
        __int64 (__fastcall *a18)())
{
  __int64 *result; // rax
  __int64 v19; // rdx
  __int64 v20; // rsi
  void *v21; // [rsp+C8h] [rbp+20h] BYREF

  result = a2;
  v19 = *a3;
  if ( *a3 != 0 )
  {
    v20 = *result;
    if ( *result != 0 )
    {
      v21 = &unk_46EF43E2E2C0;
      a5 = &unk_46EF43E2E713;
      a6 = sub_46EF41D5E4B0;
      a7 = &unk_46EF43E2F3A1;
      a8 = &unk_46EF43E2EF60;
      a9 = sub_46EF41D5E5B0;
      a10 = &unk_46EF43E2E711;
      a11 = &unk_46EF43E2EF60;
      a12 = sub_46EF41D5E6B0;
      a13 = &unk_46EF43E2E227;
      a14 = &unk_46EF43E2EC80;
      a15 = sub_46EF41D5E7B0;
      a16 = &unk_46EF43E38700;
      a17 = &unk_46EF43E2E23E;
      a18 = sub_46EF41D5EFC0;
      result = (__int64 *)(*(__int64 (__fastcall **)(__int64, __int64, void **, __int64))(*(_QWORD *)v20 + 1720LL))(
                            v20,
                            v19,
                            &v21,
                            5);
      if ( (int)result < 0 )
      {
        result = (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v20 + 1824LL))(v20);
        if ( (_BYTE)result != 0 )
          return (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v20 + 128LL))(v20);
      }
    }
  }
  return result;
}
