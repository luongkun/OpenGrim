__int64 *__fastcall sub_46EF35BF8CD0(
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
        __int64 (__fastcall *a15)())
{
  __int64 *result; // rax
  __int64 v16; // rdx
  __int64 v17; // rsi
  void *v18; // [rsp+A8h] [rbp+20h] BYREF

  result = a2;
  v16 = *a3;
  if ( *a3 != 0 )
  {
    v17 = *result;
    if ( *result != 0 )
    {
      v18 = &unk_46EF43E2E978;
      a5 = &unk_46EF43E32972;
      a6 = sub_46EF39FB67A0;
      a7 = &unk_46EF43E2EFFB;
      a8 = &unk_46EF43E2E713;
      a9 = sub_46EF39FB68A0;
      a10 = &unk_46EF43E2E612;
      a11 = &unk_46EF43E2FA91;
      a12 = sub_46EF39FB69A0;
      a13 = &unk_46EF43E2E58F;
      a14 = &unk_46EF43E3297B;
      a15 = sub_46EF39FB6AA0;
      result = (__int64 *)(*(__int64 (__fastcall **)(__int64, __int64, void **, __int64))(*(_QWORD *)v17 + 1720LL))(
                            v17,
                            v16,
                            &v18,
                            4);
      if ( (int)result < 0 )
      {
        result = (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v17 + 1824LL))(v17);
        if ( (_BYTE)result != 0 )
          return (__int64 *)(*(__int64 (__fastcall **)(__int64))(*(_QWORD *)v17 + 128LL))(v17);
      }
    }
  }
  return result;
}
