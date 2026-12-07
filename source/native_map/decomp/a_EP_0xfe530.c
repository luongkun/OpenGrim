__int64 *__fastcall sub_46EF35BEE530(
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
      v21 = &unk_46EF43E2E81E;
      a5 = &unk_46EF43E2EF60;
      a6 = sub_46EF3860DCB0;
      a7 = &unk_46EF43E2F10D;
      a8 = &unk_46EF43E2EFA9;
      a9 = sub_46EF3860DDB0;
      a10 = &unk_46EF43E2F344;
      a11 = &unk_46EF43E2EF60;
      a12 = sub_46EF3860DEB0;
      a13 = &unk_46EF43E2E997;
      a14 = &unk_46EF43E2E564;
      a15 = sub_46EF3860DFB0;
      a16 = &unk_46EF43E2F2B4;
      a17 = &unk_46EF43E31201;
      a18 = sub_46EF3860E0B0;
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
